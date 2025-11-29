package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.UUID;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.v.j */
/* loaded from: classes.dex */
public final class PsshAtomUtil {

    /* compiled from: PsshAtomUtil.java */
    /* renamed from: e.j.a.a.m0.v.j$a */
    /* loaded from: classes.dex */
    public static class C4439a {

        /* renamed from: a */
        public final UUID f14339a;

        public C4439a(UUID uuid, int i, byte[] bArr) {
            this.f14339a = uuid;
        }
    }

    /* renamed from: a */
    public static byte[] m8065a(UUID uuid, @Nullable byte[] bArr) {
        return m8064a(uuid, null, bArr);
    }

    @Nullable
    /* renamed from: b */
    public static UUID m8062b(byte[] bArr) {
        C4439a a = m8063a(bArr);
        if (a == null) {
            return null;
        }
        return a.f14339a;
    }

    /* renamed from: a */
    public static byte[] m8064a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(Atom.f14134V);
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
        if (!(bArr == null || bArr.length == 0)) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    @Nullable
    /* renamed from: a */
    public static C4439a m8063a(byte[] bArr) {
        ParsableByteArray vVar = new ParsableByteArray(bArr);
        if (vVar.m6118d() < 32) {
            return null;
        }
        vVar.m6115e(0);
        if (vVar.m6110i() != vVar.m6129a() + 4 || vVar.m6110i() != Atom.f14134V) {
            return null;
        }
        int c = Atom.m8171c(vVar.m6110i());
        if (c > 1) {
            C4646o.m6182d("PsshAtomUtil", "Unsupported pssh version: " + c);
            return null;
        }
        UUID uuid = new UUID(vVar.m6102q(), vVar.m6102q());
        if (c == 1) {
            vVar.m6113f(vVar.m6094y() * 16);
        }
        int y = vVar.m6094y();
        if (y != vVar.m6129a()) {
            return null;
        }
        byte[] bArr2 = new byte[y];
        vVar.m6123a(bArr2, 0, y);
        return new C4439a(uuid, c, bArr2);
    }
}
