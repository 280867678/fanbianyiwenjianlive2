package com.niming.weipa.ui.profile.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EquityDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private EquityDetailActivity f8937b;

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity) {
        this(equityDetailActivity, equityDetailActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EquityDetailActivity equityDetailActivity = this.f8937b;
        if (equityDetailActivity != null) {
            this.f8937b = null;
            equityDetailActivity.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity, View view) {
        this.f8937b = equityDetailActivity;
        equityDetailActivity.recyclerView = (RecyclerView) e.c(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }
}
