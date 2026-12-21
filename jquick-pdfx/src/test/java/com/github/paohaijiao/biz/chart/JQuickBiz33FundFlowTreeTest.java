/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Copyright (c) [2025-2099] Martin (goudingcheng@gmail.com)
 */
package com.github.paohaijiao.biz.chart;

import com.github.paohaijiao.JOption;
import com.github.paohaijiao.combol.JTreeChartData;
import com.github.paohaijiao.config.JPdfConfig;
import com.github.paohaijiao.demo.constant.JQuickConstant;
import com.github.paohaijiao.enums.JChartType;
import com.github.paohaijiao.executor.JQuickPdfFactory;
import com.github.paohaijiao.factory.JChartRendererFactory;
import org.junit.Test;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 资金流向：集团到项目公司三级层级树图。
 *
 * @author Martin
 */
public class JQuickBiz33FundFlowTreeTest {

    public static final String path = JQuickConstant.path;

    @Test
    public void biz33FundFlowTree() throws IOException {
        JTreeChartData data = new JTreeChartData();
        data.setTitleText("集团资金流向结构图");
        data.setSubtitleText("集团总部 → 业务板块 → 项目公司 · 2025年上半年（单位：亿元）");
        data.setFooterText("数据来源：集团资金管理中心资金池台账 · 统计截止2025年6月30日");
        // 三级节点尺寸：一级为集团、二级为板块、三级为项目公司
        data.setRootNodeWidth(240);
        data.setRootNodeHeight(60);
        data.setLevelNodeWidth(190);
        data.setLevelNodeHeight(54);
        data.setLeafNodeWidth(110);
        data.setLeafNodeHeight(48);
        data.setHorizontalSpacing(70);
        data.setVerticalSpacing(60);
        List<JTreeChartData.LegendItem> legends = new ArrayList<>();
        legends.add(new JTreeChartData.LegendItem("一级节点（集团）", new Color(26, 82, 118)));
        legends.add(new JTreeChartData.LegendItem("二级节点（板块）", new Color(44, 127, 184)));
        legends.add(new JTreeChartData.LegendItem("三级节点（项目公司）", Color.WHITE));
        data.setLegendList(legends);

        JTreeChartData.TreeNode root = new JTreeChartData.TreeNode("root", "集团总部（资金池）", "Group Treasury Pool");
        root.setColor(new Color(0, 105, 92));
        // 二级节点一：基础设施建设板块
        JTreeChartData.TreeNode infra = new JTreeChartData.TreeNode("infra", "基础设施建设板块", "Infrastructure");
        infra.addChild(new JTreeChartData.TreeNode("road", "路桥项目公司", "Road & Bridge"));
        infra.addChild(new JTreeChartData.TreeNode("municipal", "市政工程项目公司", "Municipal Works"));
        infra.addChild(new JTreeChartData.TreeNode("rail", "轨道交通项目公司", "Rail Transit"));
        // 二级节点二：产业投资板块
        JTreeChartData.TreeNode industry = new JTreeChartData.TreeNode("industry", "产业投资板块", "Industry Investment");
        industry.addChild(new JTreeChartData.TreeNode("energy", "新能源项目公司", "New Energy"));
        industry.addChild(new JTreeChartData.TreeNode("manufacture", "智能制造项目公司", "Smart Manufacturing"));
        industry.addChild(new JTreeChartData.TreeNode("material", "新材料项目公司", "New Material"));
        // 二级节点三：金融服务板块
        JTreeChartData.TreeNode finance = new JTreeChartData.TreeNode("finance", "金融服务板块", "Financial Services");
        finance.addChild(new JTreeChartData.TreeNode("leasing", "融资租赁公司", "Financial Leasing"));
        finance.addChild(new JTreeChartData.TreeNode("supply", "供应链金融公司", "Supply Chain Finance"));

        root.addChild(infra);
        root.addChild(industry);
        root.addChild(finance);
        data.setRootNode(root);

        JOption option = new JOption();
        option.setData(data);
        String svg = JChartRendererFactory.renderChart(JChartType.Tree, option);

        File dir = new File(path + "biz");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(path + "biz/33_fund_flow_tree.pdf");
        JPdfConfig config = new JPdfConfig();
        config.getLayoutConfig().setFlexLayout(true);
        JQuickPdfFactory factory = new JQuickPdfFactory(config);
        factory.bind("svg", svg);
        byte[] bytes = factory.executeResource("report/biz/33_fund_flow_tree.xml");
        fileOutputStream.write(bytes);
        fileOutputStream.close();
    }
}
