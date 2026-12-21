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
import com.github.paohaijiao.factory.JChartRendererFactory;
import com.github.paohaijiao.series.JBar;
import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 业务办理时长分布：时长分箱柱状图。
 *
 * @author Martin
 */
public class JQuickBiz34HandleDurationTest {

    public static final String path = JQuickConstant.path;

    @Test
    public void biz34HandleDuration() throws IOException {
        JOption option = new JOption();
        option.title().text("业务办理时长分布").subtext("按办理时长区间统计办件量（单位：件）");
        option.tooltip().trigger(JTrigger.axis);
        JCategoryAxis xAxis = new JCategoryAxis();
        // 时长分箱作为类目，用柱状图替代直方图呈现分布
        xAxis.data("0-15分钟", "15-30分钟", "30-45分钟", "45-60分钟", "60-90分钟", "90-120分钟", "120分钟以上");
        option.xAxis(xAxis);
        option.yAxis(new JValueAxis());
        JBar count = new JBar();
        count.name("办件量").data(4120, 8360, 6240, 3180, 1520, 640, 210);
        option.series(count);

        String svg = JChartRendererFactory.renderChart(JChartType.BAR, option);

        File dir = new File(path + "biz");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(path + "biz/34_handle_duration.pdf");
        JPdfConfig config = new JPdfConfig();
        config.getLayoutConfig().setFlexLayout(true);
        JQuickPdfFactory factory = new JQuickPdfFactory(config);
        factory.bind("svg", svg);
        byte[] bytes = factory.executeResource("report/biz/34_handle_duration.xml");
        fileOutputStream.write(bytes);
        fileOutputStream.close();
    }
}
