package com.google.android.exoplayer2.extractor.mp4;

import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.util.C6836r;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.g */
/* loaded from: classes4.dex */
public final class C6225g {

    /* renamed from: a */
    private static final String f19240a = "PsshAtomUtil";

    private C6225g() {
    }

    /* renamed from: a */
    public static byte[] m50173a(UUID uuid, @AbstractC0209ag byte[] bArr) {
        return m50172a(uuid, null, bArr);
    }

    /* renamed from: a */
    public static byte[] m50172a(UUID uuid, @AbstractC0209ag UUID[] uuidArr, @AbstractC0209ag byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int i = length + 32;
        if (z) {
            i += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.putInt(i);
        allocate.putInt(AbstractC6208a.f19028Z);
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

    @AbstractC0209ag
    /* renamed from: a */
    public static UUID m50171a(byte[] bArr) {
        C6226a c = m50168c(bArr);
        if (c == null) {
            return null;
        }
        return c.f19241a;
    }

    /* renamed from: b */
    public static int m50169b(byte[] bArr) {
        C6226a c = m50168c(bArr);
        if (c == null) {
            return -1;
        }
        return c.f19242b;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static byte[] m50170a(byte[] bArr, UUID uuid) {
        C6226a c = m50168c(bArr);
        if (c == null) {
            return null;
        }
        if (uuid == null || uuid.equals(c.f19241a)) {
            return c.f19243c;
        }
        Log.w(f19240a, "UUID mismatch. Expected: " + uuid + ", got: " + c.f19241a + ".");
        return null;
    }

    @AbstractC0209ag
    /* renamed from: c */
    private static C6226a m50168c(byte[] bArr) {
        C6836r rVar = new C6836r(bArr);
        if (rVar.m47597c() < 32) {
            return null;
        }
        rVar.m47596c(0);
        if (rVar.m47577s() != rVar.m47599b() + 4 || rVar.m47577s() != AbstractC6208a.f19028Z) {
            return null;
        }
        int a = AbstractC6208a.m50253a(rVar.m47577s());
        if (a > 1) {
            Log.w(f19240a, "Unsupported pssh version: " + a);
            return null;
        }
        UUID uuid = new UUID(rVar.m47575u(), rVar.m47575u());
        if (a == 1) {
            rVar.m47594d(rVar.m47571y() * 16);
        }
        int y = rVar.m47571y();
        if (y != rVar.m47599b()) {
            return null;
        }
        byte[] bArr2 = new byte[y];
        rVar.m47600a(bArr2, 0, y);
        return new C6226a(uuid, a, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.g$a */
    /* loaded from: classes4.dex */
    public static class C6226a {

        /* renamed from: a */
        private final UUID f19241a;

        /* renamed from: b */
        private final int f19242b;

        /* renamed from: c */
        private final byte[] f19243c;

        public C6226a(UUID uuid, int i, byte[] bArr) {
            this.f19241a = uuid;
            this.f19242b = i;
            this.f19243c = bArr;
        }
    }
}
