package com.niming.weipa.base;

import android.app.Activity;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.niming.framework.b.i;
import com.niming.framework.basedb.h;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.b;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: BaseFragment.java */
/* loaded from: classes2.dex */
public abstract class a extends com.niming.framework.base.a {
    protected static final int A0 = 1;
    private Unbinder y0;
    protected int w0 = 1;
    protected final String x0 = getClass().getSimpleName();
    private b z0 = null;

    private void b(TitleView titleView) {
        i.a(this.q0);
        i.b(this.q0);
        i.c(this.q0, titleView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(TitleView titleView, CharSequence charSequence) {
        a(titleView);
        titleView.setTitle(charSequence);
    }

    @Override // com.niming.framework.base.a
    protected com.smartcity.commonbase.widget.pagestatus.b i() {
        return new com.smartcity.commonbase.widget.pagestatus.b(getContext()).g(R.layout.layout_common_loading).i(R.layout.layout_common_net_error).e(R.layout.layout_common_net_error);
    }

    @Override // com.niming.framework.base.f
    public void init() {
    }

    public String l() {
        return ((AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    public String m() {
        return ((AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
    }

    public UserInfo2 n() {
        return (UserInfo2) h.a().a(com.niming.weipa.b.a.e, (Class<Object>) UserInfo2.class);
    }

    public void o() {
        b bVar;
        if (this.q0 != null && (bVar = this.z0) != null && bVar.isShowing()) {
            this.z0.dismiss();
        }
    }

    @Override // com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Unbinder unbinder = this.y0;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    @Override // com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        q.b().a(getActivity(), this.x0);
    }

    protected boolean p() {
        return h.a().a(com.niming.weipa.b.a.f8378c);
    }

    public void q() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r() {
        i.a(this.q0);
        i.b(this.q0);
    }

    public void s() {
        Activity activity = this.q0;
        if (activity != null) {
            if (this.z0 == null) {
                this.z0 = new b(activity);
            }
            if (!this.z0.isShowing()) {
                this.z0.show();
            }
        }
    }

    protected void a(TitleView titleView) {
        b(titleView);
    }

    @Override // com.niming.framework.base.f
    public void a(View view) {
        this.y0 = ButterKnife.a(this, view);
    }
}
