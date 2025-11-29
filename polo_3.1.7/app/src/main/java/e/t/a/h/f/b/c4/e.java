package e.t.a.h.f.b.c4;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.slzhibo.library.R$style;
import e.b.a.b.n;
import e.t.a.i.a0;

/* compiled from: BaseGeneralDialog.java */
/* loaded from: classes2.dex */
public abstract class e extends Dialog {

    /* renamed from: b  reason: collision with root package name */
    public Context f12829b;

    /* renamed from: c  reason: collision with root package name */
    public int f12830c;

    /* renamed from: d  reason: collision with root package name */
    public int f12831d;

    /* renamed from: e  reason: collision with root package name */
    public Window f12832e;

    public e(@NonNull Context context) {
        this(context, R$style.fq_GeneralBottomDialogStyle);
    }

    public void a(double d2) {
        if (this.f12832e != null) {
            int i2 = -2;
            if (d2 > 0.0d) {
                double d3 = this.f12830c;
                Double.isNaN(d3);
                i2 = (int) (d3 / d2);
            }
            this.f12832e.setLayout(-1, i2);
        }
    }

    public boolean a() {
        return true;
    }

    public int b() {
        int i2;
        if (e() <= 0.0d || (i2 = this.f12831d) <= 0) {
            return -2;
        }
        double d2 = i2;
        double e2 = e();
        Double.isNaN(d2);
        return (int) (d2 * e2);
    }

    public float c() {
        return 0.7f;
    }

    public int d() {
        return 80;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        a0.a(this);
        try {
            super.dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public double e() {
        return 0.0d;
    }

    @LayoutRes
    public abstract int f();

    public double g() {
        return 0.0d;
    }

    public void h() {
        i();
    }

    public final void i() {
        Window window = this.f12832e;
        if (window != null) {
            window.getDecorView().setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.f.b.c4.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return e.this.a(view, motionEvent);
                }
            });
        }
    }

    public abstract void j();

    public final void k() {
        int i2;
        this.f12832e = getWindow();
        if (this.f12832e != null) {
            int i3 = -1;
            if (g() > 0.0d && (i2 = this.f12830c) > 0) {
                double d2 = i2;
                double g2 = g();
                Double.isNaN(d2);
                i3 = (int) (d2 * g2);
            }
            if (!l()) {
                this.f12832e.setLayout(i3, b());
            }
            this.f12832e.setDimAmount(c());
            this.f12832e.setGravity(d());
            this.f12832e.setSoftInputMode(16);
            this.f12832e.addFlags(2);
        }
        a(a());
    }

    public boolean l() {
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        Window window = this.f12832e;
        if (window != null) {
            window.setFlags(8, 8);
            super.show();
            this.f12832e.clearFlags(8);
        }
    }

    public e(@NonNull Context context, int i2) {
        super(context, i2);
        this.f12829b = context;
        this.f12830c = n.c();
        this.f12831d = n.b();
        setContentView(f());
        k();
        j();
        h();
    }

    public void a(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || getCurrentFocus() == null || getCurrentFocus().getWindowToken() == null) {
            return false;
        }
        a0.a(this);
        return false;
    }
}
