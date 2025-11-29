package com.cxw.comment.base.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.R$style;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.google.android.exoplayer2.util.C1305d;
import com.google.android.exoplayer2.util.C1341e;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.DialogC1196a;
import com.hanbing.wltc.han;

/* loaded from: classes3.dex */
public abstract class BaseActivity<VM extends BaseViewModel, VB extends ViewBinding> extends AppCompatActivity {
    public DialogC1196a OooO0Oo;
    public VB OooO0o;
    public VM OooO0o0;

    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<String> {
        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(String str) {
            BaseActivity baseActivity = BaseActivity.this;
            C1907tw.OooO0Oo(str, "it");
            baseActivity.OooOO0(str);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<Boolean> {
        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(Boolean bool) {
            BaseActivity.this.OooO0OO();
        }
    }

    public final void OooO() {
        VM vm = this.OooO0o0;
        if (vm != null) {
            vm.OooO00o().OooO0O0().observe(this, new OooO00o());
            VM vm2 = this.OooO0o0;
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

    public abstract void OooO00o();

    public final VM OooO0O0() {
        ViewModel viewModel = new ViewModelProvider(this).get((Class) C1341e.OooO00o(this));
        C1907tw.OooO0Oo(viewModel, "ViewModelProvider(this).get(getVmClazz(this))");
        return (VM) viewModel;
    }

    public final void OooO0OO() {
        DialogC1196a aVar = this.OooO0Oo;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    public final VB OooO0Oo() {
        VB vb = this.OooO0o;
        if (vb != null) {
            return vb;
        }
        C1907tw.OooOo00("_binding");
        throw null;
    }

    public abstract void OooO0o();

    public final VM OooO0o0() {
        VM vm = this.OooO0o0;
        if (vm != null) {
            return vm;
        }
        C1907tw.OooOo00("mViewModel");
        throw null;
    }

    public abstract void OooO0oO();

    public abstract void OooO0oo(Bundle bundle);

    public final void OooOO0(String str) {
        C1907tw.OooO0o0(str, "tip");
        DialogC1196a.OooO00o oooO00o = new DialogC1196a.OooO00o(this, R$style.dialogTransparent);
        oooO00o.OooO0o0(R$layout.loading_progressbar_layout);
        oooO00o.OooO0OO();
        oooO00o.OooO0oO(R$id.tip, str);
        oooO00o.OooO0Oo(false);
        this.OooO0Oo = oooO00o.OooO0oo();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        han.diaoyon(this);
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        C1907tw.OooO0Oo(layoutInflater, "layoutInflater");
        VB vb = (VB) C1305d.OooO00o(this, layoutInflater);
        this.OooO0o = vb;
        if (vb != null) {
            setContentView(vb.getRoot());
            C1934un oo000o = C1934un.oo000o(this);
            oo000o.OooO0OO(0);
            oo000o.Oooo00o();
            this.OooO0o0 = OooO0O0();
            OooO0oo(bundle);
            OooO0o();
            OooO00o();
            OooO();
            OooO0oO();
            return;
        }
        C1907tw.OooOo00("_binding");
        throw null;
    }
}
