package cd;

import java.io.File;
import rxc.Observable;
import rxc.Subscriber;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22439 {

    /* renamed from: ̖̖̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static int f68082 = 5;

    /* renamed from: ̗ */
    public static void m69428(final String str, final String str2, final int i, final AbstractC22380<File> r5) {
        if (i > f68082) {
            r5.onError(new RuntimeException(CryptoBox.decrypt("22C8AA5FCE134FA82AC539D69F67966A")));
        } else {
            new C22381(new Observable.OnSubscribe() { // from class: cd.-$$Lambda$̖̗̖̖̙̖$PsUFpizDvsTgguWKVTObxhX42eg
                @Override // rxc.functions.Action1
                public final void call(Object obj) {
                    C22439.m69427(str, str2, i, r5, (Subscriber) obj);
                }
            }).m69591(r5);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0036
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public static /* synthetic */ void m69427(java.lang.String r8, java.lang.String r9, int r10, cd.AbstractC22380 r11, rxc.Subscriber r12) {
        /*
            r0 = 0
            r1 = 2
            r2 = 1
            r3 = 0
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L45
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L45
            java.net.URLConnection r4 = r4.openConnection()     // Catch: java.lang.Throwable -> L45
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L45
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L45
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3e
            r5.<init>(r9)     // Catch: java.lang.Throwable -> L3e
            r0 = 5120(0x1400, float:7.175E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L38
        L1c:
            int r6 = r4.read(r0)     // Catch: java.lang.Throwable -> L38
            r7 = -1
            if (r6 == r7) goto L27
            r5.write(r0, r3, r6)     // Catch: java.lang.Throwable -> L38
            goto L1c
        L27:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L38
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L38
            r12.onNext(r0)     // Catch: java.lang.Throwable -> L38
            java.io.Closeable[] r8 = new java.io.Closeable[r1]
            r8[r3] = r4
            r8[r2] = r5
            goto L68
        L36:
            r8 = move-exception
            goto L3c
        L38:
            r12 = move-exception
            goto L40
        L3a:
            r8 = move-exception
            r5 = r0
        L3c:
            r0 = r4
            goto L6d
        L3e:
            r12 = move-exception
            r5 = r0
        L40:
            r0 = r4
            goto L47
        L42:
            r8 = move-exception
            r5 = r0
            goto L6d
        L45:
            r12 = move-exception
            r5 = r0
        L47:
            r12.printStackTrace()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = "22C8AA5FCE134FA8A42A9B518D126704CA1737E375AF54BB"
            java.lang.String r4 = rxc.internal.operators.CryptoBox.decrypt(r4)     // Catch: java.lang.Throwable -> L6c
            android.content.Context r6 = com.cloudinject.feature.App.getContext()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r12 = cd.C22406.m69549(r6, r12)     // Catch: java.lang.Throwable -> L6c
            cd.C22402.m69556(r4, r12)     // Catch: java.lang.Throwable -> L6c
            cd.C22372.m72679(r9)     // Catch: java.lang.Throwable -> L6c
            int r10 = r10 + r2
            m69428(r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6c
            java.io.Closeable[] r8 = new java.io.Closeable[r1]
            r8[r3] = r0
            r8[r2] = r5
        L68:
            cd.C22407.m69548(r8)
            return
        L6c:
            r8 = move-exception
        L6d:
            java.io.Closeable[] r9 = new java.io.Closeable[r1]
            r9[r3] = r0
            r9[r2] = r5
            cd.C22407.m69548(r9)
            throw r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22439.m69427(java.lang.String, java.lang.String, int, cd.̖̖̗̙̖̗, rxc.Subscriber):void");
    }
}
