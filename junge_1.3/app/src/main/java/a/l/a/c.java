package a.l.a;

import a.l.a.k;
import a.l.a.s;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler V;
    public Runnable W = new a();
    public int X = 0;
    public int Y = 0;
    public boolean Z = true;
    public boolean a0 = true;
    public int b0 = -1;
    public Dialog c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            Dialog dialog = cVar.c0;
            if (dialog != null) {
                cVar.onDismiss(dialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A(Bundle bundle) {
        super.A(bundle);
        this.V = new Handler();
        this.a0 = this.x == 0;
        if (bundle != null) {
            this.X = bundle.getInt("android:style", 0);
            this.Y = bundle.getInt("android:theme", 0);
            this.Z = bundle.getBoolean("android:cancelable", true);
            this.a0 = bundle.getBoolean("android:showsDialog", this.a0);
            this.b0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void C() {
        this.D = true;
        Dialog dialog = this.c0;
        if (dialog != null) {
            this.d0 = true;
            dialog.setOnDismissListener(null);
            this.c0.dismiss();
            if (!this.e0) {
                onDismiss(this.c0);
            }
            this.c0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void D() {
        this.D = true;
        if (!this.f0 && !this.e0) {
            this.e0 = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater E(Bundle bundle) {
        Context context;
        if (!this.a0) {
            return super.E(bundle);
        }
        Dialog dialog = new Dialog(Q(), this.Y);
        this.c0 = dialog;
        if (dialog != null) {
            int i = this.X;
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    dialog.getWindow().addFlags(24);
                }
                context = this.c0.getContext();
            }
            dialog.requestWindowFeature(1);
            context = this.c0.getContext();
        } else {
            context = this.t.f1016c;
        }
        return (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        Bundle onSaveInstanceState;
        Dialog dialog = this.c0;
        if (!(dialog == null || (onSaveInstanceState = dialog.onSaveInstanceState()) == null)) {
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.X;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.Y;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.Z;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.a0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.b0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void J() {
        this.D = true;
        Dialog dialog = this.c0;
        if (dialog != null) {
            this.d0 = false;
            dialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void K() {
        this.D = true;
        Dialog dialog = this.c0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public void c0(boolean z, boolean z2) {
        if (!this.e0) {
            this.e0 = true;
            this.f0 = false;
            Dialog dialog = this.c0;
            if (dialog != null) {
                dialog.setOnDismissListener(null);
                this.c0.dismiss();
                if (!z2) {
                    if (Looper.myLooper() == this.V.getLooper()) {
                        onDismiss(this.c0);
                    } else {
                        this.V.post(this.W);
                    }
                }
            }
            this.d0 = true;
            if (this.b0 >= 0) {
                j R = R();
                int i = this.b0;
                k kVar = (k) R;
                if (i >= 0) {
                    kVar.Q(new k.i(null, i, 1), false);
                    this.b0 = -1;
                    return;
                }
                throw new IllegalArgumentException(b.a.a.a.a.b("Bad id: ", i));
            }
            a.l.a.a aVar = new a.l.a.a((k) R());
            k kVar2 = this.s;
            if (kVar2 == null || kVar2 == aVar.r) {
                aVar.b(new s.a(3, this));
                if (z) {
                    aVar.g(true);
                } else {
                    aVar.c();
                }
            } else {
                StringBuilder i2 = b.a.a.a.a.i("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
                i2.append(toString());
                i2.append(" is already attached to a FragmentManager.");
                throw new IllegalStateException(i2.toString());
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.d0) {
            c0(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y(Bundle bundle) {
        Bundle bundle2;
        this.D = true;
        if (this.a0) {
            View view = this.F;
            if (view != null) {
                if (view.getParent() == null) {
                    this.c0.setContentView(view);
                } else {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
            }
            e e2 = e();
            if (e2 != null) {
                this.c0.setOwnerActivity(e2);
            }
            this.c0.setCancelable(this.Z);
            this.c0.setOnCancelListener(this);
            this.c0.setOnDismissListener(this);
            if (bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
                this.c0.onRestoreInstanceState(bundle2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void z(Context context) {
        super.z(context);
        if (!this.f0) {
            this.e0 = false;
        }
    }
}
