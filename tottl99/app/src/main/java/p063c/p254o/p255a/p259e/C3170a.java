package p063c.p254o.p255a.p259e;

import android.text.TextUtils;
import p063c.p254o.p255a.p260f.C3181d;
import p063c.p254o.p255a.p260f.C3187h;
import p063c.p254o.p261b.p262a.p263a.C3189b;

/* renamed from: c.o.a.e.a */
/* loaded from: classes.dex */
public class C3170a {

    /* renamed from: a */
    public int f13207a = -1;

    /* renamed from: b */
    public long f13208b = 0;

    /* renamed from: c */
    public String f13209c = "";

    /* renamed from: d */
    public byte[] f13210d = null;

    /* renamed from: e */
    public long f13211e = 0;

    /* renamed from: a */
    public static boolean m14911a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C3187h.m14961g("", "result", str, "signature", str2);
                if (str2.equals(C3189b.m14975f(C3181d.m14945e(str).getBytes(), 2))) {
                    C3187h.m14959e("", "signature is ok");
                    return true;
                }
                C3187h.m14959e("", "signature is error");
            }
        } catch (Exception e) {
            C3187h.m14959e("", e);
        }
        return false;
    }
}
