package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.nio.ByteBuffer;
import java.util.UUID;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.k0.l */
/* loaded from: classes.dex */
public final class C1935l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.l$a */
    /* loaded from: classes.dex */
    public static class C1936a {

        /* renamed from: a */
        private final UUID f8452a;

        /* renamed from: b */
        private final int f8453b;

        /* renamed from: c */
        private final byte[] f8454c;

        public C1936a(UUID uuid, int i, byte[] bArr) {
            this.f8452a = uuid;
            this.f8453b = i;
            this.f8454c = bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m9356a(UUID uuid, byte[] bArr) {
        return m9357b(uuid, null, bArr);
    }

    /* renamed from: b */
    public static byte[] m9357b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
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
    public static boolean m9358c(byte[] bArr) {
        return m9359d(bArr) != null;
    }

    /* renamed from: d */
    private static C1936a m9359d(byte[] bArr) {
        C2419b0 c2419b0 = new C2419b0(bArr);
        if (c2419b0.mo8872f() < 32) {
            return null;
        }
        c2419b0.mo8865P(0);
        if (c2419b0.mo8880n() != c2419b0.mo8867a() + 4 || c2419b0.mo8880n() != 1886614376) {
            return null;
        }
        int m9213c = AbstractC1915e.m9213c(c2419b0.mo8880n());
        if (m9213c > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(m9213c);
            C2467u.m12054h("PsshAtomUtil", sb.toString());
            return null;
        }
        UUID uuid = new UUID(c2419b0.mo8889w(), c2419b0.mo8889w());
        if (m9213c == 1) {
            c2419b0.mo8866Q(c2419b0.mo8857H() * 16);
        }
        int mo8857H = c2419b0.mo8857H();
        if (mo8857H != c2419b0.mo8867a()) {
            return null;
        }
        byte[] bArr2 = new byte[mo8857H];
        c2419b0.mo8876j(bArr2, 0, mo8857H);
        return new C1936a(uuid, m9213c, bArr2);
    }

    /* renamed from: e */
    public static byte[] m9360e(byte[] bArr, UUID uuid) {
        C1936a m9359d = m9359d(bArr);
        if (m9359d == null) {
            return null;
        }
        if (uuid.equals(m9359d.f8452a)) {
            return m9359d.f8454c;
        }
        String valueOf = String.valueOf(uuid);
        String valueOf2 = String.valueOf(m9359d.f8452a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 33 + valueOf2.length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(valueOf);
        sb.append(", got: ");
        sb.append(valueOf2);
        sb.append(".");
        C2467u.m12054h("PsshAtomUtil", sb.toString());
        return null;
    }

    /* renamed from: f */
    public static UUID m9361f(byte[] bArr) {
        C1936a m9359d = m9359d(bArr);
        if (m9359d == null) {
            return null;
        }
        return m9359d.f8452a;
    }

    /* renamed from: g */
    public static int m9362g(byte[] bArr) {
        C1936a m9359d = m9359d(bArr);
        if (m9359d == null) {
            return -1;
        }
        return m9359d.f8453b;
    }
}
