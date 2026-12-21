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
import com.github.paohaijiao.config.JPdfConfig;
import com.github.paohaijiao.demo.constant.JQuickConstant;
import com.github.paohaijiao.enums.JChartType;
import com.github.paohaijiao.executor.JQuickPdfFactory;
import com.github.paohaijiao.factory.JChartRendererFactory;
import com.github.paohaijiao.series.JHeatmap;
import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 运营指标热力矩阵：业务线与月份营收热力图。
 *
 * @author Martin
 */
public class JQuickBiz27MetricHeatmapTest {

    public static final String path = JQuickConstant.path;

    @Test
    public void biz27MetricHeatmap() throws IOException {
        JOption option = new JOption();
        option.title("业务指标热力矩阵", "各业务线月度营业收入（万元）");
        // xAxis 为列（月份），yAxis 为行（业务线）
        option.xAxis(new JCategoryAxis().data("1月", "2月", "3月", "4月", "5月", "6月"));
        option.yAxis(new JCategoryAxis().data("零售金融", "公司金融", "财富管理", "支付结算"));
        JHeatmap heatmap = new JHeatmap();
        // 每个元素为 Object[]{行索引(yAxis), 列索引(xAxis), 数值}，覆盖 4 行 × 6 列 = 24 个数据点
        heatmap.data(
                new Object[]{0, 0, 1860}, new Object[]{0, 1, 1420}, new Object[]{0, 2, 2140},
                new Object[]{0, 3, 2280}, new Object[]{0, 4, 2360}, new Object[]{0, 5, 2520},
                new Object[]{1, 0, 1240}, new Object[]{1, 1, 980}, new Object[]{1, 2, 1680},
                new Object[]{1, 3, 1820}, new Object[]{1, 4, 1940}, new Object[]{1, 5, 2160},
                new Object[]{2, 0, 860}, new Object[]{2, 1, 1120}, new Object[]{2, 2, 940},
                new Object[]{2, 3, 880}, new Object[]{2, 4, 910}, new Object[]{2, 5, 1020},
                new Object[]{3, 0, 2380}, new Object[]{3, 1, 1960}, new Object[]{3, 2, 2460},
                new Object[]{3, 3, 2580}, new Object[]{3, 4, 2720}, new Object[]{3, 5, 2860}
        );
        option.series(heatmap);

        String svg = JChartRendererFactory.renderChart(JChartType.HEATMAP, option);

        File dir = new File(path + "biz");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(path + "biz/27_metric_heatmap.pdf");
        JPdfConfig config = new JPdfConfig();
        config.getLayoutConfig().setFlexLayout(true);
        JQuickPdfFactory factory = new JQuickPdfFactory(config);
        factory.bind("svg", svg);
        byte[] bytes = factory.executeResource("report/biz/27_metric_heatmap.xml");
        fileOutputStream.write(bytes);
        fileOutputStream.close();
    }
}
