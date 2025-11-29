package d.l.c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import d.l.b.a.b;
import d.l.b.a.c;
import d.l.b.a.d;
import d.l.b.b.a;

/* loaded from: classes.dex */
public class a4 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile a4 f10046b;

    /* renamed from: a  reason: collision with root package name */
    private Context f10047a;

    private a4(Context context) {
        this.f10047a = context;
    }

    public static a4 a(Context context) {
        if (f10046b == null) {
            synchronized (a4.class) {
                if (f10046b == null) {
                    f10046b = new a4(context);
                }
            }
        }
        return f10046b;
    }

    private void a(d dVar) {
        if (dVar instanceof c) {
            a.a(this.f10047a, (c) dVar);
        } else if (dVar instanceof b) {
            a.a(this.f10047a, (b) dVar);
        }
    }

    public void a(String str, int i2, long j2, long j3) {
        if (i2 >= 0 && j3 >= 0 && j2 > 0) {
            c a2 = z3.a(this.f10047a, i2, j2, j3);
            a2.a(str);
            a2.b("3_6_19");
            a(a2);
        }
    }

    public void a(String str, Intent intent, int i2, String str2) {
        if (intent != null) {
            a(str, z3.m6004a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), i2, System.currentTimeMillis(), str2);
        }
    }

    public void a(String str, Intent intent, String str2) {
        if (intent != null) {
            a(str, z3.m6004a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), 5001, System.currentTimeMillis(), str2);
        }
    }

    public void a(String str, Intent intent, Throwable th) {
        if (intent != null) {
            a(str, z3.m6004a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), 5001, System.currentTimeMillis(), th.getMessage());
        }
    }

    public void a(String str, String str2, String str3, int i2, long j2, String str4) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            b a2 = z3.a(this.f10047a, str2, str3, i2, j2, str4);
            a2.a(str);
            a2.b("3_6_19");
            a(a2);
        }
    }

    public void a(String str, String str2, String str3, int i2, String str4) {
        a(str, str2, str3, i2, System.currentTimeMillis(), str4);
    }

    public void a(String str, String str2, String str3, String str4) {
        a(str, str2, str3, 5002, System.currentTimeMillis(), str4);
    }

    public void a(String str, String str2, String str3, Throwable th) {
        a(str, str2, str3, 5001, System.currentTimeMillis(), th.getMessage());
    }

    public void b(String str, String str2, String str3, String str4) {
        a(str, str2, str3, 5001, System.currentTimeMillis(), str4);
    }

    public void c(String str, String str2, String str3, String str4) {
        a(str, str2, str3, 4002, System.currentTimeMillis(), str4);
    }
}
