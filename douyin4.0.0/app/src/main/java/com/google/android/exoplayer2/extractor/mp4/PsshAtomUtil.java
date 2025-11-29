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
    private static final String f16737a = "PsshAtomUtil";

    private PsshAtomUtil() {
    }

    /* renamed from: a */
    public static byte[] m25503a(UUID uuid, @Nullable byte[] bArr) {
        return m25502a(uuid, null, bArr);
    }

    /* renamed from: a */
    public static byte[] m25502a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int i = length + 32;
        if (z) {
            i += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.putInt(i);
        allocate.putInt(Atom.f16616Z);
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
    public static UUID m25501a(byte[] bArr) {
        C2545a c = m25498c(bArr);
        if (c == null) {
            return null;
        }
        return c.f16738a;
    }

    /* renamed from: b */
    public static int m25499b(byte[] bArr) {
        C2545a c = m25498c(bArr);
        if (c == null) {
            return -1;
        }
        return c.f16739b;
    }

    @Nullable
    /* renamed from: a */
    public static byte[] m25500a(byte[] bArr, UUID uuid) {
        C2545a c = m25498c(bArr);
        if (c == null) {
            return null;
        }
        if (uuid == null || uuid.equals(c.f16738a)) {
            return c.f16740c;
        }
        Log.w(f16737a, "UUID mismatch. Expected: " + uuid + ", got: " + c.f16738a + ".");
        return null;
    }

    @Nullable
    /* renamed from: c */
    private static C2545a m25498c(byte[] bArr) {
        ParsableByteArray qVar = new ParsableByteArray(bArr);
        if (qVar.m22776c() < 32) {
            return null;
        }
        qVar.m22775c(0);
        if (qVar.m22756s() != qVar.m22778b() + 4 || qVar.m22756s() != Atom.f16616Z) {
            return null;
        }
        int a = Atom.m25521a(qVar.m22756s());
        if (a > 1) {
            Log.w(f16737a, "Unsupported pssh version: " + a);
            return null;
        }
        UUID uuid = new UUID(qVar.m22754u(), qVar.m22754u());
        if (a == 1) {
            qVar.m22773d(qVar.m22750y() * 16);
        }
        int y = qVar.m22750y();
        if (y != qVar.m22778b()) {
            return null;
        }
        byte[] bArr2 = new byte[y];
        qVar.m22779a(bArr2, 0, y);
        return new C2545a(uuid, a, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PsshAtomUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.e$a */
    /* loaded from: classes.dex */
    public static class C2545a {

        /* renamed from: a */
        private final UUID f16738a;

        /* renamed from: b */
        private final int f16739b;

        /* renamed from: c */
        private final byte[] f16740c;

        public C2545a(UUID uuid, int i, byte[] bArr) {
            this.f16738a = uuid;
            this.f16739b = i;
            this.f16740c = bArr;
        }
    }
}
