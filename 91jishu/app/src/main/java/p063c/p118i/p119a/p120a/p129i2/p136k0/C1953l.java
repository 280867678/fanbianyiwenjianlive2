package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.nio.ByteBuffer;
import java.util.UUID;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.k0.l */
/* loaded from: classes.dex */
public final class C1953l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.l$a */
    /* loaded from: classes.dex */
    public static class C1954a {

        /* renamed from: a */
        private final UUID f8458a;

        /* renamed from: b */
        private final int f8459b;

        /* renamed from: c */
        private final byte[] f8460c;

        public C1954a(UUID uuid, int i, byte[] bArr) {
            this.f8458a = uuid;
            this.f8459b = i;
            this.f8460c = bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m19221a(UUID uuid, byte[] bArr) {
        return m19220b(uuid, null, bArr);
    }

    /* renamed from: b */
    public static byte[] m19220b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    /* renamed from: c */
    public static boolean m19219c(byte[] bArr) {
        return m19218d(bArr) != null;
    }

    /* renamed from: d */
    private static C1954a m19218d(byte[] bArr) {
        C2437b0 c2437b0 = new C2437b0(bArr);
        if (c2437b0.m17602f() < 32) {
            return null;
        }
        c2437b0.m17609P(0);
        if (c2437b0.m17594n() != c2437b0.m17607a() + 4 || c2437b0.m17594n() != 1886614376) {
            return null;
        }
        int m19347c = AbstractC1933e.m19347c(c2437b0.m17594n());
        if (m19347c > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(m19347c);
            C2485u.m17296h("PsshAtomUtil", sb.toString());
            return null;
        }
        UUID uuid = new UUID(c2437b0.m17585w(), c2437b0.m17585w());
        if (m19347c == 1) {
            c2437b0.m17608Q(c2437b0.m17617H() * 16);
        }
        int m17617H = c2437b0.m17617H();
        if (m17617H != c2437b0.m17607a()) {
            return null;
        }
        byte[] bArr2 = new byte[m17617H];
        c2437b0.m17598j(bArr2, 0, m17617H);
        return new C1954a(uuid, m19347c, bArr2);
    }

    /* renamed from: e */
    public static byte[] m19217e(byte[] bArr, UUID uuid) {
        C1954a m19218d = m19218d(bArr);
        if (m19218d == null) {
            return null;
        }
        if (uuid.equals(m19218d.f8458a)) {
            return m19218d.f8460c;
        }
        String valueOf = String.valueOf(uuid);
        String valueOf2 = String.valueOf(m19218d.f8458a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 33 + valueOf2.length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(valueOf);
        sb.append(", got: ");
        sb.append(valueOf2);
        sb.append(".");
        C2485u.m17296h("PsshAtomUtil", sb.toString());
        return null;
    }

    /* renamed from: f */
    public static UUID m19216f(byte[] bArr) {
        C1954a m19218d = m19218d(bArr);
        if (m19218d == null) {
            return null;
        }
        return m19218d.f8458a;
    }

    /* renamed from: g */
    public static int m19215g(byte[] bArr) {
        C1954a m19218d = m19218d(bArr);
        if (m19218d == null) {
            return -1;
        }
        return m19218d.f8459b;
    }
}
