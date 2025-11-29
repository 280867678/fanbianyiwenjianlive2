package cd;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.cloudinject.feature.ann.Dex2C;
import java.util.List;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22376 {
    private static final String TAG = "";

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public static String m72682(Context context, int i) {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(CryptoBox.decrypt("97745B701803821FC4DAA84E293D44EE"))).getRunningAppProcesses();
            if (C22415.m69498(runningAppProcesses)) {
                return "";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == i) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Throwable th) {
            Log.e("", CryptoBox.decrypt("AD93F687A22D1561CB44F7E156F8B8855E2B3B8A5BB81AF9"), th);
            return "";
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x005d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: ̗̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    public static java.lang.String m72683() {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L69
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L69
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r4.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "3A48EEC19959A353"
            java.lang.String r5 = rxc.internal.operators.CryptoBox.decrypt(r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r5)     // Catch: java.lang.Throwable -> L69
            int r5 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L69
            r4.append(r5)     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "5FCD12DE8DD36A56F1F416707F39C32B"
            java.lang.String r5 = rxc.internal.operators.CryptoBox.decrypt(r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r5)     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L69
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = "49598275AD670617D38DF02958AFD76F"
            java.lang.String r4 = rxc.internal.operators.CryptoBox.decrypt(r4)     // Catch: java.lang.Throwable -> L69
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L69
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            r0.<init>()     // Catch: java.lang.Throwable -> L62
        L3d:
            int r2 = r1.read()     // Catch: java.lang.Throwable -> L62
            if (r2 <= 0) goto L48
            char r2 = (char) r2     // Catch: java.lang.Throwable -> L62
            r0.append(r2)     // Catch: java.lang.Throwable -> L62
            goto L3d
        L48:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L62
            r1.close()     // Catch: java.io.IOException -> L50
            goto L5c
        L50:
            r1 = move-exception
            java.lang.String r2 = ""
            java.lang.String r3 = "BAA0792348D1C61258982E65C88D3059AED90092AB4A450F"
            java.lang.String r3 = rxc.internal.operators.CryptoBox.decrypt(r3)
            android.util.Log.e(r2, r3, r1)
        L5c:
            return r0
        L5d:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L8a
        L62:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L6a
        L67:
            r1 = move-exception
            goto L8a
        L69:
            r1 = move-exception
        L6a:
            java.lang.String r2 = ""
            java.lang.String r3 = "F6198E5E717A3244CB93B6EA585E199C2CDDA87A7BEFBD21"
            java.lang.String r3 = rxc.internal.operators.CryptoBox.decrypt(r3)     // Catch: java.lang.Throwable -> L67
            android.util.Log.e(r2, r3, r1)     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L87
            r0.close()     // Catch: java.io.IOException -> L7b
            goto L87
        L7b:
            r0 = move-exception
            java.lang.String r1 = ""
            java.lang.String r2 = "BAA0792348D1C61258982E65C88D3059AED90092AB4A450F"
            java.lang.String r2 = rxc.internal.operators.CryptoBox.decrypt(r2)
            android.util.Log.e(r1, r2, r0)
        L87:
            java.lang.String r0 = ""
            return r0
        L8a:
            if (r0 == 0) goto L9c
            r0.close()     // Catch: java.io.IOException -> L90
            goto L9c
        L90:
            r0 = move-exception
            java.lang.String r2 = ""
            java.lang.String r3 = "BAA0792348D1C61258982E65C88D3059AED90092AB4A450F"
            java.lang.String r3 = rxc.internal.operators.CryptoBox.decrypt(r3)
            android.util.Log.e(r2, r3, r0)
        L9c:
            throw r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22376.m72683():java.lang.String");
    }

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    public static boolean m72684(Context context) {
        int myPid = Process.myPid();
        String packageName = context.getPackageName();
        return packageName.equals(m72682(context, myPid)) || packageName.equals(m72683());
    }
}
