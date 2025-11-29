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

/* compiled from: VirtualApkCheckUtil.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: d  reason: collision with root package name */
    private static volatile j f7759d;

    /* renamed from: a  reason: collision with root package name */
    private String f7760a = "test";

    /* renamed from: b  reason: collision with root package name */
    private String[] f7761b = {"com.bly.dkplat", "com.by.chaos", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", "com.qihoo.magic"};

    /* renamed from: c  reason: collision with root package name */
    private volatile LocalServerSocket f7762c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VirtualApkCheckUtil.java */
    /* loaded from: classes2.dex */
    public class b extends Thread {
        String o0;
        int p0;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                Socket socket = new Socket("127.0.0.1", this.p0);
                socket.setSoTimeout(2000);
                OutputStream outputStream = socket.getOutputStream();
                outputStream.write((this.o0 + "\n").getBytes("utf-8"));
                outputStream.flush();
                socket.shutdownOutput();
                InputStream inputStream = socket.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String str = j.this.f7760a;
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
                String str2 = j.this.f7760a;
                Log.i(str2, this.p0 + "port refused");
            } catch (SocketException e2) {
                e2.printStackTrace();
            } catch (UnknownHostException e3) {
                e3.printStackTrace();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }

        private b(String str, int i) {
            this.o0 = str;
            this.p0 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VirtualApkCheckUtil.java */
    /* loaded from: classes2.dex */
    public class c extends Thread {
        private c(String str, Socket socket, k kVar) {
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
                        kVar.a();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: VirtualApkCheckUtil.java */
    /* loaded from: classes2.dex */
    private class d extends Thread {
        String o0;
        k p0;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            j.this.c(this.o0, this.p0);
        }

        private d(String str, k kVar) {
            this.o0 = str;
            this.p0 = kVar;
        }
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, k kVar) {
        Random random = new Random();
        try {
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(new InetSocketAddress("127.0.0.1", random.nextInt(55534) + 10000));
            while (true) {
                new c(str, serverSocket.accept(), kVar).start();
            }
        } catch (BindException unused) {
            c(str, kVar);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean b(Context context, k kVar) {
        String path = context.getFilesDir().getPath();
        for (String str : this.f7761b) {
            if (path.contains(str)) {
                if (kVar == null) {
                    return true;
                } else {
                    kVar.a();
                    return true;
                }
            }
        }
        return false;
    }

    public static j a() {
        if (f7759d == null) {
            synchronized (j.class) {
                if (f7759d == null) {
                    f7759d = new j();
                }
            }
        }
        return f7759d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r8 == null) goto L_0x0027;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        r8.a();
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(com.lahm.library.k r8) {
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
            java.lang.String[] r3 = r7.f7761b     // Catch: all -> 0x0033, Exception -> 0x0035
            int r4 = r3.length     // Catch: all -> 0x0033, Exception -> 0x0035
            r5 = 0
        L_0x0018:
            if (r5 >= r4) goto L_0x000e
            r6 = r3[r5]     // Catch: all -> 0x0033, Exception -> 0x0035
            boolean r6 = r1.contains(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r6 == 0) goto L_0x002c
            if (r8 == 0) goto L_0x0027
            r8.a()     // Catch: all -> 0x0033, Exception -> 0x0035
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
        throw new UnsupportedOperationException("Method not decompiled: com.lahm.library.j.b(com.lahm.library.k):boolean");
    }

    public boolean a(Context context, k kVar) {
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
                    kVar.a();
                }
                return i > 1;
            }
            throw new IllegalArgumentException("you have to set context first");
        } catch (Exception unused) {
            return false;
        }
    }

    private String b() {
        String a2 = com.lahm.library.c.a().a("cat /proc/self/cgroup");
        if (!(a2 == null || a2.length() == 0)) {
            int lastIndexOf = a2.lastIndexOf("uid");
            int lastIndexOf2 = a2.lastIndexOf("/pid");
            if (lastIndexOf < 0) {
                return null;
            }
            if (lastIndexOf2 <= 0) {
                lastIndexOf2 = a2.length();
            }
            try {
                String replaceAll = a2.substring(lastIndexOf + 4, lastIndexOf2).replaceAll("\n", "");
                if (a(replaceAll)) {
                    return String.format("u0_a%d", Integer.valueOf(Integer.valueOf(replaceAll).intValue() - 10000));
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public boolean a(k kVar) {
        String[] split;
        String b2 = b();
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        String a2 = com.lahm.library.c.a().a("ps");
        if (TextUtils.isEmpty(a2) || (split = a2.split("\n")) == null || split.length <= 0) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < split.length; i2++) {
            if (split[i2].contains(b2)) {
                int lastIndexOf = split[i2].lastIndexOf(" ");
                if (new File(String.format("/data/data/%s", split[i2].substring(lastIndexOf <= 0 ? 0 : lastIndexOf + 1, split[i2].length()), Locale.CHINA)).exists()) {
                    i++;
                }
            }
        }
        if (i > 1 && kVar != null) {
            kVar.a();
        }
        return i > 1;
    }

    @Deprecated
    public void b(String str, k kVar) {
        b(str);
        new d(str, kVar).start();
    }

    private void b(String str) {
        String a2 = com.lahm.library.c.a().a("cat /proc/net/tcp6");
        if (!TextUtils.isEmpty(a2)) {
            String[] split = a2.split("\n");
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
                    new b(str, ((Integer) it.next()).intValue()).start();
                }
            }
        }
    }

    private boolean a(String str) {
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

    public boolean a(String str, k kVar) {
        if (this.f7762c != null) {
            return false;
        }
        try {
            this.f7762c = new LocalServerSocket(str);
            return false;
        } catch (IOException unused) {
            if (kVar == null) {
                return true;
            }
            kVar.a();
            return true;
        }
    }

    public String a(Context context) {
        return ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getClassName();
    }

    public String b(Context context) {
        return ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getPackageName();
    }
}
