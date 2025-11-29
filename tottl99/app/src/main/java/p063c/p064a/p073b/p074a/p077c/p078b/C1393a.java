package p063c.p064a.p073b.p074a.p077c.p078b;

import com.umeng.analytics.pro.C6510cb;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1408f;
import p063c.p064a.p073b.p074a.p077c.p081f.C1409g;

/* renamed from: c.a.b.a.c.b.a */
/* loaded from: classes.dex */
public class C1393a {

    /* renamed from: a */
    private boolean f6538a;

    /* renamed from: b */
    private String f6539b;

    /* renamed from: c */
    private String f6540c;

    /* renamed from: d */
    private byte[] f6541d = null;

    public C1393a(String str, String str2, boolean z) {
        this.f6538a = false;
        this.f6539b = null;
        this.f6540c = null;
        this.f6539b = str;
        this.f6540c = str2;
        this.f6538a = z;
    }

    /* renamed from: a */
    public static String m7257a(byte[] bArr, byte[] bArr2) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return C1408f.m7312c(mac.doFinal(bArr2));
    }

    /* renamed from: b */
    private byte[] m7258b() {
        if (this.f6541d == null) {
            this.f6541d = C1409g.m7315c(new byte[]{66, 37, 42, -119, 118, -104, -30, 4, -95, C6510cb.f24269m, -26, -12, -75, -102, 71, 23, -3, -120, -1, -57, 42, 99, -16, -101, 103, -74, 93, -114, 112, -26, -24, -24});
        }
        return this.f6541d;
    }

    /* renamed from: c */
    public String mo6723c(String str) {
        String str2;
        if (this.f6539b == null || (str2 = this.f6540c) == null) {
            C1407e.m7306b("There is no appkey,please check it!");
            return null;
        } else if (str == null) {
            return null;
        } else {
            try {
                return this.f6538a ? m7257a(str2.getBytes(), str.getBytes()) : m7257a(m7258b(), str.getBytes());
            } catch (Exception unused) {
                return "";
            }
        }
    }
}
