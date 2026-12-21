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
import com.github.paohaijiao.axis.JCategoryAxis;
import com.github.paohaijiao.axis.JValueAxis;
import com.github.paohaijiao.code.JTrigger;
import com.github.paohaijiao.config.JPdfConfig;
import com.github.paohaijiao.demo.constant.JQuickConstant;
import com.github.paohaijiao.enums.JChartType;
import com.github.paohaijiao.executor.JQuickPdfFactory;
import com.github.paohaijiao.extension.tree.TreeNode;
import com.github.paohaijiao.factory.JChartRendererFactory;
import com.github.paohaijiao.series.JBar;
import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 模板元素与样式属性全集演示。
 *
 * @author Martin
 */
public class JQuickBiz47ElementGalleryTest {

    public static final String path = JQuickConstant.path;

    @Test
    public void biz47ElementGallery() throws IOException {
        JOption option = new JOption();
        option.title().text("元素与属性全集演示").subtext("示例柱状图：各分组覆盖的属性项数");
        option.tooltip().trigger(JTrigger.axis);
        JCategoryAxis xAxis = new JCategoryAxis();
        xAxis.data("标题层级", "文本属性", "列表三态", "表单元素", "结构元素", "几何属性");
        option.xAxis(xAxis);
        option.yAxis(new JValueAxis());
        JBar bar = new JBar();
        bar.name("覆盖属性项数").data(6, 8, 3, 5, 4, 6);
        option.series(bar);
        String svg = JChartRendererFactory.renderChart(JChartType.BAR, option);

        // tree 元素需要的数据源：模板中写 <tree>${treeRoot}</tree>，
        // 这里构造一棵三层树演示 tree / TreeNode 的绑定方式。
        TreeNode root = new TreeNode("jquick-pdf 元素");
        TreeNode block = new TreeNode("块级元素");
        block.addChild(new TreeNode("div / p / h1-h6"));
        block.addChild(new TreeNode("table / tr / th / td"));
        block.addChild(new TreeNode("list / li / areaBreak"));
        TreeNode inline = new TreeNode("行内元素");
        inline.addChild(new TreeNode("span / tab"));
        inline.addChild(new TreeNode("lineSeparator"));
        TreeNode field = new TreeNode("表单与图形元素");
        field.addChild(new TreeNode("button / checkbox"));
        field.addChild(new TreeNode("comboBoxField / textArea"));
        field.addChild(new TreeNode("svg / tree"));
        root.addChild(block);
        root.addChild(inline);
        root.addChild(field);

        File dir = new File(path + "biz");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(path + "biz/47_element_attribute_gallery.pdf");
        JPdfConfig config = new JPdfConfig();
        config.getLayoutConfig().setFlexLayout(true);
        JQuickPdfFactory factory = new JQuickPdfFactory(config);
        factory.bind("svg", svg);
        factory.bind("treeRoot", root);
        byte[] bytes = factory.executeResource("report/biz/47_element_attribute_gallery.xml");
        fileOutputStream.write(bytes);
        fileOutputStream.close();
    }
}
