package p063c.p118i.p119a.p120a.p126g2;

import java.util.UUID;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.g2.e0 */
/* loaded from: classes.dex */
public final class C1800e0 implements AbstractC1792c0 {

    /* renamed from: a */
    public static final boolean f7811a;

    /* renamed from: b */
    public final UUID f7812b;

    /* renamed from: c */
    public final byte[] f7813c;

    /* renamed from: d */
    public final boolean f7814d;

    static {
        boolean z;
        if ("Amazon".equals(C2476p0.f10474c)) {
            String str = C2476p0.f10475d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
                f7811a = z;
            }
        }
        z = false;
        f7811a = z;
    }

    public C1800e0(UUID uuid, byte[] bArr, boolean z) {
        this.f7812b = uuid;
        this.f7813c = bArr;
        this.f7814d = z;
    }
}
