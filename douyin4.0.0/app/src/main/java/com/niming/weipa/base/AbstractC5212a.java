package com.niming.weipa.base;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.niming.framework.base.BaseFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.p291a.XStatusBarHelper;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.LoadingDialog;
import com.smartcity.commonbase.widget.pagestatus.Builder;
import com.wechat.gogogo_0423.R;

/* compiled from: BaseFragment.java */
/* renamed from: com.niming.weipa.base.a */
/* loaded from: classes2.dex */
public abstract class AbstractC5212a extends BaseFragment {

    /* renamed from: g */
    protected static final int f29121g = 1;

    /* renamed from: j */
    private Unbinder f29124j;

    /* renamed from: h */
    protected int f29122h = 1;

    /* renamed from: i */
    protected final String f29123i = getClass().getSimpleName();

    /* renamed from: k */
    private LoadingDialog f29125k = null;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
    }

    /* renamed from: o */
    public void m11485o() {
    }

    /* renamed from: j */
    protected boolean m11490j() {
        return ConfigUtil.m12047a().m12046a(AbstractC5211a.f29085c);
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FireBaseUtil.m6459a().m6458a(getActivity(), this.f29123i);
    }

    /* renamed from: k */
    public String m11489k() {
        return ((AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
    }

    /* renamed from: l */
    public String m11488l() {
        return ((AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    /* renamed from: m */
    public UserInfo2 m11487m() {
        return (UserInfo2) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29087e, (Class<Object>) UserInfo2.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m11486n() {
        XStatusBarHelper.m12137c(this.f28719c);
        XStatusBarHelper.m12160a(this.f28719c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m11492a(TitleView titleView, CharSequence charSequence) {
        m11493a(titleView);
        titleView.setTitle(charSequence);
    }

    /* renamed from: a */
    protected void m11493a(TitleView titleView) {
        m11491b(titleView);
    }

    /* renamed from: b */
    private void m11491b(TitleView titleView) {
        XStatusBarHelper.m12137c(this.f28719c);
        XStatusBarHelper.m12160a(this.f28719c);
        XStatusBarHelper.m12140b(this.f28719c, titleView);
    }

    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: a */
    protected Builder mo11494a() {
        return new Builder(getContext()).m4899i(R.layout.layout_common_loading).m4897k(R.layout.layout_common_net_error).m4900h(R.layout.layout_common_net_error);
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        this.f29124j = ButterKnife.m34323a(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Unbinder unbinder = this.f29124j;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: p */
    public void m11484p() {
        if (this.f28719c != null) {
            if (this.f29125k == null) {
                this.f29125k = new LoadingDialog(this.f28719c);
            }
            if (!this.f29125k.isShowing()) {
                this.f29125k.show();
            }
        }
    }

    /* renamed from: q */
    public void m11483q() {
        LoadingDialog bVar;
        if (this.f28719c != null && (bVar = this.f29125k) != null && bVar.isShowing()) {
            this.f29125k.dismiss();
        }
    }
}
