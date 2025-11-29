package com;

import java.io.File;

/* compiled from: ۢۖۢۢۢۖۖۢۖۢۢۖۢۖۢۢۢۢۢۢۖۖۖۢۖۢۖۢۖۖ */
/* renamed from: com.gm */
/* loaded from: classes6.dex */
public class C5905gm implements AbstractC5904gl {

    /* renamed from: a */
    public final /* synthetic */ AbstractC11423rC f16962a;

    /* renamed from: b */
    public final /* synthetic */ File f16963b;

    public C5905gm(C5188gS gSVar, AbstractC11423rC rCVar, File file) {
        this.f16962a = rCVar;
        this.f16963b = file;
    }

    /* renamed from: a */
    public static /* synthetic */ void m51309a(AbstractC11423rC rCVar, int i) {
        if (((C11424rD) rCVar) != null) {
            C15950tt b = C15950tt.m24771b();
            if (b.f49474a.get() != null && b.f49474a.get().getProgress() != i) {
                b.f49474a.get().setProgress(i);
                return;
            }
            return;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5 A[Catch: IOException -> 0x00a8, TRY_LEAVE, TryCatch #1 {IOException -> 0x00a8, blocks: (B:30:0x00a0, B:32:0x00a5), top: B:40:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m51310a(com.AbstractC4684fZ r11, com.C7952jb r12) {
        /*
            r10 = this;
            r11 = 2048(0x800, float:2.87E-42)
            byte[] r11 = new byte[r11]
            r0 = 0
            com.jc r1 = r12.f25989g     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            com.al r1 = r1.mo43712k()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            java.io.InputStream r1 = r1.mo26128i()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            com.jc r12 = r12.f25989g     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L71
            long r2 = r12.mo43713j()     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L71
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L71
            java.io.File r4 = r10.f16963b     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L71
            r12.<init>(r4)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L71
            r4 = 0
        L1e:
            int r0 = r1.read(r11)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6 = -1
            if (r0 == r6) goto L4b
            r6 = 0
            r12.write(r11, r6, r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            long r6 = (long) r0     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            long r4 = r4 + r6
            float r0 = (float) r4     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 * r6
            float r6 = (float) r2     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            float r0 = r0 / r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r6
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            android.os.Handler r6 = new android.os.Handler     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            android.os.Looper r7 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            com.rC r7 = r10.f16962a     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            com.dn r8 = new com.dn     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r8.<init>()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.post(r8)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            goto L1e
        L4b:
            r12.flush()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            android.os.Handler r11 = new android.os.Handler     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            com.rC r0 = r10.f16962a     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r0.getClass()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            com.eN r2 = new com.eN     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r2.<init>()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r11.post(r2)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r1.close()     // Catch: java.io.IOException -> L99
            goto L96
        L68:
            r11 = move-exception
            r0 = r12
            goto L6e
        L6b:
            r0 = r12
            goto L71
        L6d:
            r11 = move-exception
        L6e:
            r12 = r0
            r0 = r1
            goto L9e
        L71:
            r11 = r0
            r0 = r1
            goto L78
        L74:
            r11 = move-exception
            r12 = r0
            goto L9e
        L77:
            r11 = r0
        L78:
            android.os.Handler r12 = new android.os.Handler     // Catch: java.lang.Throwable -> L9a
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L9a
            r12.<init>(r1)     // Catch: java.lang.Throwable -> L9a
            com.rC r1 = r10.f16962a     // Catch: java.lang.Throwable -> L9a
            r1.getClass()     // Catch: java.lang.Throwable -> L9a
            com.ei r2 = new com.ei     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L9a
            r12.post(r2)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L93
            r0.close()     // Catch: java.io.IOException -> L99
        L93:
            if (r11 == 0) goto L99
            r12 = r11
        L96:
            r12.close()     // Catch: java.io.IOException -> L99
        L99:
            return
        L9a:
            r12 = move-exception
            r9 = r12
            r12 = r11
            r11 = r9
        L9e:
            if (r0 == 0) goto La3
            r0.close()     // Catch: java.io.IOException -> La8
        La3:
            if (r12 == 0) goto La8
            r12.close()     // Catch: java.io.IOException -> La8
        La8:
            goto Laa
        La9:
            throw r11
        Laa:
            goto La9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C5905gm.m51310a(com.fZ, com.jb):void");
    }
}
