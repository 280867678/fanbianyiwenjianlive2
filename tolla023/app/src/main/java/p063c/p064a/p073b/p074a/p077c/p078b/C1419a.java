package p063c.p064a.p073b.p074a.p077c.p078b;

import com.umeng.analytics.pro.C6879cb;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1434f;
import p063c.p064a.p073b.p074a.p077c.p081f.C1435g;

/* renamed from: c.a.b.a.c.b.a */
/* loaded from: classes.dex */
public class C1419a {

    /* renamed from: a */
    private boolean f6531a;

    /* renamed from: b */
    private String f6532b;

    /* renamed from: c */
    private String f6533c;

    /* renamed from: d */
    private byte[] f6534d = null;

    public C1419a(String str, String str2, boolean z) {
        this.f6531a = false;
        this.f6532b = null;
        this.f6533c = null;
        this.f6532b = str;
        this.f6533c = str2;
        this.f6531a = z;
    }

    /* renamed from: a */
    public static String m21822a(byte[] bArr, byte[] bArr2) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return C1434f.m21767c(mac.doFinal(bArr2));
    }

    /* renamed from: b */
    private byte[] m21821b() {
        if (this.f6534d == null) {
            this.f6534d = C1435g.m21764c(new byte[]{66, 37, 42, -119, 118, -104, -30, 4, -95, C6879cb.f27188m, -26, -12, -75, -102, 71, 23, -3, -120, -1, -57, 42, 99, -16, -101, 103, -74, 93, -114, 112, -26, -24, -24});
        }
        return this.f6534d;
    }

    /* renamed from: c */
    public String m21820c(String str) {
        String str2;
        if (this.f6532b == null || (str2 = this.f6533c) == null) {
            C1433e.m21773b("There is no appkey,please check it!");
            return null;
        } else if (str == null) {
            return null;
        } else {
            try {
                return this.f6531a ? m21822a(str2.getBytes(), str.getBytes()) : m21822a(m21821b(), str.getBytes());
            } catch (Exception unused) {
                return "";
            }
        }
    }
}
