package p067e.p475x.p476a.p477a;

import android.util.Base64;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import p067e.p475x.p476a.p477a.p478j.C6122h;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.b */
/* loaded from: classes2.dex */
public class C6103b {
    /* renamed from: a */
    public static String m831a(String str) {
        try {
            return C6122h.m769b(m832a(), str);
        } catch (Exception e) {
            C6137f.m725b("decrypt error", e);
            return null;
        }
    }

    /* renamed from: b */
    public static String m829b(String str) {
        try {
            return m830a(C6122h.m771a(m832a(), str));
        } catch (Exception e) {
            C6137f.m725b("encrypt error", e);
            return null;
        }
    }

    /* renamed from: c */
    public static String[] m828c(String str) {
        try {
            return new String[]{m830a(C6122h.m771a(m832a(), str)), "0"};
        } catch (Exception unused) {
            return new String[]{m830a(str.getBytes()), "1"};
        }
    }

    /* renamed from: a */
    public static String m832a() {
        return new TranslateSdk().signKey();
    }

    /* renamed from: a */
    public static String m830a(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).toString();
    }
}
