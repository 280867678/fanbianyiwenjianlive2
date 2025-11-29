package p063c.p258p.p259a.p263e;

import android.text.TextUtils;
import p063c.p258p.p259a.p264f.C3228d;
import p063c.p258p.p259a.p264f.C3234h;
import p063c.p258p.p265b.p266a.p267a.C3236b;

/* renamed from: c.p.a.e.a */
/* loaded from: classes.dex */
public class C3217a {

    /* renamed from: a */
    public int f13268a = -1;

    /* renamed from: b */
    public long f13269b = 0;

    /* renamed from: c */
    public String f13270c = "";

    /* renamed from: d */
    public byte[] f13271d = null;

    /* renamed from: e */
    public long f13272e = 0;

    /* renamed from: a */
    public static boolean m15856a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C3234h.m15806g("", "result", str, "signature", str2);
                if (str2.equals(C3236b.m15792f(C3228d.m15822e(str).getBytes(), 2))) {
                    C3234h.m15808e("", "signature is ok");
                    return true;
                }
                C3234h.m15808e("", "signature is error");
            }
        } catch (Exception e) {
            C3234h.m15808e("", e);
        }
        return false;
    }
}
