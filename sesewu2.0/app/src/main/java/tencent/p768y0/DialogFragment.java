package tencent.p768y0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LiveData;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.MutableLiveData;
import tencent.p052b1.Observer;
import tencent.p583s1.outline;

/* renamed from: tencent.y0.l */
/* loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: e0 */
    public Handler f25970e0;

    /* renamed from: n0 */
    public boolean f25979n0;

    /* renamed from: p0 */
    public Dialog f25981p0;

    /* renamed from: q0 */
    public boolean f25982q0;

    /* renamed from: r0 */
    public boolean f25983r0;

    /* renamed from: s0 */
    public boolean f25984s0;

    /* renamed from: f0 */
    public Runnable f25971f0 = new RunnableC6886a();

    /* renamed from: g0 */
    public DialogInterface.OnCancelListener f25972g0 = new DialogInterface$OnCancelListenerC6887b();

    /* renamed from: h0 */
    public DialogInterface.OnDismissListener f25973h0 = new DialogInterface$OnDismissListenerC6888c();

    /* renamed from: i0 */
    public int f25974i0 = 0;

    /* renamed from: j0 */
    public int f25975j0 = 0;

    /* renamed from: k0 */
    public boolean f25976k0 = true;

    /* renamed from: l0 */
    public boolean f25977l0 = true;

    /* renamed from: m0 */
    public int f25978m0 = -1;

    /* renamed from: o0 */
    public Observer<LifecycleOwner> f25980o0 = new C6889d();

    /* renamed from: t0 */
    public boolean f25985t0 = false;

    /* compiled from: DialogFragment.java */
    /* renamed from: tencent.y0.l$a */
    /* loaded from: classes.dex */
    public class RunnableC6886a implements Runnable {
        public RunnableC6886a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogFragment lVar = DialogFragment.this;
            lVar.f25973h0.onDismiss(lVar.f25981p0);
        }
    }

    /* compiled from: DialogFragment.java */
    /* renamed from: tencent.y0.l$b */
    /* loaded from: classes.dex */
    public class DialogInterface$OnCancelListenerC6887b implements DialogInterface.OnCancelListener {
        public DialogInterface$OnCancelListenerC6887b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            DialogFragment lVar = DialogFragment.this;
            Dialog dialog = lVar.f25981p0;
            if (dialog != null) {
                lVar.onCancel(dialog);
            }
        }
    }

    /* compiled from: DialogFragment.java */
    /* renamed from: tencent.y0.l$c */
    /* loaded from: classes.dex */
    public class DialogInterface$OnDismissListenerC6888c implements DialogInterface.OnDismissListener {
        public DialogInterface$OnDismissListenerC6888c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            DialogFragment lVar = DialogFragment.this;
            Dialog dialog = lVar.f25981p0;
            if (dialog != null) {
                lVar.onDismiss(dialog);
            }
        }
    }

    /* compiled from: DialogFragment.java */
    /* renamed from: tencent.y0.l$d */
    /* loaded from: classes.dex */
    public class C6889d implements Observer<LifecycleOwner> {
        public C6889d() {
        }
    }

    /* compiled from: DialogFragment.java */
    /* renamed from: tencent.y0.l$e */
    /* loaded from: classes.dex */
    public class C6890e extends FragmentContainer {

        /* renamed from: a */
        public final /* synthetic */ FragmentContainer f25986a;

        public C6890e(FragmentContainer vVar) {
            this.f25986a = vVar;
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: b */
        public View mo843b(int i) {
            if (this.f25986a.mo842c()) {
                return this.f25986a.mo843b(i);
            }
            Dialog dialog = DialogFragment.this.f25981p0;
            if (dialog != null) {
                return dialog.findViewById(i);
            }
            return null;
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: c */
        public boolean mo842c() {
            return this.f25986a.mo842c() || DialogFragment.this.f25985t0;
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: A0 */
    public void mo969A0(Bundle bundle) {
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.f25974i0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f25975j0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f25976k0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f25977l0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f25978m0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: B0 */
    public void mo967B0() {
        this.f25992D = true;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            this.f25982q0 = false;
            dialog.show();
            View decorView = this.f25981p0.getWindow().getDecorView();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: C0 */
    public void mo965C0() {
        this.f25992D = true;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: E0 */
    public void mo962E0(Bundle bundle) {
        Bundle bundle2;
        this.f25992D = true;
        if (this.f25981p0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f25981p0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: F0 */
    public void mo960F0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo960F0(layoutInflater, viewGroup, bundle);
        if (this.f25994P == null && this.f25981p0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f25981p0.onRestoreInstanceState(bundle2);
        }
    }

    /* renamed from: Y0 */
    public void mo975Y0() {
        m974Z0(true, false);
    }

    /* renamed from: Z0 */
    public final void m974Z0(boolean z, boolean z2) {
        if (!this.f25983r0) {
            this.f25983r0 = true;
            this.f25984s0 = false;
            Dialog dialog = this.f25981p0;
            if (dialog != null) {
                dialog.setOnDismissListener(null);
                this.f25981p0.dismiss();
                if (!z2) {
                    if (Looper.myLooper() == this.f25970e0.getLooper()) {
                        onDismiss(this.f25981p0);
                    } else {
                        this.f25970e0.post(this.f25971f0);
                    }
                }
            }
            this.f25982q0 = true;
            if (this.f25978m0 >= 0) {
                FragmentManager L = m949L();
                int i = this.f25978m0;
                if (i >= 0) {
                    L.m1091A(new FragmentManager.C6866n(null, i, 1), false);
                    this.f25978m0 = -1;
                    return;
                }
                throw new IllegalArgumentException(outline.m3595w("Bad id: ", i));
            }
            BackStackRecord aVar = new BackStackRecord(m949L());
            aVar.m1107m(this);
            if (z) {
                aVar.m1114f(true);
            } else {
                aVar.mo977c();
            }
        }
    }

    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        if (FragmentManager.m1076P(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(m946M0(), this.f25975j0);
    }

    /* renamed from: b1 */
    public final Dialog m973b1() {
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: c0 */
    public void mo919c0(Context context) {
        super.mo919c0(context);
        MutableLiveData<LifecycleOwner> lVar = this.f26006a0;
        Observer<LifecycleOwner> mVar = this.f25980o0;
        Objects.requireNonNull(lVar);
        LiveData.m12273a("observeForever");
        LiveData.C0136a aVar = new LiveData.C0136a(lVar, mVar);
        LiveData<LifecycleOwner>.AbstractC0137b i = lVar.f948b.mo4464i(mVar, aVar);
        if (!(i instanceof LiveData.LifecycleBoundObserver)) {
            if (i == null) {
                aVar.m12270c(true);
            }
            if (!this.f25984s0) {
                this.f25983r0 = false;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    /* renamed from: c1 */
    public void mo972c1(Dialog dialog, int i) {
        if (!(i == 1 || i == 2)) {
            if (i == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* renamed from: d1 */
    public void m971d1(FragmentManager b0Var, String str) {
        this.f25983r0 = false;
        this.f25984s0 = true;
        BackStackRecord aVar = new BackStackRecord(b0Var);
        aVar.m1113g(0, this, str, 1);
        aVar.mo977c();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f25970e0 = new Handler();
        this.f25977l0 = this.f26030w == 0;
        if (bundle != null) {
            this.f25974i0 = bundle.getInt("android:style", 0);
            this.f25975j0 = bundle.getInt("android:theme", 0);
            this.f25976k0 = bundle.getBoolean("android:cancelable", true);
            this.f25977l0 = bundle.getBoolean("android:showsDialog", this.f25977l0);
            this.f25978m0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        this.f25992D = true;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            this.f25982q0 = true;
            dialog.setOnDismissListener(null);
            this.f25981p0.dismiss();
            if (!this.f25983r0) {
                onDismiss(this.f25981p0);
            }
            this.f25981p0 = null;
            this.f25985t0 = false;
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: m0 */
    public void mo912m0() {
        this.f25992D = true;
        if (!this.f25984s0 && !this.f25983r0) {
            this.f25983r0 = true;
        }
        this.f26006a0.mo9556f(this.f25980o0);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: n0 */
    public LayoutInflater mo911n0(Bundle bundle) {
        LayoutInflater J = m953J();
        boolean z = this.f25977l0;
        if (!z || this.f25979n0) {
            if (FragmentManager.m1076P(2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (!this.f25977l0) {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                } else {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                }
            }
            return J;
        }
        if (z && !this.f25985t0) {
            try {
                this.f25979n0 = true;
                Dialog a1 = mo493a1(bundle);
                this.f25981p0 = a1;
                if (this.f25977l0) {
                    mo972c1(a1, this.f25974i0);
                    Context B = m968B();
                    if (B instanceof Activity) {
                        this.f25981p0.setOwnerActivity((Activity) B);
                    }
                    this.f25981p0.setCancelable(this.f25976k0);
                    this.f25981p0.setOnCancelListener(this.f25972g0);
                    this.f25981p0.setOnDismissListener(this.f25973h0);
                    this.f25985t0 = true;
                } else {
                    this.f25981p0 = null;
                }
            } finally {
                this.f25979n0 = false;
            }
        }
        if (FragmentManager.m1076P(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f25981p0;
        return dialog != null ? J.cloneInContext(dialog.getContext()) : J;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f25982q0) {
            if (FragmentManager.m1076P(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            m974Z0(true, true);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: v */
    public FragmentContainer mo904v() {
        return new C6890e(new Fragment.C6892a());
    }
}
