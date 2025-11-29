package p063c.p064a.p073b.p074a.p077c.p078b;

import com.umeng.analytics.pro.C6537cb;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1426f;
import p063c.p064a.p073b.p074a.p077c.p081f.C1427g;

/* renamed from: c.a.b.a.c.b.a */
/* loaded from: classes.dex */
public class C1411a {

    /* renamed from: a */
    private boolean f6544a;

    /* renamed from: b */
    private String f6545b;

    /* renamed from: c */
    private String f6546c;

    /* renamed from: d */
    private byte[] f6547d = null;

    public C1411a(String str, String str2, boolean z) {
        this.f6544a = false;
        this.f6545b = null;
        this.f6546c = null;
        this.f6545b = str;
        this.f6546c = str2;
        this.f6544a = z;
    }

    /* renamed from: a */
    public static String m20777a(byte[] bArr, byte[] bArr2) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return C1426f.m20722c(mac.doFinal(bArr2));
    }

    /* renamed from: b */
    private byte[] m20776b() {
        if (this.f6547d == null) {
            this.f6547d = C1427g.m20719c(new byte[]{66, 37, 42, -119, 118, -104, -30, 4, -95, C6537cb.f26430m, -26, -12, -75, -102, 71, 23, -3, -120, -1, -57, 42, 99, -16, -101, 103, -74, 93, -114, 112, -26, -24, -24});
        }
        return this.f6547d;
    }

    /* renamed from: c */
    public String m20775c(String str) {
        String str2;
        if (this.f6545b == null || (str2 = this.f6546c) == null) {
            C1425e.m20728b("There is no appkey,please check it!");
            return null;
        } else if (str == null) {
            return null;
        } else {
            try {
                return this.f6544a ? m20777a(str2.getBytes(), str.getBytes()) : m20777a(m20776b(), str.getBytes());
            } catch (Exception unused) {
                return "";
            }
        }
    }
}
