package com.alipay.sdk.p116c;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: com.alipay.sdk.c.d */
/* loaded from: classes.dex */
public class C1667d {

    /* renamed from: a */
    private static final String f11399a = "RSA";

    /* renamed from: b */
    private static PublicKey m32677b(String str, String str2) throws NoSuchAlgorithmException, Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(C1664a.m32686a(str2)));
    }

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
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0052: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:25:0x0052 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m32678a(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            java.lang.String r1 = "RSA"
            java.security.PublicKey r6 = m32677b(r1, r6)     // Catch: all -> 0x0044, Exception -> 0x0046
            java.lang.String r1 = "RSA/ECB/PKCS1Padding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)     // Catch: all -> 0x0044, Exception -> 0x0046
            r2 = 1
            r1.init(r2, r6)     // Catch: all -> 0x0044, Exception -> 0x0046
            java.lang.String r6 = "UTF-8"
            byte[] r5 = r5.getBytes(r6)     // Catch: all -> 0x0044, Exception -> 0x0046
            int r6 = r1.getBlockSize()     // Catch: all -> 0x0044, Exception -> 0x0046
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0044, Exception -> 0x0046
            r2.<init>()     // Catch: all -> 0x0044, Exception -> 0x0046
            r3 = 0
        L_0x0021:
            int r4 = r5.length     // Catch: Exception -> 0x0042, all -> 0x0051
            if (r3 >= r4) goto L_0x0035
            int r4 = r5.length     // Catch: Exception -> 0x0042, all -> 0x0051
            int r4 = r4 - r3
            if (r4 >= r6) goto L_0x002b
            int r4 = r5.length     // Catch: Exception -> 0x0042, all -> 0x0051
            int r4 = r4 - r3
            goto L_0x002c
        L_0x002b:
            r4 = r6
        L_0x002c:
            byte[] r4 = r1.doFinal(r5, r3, r4)     // Catch: Exception -> 0x0042, all -> 0x0051
            r2.write(r4)     // Catch: Exception -> 0x0042, all -> 0x0051
            int r3 = r3 + r6
            goto L_0x0021
        L_0x0035:
            byte[] r0 = r2.toByteArray()     // Catch: Exception -> 0x0042, all -> 0x0051
            r2.close()     // Catch: IOException -> 0x003d
            goto L_0x0050
        L_0x003d:
            r5 = move-exception
            com.alipay.sdk.util.C1699e.m32533a(r5)
            goto L_0x0050
        L_0x0042:
            r5 = move-exception
            goto L_0x0048
        L_0x0044:
            r5 = move-exception
            goto L_0x0053
        L_0x0046:
            r5 = move-exception
            r2 = r0
        L_0x0048:
            com.alipay.sdk.util.C1699e.m32533a(r5)     // Catch: all -> 0x0051
            if (r2 == 0) goto L_0x0050
            r2.close()     // Catch: IOException -> 0x003d
        L_0x0050:
            return r0
        L_0x0051:
            r5 = move-exception
            r0 = r2
        L_0x0053:
            if (r0 == 0) goto L_0x005d
            r0.close()     // Catch: IOException -> 0x0059
            goto L_0x005d
        L_0x0059:
            r6 = move-exception
            com.alipay.sdk.util.C1699e.m32533a(r6)
        L_0x005d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p116c.C1667d.m32678a(java.lang.String, java.lang.String):byte[]");
    }
}
