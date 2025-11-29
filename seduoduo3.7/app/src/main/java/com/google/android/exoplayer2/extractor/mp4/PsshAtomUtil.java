package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.nio.ByteBuffer;
import java.util.UUID;

/* loaded from: classes.dex */
public final class PsshAtomUtil {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PsshAtom {

        /* renamed from: a */
        public final UUID f15511a;

        /* renamed from: b */
        public final int f15512b;

        /* renamed from: c */
        public final byte[] f15513c;

        public PsshAtom(UUID uuid, int i, byte[] bArr) {
            this.f15511a = uuid;
            this.f15512b = i;
            this.f15513c = bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m29003a(UUID uuid, @Nullable byte[] bArr) {
        return m29002a(uuid, null, bArr);
    }

    @Nullable
    /* renamed from: b */
    public static PsshAtom m28999b(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.m25502e() < 32) {
            return null;
        }
        parsableByteArray.m25499f(0);
        if (parsableByteArray.m25494j() != parsableByteArray.m25516a() + 4 || parsableByteArray.m25494j() != 1886614376) {
            return null;
        }
        int c = Atom.m29128c(parsableByteArray.m25494j());
        if (c > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(c);
            Log.m25592d("PsshAtomUtil", sb.toString());
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.m25485s(), parsableByteArray.m25485s());
        if (c == 1) {
            parsableByteArray.m25497g(parsableByteArray.m25520A() * 16);
        }
        int A = parsableByteArray.m25520A();
        if (A != parsableByteArray.m25516a()) {
            return null;
        }
        byte[] bArr2 = new byte[A];
        parsableByteArray.m25509a(bArr2, 0, A);
        return new PsshAtom(uuid, c, bArr2);
    }

    @Nullable
    /* renamed from: c */
    public static UUID m28998c(byte[] bArr) {
        PsshAtom b = m28999b(bArr);
        if (b == null) {
            return null;
        }
        return b.f15511a;
    }

    /* renamed from: d */
    public static int m28997d(byte[] bArr) {
        PsshAtom b = m28999b(bArr);
        if (b == null) {
            return -1;
        }
        return b.f15512b;
    }

    /* renamed from: a */
    public static byte[] m29002a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? SKWinNTUtils.MEM_RESET_UNDO : 0);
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

    /* renamed from: a */
    public static boolean m29001a(byte[] bArr) {
        return m28999b(bArr) != null;
    }

    @Nullable
    /* renamed from: a */
    public static byte[] m29000a(byte[] bArr, UUID uuid) {
        PsshAtom b = m28999b(bArr);
        if (b == null) {
            return null;
        }
        if (uuid.equals(b.f15511a)) {
            return b.f15513c;
        }
        String valueOf = String.valueOf(uuid);
        String valueOf2 = String.valueOf(b.f15511a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33 + String.valueOf(valueOf2).length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(valueOf);
        sb.append(", got: ");
        sb.append(valueOf2);
        sb.append(".");
        Log.m25592d("PsshAtomUtil", sb.toString());
        return null;
    }
}
