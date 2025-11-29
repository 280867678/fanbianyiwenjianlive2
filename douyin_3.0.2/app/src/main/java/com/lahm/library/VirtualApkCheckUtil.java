package com.lahm.library;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.LocalServerSocket;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;

/* renamed from: com.lahm.library.j */
/* loaded from: classes.dex */
public class VirtualApkCheckUtil {

    /* renamed from: b */
    private static volatile VirtualApkCheckUtil f24637b;

    /* renamed from: a */
    private String f24638a = "test";

    /* renamed from: c */
    private String[] f24639c = {"com.bly.dkplat", "com.by.chaos", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", "com.qihoo.magic"};

    /* renamed from: d */
    private volatile LocalServerSocket f24640d;

    private VirtualApkCheckUtil() {
    }

    /* renamed from: a */
    public static VirtualApkCheckUtil m12141a() {
        if (f24637b == null) {
            synchronized (VirtualApkCheckUtil.class) {
                if (f24637b == null) {
                    f24637b = new VirtualApkCheckUtil();
                }
            }
        }
        return f24637b;
    }

    /* renamed from: a */
    public boolean m12139a(Context context, VirtualCheckCallback kVar) {
        String path = context.getFilesDir().getPath();
        for (String str : this.f24639c) {
            if (path.contains(str)) {
                if (kVar == null) {
                    return true;
                } else {
                    kVar.m12126a();
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m12131b(Context context, VirtualCheckCallback kVar) {
        try {
            if (context != null) {
                String packageName = context.getPackageName();
                int i = 0;
                for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
                    if (packageName.equals(packageInfo.packageName)) {
                        i++;
                    }
                }
                if (i > 1 && kVar != null) {
                    kVar.m12126a();
                }
                return i > 1;
            }
            throw new IllegalArgumentException("you have to set context first");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r8 == null) goto L_0x0027;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        r8.m12126a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        if (r2 == null) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[Catch: all -> 0x0033, Exception -> 0x0035, TryCatch #6 {Exception -> 0x0035, all -> 0x0033, blocks: (B:4:0x000e, B:6:0x0014, B:8:0x001a, B:11:0x0024), top: B:37:0x000e }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12136a(com.lahm.library.VirtualCheckCallback r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0037, Exception -> 0x003f
            java.io.FileReader r3 = new java.io.FileReader     // Catch: all -> 0x0037, Exception -> 0x003f
            java.lang.String r4 = "/proc/self/maps"
            r3.<init>(r4)     // Catch: all -> 0x0037, Exception -> 0x003f
            r2.<init>(r3)     // Catch: all -> 0x0037, Exception -> 0x003f
        L_0x000e:
            java.lang.String r1 = r2.readLine()     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r1 == 0) goto L_0x002f
            java.lang.String[] r3 = r7.f24639c     // Catch: all -> 0x0033, Exception -> 0x0035
            int r4 = r3.length     // Catch: all -> 0x0033, Exception -> 0x0035
            r5 = 0
        L_0x0018:
            if (r5 >= r4) goto L_0x000e
            r6 = r3[r5]     // Catch: all -> 0x0033, Exception -> 0x0035
            boolean r6 = r1.contains(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r6 == 0) goto L_0x002c
            if (r8 == 0) goto L_0x0027
            r8.m12126a()     // Catch: all -> 0x0033, Exception -> 0x0035
        L_0x0027:
            r2.close()     // Catch: IOException -> 0x002a
        L_0x002a:
            r8 = 1
            return r8
        L_0x002c:
            int r5 = r5 + 1
            goto L_0x0018
        L_0x002f:
            r2.close()     // Catch: IOException -> 0x0043
            goto L_0x0043
        L_0x0033:
            r8 = move-exception
            goto L_0x0039
        L_0x0035:
            goto L_0x0040
        L_0x0037:
            r8 = move-exception
            r2 = r1
        L_0x0039:
            if (r2 == 0) goto L_0x003e
            r2.close()     // Catch: IOException -> 0x003e
        L_0x003e:
            throw r8
        L_0x003f:
            r2 = r1
        L_0x0040:
            if (r2 == 0) goto L_0x0043
            goto L_0x002f
        L_0x0043:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lahm.library.VirtualApkCheckUtil.m12136a(com.lahm.library.k):boolean");
    }

    /* renamed from: b */
    public boolean m12130b(VirtualCheckCallback kVar) {
        String[] split;
        String b = m12133b();
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        String b2 = CommandUtil.m12186a().m12183b("ps");
        if (TextUtils.isEmpty(b2) || (split = b2.split("\n")) == null || split.length <= 0) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < split.length; i2++) {
            if (split[i2].contains(b)) {
                int lastIndexOf = split[i2].lastIndexOf(" ");
                if (new File(String.format("/data/data/%s", split[i2].substring(lastIndexOf <= 0 ? 0 : lastIndexOf + 1, split[i2].length()), Locale.CHINA)).exists()) {
                    i++;
                }
            }
        }
        if (i > 1 && kVar != null) {
            kVar.m12126a();
        }
        return i > 1;
    }

    /* renamed from: b */
    private String m12133b() {
        String b = CommandUtil.m12186a().m12183b("cat /proc/self/cgroup");
        if (b == null || b.length() == 0) {
            return null;
        }
        int lastIndexOf = b.lastIndexOf("uid");
        int lastIndexOf2 = b.lastIndexOf("/pid");
        if (lastIndexOf < 0) {
            return null;
        }
        if (lastIndexOf2 <= 0) {
            lastIndexOf2 = b.length();
        }
        try {
            String replaceAll = b.substring(lastIndexOf + 4, lastIndexOf2).replaceAll("\n", "");
            if (m12135a(replaceAll)) {
                return String.format("u0_a%d", Integer.valueOf(Integer.valueOf(replaceAll).intValue() - 10000));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private boolean m12135a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public void m12134a(String str, VirtualCheckCallback kVar) {
        m12129b(str);
        new C4344c(str, kVar).start();
    }

    /* compiled from: VirtualApkCheckUtil.java */
    /* renamed from: com.lahm.library.j$c */
    /* loaded from: classes.dex */
    private class C4344c extends Thread {

        /* renamed from: a */
        String f24645a;

        /* renamed from: b */
        VirtualCheckCallback f24646b;

        private C4344c(String str, VirtualCheckCallback kVar) {
            this.f24645a = str;
            this.f24646b = kVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            VirtualApkCheckUtil.this.m12127c(this.f24645a, this.f24646b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12127c(String str, VirtualCheckCallback kVar) {
        Random random = new Random();
        try {
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(new InetSocketAddress("127.0.0.1", random.nextInt(55534) + 10000));
            while (true) {
                new C4343b(str, serverSocket.accept(), kVar).start();
            }
        } catch (BindException unused) {
            m12127c(str, kVar);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VirtualApkCheckUtil.java */
    /* renamed from: com.lahm.library.j$b */
    /* loaded from: classes.dex */
    public class C4343b extends Thread {
        private C4343b(String str, Socket socket, VirtualCheckCallback kVar) {
            try {
                InputStream inputStream = socket.getInputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        inputStream.close();
                        socket.close();
                        return;
                    } else if (new String(bArr, 0, read).contains(str) && kVar != null) {
                        kVar.m12126a();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m12129b(String str) {
        String b = CommandUtil.m12186a().m12183b("cat /proc/net/tcp6");
        if (!TextUtils.isEmpty(b)) {
            String[] split = b.split("\n");
            ArrayList arrayList = new ArrayList();
            int length = split.length;
            for (int i = 0; i < length; i++) {
                int indexOf = split[i].indexOf("0100007F:");
                if (indexOf >= 0) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(split[i].substring(indexOf + 9, indexOf + 13), 16)));
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    new C4342a(str, ((Integer) it.next()).intValue()).start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VirtualApkCheckUtil.java */
    /* renamed from: com.lahm.library.j$a */
    /* loaded from: classes.dex */
    public class C4342a extends Thread {

        /* renamed from: a */
        String f24641a;

        /* renamed from: b */
        int f24642b;

        private C4342a(String str, int i) {
            this.f24641a = str;
            this.f24642b = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                Socket socket = new Socket("127.0.0.1", this.f24642b);
                socket.setSoTimeout(2000);
                OutputStream outputStream = socket.getOutputStream();
                outputStream.write((this.f24641a + "\n").getBytes("utf-8"));
                outputStream.flush();
                socket.shutdownOutput();
                InputStream inputStream = socket.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String str = VirtualApkCheckUtil.this.f24638a;
                        Log.i(str, "ClientThread: " + readLine);
                    } else {
                        bufferedReader.close();
                        inputStream.close();
                        socket.close();
                        return;
                    }
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (ConnectException unused) {
                String str2 = VirtualApkCheckUtil.this.f24638a;
                Log.i(str2, this.f24642b + "port refused");
            } catch (SocketException e2) {
                e2.printStackTrace();
            } catch (UnknownHostException e3) {
                e3.printStackTrace();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public boolean m12128b(String str, VirtualCheckCallback kVar) {
        if (this.f24640d != null) {
            return false;
        }
        try {
            this.f24640d = new LocalServerSocket(str);
            return false;
        } catch (IOException unused) {
            if (kVar == null) {
                return true;
            }
            kVar.m12126a();
            return true;
        }
    }

    /* renamed from: a */
    public String m12140a(Context context) {
        return ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getPackageName();
    }

    /* renamed from: b */
    public String m12132b(Context context) {
        return ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getClassName();
    }
}
