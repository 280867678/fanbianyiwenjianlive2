package com.niming.framework.base;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.niming.framework.base.FragmentUserVisibleController;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.smartcity.commonbase.widget.pagestatus.Builder;
import com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener;
import com.smartcity.commonbase.widget.pagestatus.PageStatusHelper;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.framework.base.a */
/* loaded from: classes2.dex */
public abstract class BaseFragment extends Fragment implements View.OnClickListener, FragmentUserVisibleController.AbstractC4747b, IFragment, IStatus, NetLoadingListener, OnErrorClickListener {

    /* renamed from: c */
    protected Activity f26512c;

    /* renamed from: d */
    protected View f26513d;

    /* renamed from: f */
    protected PageStatusHelper f26515f;

    /* renamed from: h */
    private LoadingDialogFragment f26517h;

    /* renamed from: a */
    protected final String f26510a = getClass().getSimpleName();

    /* renamed from: b */
    protected int f26511b = 1;

    /* renamed from: e */
    protected boolean f26514e = true;

    /* renamed from: g */
    private FragmentUserVisibleController f26516g = new FragmentUserVisibleController(this, this);

    /* renamed from: a */
    protected abstract Builder mo9142a();

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m9736a(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo6861f() {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: g */
    public boolean mo9712g() {
        return true;
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m9737a(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            m9737a((Context) activity);
        }
    }

    /* renamed from: a */
    private void m9737a(Context context) {
        this.f26512c = (Activity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f26512c = null;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = mo6860i();
        if (i > 0) {
            this.f26513d = layoutInflater.inflate(i, viewGroup, false);
            this.f26515f = new PageStatusHelper(getContext(), mo9142a());
            this.f26515f.m5028a(this);
            this.f26517h = new LoadingDialogFragment.C4797a().m9194a(true).m9198a();
            mo6871h();
            mo6868a(this.f26513d);
            return this.f26513d;
        }
        throw new IllegalArgumentException("没有设置视图Id");
    }

    /* renamed from: b */
    public void m9734b() {
        this.f26517h.m9200c(this.f26512c);
    }

    /* renamed from: a */
    public void m9735a(String str) {
        this.f26517h.m9205a(this.f26512c, str);
    }

    /* renamed from: c */
    public void m9733c() {
        this.f26517h.dismissAllowingStateLoss();
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetStart(String str) {
        m9735a(str);
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetFinish() {
        m9733c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f26516g.m9727a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f26516g.m9723b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f26516g.m9720c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (mo9712g()) {
            EventUtils.m9792a(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (mo9712g()) {
            EventUtils.m9791b(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f26516g.m9725a(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: a */
    public void mo9716a(boolean z) {
        this.f26516g.m9721b(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: d */
    public boolean mo9714d() {
        return this.f26516g.m9718e();
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: e */
    public boolean mo9713e() {
        return this.f26516g.m9719d();
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: b */
    public void mo9715b(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: a */
    public void mo7586a(boolean z, boolean z2) {
        if (this.f26514e) {
            this.f26514e = false;
            mo6861f();
        }
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusLoading(View view) {
        this.f26515f.m5034a(view);
        this.f26515f.m5036a(2);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusComplete() {
        PageStatusHelper pageStatusHelper = this.f26515f;
        if (pageStatusHelper != null) {
            pageStatusHelper.m5036a(5);
        }
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusError() {
        this.f26515f.m5036a(0);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusEmpty() {
        this.f26515f.m5036a(4);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusNetworkError() {
        this.f26515f.m5036a(3);
    }
}
