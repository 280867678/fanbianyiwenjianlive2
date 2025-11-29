package com.niming.weipa.p274ui.vip;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.vip.VipBuyRecordActivity_ViewBinding */
/* loaded from: classes2.dex */
public class VipBuyRecordActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private VipBuyRecordActivity f28799b;

    @UiThread
    public VipBuyRecordActivity_ViewBinding(VipBuyRecordActivity vipBuyRecordActivity) {
        this(vipBuyRecordActivity, vipBuyRecordActivity.getWindow().getDecorView());
    }

    @UiThread
    public VipBuyRecordActivity_ViewBinding(VipBuyRecordActivity vipBuyRecordActivity, View view) {
        this.f28799b = vipBuyRecordActivity;
        vipBuyRecordActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        vipBuyRecordActivity.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        vipBuyRecordActivity.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VipBuyRecordActivity vipBuyRecordActivity = this.f28799b;
        if (vipBuyRecordActivity != null) {
            this.f28799b = null;
            vipBuyRecordActivity.titleView = null;
            vipBuyRecordActivity.recyclerView = null;
            vipBuyRecordActivity.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
