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
import com.niming.framework.base.d;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.smartcity.commonbase.widget.pagestatus.PageStatusHelper;
import com.smartcity.commonbase.widget.pagestatus.b;
import com.smartcity.commonbase.widget.pagestatus.f;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: BaseFragment.java */
/* loaded from: classes2.dex */
public abstract class a extends Fragment implements f, com.niming.framework.net.a, d.b, g, f, View.OnClickListener {
    protected Activity q0;
    protected View r0;
    protected PageStatusHelper u0;
    private LoadingDialogFragment v0;
    protected final String o0 = getClass().getSimpleName();
    protected int p0 = 1;
    protected boolean s0 = true;
    private d t0 = new d(this, this);

    private void a(Context context) {
        this.q0 = (Activity) context;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(Object obj) {
    }

    @Override // com.niming.framework.base.d.b
    public void b(boolean z) {
        this.t0.b(z);
    }

    @Override // com.niming.framework.base.d.b
    public boolean c() {
        return this.t0.c();
    }

    public void h() {
        this.v0.dismissAllowingStateLoss();
    }

    protected abstract b i();

    /* JADX INFO: Access modifiers changed from: protected */
    public void j() {
        init();
        a(this.r0);
    }

    public void k() {
        this.v0.c(this.q0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.t0.a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        a(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int viewRes = getViewRes();
        if (viewRes > 0) {
            this.r0 = layoutInflater.inflate(viewRes, viewGroup, false);
            this.u0 = new PageStatusHelper(getContext(), i());
            this.u0.a(this);
            this.v0 = new LoadingDialogFragment.a().a(true).a();
            return this.r0;
        }
        throw new IllegalArgumentException("没有设置视图Id");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (useEventBus()) {
            com.niming.framework.b.d.c(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.q0 = null;
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(View view) {
    }

    @Override // com.niming.framework.net.a
    public void onNetFinish() {
        h();
    }

    @Override // com.niming.framework.net.a
    public void onNetStart(String str) {
        a(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.t0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.t0.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (useEventBus()) {
            com.niming.framework.b.d.a(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.niming.framework.base.g
    public void setStatusComplete() {
        PageStatusHelper pageStatusHelper = this.u0;
        if (pageStatusHelper != null) {
            pageStatusHelper.a(5);
        }
    }

    @Override // com.niming.framework.base.g
    public void setStatusEmpty() {
        this.u0.a(4);
    }

    @Override // com.niming.framework.base.g
    public void setStatusError() {
        this.u0.a(0);
    }

    @Override // com.niming.framework.base.g
    public void setStatusLoading(View view) {
        this.u0.a(view);
        this.u0.a(2);
    }

    @Override // com.niming.framework.base.g
    public void setStatusNetworkError() {
        this.u0.a(3);
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.t0.a(z);
    }

    @Override // com.niming.framework.base.f
    public boolean useEventBus() {
        return true;
    }

    public void a(String str) {
        this.v0.a(this.q0, str);
    }

    @Override // com.niming.framework.base.d.b
    public boolean b() {
        return this.t0.b();
    }

    @Override // com.niming.framework.base.d.b
    public void a(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            a((Context) activity);
        }
    }

    @Override // com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        if (this.s0) {
            this.s0 = false;
            j();
        }
    }
}
