package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16836bw;
import com.xiaomi.push.C16873cz;
import com.xiaomi.push.C16988gf;
import com.xiaomi.push.C17083jk;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: com.xiaomi.push.service.i */
/* loaded from: classes5.dex */
public class C17204i {

    /* renamed from: a */
    private static final Pattern f54772a = Pattern.compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");

    /* renamed from: b */
    private static long f54773b = 0;

    /* renamed from: c */
    private static ThreadPoolExecutor f54774c = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    public static void m19185a() {
        C16873cz.C16874a d;
        long currentTimeMillis = System.currentTimeMillis();
        if ((f54774c.getActiveCount() <= 0 || currentTimeMillis - f54773b >= 1800000) && C16988gf.m20428a().m20421c() && (d = C17132ak.m19452a().m19442d()) != null && d.m21057j() > 0) {
            f54773b = currentTimeMillis;
            m19183a(d.m21058i(), true);
        }
    }

    /* renamed from: a */
    public static void m19183a(List<String> list, boolean z) {
        f54774c.execute(new RunnableC17205j(list, z));
    }

    /* renamed from: b */
    public static void m19182b() {
        String c = m19180c("/proc/self/net/tcp");
        if (!TextUtils.isEmpty(c)) {
            AbstractC16662c.m22023a("dump tcp for uid = " + Process.myUid());
            AbstractC16662c.m22023a(c);
        }
        String c2 = m19180c("/proc/self/net/tcp6");
        if (!TextUtils.isEmpty(c2)) {
            AbstractC16662c.m22023a("dump tcp6 for uid = " + Process.myUid());
            AbstractC16662c.m22023a(c2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m19181b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            AbstractC16662c.m22023a("ConnectivityTest: begin to connect to " + str);
            Socket socket = new Socket();
            socket.connect(C16836bw.m21237b(str, 5222), 5000);
            socket.setTcpNoDelay(true);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            AbstractC16662c.m22023a("ConnectivityTest: connect to " + str + " in " + currentTimeMillis2);
            socket.close();
            return true;
        } catch (Throwable th) {
            AbstractC16662c.m22013d("ConnectivityTest: could not connect to:" + str + " exception: " + th.getClass().getSimpleName() + " description: " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    private static String m19180c(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File(str)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append("\n");
                        sb.append(readLine);
                    } else {
                        String sb2 = sb.toString();
                        C17083jk.m19626a(bufferedReader);
                        return sb2;
                    }
                }
            } catch (Exception unused) {
                C17083jk.m19626a(bufferedReader);
                return null;
            } catch (Throwable th2) {
                th = th2;
                C17083jk.m19626a(bufferedReader);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
