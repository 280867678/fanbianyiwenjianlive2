package com.gen.p031mh.webapps.build;

import android.animation.Animator;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.gen.p031mh.webapps.build.toolbar.ToolBar;
import com.gen.p031mh.webapps.webEngine.WebEngine;

/* renamed from: com.gen.mh.webapps.build.Panel */
/* loaded from: classes6.dex */
public interface Panel {
    void animIn(boolean z, Animator.AnimatorListener animatorListener);

    void animOut(boolean z, Animator.AnimatorListener animatorListener);

    void build(int i);

    ToolBar getNavigationBar();

    View getPanelView();

    SwipeRefreshLayout getRefreshView();

    WebEngine getWebView();

    void release();

    void setNavigationBar(ToolBar toolBar);

    void setRefreshView(SwipeRefreshLayout swipeRefreshLayout);
}
