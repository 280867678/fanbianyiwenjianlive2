package com.niming.weipa.ui.vip;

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
public class VipBuyRecordActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private VipBuyRecordActivity f9204b;

    @UiThread
    public VipBuyRecordActivity_ViewBinding(VipBuyRecordActivity vipBuyRecordActivity) {
        this(vipBuyRecordActivity, vipBuyRecordActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VipBuyRecordActivity vipBuyRecordActivity = this.f9204b;
        if (vipBuyRecordActivity != null) {
            this.f9204b = null;
            vipBuyRecordActivity.titleView = null;
            vipBuyRecordActivity.recyclerView = null;
            vipBuyRecordActivity.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public VipBuyRecordActivity_ViewBinding(VipBuyRecordActivity vipBuyRecordActivity, View view) {
        this.f9204b = vipBuyRecordActivity;
        vipBuyRecordActivity.titleView = (TitleView) e.c(view, R.id.title_view, "field 'titleView'", TitleView.class);
        vipBuyRecordActivity.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        vipBuyRecordActivity.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }
}
