package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.qcloud.core.util.IOUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6384cq;
import com.xiaomi.push.C6420dt;
import com.xiaomi.push.C6532gx;
import com.xiaomi.push.C6754y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: com.xiaomi.push.service.ag */
/* loaded from: classes2.dex */
public class C6651ag {

    /* renamed from: a */
    private static final Pattern f25854a = Pattern.compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");

    /* renamed from: a */
    private static long f25852a = 0;

    /* renamed from: a */
    private static ThreadPoolExecutor f25853a = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    private static String m758a(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File(str)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                        sb.append(readLine);
                    } else {
                        String sb2 = sb.toString();
                        C6754y.m407a(bufferedReader);
                        return sb2;
                    }
                }
            } catch (Exception unused) {
                C6754y.m407a(bufferedReader);
                return null;
            } catch (Throwable th2) {
                th = th2;
                C6754y.m407a(bufferedReader);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public static void m759a() {
        C6420dt.C6421a a;
        long currentTimeMillis = System.currentTimeMillis();
        if ((f25853a.getActiveCount() <= 0 || currentTimeMillis - f25852a >= 1800000) && C6532gx.m1688a().m1686a() && (a = C6693bi.m596a().m597a()) != null && a.m2234e() > 0) {
            f25852a = currentTimeMillis;
            m756a(a.mo26326a(), true);
        }
    }

    /* renamed from: a */
    public static void m756a(List<String> list, boolean z) {
        f25853a.execute(new RunnableC6652ah(list, z));
    }

    /* renamed from: b */
    public static void m755b() {
        String a = m758a("/proc/self/net/tcp");
        if (!TextUtils.isEmpty(a)) {
            AbstractC6188c.m3173a("dump tcp for uid = " + Process.myUid());
            AbstractC6188c.m3173a(a);
        }
        String a2 = m758a("/proc/self/net/tcp6");
        if (!TextUtils.isEmpty(a2)) {
            AbstractC6188c.m3173a("dump tcp6 for uid = " + Process.myUid());
            AbstractC6188c.m3173a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m754b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            AbstractC6188c.m3173a("ConnectivityTest: begin to connect to " + str);
            Socket socket = new Socket();
            socket.connect(C6384cq.m2361a(str, 5222), GLMapStaticValue.TMC_REFRESH_TIMELIMIT);
            socket.setTcpNoDelay(true);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            AbstractC6188c.m3173a("ConnectivityTest: connect to " + str + " in " + currentTimeMillis2);
            socket.close();
            return true;
        } catch (Throwable th) {
            AbstractC6188c.m3163d("ConnectivityTest: could not connect to:" + str + " exception: " + th.getClass().getSimpleName() + " description: " + th.getMessage());
            return false;
        }
    }
}
