package com.niming.weipa.ui.profile.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FocusOnActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private FocusOnActivity f8939b;

    @UiThread
    public FocusOnActivity_ViewBinding(FocusOnActivity focusOnActivity) {
        this(focusOnActivity, focusOnActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FocusOnActivity focusOnActivity = this.f8939b;
        if (focusOnActivity != null) {
            this.f8939b = null;
            focusOnActivity.titleView = null;
            focusOnActivity.recyclerView = null;
            focusOnActivity.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public FocusOnActivity_ViewBinding(FocusOnActivity focusOnActivity, View view) {
        this.f8939b = focusOnActivity;
        focusOnActivity.titleView = (TitleView) e.c(view, R.id.titleView, "field 'titleView'", TitleView.class);
        focusOnActivity.recyclerView = (RecyclerView) e.c(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        focusOnActivity.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }
}
