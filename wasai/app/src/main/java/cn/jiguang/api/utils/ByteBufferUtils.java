package cn.jiguang.api.utils;

import cn.jiguang.api.JResponse;
import cn.jiguang.p109bo.C1137d;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ByteBufferUtils {
    public static final int ERROR_CODE = 10000;
    private static final String TAG = "ByteBufferUtils";

    private static String generalExtraStr(Throwable th, JResponse jResponse, ByteBuffer byteBuffer) {
        StringBuilder sb = new StringBuilder();
        if (jResponse != null) {
            sb.append(jResponse.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("|bytebuffer:");
            sb2.append(byteBuffer == null ? "byteBuffer is null" : byteBuffer.toString());
            sb.append(sb2.toString());
        }
        C1137d.m19780f(TAG, "byteBuffer info:" + sb.toString());
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            C1137d.m19780f(TAG, "parse data error stackTrace:" + stringWriter2);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Byte get(java.nio.ByteBuffer r1, cn.jiguang.api.JResponse r2) {
        /*
            byte r0 = r1.get()     // Catch: Exception -> 0x0009, BufferOverflowException -> 0x000f, BufferUnderflowException -> 0x0015
            java.lang.Byte r1 = java.lang.Byte.valueOf(r0)     // Catch: Exception -> 0x0009, BufferOverflowException -> 0x000f, BufferUnderflowException -> 0x0015
            return r1
        L_0x0009:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x001a
        L_0x000f:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x001a
        L_0x0015:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
        L_0x001a:
            onException(r0, r2, r1)
            if (r2 == 0) goto L_0x0023
            r1 = 10000(0x2710, float:1.4013E-41)
            r2.code = r1
        L_0x0023:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.api.utils.ByteBufferUtils.get(java.nio.ByteBuffer, cn.jiguang.api.JResponse):java.lang.Byte");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.nio.ByteBuffer get(java.nio.ByteBuffer r0, byte[] r1, cn.jiguang.api.JResponse r2) {
        /*
            java.nio.ByteBuffer r0 = r0.get(r1)     // Catch: Exception -> 0x0005, BufferOverflowException -> 0x000b, BufferUnderflowException -> 0x0011
            return r0
        L_0x0005:
            r1 = move-exception
            java.lang.Throwable r1 = r1.fillInStackTrace()
            goto L_0x0016
        L_0x000b:
            r1 = move-exception
            java.lang.Throwable r1 = r1.fillInStackTrace()
            goto L_0x0016
        L_0x0011:
            r1 = move-exception
            java.lang.Throwable r1 = r1.fillInStackTrace()
        L_0x0016:
            onException(r1, r2, r0)
            if (r2 == 0) goto L_0x001f
            r0 = 10000(0x2710, float:1.4013E-41)
            r2.code = r0
        L_0x001f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.api.utils.ByteBufferUtils.get(java.nio.ByteBuffer, byte[], cn.jiguang.api.JResponse):java.nio.ByteBuffer");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getInt(java.nio.ByteBuffer r1, cn.jiguang.api.JResponse r2) {
        /*
            int r1 = r1.getInt()     // Catch: Exception -> 0x0005, BufferOverflowException -> 0x000b, BufferUnderflowException -> 0x0011
            return r1
        L_0x0005:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x000b:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x0011:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
        L_0x0016:
            onException(r0, r2, r1)
            if (r2 == 0) goto L_0x001f
            r1 = 10000(0x2710, float:1.4013E-41)
            r2.code = r1
        L_0x001f:
            r1 = -1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.api.utils.ByteBufferUtils.getInt(java.nio.ByteBuffer, cn.jiguang.api.JResponse):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long getLong(java.nio.ByteBuffer r1, cn.jiguang.api.JResponse r2) {
        /*
            long r1 = r1.getLong()     // Catch: Exception -> 0x0005, BufferOverflowException -> 0x000b, BufferUnderflowException -> 0x0011
            return r1
        L_0x0005:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x000b:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x0011:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
        L_0x0016:
            onException(r0, r2, r1)
            if (r2 == 0) goto L_0x001f
            r1 = 10000(0x2710, float:1.4013E-41)
            r2.code = r1
        L_0x001f:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.api.utils.ByteBufferUtils.getLong(java.nio.ByteBuffer, cn.jiguang.api.JResponse):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static short getShort(java.nio.ByteBuffer r1, cn.jiguang.api.JResponse r2) {
        /*
            short r1 = r1.getShort()     // Catch: Exception -> 0x0005, BufferOverflowException -> 0x000b, BufferUnderflowException -> 0x0011
            return r1
        L_0x0005:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x000b:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
            goto L_0x0016
        L_0x0011:
            r0 = move-exception
            java.lang.Throwable r0 = r0.fillInStackTrace()
        L_0x0016:
            onException(r0, r2, r1)
            if (r2 == 0) goto L_0x001f
            r1 = 10000(0x2710, float:1.4013E-41)
            r2.code = r1
        L_0x001f:
            r1 = -1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.api.utils.ByteBufferUtils.getShort(java.nio.ByteBuffer, cn.jiguang.api.JResponse):short");
    }

    private static void onException(Throwable th, JResponse jResponse, ByteBuffer byteBuffer) {
        generalExtraStr(th, jResponse, byteBuffer);
    }
}
