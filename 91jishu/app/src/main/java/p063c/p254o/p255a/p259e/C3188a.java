package p063c.p254o.p255a.p259e;

import android.text.TextUtils;
import p063c.p254o.p255a.p260f.C3199d;
import p063c.p254o.p255a.p260f.C3205h;
import p063c.p254o.p261b.p262a.p263a.C3207b;

/* renamed from: c.o.a.e.a */
/* loaded from: classes.dex */
public class C3188a {

    /* renamed from: a */
    public int f13213a = -1;

    /* renamed from: b */
    public long f13214b = 0;

    /* renamed from: c */
    public String f13215c = "";

    /* renamed from: d */
    public byte[] f13216d = null;

    /* renamed from: e */
    public long f13217e = 0;

    /* renamed from: a */
    public static boolean m14869a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C3205h.m14819g("", "result", str, "signature", str2);
                if (str2.equals(C3207b.m14805f(C3199d.m14835e(str).getBytes(), 2))) {
                    C3205h.m14821e("", "signature is ok");
                    return true;
                }
                C3205h.m14821e("", "signature is error");
            }
        } catch (Exception e) {
            C3205h.m14821e("", e);
        }
        return false;
    }
}
