package com.cxw.comment.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$layout;
import com.cxw.comment.R$style;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.google.android.exoplayer2.util.C1305d;
import com.google.android.exoplayer2.util.C1341e;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.DialogC1196a;

/* loaded from: classes3.dex */
public abstract class BaseFragment<VM extends BaseViewModel, VB extends ViewBinding> extends Fragment {
    public VB OooO0Oo;
    public boolean OooO0o = true;
    public DialogC1196a OooO0o0;
    public VM OooO0oO;
    public AppCompatActivity OooO0oo;

    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<String> {
        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(String str) {
            BaseFragment baseFragment = BaseFragment.this;
            C1907tw.OooO0Oo(str, "it");
            baseFragment.OooOOOo(str);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<Boolean> {
        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(Boolean bool) {
            BaseFragment.this.OooO0o();
        }
    }

    public final VM OooO() {
        VM vm = this.OooO0oO;
        if (vm != null) {
            return vm;
        }
        C1907tw.OooOo00("mViewModel");
        throw null;
    }

    public abstract void OooO0Oo();

    public final void OooO0o() {
        DialogC1196a aVar = this.OooO0o0;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    public final VM OooO0o0() {
        ViewModel viewModel = new ViewModelProvider(this).get((Class) C1341e.OooO00o(this));
        C1907tw.OooO0Oo(viewModel, "ViewModelProvider(this).get(getVmClazz(this))");
        return (VM) viewModel;
    }

    public final VB OooO0oO() {
        VB vb = this.OooO0Oo;
        C1907tw.OooO0OO(vb);
        return vb;
    }

    public final AppCompatActivity OooO0oo() {
        AppCompatActivity appCompatActivity = this.OooO0oo;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        C1907tw.OooOo00("mActivity");
        throw null;
    }

    public void OooOO0() {
    }

    public abstract void OooOO0O(Bundle bundle);

    public abstract void OooOO0o();

    public final void OooOOO() {
        Lifecycle lifecycle = getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        if (lifecycle.getCurrentState() == Lifecycle.State.STARTED && this.OooO0o) {
            OooOO0o();
            this.OooO0o = false;
        }
    }

    public abstract void OooOOO0();

    public final void OooOOOO() {
        VM vm = this.OooO0oO;
        if (vm != null) {
            vm.OooO00o().OooO0O0().observe(this, new OooO00o());
            VM vm2 = this.OooO0oO;
            if (vm2 != null) {
                vm2.OooO00o().OooO00o().observe(this, new OooO0O0());
            } else {
                C1907tw.OooOo00("mViewModel");
                throw null;
            }
        } else {
            C1907tw.OooOo00("mViewModel");
            throw null;
        }
    }

    public final void OooOOOo(String str) {
        C1907tw.OooO0o0(str, "tip");
        AppCompatActivity appCompatActivity = this.OooO0oo;
        if (appCompatActivity != null) {
            DialogC1196a.OooO00o oooO00o = new DialogC1196a.OooO00o(appCompatActivity, R$style.dialogTransparent);
            oooO00o.OooO0o0(R$layout.loading_progressbar_layout);
            oooO00o.OooO0OO();
            oooO00o.OooO0Oo(false);
            this.OooO0o0 = oooO00o.OooO0oo();
            return;
        }
        C1907tw.OooOo00("mActivity");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C1907tw.OooO0o0(context, "context");
        super.onAttach(context);
        this.OooO0oo = (AppCompatActivity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C1907tw.OooO0o0(layoutInflater, "inflater");
        VB vb = (VB) C1305d.OooO0O0(this, layoutInflater, viewGroup, false);
        this.OooO0Oo = vb;
        if (vb != null) {
            return vb.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.OooO0Oo = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        OooOOO();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1907tw.OooO0o0(view, "view");
        super.onViewCreated(view, bundle);
        this.OooO0oO = OooO0o0();
        OooOO0O(bundle);
        OooOOOO();
        OooOO0();
        OooOOO0();
        OooO0Oo();
    }
}
