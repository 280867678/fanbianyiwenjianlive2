package cn.jiguang.api.utils;

import cn.jiguang.api.JResponse;
import cn.jiguang.e.c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ByteBufferUtils {
    public static final int ERROR_CODE = 10000;

    private static String a(Throwable th, JResponse jResponse, ByteBuffer byteBuffer) {
        StringBuilder sb = new StringBuilder();
        if (jResponse != null) {
            sb.append(jResponse.toString());
            StringBuilder sb2 = new StringBuilder("|bytebuffer:");
            sb2.append(byteBuffer == null ? "byteBuffer is null" : byteBuffer.toString());
            sb.append(sb2.toString());
        }
        c.d("ByteBufferUtils", "byteBuffer info:" + sb.toString());
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            c.d("ByteBufferUtils", "parse data error stackTrace:" + stringWriter2);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Byte get(ByteBuffer byteBuffer, JResponse jResponse) {
        Throwable th;
        try {
            return Byte.valueOf(byteBuffer.get());
        } catch (BufferOverflowException e) {
            th = e.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
                return null;
            }
            jResponse.code = ERROR_CODE;
            return null;
        } catch (BufferUnderflowException e2) {
            th = e2.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        } catch (Exception e3) {
            th = e3.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer get(ByteBuffer byteBuffer, byte[] bArr, JResponse jResponse) {
        Throwable th;
        try {
            return byteBuffer.get(bArr);
        } catch (BufferOverflowException e) {
            th = e.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
                return null;
            }
            jResponse.code = ERROR_CODE;
            return null;
        } catch (BufferUnderflowException e2) {
            th = e2.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        } catch (Exception e3) {
            th = e3.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getInt(ByteBuffer byteBuffer, JResponse jResponse) {
        Throwable th;
        try {
            return byteBuffer.getInt();
        } catch (BufferOverflowException e) {
            th = e.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
                return -1;
            }
            jResponse.code = ERROR_CODE;
            return -1;
        } catch (BufferUnderflowException e2) {
            th = e2.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        } catch (Exception e3) {
            th = e3.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long getLong(ByteBuffer byteBuffer, JResponse jResponse) {
        Throwable th;
        try {
            return byteBuffer.getLong();
        } catch (BufferOverflowException e) {
            th = e.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
                return 0L;
            }
            jResponse.code = ERROR_CODE;
            return 0L;
        } catch (BufferUnderflowException e2) {
            th = e2.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        } catch (Exception e3) {
            th = e3.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static short getShort(ByteBuffer byteBuffer, JResponse jResponse) {
        Throwable th;
        try {
            return byteBuffer.getShort();
        } catch (BufferOverflowException e) {
            th = e.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
                return (short) -1;
            }
            jResponse.code = ERROR_CODE;
            return (short) -1;
        } catch (BufferUnderflowException e2) {
            th = e2.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        } catch (Exception e3) {
            th = e3.fillInStackTrace();
            a(th, jResponse, byteBuffer);
            if (jResponse == null) {
            }
        }
    }
}
