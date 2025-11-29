package com.niming.framework.base;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.niming.framework.base.FragmentUserVisibleController;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.smartcity.commonbase.widget.pagestatus.Builder;
import com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener;
import com.smartcity.commonbase.widget.pagestatus.PageStatusHelper;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.framework.base.a */
/* loaded from: classes2.dex */
public abstract class BaseFragment extends Fragment implements View.OnClickListener, FragmentUserVisibleController.AbstractC5145b, IFragment, IStatus, NetLoadingListener, OnErrorClickListener {

    /* renamed from: c */
    protected Activity f28719c;

    /* renamed from: d */
    protected View f28720d;

    /* renamed from: f */
    protected PageStatusHelper f28722f;

    /* renamed from: h */
    private LoadingDialogFragment f28724h;

    /* renamed from: a */
    protected final String f28717a = getClass().getSimpleName();

    /* renamed from: b */
    protected int f28718b = 1;

    /* renamed from: e */
    protected boolean f28721e = true;

    /* renamed from: g */
    private FragmentUserVisibleController f28723g = new FragmentUserVisibleController(this, this);

    /* renamed from: a */
    protected abstract Builder mo11494a();

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m12123a(Object obj) {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: g */
    public boolean mo12095g() {
        return true;
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m12124a(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            m12124a((Context) activity);
        }
    }

    /* renamed from: a */
    private void m12124a(Context context) {
        this.f28719c = (Activity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f28719c = null;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = mo6927i();
        if (i > 0) {
            this.f28720d = layoutInflater.inflate(i, viewGroup, false);
            this.f28722f = new PageStatusHelper(getContext(), mo11494a());
            this.f28722f.m4944a(this);
            this.f28724h = new LoadingDialogFragment.C5202a().m11549a(true).m11553a();
            return this.f28720d;
        }
        throw new IllegalArgumentException("没有设置视图Id");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    /* renamed from: b */
    public void m12121b() {
        this.f28724h.m11560a(this.f28719c);
    }

    /* renamed from: a */
    public void m12122a(String str) {
        this.f28724h.m11559a(this.f28719c, str);
    }

    /* renamed from: c */
    public void m12120c() {
        this.f28724h.dismissAllowingStateLoss();
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetStart(String str) {
        m12122a(str);
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetFinish() {
        m12120c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f28723g.m12110a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f28723g.m12106b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f28723g.m12103c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (mo12095g()) {
            EventUtils.m12182a(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (mo12095g()) {
            EventUtils.m12181b(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f28723g.m12108a(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo12099a(boolean z) {
        this.f28723g.m12104b(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: d */
    public boolean mo12097d() {
        return this.f28723g.m12101e();
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: e */
    public boolean mo12096e() {
        return this.f28723g.m12102d();
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: b */
    public void mo12098b(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        if (this.f28721e) {
            this.f28721e = false;
            mo7246f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo7246f() {
        mo7810h();
        mo6934a(this.f28720d);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusLoading(View view) {
        this.f28722f.m4950a(view);
        this.f28722f.m4952a(2);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusComplete() {
        PageStatusHelper pageStatusHelper = this.f28722f;
        if (pageStatusHelper != null) {
            pageStatusHelper.m4952a(5);
        }
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusError() {
        this.f28722f.m4952a(0);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusEmpty() {
        this.f28722f.m4952a(4);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusNetworkError() {
        this.f28722f.m4952a(3);
    }
}
