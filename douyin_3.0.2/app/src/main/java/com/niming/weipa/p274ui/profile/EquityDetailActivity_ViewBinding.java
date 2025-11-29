package com.niming.weipa.p274ui.profile;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.profile.EquityDetailActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EquityDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EquityDetailActivity f28180b;

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity) {
        this(equityDetailActivity, equityDetailActivity.getWindow().getDecorView());
    }

    @UiThread
    public EquityDetailActivity_ViewBinding(EquityDetailActivity equityDetailActivity, View view) {
        this.f28180b = equityDetailActivity;
        equityDetailActivity.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EquityDetailActivity equityDetailActivity = this.f28180b;
        if (equityDetailActivity != null) {
            this.f28180b = null;
            equityDetailActivity.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
