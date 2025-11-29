package p067e.slzhibo.library.ui.view.p331b.p333c4;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.slzhibo.library.R$style;
import p067e.blankj.utilcode.util.ScreenUtils;
import p067e.slzhibo.library.utils.SoftKeyboardUtils;

/* renamed from: e.t.a.h.f.b.c4.e */
/* loaded from: classes2.dex */
public abstract class BaseGeneralDialog extends Dialog {

    /* renamed from: b */
    public Context f18647b;

    /* renamed from: c */
    public int f18648c;

    /* renamed from: d */
    public int f18649d;

    /* renamed from: e */
    public Window f18650e;

    public BaseGeneralDialog(@NonNull Context context) {
        this(context, R$style.fq_GeneralBottomDialogStyle);
    }

    /* renamed from: a */
    public void m3445a(double d) {
        if (this.f18650e != null) {
            int i = -2;
            if (d > 0.0d) {
                double d2 = this.f18648c;
                Double.isNaN(d2);
                i = (int) (d2 / d);
            }
            this.f18650e.setLayout(-1, i);
        }
    }

    /* renamed from: a */
    public boolean m3446a() {
        return true;
    }

    /* renamed from: b */
    public int m3442b() {
        int i;
        if (m3441e() <= 0.0d || (i = this.f18649d) <= 0) {
            return -2;
        }
        double d = i;
        double e = m3441e();
        Double.isNaN(d);
        return (int) (d * e);
    }

    /* renamed from: c */
    public float mo3404c() {
        return 0.7f;
    }

    /* renamed from: d */
    public int mo3370d() {
        return 80;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        SoftKeyboardUtils.m1631a(this);
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public double m3441e() {
        return 0.0d;
    }

    @LayoutRes
    /* renamed from: f */
    public abstract int mo3366f();

    /* renamed from: g */
    public double mo3364g() {
        return 0.0d;
    }

    /* renamed from: h */
    public void mo3362h() {
        m3440i();
    }

    /* renamed from: i */
    public final void m3440i() {
        Window window = this.f18650e;
        if (window != null) {
            window.getDecorView().setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.f.b.c4.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return BaseGeneralDialog.this.m3444a(view, motionEvent);
                }
            });
        }
    }

    /* renamed from: j */
    public abstract void mo3359j();

    /* renamed from: k */
    public final void m3439k() {
        int i;
        this.f18650e = getWindow();
        if (this.f18650e != null) {
            int i2 = -1;
            if (mo3364g() > 0.0d && (i = this.f18648c) > 0) {
                double d = i;
                double g = mo3364g();
                Double.isNaN(d);
                i2 = (int) (d * g);
            }
            if (!mo3398l()) {
                this.f18650e.setLayout(i2, m3442b());
            }
            this.f18650e.setDimAmount(mo3404c());
            this.f18650e.setGravity(mo3370d());
            this.f18650e.setSoftInputMode(16);
            this.f18650e.addFlags(2);
        }
        m3443a(m3446a());
    }

    /* renamed from: l */
    public boolean mo3398l() {
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        Window window = this.f18650e;
        if (window != null) {
            window.setFlags(8, 8);
            super.show();
            this.f18650e.clearFlags(8);
        }
    }

    public BaseGeneralDialog(@NonNull Context context, int i) {
        super(context, i);
        this.f18647b = context;
        this.f18648c = ScreenUtils.m10230c();
        this.f18649d = ScreenUtils.m10231b();
        setContentView(mo3366f());
        m3439k();
        mo3359j();
        mo3362h();
    }

    /* renamed from: a */
    public void m3443a(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    /* renamed from: a */
    public /* synthetic */ boolean m3444a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || getCurrentFocus() == null || getCurrentFocus().getWindowToken() == null) {
            return false;
        }
        SoftKeyboardUtils.m1631a(this);
        return false;
    }
}
