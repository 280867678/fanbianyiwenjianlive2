package com.niming.weipa.p298ui.profile.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.activity.FocusOnActivity_ViewBinding */
/* loaded from: classes2.dex */
public class FocusOnActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private FocusOnActivity f31235b;

    @UiThread
    public FocusOnActivity_ViewBinding(FocusOnActivity focusOnActivity) {
        this(focusOnActivity, focusOnActivity.getWindow().getDecorView());
    }

    @UiThread
    public FocusOnActivity_ViewBinding(FocusOnActivity focusOnActivity, View view) {
        this.f31235b = focusOnActivity;
        focusOnActivity.titleView = (TitleView) Utils.m34300b(view, R.id.titleView, "field 'titleView'", TitleView.class);
        focusOnActivity.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        focusOnActivity.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FocusOnActivity focusOnActivity = this.f31235b;
        if (focusOnActivity != null) {
            this.f31235b = null;
            focusOnActivity.titleView = null;
            focusOnActivity.recyclerView = null;
            focusOnActivity.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
