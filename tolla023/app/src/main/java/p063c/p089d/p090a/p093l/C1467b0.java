package p063c.p089d.p090a.p093l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.blankj.utilcode.util.C3452d0;

/* renamed from: c.d.a.l.b0 */
/* loaded from: classes.dex */
public class C1467b0 {

    /* renamed from: a */
    private static C1467b0 f6855a;

    /* renamed from: b */
    private Toast f6856b;

    @SuppressLint({"ShowToast"})
    private C1467b0(final Context context) {
        C3452d0.m15299c(new Runnable() { // from class: c.d.a.l.f
            {
                C1467b0.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1467b0.this.m21715c(context);
            }
        });
    }

    /* renamed from: a */
    public static synchronized C1467b0 m21717a(Context context) {
        C1467b0 c1467b0;
        synchronized (C1467b0.class) {
            if (f6855a == null) {
                f6855a = new C1467b0(context);
            }
            c1467b0 = f6855a;
        }
        return c1467b0;
    }

    /* renamed from: b */
    public /* synthetic */ void m21715c(Context context) {
        try {
            this.f6856b = Toast.makeText(context.getApplicationContext(), "", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m21713e(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C3452d0.m15299c(new Runnable() { // from class: c.d.a.l.e
            @Override // java.lang.Runnable
            public final void run() {
                C1467b0.m21717a(context).m21712f(str);
            }
        });
    }

    /* renamed from: f */
    public void m21712f(String str) {
        if (this.f6856b == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f6856b.setGravity(17, 0, 0);
            this.f6856b.setText(str);
            this.f6856b.show();
        } catch (Exception e) {
            C1474g.m21708a(e.toString());
        }
    }
}
