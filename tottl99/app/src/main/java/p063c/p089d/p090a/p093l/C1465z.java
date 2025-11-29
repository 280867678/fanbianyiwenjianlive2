package p063c.p089d.p090a.p093l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.blankj.utilcode.util.C3361d0;

/* renamed from: c.d.a.l.z */
/* loaded from: classes.dex */
public class C1465z {

    /* renamed from: a */
    private static C1465z f6875a;

    /* renamed from: b */
    private Toast f6876b;

    @SuppressLint({"ShowToast"})
    private C1465z(final Context context) {
        C3361d0.m15434c(new Runnable() { // from class: c.d.a.l.f
            {
                C1465z.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1465z.this.mo6794c(context);
            }
        });
    }

    /* renamed from: a */
    public static synchronized C1465z m7460a(Context context) {
        C1465z c1465z;
        synchronized (C1465z.class) {
            if (f6875a == null) {
                f6875a = new C1465z(context);
            }
            c1465z = f6875a;
        }
        return c1465z;
    }

    /* renamed from: b */
    public /* synthetic */ void mo6794c(Context context) {
        try {
            this.f6876b = Toast.makeText(context.getApplicationContext(), "", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m7463e(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C3361d0.m15434c(new Runnable() { // from class: c.d.a.l.e
            @Override // java.lang.Runnable
            public final void run() {
                C1465z.m7460a(context).mo6795f(str);
            }
        });
    }

    /* renamed from: f */
    public void mo6795f(String str) {
        if (this.f6876b == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f6876b.setGravity(17, 0, 0);
            this.f6876b.setText(str);
            this.f6876b.show();
        } catch (Exception e) {
            C1441g.m7353a(e.toString());
        }
    }
}
