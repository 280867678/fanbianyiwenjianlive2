package com.gen.mh.webapps.build;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.gen.mh.webapps.build.toolbar.ToolBar;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.gen.mh.webapps.webEngine.WebEngineManager;

class PagePanel extends LinearLayout implements Panel {
    Context context;
    ToolBar navigationBar;
    SwipeRefreshLayout refreshView;
    View tabBar;
    WebEngine webView;
    int width;

    public View getPanelView() {
        return this;
    }

    public PagePanel(Context context) {
        super(context);
        this.context = context;
    }

    public ToolBar getNavigationBar() {
        return this.navigationBar;
    }

    public void setNavigationBar(ToolBar toolBar) {
        this.navigationBar = toolBar;
    }

    public SwipeRefreshLayout getRefreshView() {
        return this.refreshView;
    }

    public void setRefreshView(SwipeRefreshLayout swipeRefreshLayout) {
        this.refreshView = swipeRefreshLayout;
    }

    public WebEngine getWebView() {
        return this.webView;
    }

    public void setupWebView() {
        this.webView = WebEngineManager.getInstance().initWebEngine().init(this.context);
        this.webView.setLayoutParams(new LayoutParams(-1, -1, 1.0f));
        this.webView.setBackgroundColor(Color.parseColor("#ffffffff"));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void animIn(boolean r3, android.animation.Animator.AnimatorListener r4) {
        /*
        r2 = this;
        r0 = 2;
        if (r3 == 0) goto L_0x000f;
    L_0x0003:
        r3 = new float[r0];
        r3 = {0, 1065353216};
        r0 = "alpha";
        r3 = android.animation.ObjectAnimator.ofFloat(r2, r0, r3);
        goto L_0x0021;
    L_0x000f:
        r3 = new float[r0];
        r0 = 0;
        r1 = r2.width;
        r1 = (float) r1;
        r3[r0] = r1;
        r0 = 1;
        r1 = 0;
        r3[r0] = r1;
        r0 = "translationX";
        r3 = android.animation.ObjectAnimator.ofFloat(r2, r0, r3);
    L_0x0021:
        if (r4 == 0) goto L_0x0026;
    L_0x0023:
        r3.addListener(r4);
    L_0x0026:
        r3.start();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.build.PagePanel.animIn(boolean, android.animation.Animator$AnimatorListener):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void animOut(boolean r3, android.animation.Animator.AnimatorListener r4) {
        /*
        r2 = this;
        r0 = 2;
        if (r3 == 0) goto L_0x000f;
    L_0x0003:
        r3 = new float[r0];
        r3 = {1065353216, 0};
        r0 = "alpha";
        r3 = android.animation.ObjectAnimator.ofFloat(r2, r0, r3);
        goto L_0x0021;
    L_0x000f:
        r3 = new float[r0];
        r0 = 0;
        r1 = 0;
        r3[r0] = r1;
        r0 = 1;
        r1 = r2.width;
        r1 = (float) r1;
        r3[r0] = r1;
        r0 = "translationX";
        r3 = android.animation.ObjectAnimator.ofFloat(r2, r0, r3);
    L_0x0021:
        if (r4 == 0) goto L_0x0026;
    L_0x0023:
        r3.addListener(r4);
    L_0x0026:
        r3.start();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.build.PagePanel.animOut(boolean, android.animation.Animator$AnimatorListener):void");
    }

    public void build(int i) {
        setOrientation(1);
        this.width = i;
        setupWebView();
        i = this.navigationBar;
        if (i != 0) {
            addView(i.getView());
        }
        i = this.refreshView;
        if (i != 0) {
            i.addView(this.webView.provideView());
            addView(this.refreshView);
        }
        i = this.tabBar;
        if (i != 0) {
            addView(i);
        }
    }

    public void release() {
        ToolBar toolBar = this.navigationBar;
        if (toolBar != null) {
            toolBar.release();
            this.navigationBar = null;
        }
        if (this.context != null) {
            this.context = null;
        }
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
            this.webView = null;
        }
        if (this.refreshView != null) {
            this.refreshView = null;
        }
    }
}
