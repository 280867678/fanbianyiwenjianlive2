package com.pgl.sys.ces.a;

import android.content.Context;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public class e {
    public static synchronized String a(Context context) {
        String a2;
        synchronized (e.class) {
            String str = context.getFilesDir().getAbsolutePath() + m4595("\uaaf9").intern() + m4595("ꪵ굪姰").intern();
            if (new File(str).exists() && (a2 = a(str)) != null && a2.length() > 0) {
                return a2;
            }
            InputStream open = context.getResources().getAssets().open(m4595("ꪵ굪姰").intern());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[d.MESSAGE_BASE];
            while (true) {
                int read = open.read(bArr, 0, d.MESSAGE_BASE);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
            a(m4595("ꪵ굫姹ﾐꪲ괣妣\uffc8ꫡ괣").intern() + str);
            String a3 = a(str);
            if (a3 == null || a3.length() == 0) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, m4595("ꪤ굴").intern());
                randomAccessFile.seek(16L);
                randomAccessFile.write(new byte[]{2});
                randomAccessFile.close();
                a3 = a(str);
            }
            if (a3 == null || a3.length() == 0) {
                a3 = m4595("ꫦ굘妨\uffdeꫨ굞姑ﾭꪄ굌姆ﾤꫪ괢妪ﾢ").intern();
            }
            return a3;
        }
    }

    private static String a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[d.MESSAGE_BASE];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } while (read >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
        if (r1 == null) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        r1.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
        if (r1 != null) goto L_0x0050;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r0v3 java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:174)
    	at java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1382)
    	at java.util.stream.ReferencePipeline$Head.forEach(ReferencePipeline.java:580)
    	at java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:270)
    	at java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1359)
    	at java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:126)
    	at java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:498)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:485)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:471)
    	at java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:174)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runMultiVariableSearch(TypeInferenceVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:107)
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0085: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:40:0x0085 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.lang.String r5) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x0061, Exception -> 0x0065
            java.lang.String r2 = "ꪥ굫"
            java.lang.String r2 = m4595(r2)     // Catch: all -> 0x0061, Exception -> 0x0065
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x0061, Exception -> 0x0065
            java.lang.Process r1 = r1.exec(r2)     // Catch: all -> 0x0061, Exception -> 0x0065
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: all -> 0x005b, Exception -> 0x005e
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: all -> 0x005b, Exception -> 0x005e
            r2.<init>(r3)     // Catch: all -> 0x005b, Exception -> 0x005e
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x0056, Exception -> 0x0058
            java.io.InputStream r4 = r1.getInputStream()     // Catch: all -> 0x0056, Exception -> 0x0058
            r3.<init>(r4)     // Catch: all -> 0x0056, Exception -> 0x0058
            byte[] r5 = r5.getBytes()     // Catch: Exception -> 0x0054, all -> 0x0084
            r2.write(r5)     // Catch: Exception -> 0x0054, all -> 0x0084
            r5 = 10
            r2.write(r5)     // Catch: Exception -> 0x0054, all -> 0x0084
            r2.flush()     // Catch: Exception -> 0x0054, all -> 0x0084
            r2.close()     // Catch: Exception -> 0x0054, all -> 0x0084
            r1.waitFor()     // Catch: Exception -> 0x0054, all -> 0x0084
            java.lang.String r0 = a(r3)     // Catch: Exception -> 0x0054, all -> 0x0084
            r2.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0046:
            r3.close()     // Catch: IOException -> 0x004a
            goto L_0x004e
        L_0x004a:
            r5 = move-exception
            r5.printStackTrace()
        L_0x004e:
            if (r1 == 0) goto L_0x0083
        L_0x0050:
            r1.destroy()
            goto L_0x0083
        L_0x0054:
            r5 = move-exception
            goto L_0x0069
        L_0x0056:
            r5 = move-exception
            goto L_0x0086
        L_0x0058:
            r5 = move-exception
            r3 = r0
            goto L_0x0069
        L_0x005b:
            r5 = move-exception
            r2 = r0
            goto L_0x0086
        L_0x005e:
            r5 = move-exception
            r2 = r0
            goto L_0x0068
        L_0x0061:
            r5 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x0086
        L_0x0065:
            r5 = move-exception
            r1 = r0
            r2 = r1
        L_0x0068:
            r3 = r2
        L_0x0069:
            r5.printStackTrace()     // Catch: all -> 0x0084
            if (r2 == 0) goto L_0x0076
            r2.close()     // Catch: IOException -> 0x0072
            goto L_0x0076
        L_0x0072:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0076:
            if (r3 == 0) goto L_0x0080
            r3.close()     // Catch: IOException -> 0x007c
            goto L_0x0080
        L_0x007c:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0080:
            if (r1 == 0) goto L_0x0083
            goto L_0x0050
        L_0x0083:
            return r0
        L_0x0084:
            r5 = move-exception
            r0 = r3
        L_0x0086:
            if (r2 == 0) goto L_0x0090
            r2.close()     // Catch: IOException -> 0x008c
            goto L_0x0090
        L_0x008c:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0090:
            if (r0 == 0) goto L_0x009a
            r0.close()     // Catch: IOException -> 0x0096
            goto L_0x009a
        L_0x0096:
            r0 = move-exception
            r0.printStackTrace()
        L_0x009a:
            if (r1 == 0) goto L_0x009f
            r1.destroy()
        L_0x009f:
            goto L_0x00a1
        L_0x00a0:
            throw r5
        L_0x00a1:
            goto L_0x00a0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.sys.ces.a.e.a(java.lang.String):java.lang.String");
    }

    /* renamed from: ٌٌٍٍٍٍٍََُُْْْٖٜٕٜٜٟٟٕٕٜٓٚٝٙٓٗٞٙٛٓٞٙٗٝ٘٘  reason: not valid java name and contains not printable characters */
    private static String m4595(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43734));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22932));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍُُُِِِْْٜٜٕٟٖٗٛٚٞٓٞٙ٘ٚٛٓ٘ٗٞٗٙٔٗٔٔٔ  reason: not valid java name and contains not printable characters */
    private static int m4596(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 832064293;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
