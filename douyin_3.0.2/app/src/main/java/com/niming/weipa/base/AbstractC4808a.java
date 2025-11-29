package com.niming.weipa.base;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.p267a.XStatusBarHelper;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.LoadingDialog;
import com.smartcity.commonbase.widget.pagestatus.Builder;

/* compiled from: BaseFragment.java */
/* renamed from: com.niming.weipa.base.a */
/* loaded from: classes2.dex */
public abstract class AbstractC4808a extends BaseFragment {

    /* renamed from: g */
    protected static final int f26885g = 1;

    /* renamed from: j */
    private Unbinder f26888j;

    /* renamed from: h */
    protected int f26886h = 1;

    /* renamed from: i */
    protected final String f26887i = getClass().getSimpleName();

    /* renamed from: k */
    private LoadingDialog f26889k = null;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
    }

    /* renamed from: p */
    public void mo7534p() {
    }

    /* renamed from: j */
    protected boolean m9138j() {
        return ConfigUtil.m9667a().m9666a(AbstractC4806a.f26847c);
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FireBaseUtil.m6407a().m6406a(getActivity(), this.f26887i);
    }

    /* renamed from: k */
    public String m9137k() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
    }

    /* renamed from: l */
    public String m9136l() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    /* renamed from: m */
    public UserInfo m9135m() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }

    /* renamed from: n */
    public UserInfo2 m9134n() {
        return (UserInfo2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26849e, (Class<Object>) UserInfo2.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m9133o() {
        XStatusBarHelper.m9747c(this.f26512c);
        XStatusBarHelper.m9770a(this.f26512c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m9140a(TitleView titleView, CharSequence charSequence) {
        m9141a(titleView);
        titleView.setTitle(charSequence);
    }

    /* renamed from: a */
    protected void m9141a(TitleView titleView) {
        m9139b(titleView);
    }

    /* renamed from: b */
    private void m9139b(TitleView titleView) {
        XStatusBarHelper.m9747c(this.f26512c);
        XStatusBarHelper.m9770a(this.f26512c);
        XStatusBarHelper.m9750b(this.f26512c, titleView);
    }

    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: a */
    protected Builder mo9142a() {
        return new Builder(getContext()).m4983i(R.layout.layout_common_loading).m4981k(R.layout.layout_common_net_error).m4984h(R.layout.layout_common_net_error);
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        this.f26888j = ButterKnife.m30466a(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Unbinder unbinder = this.f26888j;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: q */
    public void m9132q() {
        if (this.f26512c != null) {
            if (this.f26889k == null) {
                this.f26889k = new LoadingDialog(this.f26512c);
            }
            if (!this.f26889k.isShowing()) {
                this.f26889k.show();
            }
        }
    }

    /* renamed from: r */
    public void m9131r() {
        LoadingDialog aVar;
        if (this.f26512c != null && (aVar = this.f26889k) != null && aVar.isShowing()) {
            this.f26889k.dismiss();
        }
    }
}
