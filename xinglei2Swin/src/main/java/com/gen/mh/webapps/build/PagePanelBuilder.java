package com.gen.mh.webapps.build;

import android.content.Context;
import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.gen.mh.webapps.build.toolbar.ToolBarImpl;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import java.util.Map;

public class PagePanelBuilder implements Builder {
    private Context context;
    private Panel panel;
    int width;

    public PagePanelBuilder(Context context) {
        this.context = context;
        this.panel = new PagePanel(context);
    }

    public Builder buildSwipeRefreshView(boolean z) {
        ViewGroup swipeRefreshLayout = new SwipeRefreshLayout(this.context);
        swipeRefreshLayout.setEnabled(z);
        swipeRefreshLayout.setBackgroundColor(true);
        this.panel.setRefreshView(swipeRefreshLayout);
        return this;
    }

    public Builder buildNavigationBar(boolean z, Map map) {
        if (z) {
            z = new ToolBarImpl(this.context);
            z.setNavigationBarTitle(map.get("navigationBarTitleText").toString());
            z.setNavigationBarColor(Utils.colorFromCSS(map.get("navigationBarBackgroundColor").toString()));
            z.setTextColor(Utils.colorFromCSS(map.get("navigationBarTextStyle").toString()));
            z.hideHomeButton(((Boolean) map.get("isHome")).booleanValue());
            this.panel.setNavigationBar(z);
        }
        return this;
    }

    public Builder buildTabBar(Map map) {
        if (map != null) {
            Logger.e(map.toString());
        }
        return this;
    }

    public Panel build() {
        this.panel.build(this.width);
        return this.panel;
    }

    public void release() {
        if (this.panel != null) {
            this.panel = null;
        }
        if (this.context != null) {
            this.context = null;
        }
    }

    public Builder addWidth(int i) {
        this.width = i;
        return this;
    }
}
