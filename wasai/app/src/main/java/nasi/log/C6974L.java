package nasi.log;

import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.Map;

/* renamed from: nasi.log.L */
/* loaded from: classes2.dex */
public class C6974L {
    public static String log(Object... objArr) {
        return logStack(3, 1, null, objArr);
    }

    public static String logStack(int i, int i2, String str, Object... objArr) {
        Thread currentThread;
        if (i < 0) {
            i = 0;
        } else if (i > 4) {
            i = 4;
        }
        StringBuilder sb = new StringBuilder();
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[i2 + 3];
        sb.append(currentThread.getId() + ">" + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(":");
        }
        if (objArr == null) {
            sb.append("null");
        } else {
            for (int i3 = 0; i3 < objArr.length; i3++) {
                if (i3 != 0) {
                    sb.append(",");
                }
                Object obj = objArr[i3];
                if (obj == null) {
                    sb.append("null");
                } else if ((obj instanceof CharSequence) || (obj instanceof Number) || (obj instanceof Boolean)) {
                    sb.append(obj);
                } else if (obj instanceof Throwable) {
                    sb.append(Log.getStackTraceString((Throwable) obj));
                } else if (obj instanceof Enum) {
                    sb.append(((Enum) obj).name());
                } else if (obj instanceof Map) {
                    sb.append(obj.getClass().getSimpleName() + "-" + ((Map) obj).size());
                } else if (obj instanceof Collection) {
                    sb.append(obj.getClass().getSimpleName() + "-" + ((Collection) obj).size());
                } else if (obj instanceof Number[]) {
                    sb.append(obj.getClass().getSimpleName() + "-" + ((Number[]) obj).length);
                } else {
                    String obj2 = obj.toString();
                    String hexString = Integer.toHexString(obj.hashCode());
                    if (obj2.contains(hexString)) {
                        obj2 = obj.getClass().getSimpleName() + ":" + hexString;
                    }
                    sb.append(obj2);
                }
            }
        }
        String sb2 = sb.toString();
        Log.println(i, "nasi", sb2);
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0085 A[Catch: IOException -> 0x0089, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0089, blocks: (B:11:0x0027, B:38:0x0085), top: B:53:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void writer(java.lang.String r6, java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L_0x000e
            return
        L_0x000e:
            r0 = 1
            r1 = 0
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: all -> 0x002e, IOException -> 0x0032
            java.io.OutputStreamWriter r3 = new java.io.OutputStreamWriter     // Catch: all -> 0x002e, IOException -> 0x0032
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x002e, IOException -> 0x0032
            r4.<init>(r6, r0)     // Catch: all -> 0x002e, IOException -> 0x0032
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: all -> 0x002e, IOException -> 0x0032
            r3.<init>(r4, r5)     // Catch: all -> 0x002e, IOException -> 0x0032
            r2.<init>(r3)     // Catch: all -> 0x002e, IOException -> 0x0032
            r2.write(r7)     // Catch: IOException -> 0x002c, all -> 0x006e
            r2.flush()     // Catch: IOException -> 0x002c, all -> 0x006e
            r2.close()     // Catch: IOException -> 0x0089
            goto L_0x008d
        L_0x002c:
            r3 = move-exception
            goto L_0x0034
        L_0x002e:
            r6 = move-exception
            r2 = r1
            goto L_0x0099
        L_0x0032:
            r3 = move-exception
            r2 = r1
        L_0x0034:
            boolean r3 = r3 instanceof java.io.FileNotFoundException     // Catch: all -> 0x0075, Exception -> 0x0077
            if (r3 == 0) goto L_0x0068
            java.io.File r3 = new java.io.File     // Catch: all -> 0x0075, Exception -> 0x0077
            r3.<init>(r6)     // Catch: all -> 0x0075, Exception -> 0x0077
            java.lang.String r3 = r3.getParent()     // Catch: all -> 0x0075, Exception -> 0x0077
            java.io.File r4 = new java.io.File     // Catch: all -> 0x0075, Exception -> 0x0077
            r4.<init>(r3)     // Catch: all -> 0x0075, Exception -> 0x0077
            r4.mkdirs()     // Catch: all -> 0x0075, Exception -> 0x0077
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch: all -> 0x0075, Exception -> 0x0077
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch: all -> 0x0075, Exception -> 0x0077
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: all -> 0x0075, Exception -> 0x0077
            r5.<init>(r6, r0)     // Catch: all -> 0x0075, Exception -> 0x0077
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8     // Catch: all -> 0x0075, Exception -> 0x0077
            r4.<init>(r5, r6)     // Catch: all -> 0x0075, Exception -> 0x0077
            r3.<init>(r4)     // Catch: all -> 0x0075, Exception -> 0x0077
            r3.write(r7)     // Catch: all -> 0x0062, Exception -> 0x0065
            r3.flush()     // Catch: all -> 0x0062, Exception -> 0x0065
            r1 = r3
            goto L_0x0068
        L_0x0062:
            r6 = move-exception
            r1 = r3
            goto L_0x008e
        L_0x0065:
            r6 = move-exception
            r1 = r3
            goto L_0x0078
        L_0x0068:
            if (r1 == 0) goto L_0x0083
            r1.close()     // Catch: all -> 0x006e, IOException -> 0x0070
            goto L_0x0083
        L_0x006e:
            r6 = move-exception
            goto L_0x0099
        L_0x0070:
            r6 = move-exception
        L_0x0071:
            r6.printStackTrace()     // Catch: all -> 0x006e
            goto L_0x0083
        L_0x0075:
            r6 = move-exception
            goto L_0x008e
        L_0x0077:
            r6 = move-exception
        L_0x0078:
            r6.printStackTrace()     // Catch: all -> 0x0075
            if (r1 == 0) goto L_0x0083
            r1.close()     // Catch: all -> 0x006e, IOException -> 0x0081
            goto L_0x0083
        L_0x0081:
            r6 = move-exception
            goto L_0x0071
        L_0x0083:
            if (r2 == 0) goto L_0x008d
            r2.close()     // Catch: IOException -> 0x0089
            goto L_0x008d
        L_0x0089:
            r6 = move-exception
            r6.printStackTrace()
        L_0x008d:
            return
        L_0x008e:
            if (r1 == 0) goto L_0x0098
            r1.close()     // Catch: all -> 0x006e, IOException -> 0x0094
            goto L_0x0098
        L_0x0094:
            r7 = move-exception
            r7.printStackTrace()     // Catch: all -> 0x006e
        L_0x0098:
            throw r6     // Catch: all -> 0x006e
        L_0x0099:
            if (r2 == 0) goto L_0x00a3
            r2.close()     // Catch: IOException -> 0x009f
            goto L_0x00a3
        L_0x009f:
            r7 = move-exception
            r7.printStackTrace()
        L_0x00a3:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nasi.log.C6974L.writer(java.lang.String, java.lang.String):void");
    }
}
