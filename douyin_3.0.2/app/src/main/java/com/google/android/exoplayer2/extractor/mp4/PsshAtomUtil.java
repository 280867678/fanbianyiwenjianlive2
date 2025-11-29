package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.e */
/* loaded from: classes.dex */
public final class PsshAtomUtil {

    /* renamed from: a */
    private static final String f14711a = "PsshAtomUtil";

    private PsshAtomUtil() {
    }

    /* renamed from: a */
    public static byte[] m22918a(UUID uuid, @Nullable byte[] bArr) {
        return m22917a(uuid, null, bArr);
    }

    /* renamed from: a */
    public static byte[] m22917a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int i = length + 32;
        if (z) {
            i += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.putInt(i);
        allocate.putInt(Atom.f14590Z);
        allocate.putInt(z ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (z) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    @Nullable
    /* renamed from: a */
    public static UUID m22916a(byte[] bArr) {
        C2183a c = m22913c(bArr);
        if (c == null) {
            return null;
        }
        return c.f14712a;
    }

    /* renamed from: b */
    public static int m22914b(byte[] bArr) {
        C2183a c = m22913c(bArr);
        if (c == null) {
            return -1;
        }
        return c.f14713b;
    }

    @Nullable
    /* renamed from: a */
    public static byte[] m22915a(byte[] bArr, UUID uuid) {
        C2183a c = m22913c(bArr);
        if (c == null) {
            return null;
        }
        if (uuid == null || uuid.equals(c.f14712a)) {
            return c.f14714c;
        }
        Log.w(f14711a, "UUID mismatch. Expected: " + uuid + ", got: " + c.f14712a + ".");
        return null;
    }

    @Nullable
    /* renamed from: c */
    private static C2183a m22913c(byte[] bArr) {
        ParsableByteArray qVar = new ParsableByteArray(bArr);
        if (qVar.m20191c() < 32) {
            return null;
        }
        qVar.m20190c(0);
        if (qVar.m20171s() != qVar.m20193b() + 4 || qVar.m20171s() != Atom.f14590Z) {
            return null;
        }
        int a = Atom.m22936a(qVar.m20171s());
        if (a > 1) {
            Log.w(f14711a, "Unsupported pssh version: " + a);
            return null;
        }
        UUID uuid = new UUID(qVar.m20169u(), qVar.m20169u());
        if (a == 1) {
            qVar.m20188d(qVar.m20165y() * 16);
        }
        int y = qVar.m20165y();
        if (y != qVar.m20193b()) {
            return null;
        }
        byte[] bArr2 = new byte[y];
        qVar.m20194a(bArr2, 0, y);
        return new C2183a(uuid, a, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PsshAtomUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.e$a */
    /* loaded from: classes.dex */
    public static class C2183a {

        /* renamed from: a */
        private final UUID f14712a;

        /* renamed from: b */
        private final int f14713b;

        /* renamed from: c */
        private final byte[] f14714c;

        public C2183a(UUID uuid, int i, byte[] bArr) {
            this.f14712a = uuid;
            this.f14713b = i;
            this.f14714c = bArr;
        }
    }
}
