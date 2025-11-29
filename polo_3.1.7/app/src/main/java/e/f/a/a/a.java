package e.f.a.a;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: AbsDialog.java */
/* loaded from: classes.dex */
public abstract class a extends Dialog {
    public a(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(Window window) {
        if (window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = f();
            attributes.height = e();
            attributes.gravity = c();
            window.setAttributes(attributes);
        }
    }

    public boolean a() {
        return true;
    }

    public abstract void b(Window window);

    public boolean b() {
        return true;
    }

    public int c() {
        return 17;
    }

    public abstract int d();

    public int e() {
        return -2;
    }

    public int f() {
        return -2;
    }

    public void g() {
        try {
            setCancelable(a());
            setCanceledOnTouchOutside(b());
            Window window = getWindow();
            if (window != null) {
                a(window);
                b(window);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(d());
        g();
    }
}
