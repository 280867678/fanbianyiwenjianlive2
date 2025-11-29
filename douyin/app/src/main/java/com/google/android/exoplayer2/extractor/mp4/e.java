package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: PsshAtomUtil.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4801a = "PsshAtomUtil";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PsshAtomUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final UUID f4802a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4803b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f4804c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.f4802a = uuid;
            this.f4803b = i;
            this.f4804c = bArr;
        }
    }

    private e() {
    }

    public static byte[] a(UUID uuid, @Nullable byte[] bArr) {
        return a(uuid, null, bArr);
    }

    @Nullable
    public static UUID b(byte[] bArr) {
        a a2 = a(bArr);
        if (a2 == null) {
            return null;
        }
        return a2.f4802a;
    }

    public static int c(byte[] bArr) {
        a a2 = a(bArr);
        if (a2 == null) {
            return -1;
        }
        return a2.f4803b;
    }

    public static byte[] a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int i = length + 32;
        if (z) {
            i += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.putInt(i);
        allocate.putInt(com.google.android.exoplayer2.extractor.mp4.a.a0);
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
    public static byte[] a(byte[] bArr, UUID uuid) {
        a a2 = a(bArr);
        if (a2 == null) {
            return null;
        }
        if (uuid == null || uuid.equals(a2.f4802a)) {
            return a2.f4804c;
        }
        Log.w(f4801a, "UUID mismatch. Expected: " + uuid + ", got: " + a2.f4802a + ".");
        return null;
    }

    @Nullable
    private static a a(byte[] bArr) {
        q qVar = new q(bArr);
        if (qVar.d() < 32) {
            return null;
        }
        qVar.e(0);
        if (qVar.i() != qVar.a() + 4 || qVar.i() != com.google.android.exoplayer2.extractor.mp4.a.a0) {
            return null;
        }
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
        if (c2 > 1) {
            Log.w(f4801a, "Unsupported pssh version: " + c2);
            return null;
        }
        UUID uuid = new UUID(qVar.t(), qVar.t());
        if (c2 == 1) {
            qVar.f(qVar.B() * 16);
        }
        int B = qVar.B();
        if (B != qVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[B];
        qVar.a(bArr2, 0, B);
        return new a(uuid, c2, bArr2);
    }
}
