package p063c.p089d.p090a.p093l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.blankj.utilcode.util.C3379d0;

/* renamed from: c.d.a.l.z */
/* loaded from: classes.dex */
public class C1483z {

    /* renamed from: a */
    private static C1483z f6881a;

    /* renamed from: b */
    private Toast f6882b;

    @SuppressLint({"ShowToast"})
    private C1483z(final Context context) {
        C3379d0.m14390c(new Runnable() { // from class: c.d.a.l.f
            {
                C1483z.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1483z.this.m20583c(context);
            }
        });
    }

    /* renamed from: a */
    public static synchronized C1483z m20585a(Context context) {
        C1483z c1483z;
        synchronized (C1483z.class) {
            if (f6881a == null) {
                f6881a = new C1483z(context);
            }
            c1483z = f6881a;
        }
        return c1483z;
    }

    /* renamed from: b */
    public /* synthetic */ void m20583c(Context context) {
        try {
            this.f6882b = Toast.makeText(context.getApplicationContext(), "", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m20581e(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C3379d0.m14390c(new Runnable() { // from class: c.d.a.l.e
            @Override // java.lang.Runnable
            public final void run() {
                C1483z.m20585a(context).m20580f(str);
            }
        });
    }

    /* renamed from: f */
    public void m20580f(String str) {
        if (this.f6882b == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f6882b.setGravity(17, 0, 0);
            this.f6882b.setText(str);
            this.f6882b.show();
        } catch (Exception e) {
            C1459g.m20687a(e.toString());
        }
    }
}
