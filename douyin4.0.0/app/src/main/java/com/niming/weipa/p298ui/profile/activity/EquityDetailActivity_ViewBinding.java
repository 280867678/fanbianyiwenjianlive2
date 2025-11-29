package com.niming.weipa.p298ui.profile.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.activity.EquityDetailActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EquityDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EquityDetailActivity f31215b;

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity) {
        this(equityDetailActivity, equityDetailActivity.getWindow().getDecorView());
    }

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity, View view) {
        this.f31215b = equityDetailActivity;
        equityDetailActivity.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EquityDetailActivity equityDetailActivity = this.f31215b;
        if (equityDetailActivity != null) {
            this.f31215b = null;
            equityDetailActivity.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
