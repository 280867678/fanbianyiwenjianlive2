package p063c.p120j.p121a.p122a.p131i2.p138k0;

import java.nio.ByteBuffer;
import java.util.UUID;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.k0.l */
/* loaded from: classes.dex */
public final class C1977l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.l$a */
    /* loaded from: classes.dex */
    public static class C1978a {

        /* renamed from: a */
        private final UUID f8486a;

        /* renamed from: b */
        private final int f8487b;

        /* renamed from: c */
        private final byte[] f8488c;

        public C1978a(UUID uuid, int i, byte[] bArr) {
            this.f8486a = uuid;
            this.f8487b = i;
            this.f8488c = bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m20228a(UUID uuid, byte[] bArr) {
        return m20227b(uuid, null, bArr);
    }

    /* renamed from: b */
    public static byte[] m20227b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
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
    public static boolean m20226c(byte[] bArr) {
        return m20225d(bArr) != null;
    }

    /* renamed from: d */
    private static C1978a m20225d(byte[] bArr) {
        C2461b0 c2461b0 = new C2461b0(bArr);
        if (c2461b0.m18609f() < 32) {
            return null;
        }
        c2461b0.m18616P(0);
        if (c2461b0.m18601n() != c2461b0.m18614a() + 4 || c2461b0.m18601n() != 1886614376) {
            return null;
        }
        int m20354c = AbstractC1957e.m20354c(c2461b0.m18601n());
        if (m20354c > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(m20354c);
            C2509u.m18303h("PsshAtomUtil", sb.toString());
            return null;
        }
        UUID uuid = new UUID(c2461b0.m18592w(), c2461b0.m18592w());
        if (m20354c == 1) {
            c2461b0.m18615Q(c2461b0.m18624H() * 16);
        }
        int m18624H = c2461b0.m18624H();
        if (m18624H != c2461b0.m18614a()) {
            return null;
        }
        byte[] bArr2 = new byte[m18624H];
        c2461b0.m18605j(bArr2, 0, m18624H);
        return new C1978a(uuid, m20354c, bArr2);
    }

    /* renamed from: e */
    public static byte[] m20224e(byte[] bArr, UUID uuid) {
        C1978a m20225d = m20225d(bArr);
        if (m20225d == null) {
            return null;
        }
        if (uuid.equals(m20225d.f8486a)) {
            return m20225d.f8488c;
        }
        String valueOf = String.valueOf(uuid);
        String valueOf2 = String.valueOf(m20225d.f8486a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 33 + valueOf2.length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(valueOf);
        sb.append(", got: ");
        sb.append(valueOf2);
        sb.append(".");
        C2509u.m18303h("PsshAtomUtil", sb.toString());
        return null;
    }

    /* renamed from: f */
    public static UUID m20223f(byte[] bArr) {
        C1978a m20225d = m20225d(bArr);
        if (m20225d == null) {
            return null;
        }
        return m20225d.f8486a;
    }

    /* renamed from: g */
    public static int m20222g(byte[] bArr) {
        C1978a m20225d = m20225d(bArr);
        if (m20225d == null) {
            return -1;
        }
        return m20225d.f8487b;
    }
}
