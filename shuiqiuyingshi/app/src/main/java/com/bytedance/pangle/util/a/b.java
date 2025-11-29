package com.bytedance.pangle.util.a;

import android.util.Pair;
import com.bytedance.pangle.util.e;
import com.kuaishou.weapon.p0.C0171;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static String f1018a = "";

    private static ByteBuffer a(ByteBuffer byteBuffer, int i) {
        if (i < 8) {
            throw new IllegalArgumentException("end < start: " + i + " < 8");
        }
        int capacity = byteBuffer.capacity();
        if (i > byteBuffer.capacity()) {
            throw new IllegalArgumentException("end > capacity: " + i + " > " + capacity);
        }
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        try {
            byteBuffer.position(0);
            byteBuffer.limit(i);
            byteBuffer.position(8);
            ByteBuffer slice = byteBuffer.slice();
            slice.order(byteBuffer.order());
            return slice;
        } finally {
            byteBuffer.position(0);
            byteBuffer.limit(limit);
            byteBuffer.position(position);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:3:0x0004, B:7:0x0029, B:9:0x003f, B:13:0x0050, B:15:0x0062, B:19:0x007a, B:21:0x00ad, B:23:0x00ba, B:27:0x00ce, B:29:0x00d8, B:31:0x00fb, B:33:0x010d, B:38:0x0121, B:39:0x013c, B:40:0x013d, B:41:0x014c, B:42:0x014d, B:43:0x015c, B:44:0x015d, B:45:0x0164, B:46:0x0165, B:47:0x0174, B:48:0x0175, B:49:0x017c, B:50:0x017d, B:51:0x0198, B:52:0x0199, B:53:0x01a0, B:55:0x01a1, B:56:0x01a8, B:57:0x0019, B:60:0x0020), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0199 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:3:0x0004, B:7:0x0029, B:9:0x003f, B:13:0x0050, B:15:0x0062, B:19:0x007a, B:21:0x00ad, B:23:0x00ba, B:27:0x00ce, B:29:0x00d8, B:31:0x00fb, B:33:0x010d, B:38:0x0121, B:39:0x013c, B:40:0x013d, B:41:0x014c, B:42:0x014d, B:43:0x015c, B:44:0x015d, B:45:0x0164, B:46:0x0165, B:47:0x0174, B:48:0x0175, B:49:0x017c, B:50:0x017d, B:51:0x0198, B:52:0x0199, B:53:0x01a0, B:55:0x01a1, B:56:0x01a8, B:57:0x0019, B:60:0x0020), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] a(File file) {
        String str;
        RandomAccessFile randomAccessFile;
        Pair<ByteBuffer, Long> a2;
        boolean z;
        String str2 = "";
        try {
            randomAccessFile = new RandomAccessFile(file, C0171.f413);
            if (randomAccessFile.length() < 22) {
                a2 = null;
            } else {
                a2 = c.a(randomAccessFile, 0);
                if (a2 == null) {
                    a2 = c.a(randomAccessFile, 65535);
                }
            }
        } catch (Exception unused) {
            str = str2;
        }
        if (a2 != null) {
            ByteBuffer byteBuffer = (ByteBuffer) a2.first;
            long longValue = ((Long) a2.second).longValue();
            long j = longValue - 20;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    z = true;
                    if (!z) {
                        throw new Exception("ZIP64 APK not supported");
                    }
                    c.a(byteBuffer);
                    long a3 = c.a(byteBuffer, byteBuffer.position() + 16);
                    if (a3 > longValue) {
                        throw new Exception("ZIP Central Directory offset out of range: " + a3 + ". ZIP End of Central Directory offset: " + longValue);
                    }
                    c.a(byteBuffer);
                    if (c.a(byteBuffer, byteBuffer.position() + 12) + a3 != longValue) {
                        throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
                    }
                    if (a3 < 32) {
                        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(a3)));
                    }
                    ByteBuffer allocate = ByteBuffer.allocate(24);
                    allocate.order(ByteOrder.LITTLE_ENDIAN);
                    randomAccessFile.seek(a3 - allocate.capacity());
                    randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
                    if (allocate.getLong(8) != 2334950737559900225L || allocate.getLong(16) != 3617552046287187010L) {
                        throw new Exception("No APK Signing Block before ZIP Central Directory");
                    }
                    long j2 = allocate.getLong(0);
                    if (j2 < allocate.capacity() || j2 > 2147483639) {
                        throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j2)));
                    }
                    int i = (int) (8 + j2);
                    long j3 = a3 - i;
                    if (j3 < 0) {
                        throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
                    }
                    ByteBuffer allocate2 = ByteBuffer.allocate(i);
                    allocate2.order(ByteOrder.LITTLE_ENDIAN);
                    randomAccessFile.seek(j3);
                    randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                    long j4 = allocate2.getLong(0);
                    if (j4 == j2) {
                        ByteBuffer byteBuffer2 = (ByteBuffer) Pair.create(allocate2, Long.valueOf(j3)).first;
                        if (a(byteBuffer2)) {
                            String a4 = e.a(byteBuffer2.array());
                            str = str2;
                            str2 = a4;
                        } else {
                            str = "without v2 & v3 signature.";
                        }
                        return new String[]{str2, f1018a, str};
                    }
                    throw new Exception("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
                }
            }
            z = false;
            if (!z) {
            }
        } else {
            throw new Exception("Not an APK file: ZIP End of Central Directory record not found");
        }
    }

    private static boolean a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            ByteBuffer a2 = a(byteBuffer, byteBuffer.capacity() - 24);
            int i = 0;
            while (a2.hasRemaining()) {
                i++;
                if (a2.remaining() < 8) {
                    throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i)));
                }
                long j = a2.getLong();
                if (j < 4 || j > 2147483647L) {
                    throw new Exception("APK Signing Block entry #" + i + " size out of range: " + j);
                }
                int i2 = (int) j;
                int position = a2.position() + i2;
                if (i2 > a2.remaining()) {
                    throw new Exception("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + a2.remaining());
                }
                int i3 = a2.getInt();
                if (i3 == -262969152) {
                    f1018a = "V3";
                    return true;
                } else if (i3 == 1896449818) {
                    f1018a = "V2";
                    return true;
                } else {
                    a2.position(position);
                }
            }
            return false;
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
