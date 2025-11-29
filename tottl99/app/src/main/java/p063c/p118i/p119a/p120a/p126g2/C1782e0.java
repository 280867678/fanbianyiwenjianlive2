package p063c.p118i.p119a.p120a.p126g2;

import java.util.UUID;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.g2.e0 */
/* loaded from: classes.dex */
public final class C1782e0 implements AbstractC1774c0 {

    /* renamed from: a */
    public static final boolean f7805a;

    /* renamed from: b */
    public final UUID f7806b;

    /* renamed from: c */
    public final byte[] f7807c;

    /* renamed from: d */
    public final boolean f7808d;

    static {
        boolean z;
        if ("Amazon".equals(C2458p0.f10468c)) {
            String str = C2458p0.f10469d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
                f7805a = z;
            }
        }
        z = false;
        f7805a = z;
    }

    public C1782e0(UUID uuid, byte[] bArr, boolean z) {
        this.f7806b = uuid;
        this.f7807c = bArr;
        this.f7808d = z;
    }
}
