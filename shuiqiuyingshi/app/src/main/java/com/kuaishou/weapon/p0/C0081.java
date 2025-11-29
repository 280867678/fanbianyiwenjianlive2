package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.UUID;

/* renamed from: com.kuaishou.weapon.p0.ʻᴵ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0081 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String f51;

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1518(int i) {
        int nextInt;
        StringBuilder sb = new StringBuilder();
        if (i < 3) {
            i = 3;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt2 = secureRandom.nextInt(3);
            if (nextInt2 != 0) {
                if (nextInt2 == 1) {
                    nextInt = secureRandom.nextInt(25) + 65;
                } else if (nextInt2 == 2) {
                    nextInt = secureRandom.nextInt(25) + 97;
                }
                sb.append((char) nextInt);
            } else {
                sb.append(secureRandom.nextInt(10));
            }
        }
        return sb.toString();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:29:0x009c
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:82)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:48)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:40)
        */
    /* renamed from: ʻ  reason: contains not printable characters */
    public static synchronized java.lang.String m1519(android.content.Context r6) {
        /*
            java.lang.Class<com.kuaishou.weapon.p0.ʻᴵ> r0 = com.kuaishou.weapon.p0.C0081.class
            monitor-enter(r0)
            java.lang.String r1 = com.kuaishou.weapon.p0.C0081.f51     // Catch: java.lang.Throwable -> L98
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L98
            if (r1 != 0) goto Lf
            java.lang.String r6 = com.kuaishou.weapon.p0.C0081.f51     // Catch: java.lang.Throwable -> L98
            monitor-exit(r0)
            return r6
        Lf:
            com.kuaishou.weapon.p0.ʽי r1 = com.kuaishou.weapon.p0.C0145.m1703(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = "a1_p_s_p_s"
            boolean r2 = r1.m1722(r2)     // Catch: java.lang.Throwable -> L98
            java.lang.String r3 = "a1_p_s_p_s_c_b"
            boolean r1 = r1.m1722(r3)     // Catch: java.lang.Throwable -> L98
            com.kuaishou.weapon.p0.ʽי r3 = com.kuaishou.weapon.p0.C0145.m1703(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = com.kuaishou.weapon.p0.C0082.m1521(r6, r3)     // Catch: java.lang.Throwable -> L98
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L98
            if (r5 != 0) goto L31
            com.kuaishou.weapon.p0.C0081.f51 = r4     // Catch: java.lang.Throwable -> L98
            monitor-exit(r0)
            return r4
        L31:
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            if (r2 != 0) goto L39
            if (r1 == 0) goto L41
        L39:
            java.lang.String r4 = com.kuaishou.weapon.p0.C0204.m2208(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r5 = com.kuaishou.weapon.p0.C0204.m2179(r6)     // Catch: java.lang.Throwable -> L98
        L41:
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L98
            if (r1 != 0) goto L51
            java.lang.String r1 = "RISK"
            boolean r1 = r4.startsWith(r1)     // Catch: java.lang.Throwable -> L98
            if (r1 != 0) goto L51
            r1 = r4
            goto L53
        L51:
            java.lang.String r1 = "0"
        L53:
            java.lang.String r2 = m1520(r6, r4, r5)     // Catch: java.lang.Throwable -> L98
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L98
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L98
            java.lang.StringBuffer r1 = r4.reverse()     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L98
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r2.toUpperCase()     // Catch: java.lang.Throwable -> L98
            r4.append(r2)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = "|"
            r4.append(r2)     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = r1.toUpperCase()     // Catch: java.lang.Throwable -> L98
            r4.append(r1)     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L98
            com.kuaishou.weapon.p0.ʻˆ r2 = new com.kuaishou.weapon.p0.ʻˆ     // Catch: java.lang.Throwable -> L98
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = "OTUzc3E1N0w5NTIzMW80OUQxMGo3R1dFa0ZiandHT0w="
            java.lang.String r1 = r2.m1466(r1, r4)     // Catch: java.lang.Throwable -> L98
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L98
            if (r2 != 0) goto L98
            com.kuaishou.weapon.p0.C0082.m1522(r1, r6, r3)     // Catch: java.lang.Throwable -> L98
            com.kuaishou.weapon.p0.C0081.f51 = r1     // Catch: java.lang.Throwable -> L98
            monitor-exit(r0)
            return r1
        L98:
            java.lang.String r6 = ""
            monitor-exit(r0)
            return r6
        L9c:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.C0081.m1519(android.content.Context):java.lang.String");
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1520(Context context, String str, String str2) {
        try {
            String uuid = UUID.randomUUID().toString();
            String packageName = context != null ? context.getPackageName() : "";
            String m1488 = C0075.m1488(str + str2 + packageName + uuid);
            return TextUtils.isEmpty(m1488) ? "" : m1488;
        } catch (Throwable unused) {
            return "";
        }
    }
}
