package p063c.p120j.p121a.p122a.p128g2;

import java.util.UUID;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.g2.e0 */
/* loaded from: classes.dex */
public final class C1824e0 implements AbstractC1816c0 {

    /* renamed from: a */
    public static final boolean f7839a;

    /* renamed from: b */
    public final UUID f7840b;

    /* renamed from: c */
    public final byte[] f7841c;

    /* renamed from: d */
    public final boolean f7842d;

    static {
        boolean z;
        if ("Amazon".equals(C2500p0.f10502c)) {
            String str = C2500p0.f10503d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
                f7839a = z;
            }
        }
        z = false;
        f7839a = z;
    }

    public C1824e0(UUID uuid, byte[] bArr, boolean z) {
        this.f7840b = uuid;
        this.f7841c = bArr;
        this.f7842d = z;
    }
}
