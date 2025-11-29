package androidx.fragment.app;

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
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;

/* loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: ba */
    public Handler f4169ba;

    /* renamed from: ka */
    public boolean f4178ka;
    @Nullable

    /* renamed from: ma */
    public Dialog f4180ma;

    /* renamed from: na */
    public boolean f4181na;

    /* renamed from: oa */
    public boolean f4182oa;

    /* renamed from: pa */
    public boolean f4183pa;

    /* renamed from: ca */
    public Runnable f4170ca = new Runnable() { // from class: androidx.fragment.app.DialogFragment.1
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogFragment.this.f4172ea.onDismiss(DialogFragment.this.f4180ma);
        }
    };

    /* renamed from: da */
    public DialogInterface.OnCancelListener f4171da = new DialogInterface.OnCancelListener() { // from class: androidx.fragment.app.DialogFragment.2
        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(@Nullable DialogInterface dialogInterface) {
            if (DialogFragment.this.f4180ma != null) {
                DialogFragment dialogFragment = DialogFragment.this;
                dialogFragment.onCancel(dialogFragment.f4180ma);
            }
        }
    };

    /* renamed from: ea */
    public DialogInterface.OnDismissListener f4172ea = new DialogInterface.OnDismissListener() { // from class: androidx.fragment.app.DialogFragment.3
        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(@Nullable DialogInterface dialogInterface) {
            if (DialogFragment.this.f4180ma != null) {
                DialogFragment dialogFragment = DialogFragment.this;
                dialogFragment.onDismiss(dialogFragment.f4180ma);
            }
        }
    };

    /* renamed from: fa */
    public int f4173fa = 0;

    /* renamed from: ga */
    public int f4174ga = 0;

    /* renamed from: ha */
    public boolean f4175ha = true;

    /* renamed from: ia */
    public boolean f4176ia = true;

    /* renamed from: ja */
    public int f4177ja = -1;

    /* renamed from: la */
    public Observer<LifecycleOwner> f4179la = new Observer<LifecycleOwner>() { // from class: androidx.fragment.app.DialogFragment.4
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo38158a(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner != null && DialogFragment.this.f4176ia) {
                View Fa = DialogFragment.this.m38808Fa();
                if (Fa.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (DialogFragment.this.f4180ma != null) {
                    if (FragmentManager.m38535c(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogFragment.this.f4180ma);
                    }
                    DialogFragment.this.f4180ma.setContentView(Fa);
                }
            }
        }
    };

    /* renamed from: qa */
    public boolean f4184qa = false;

    /* renamed from: Ia */
    public void m38834Ia() {
        m38826a(false, false);
    }

    /* renamed from: Ja */
    public void mo21427Ja() {
        m38826a(true, false);
    }

    @Nullable
    /* renamed from: Ka */
    public Dialog m38833Ka() {
        return this.f4180ma;
    }

    @StyleRes
    /* renamed from: La */
    public int m38832La() {
        return this.f4174ga;
    }

    /* renamed from: Ma */
    public boolean m38831Ma() {
        return this.f4184qa;
    }

    @NonNull
    /* renamed from: Na */
    public final Dialog m38830Na() {
        Dialog Ka = m38833Ka();
        if (Ka != null) {
            return Ka;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Nullable
    /* renamed from: d */
    public View m38823d(int i) {
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: e */
    public void mo14763e(@NonNull Bundle bundle) {
        super.mo14763e(bundle);
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.f4173fa;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f4174ga;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f4175ha;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f4176ia;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f4177ja;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: f */
    public void mo38729f(@Nullable Bundle bundle) {
        Bundle bundle2;
        super.mo38729f(bundle);
        if (this.f4180ma != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f4180ma.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: la */
    public void mo9833la() {
        super.mo9833la();
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            this.f4181na = true;
            dialog.setOnDismissListener(null);
            this.f4180ma.dismiss();
            if (!this.f4182oa) {
                onDismiss(this.f4180ma);
            }
            this.f4180ma = null;
            this.f4184qa = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: ma */
    public void mo9091ma() {
        super.mo9091ma();
        if (!this.f4183pa && !this.f4182oa) {
            this.f4182oa = true;
        }
        m38793S().mo38163b(this.f4179la);
    }

    /* renamed from: n */
    public void m38822n(boolean z) {
        this.f4175ha = z;
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    /* renamed from: o */
    public final void m38821o(@Nullable Bundle bundle) {
        if (this.f4176ia && !this.f4184qa) {
            try {
                this.f4178ka = true;
                this.f4180ma = mo363n(bundle);
                if (this.f4176ia) {
                    mo38829a(this.f4180ma, this.f4173fa);
                    Context l = m38707l();
                    if (l instanceof Activity) {
                        this.f4180ma.setOwnerActivity((Activity) l);
                    }
                    this.f4180ma.setCancelable(this.f4175ha);
                    this.f4180ma.setOnCancelListener(this.f4171da);
                    this.f4180ma.setOnDismissListener(this.f4172ea);
                    this.f4184qa = true;
                } else {
                    this.f4180ma = null;
                }
            } finally {
                this.f4178ka = false;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (!this.f4181na) {
            if (FragmentManager.m38535c(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            m38826a(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: pa */
    public void mo20962pa() {
        super.mo20962pa();
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            this.f4181na = false;
            dialog.show();
            View decorView = this.f4180ma.getWindow().getDecorView();
            ViewTreeLifecycleOwner.m38172a(decorView, this);
            ViewTreeViewModelStoreOwner.m38171a(decorView, this);
            ViewTreeSavedStateRegistryOwner.m36793a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: qa */
    public void mo19477qa() {
        super.mo19477qa();
        Dialog dialog = this.f4180ma;
        if (dialog != null) {
            dialog.hide();
        }
    }

    /* renamed from: a */
    public void m38827a(@NonNull FragmentManager fragmentManager, @Nullable String str) {
        this.f4182oa = false;
        this.f4183pa = true;
        FragmentTransaction b = fragmentManager.m38549b();
        b.m38378a(this, str);
        b.mo38385a();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: b */
    public void mo38755b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Bundle bundle2;
        super.mo38755b(layoutInflater, viewGroup, bundle);
        if (this.f4195I == null && this.f4180ma != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f4180ma.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        this.f4169ba = new Handler();
        this.f4176ia = this.f4237y == 0;
        if (bundle != null) {
            this.f4173fa = bundle.getInt("android:style", 0);
            this.f4174ga = bundle.getInt("android:theme", 0);
            this.f4175ha = bundle.getBoolean("android:cancelable", true);
            this.f4176ia = bundle.getBoolean("android:showsDialog", this.f4176ia);
            this.f4177ja = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: d */
    public LayoutInflater mo38739d(@Nullable Bundle bundle) {
        LayoutInflater d = super.mo38739d(bundle);
        if (!this.f4176ia || this.f4178ka) {
            if (FragmentManager.m38535c(2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (!this.f4176ia) {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                } else {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                }
            }
            return d;
        }
        m38821o(bundle);
        if (FragmentManager.m38535c(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f4180ma;
        return dialog != null ? d.cloneInContext(dialog.getContext()) : d;
    }

    @NonNull
    @MainThread
    /* renamed from: n */
    public Dialog mo363n(@Nullable Bundle bundle) {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(m38810Ea(), m38832La());
    }

    /* renamed from: a */
    public final void m38826a(boolean z, boolean z2) {
        if (!this.f4182oa) {
            this.f4182oa = true;
            this.f4183pa = false;
            Dialog dialog = this.f4180ma;
            if (dialog != null) {
                dialog.setOnDismissListener(null);
                this.f4180ma.dismiss();
                if (!z2) {
                    if (Looper.myLooper() == this.f4169ba.getLooper()) {
                        onDismiss(this.f4180ma);
                    } else {
                        this.f4169ba.post(this.f4170ca);
                    }
                }
            }
            this.f4181na = true;
            if (this.f4177ja >= 0) {
                m38819A().m38587a(this.f4177ja, 1);
                this.f4177ja = -1;
                return;
            }
            FragmentTransaction b = m38819A().m38549b();
            b.mo38369c(this);
            if (z) {
                b.mo38374b();
            } else {
                b.mo38385a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: b */
    public FragmentContainer mo38760b() {
        final FragmentContainer b = super.mo38760b();
        return new FragmentContainer() { // from class: androidx.fragment.app.DialogFragment.5
            @Override // androidx.fragment.app.FragmentContainer
            @Nullable
            /* renamed from: a */
            public View mo38634a(int i) {
                if (b.mo38635a()) {
                    return b.mo38634a(i);
                }
                return DialogFragment.this.m38823d(i);
            }

            @Override // androidx.fragment.app.FragmentContainer
            /* renamed from: a */
            public boolean mo38635a() {
                return b.mo38635a() || DialogFragment.this.m38831Ma();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    /* renamed from: a */
    public void mo9105a(@NonNull Context context) {
        super.mo9105a(context);
        m38793S().m38218a(this.f4179la);
        if (!this.f4183pa) {
            this.f4182oa = false;
        }
    }

    /* renamed from: a */
    public void mo38829a(@NonNull Dialog dialog, int i) {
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
}
