package cd;

import android.os.Process;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̗̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22491 {

    /* renamed from: ̖̙̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    public static boolean f68288;

    /* renamed from: ̗ */
    public static void m69385(final C22457 r4) {
        f68288 = r4.m72775() == 1;
        App.f69809.execute(new Runnable() { // from class: cd.-$$Lambda$̖̗̗̗̙̖$Tv0-KnqJlTevSmFWue6lJjdMI3s
            @Override // java.lang.Runnable
            public final void run() {
                C22491.m69386(C22457.this);
            }
        });
        if (r4.m72777() == 1 && (m72884() || m72885())) {
            System.exit(0);
            throw new NullPointerException();
        } else if (r4.m72778() == 1 && !C22371.m72678(App.getContext())) {
            System.exit(0);
            throw new NullPointerException();
        } else if (r4.m72776() == 1 && App.getContext().getApplicationInfo().dataDir.split(CryptoBox.decrypt("4FDBC99B24439AE6")).length >= 6) {
            System.exit(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̖ */
    public static /* synthetic */ void m69386(C22457 r2) {
        while (true) {
            if (r2.m72774() != 1 || (!C22371.m72676(App.getContext()) && !C22371.m72675())) {
                try {
                    Thread.sleep(C6676a.f21793f);
                } catch (InterruptedException unused) {
                }
            }
        }
        System.exit(0);
        throw new NullPointerException();
    }

    /* renamed from: ̗̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    private static boolean m72885() {
        StackTraceElement[] stackTrace;
        try {
            throw new Exception(CryptoBox.decrypt("00E1FFAC07DCFCF7"));
        } catch (Exception e) {
            boolean z = false;
            int i = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(CryptoBox.decrypt("DD2C128842403852C7D98FD676D78F74F23493D16CA376A853593A7F9D98701ABB0F3B1EE5AA4970")) && (i = i + 1) == 2) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals(CryptoBox.decrypt("3BF70E43115C66B33034DB7FB501A3FBB207D61B80C4AD652F3CF9AD9E10B744")) && stackTraceElement.getMethodName().equals(CryptoBox.decrypt("C45A08C84FF16FDF"))) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals(CryptoBox.decrypt("DD632A40825E4C711E191152704CA5646A7395DE8BF0C39A90633F0423E24CE5BA40F669FC367022")) && stackTraceElement.getMethodName().equals(CryptoBox.decrypt("C0B5306C831C8111"))) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals(CryptoBox.decrypt("DD632A40825E4C711E191152704CA5646A7395DE8BF0C39A90633F0423E24CE5BA40F669FC367022")) && stackTraceElement.getMethodName().equals(CryptoBox.decrypt("E709B6428FEAADAD770E2373C4923473337674BAC82B880C"))) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* renamed from: ̗̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private static boolean m72884() {
        File file;
        String readLine;
        int myPid = Process.myPid();
        if (myPid < 0) {
            file = new File(CryptoBox.decrypt("515ADAACC13B4550AE1CB50CDB7FB925"));
        } else {
            file = new File(CryptoBox.decrypt("3A48EEC19959A353") + myPid + CryptoBox.decrypt("B106354C2C66007E"));
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return false;
                }
                if (readLine.contains(CryptoBox.decrypt("4261D7DD0EC287140E33180838779B54")) || readLine.contains(CryptoBox.decrypt("E3545870FDB596FB9ABBE5155F2418B2")) || readLine.contains(CryptoBox.decrypt("F2112FB1CDAAB20DE59F4A3408B350E4"))) {
                    break;
                }
            } while (!readLine.contains(CryptoBox.decrypt("361D1889EB415A9014B437BFEEB3AEC3")));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
