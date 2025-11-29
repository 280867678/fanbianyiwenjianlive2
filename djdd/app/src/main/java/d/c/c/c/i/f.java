package d.c.c.c.i;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

/* compiled from: LogcatDump.java */
/* loaded from: classes.dex */
public class f {

    /* compiled from: LogcatDump.java */
    /* loaded from: classes.dex */
    private static class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private InputStream f7605a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f7606b;

        a(InputStream inputStream, List<String> list) {
            this.f7605a = inputStream;
            this.f7606b = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f7605a));
            int i2 = 32768;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (!readLine.startsWith("---------")) {
                        i2 -= readLine.getBytes("UTF-8").length;
                        if (i2 < 0) {
                            break;
                        }
                        this.f7606b.add(readLine);
                    }
                } catch (IOException unused) {
                } catch (Throwable th) {
                    d.c.c.c.m.f.a(bufferedReader);
                    throw th;
                }
            }
            d.c.c.c.m.f.a(bufferedReader);
        }
    }

    /* compiled from: LogcatDump.java */
    /* loaded from: classes.dex */
    private static class b extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private Process f7607a;

        /* renamed from: b  reason: collision with root package name */
        private long f7608b;

        public b(Process process, long j2) {
            this.f7607a = process;
            this.f7608b = j2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.f7608b);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            Process process = this.f7607a;
            if (process != null) {
                process.destroy();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005a, code lost:
        if (r4 != null) goto L_0x0063;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> a(int r4, int r5) {
        /*
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1 = 4
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            java.lang.String r3 = "logcat"
            r1[r2] = r3
            r2 = 1
            java.lang.String r3 = "-t"
            r1[r2] = r3
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r2 = 2
            r1[r2] = r4
            java.lang.String r4 = a(r5)
            r5 = 3
            r1[r5] = r4
            r4 = 0
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x005d
            java.lang.Process r4 = r5.exec(r1)     // Catch: all -> 0x005d
            d.c.c.c.i.f$a r5 = new d.c.c.c.i.f$a     // Catch: all -> 0x005d
            java.io.InputStream r1 = r4.getInputStream()     // Catch: all -> 0x005d
            r5.<init>(r1, r0)     // Catch: all -> 0x005d
            r5.start()     // Catch: all -> 0x005d
            d.c.c.c.i.f$a r5 = new d.c.c.c.i.f$a     // Catch: all -> 0x005d
            java.io.InputStream r1 = r4.getErrorStream()     // Catch: all -> 0x005d
            r5.<init>(r1, r0)     // Catch: all -> 0x005d
            r5.start()     // Catch: all -> 0x005d
            d.c.c.c.i.f$b r5 = new d.c.c.c.i.f$b     // Catch: all -> 0x005d
            r1 = 3000(0xbb8, double:1.482E-320)
            r5.<init>(r4, r1)     // Catch: all -> 0x005d
            r5.start()     // Catch: all -> 0x005d
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x005d
            r3 = 26
            if (r5 < r3) goto L_0x0057
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: all -> 0x005d
            r4.waitFor(r1, r5)     // Catch: all -> 0x005d
            goto L_0x005a
        L_0x0057:
            r4.waitFor()     // Catch: all -> 0x005d
        L_0x005a:
            if (r4 == 0) goto L_0x0066
            goto L_0x0063
        L_0x005d:
            r5 = move-exception
            r5.printStackTrace()     // Catch: all -> 0x0067
            if (r4 == 0) goto L_0x0066
        L_0x0063:
            r4.destroy()
        L_0x0066:
            return r0
        L_0x0067:
            r5 = move-exception
            if (r4 == 0) goto L_0x006d
            r4.destroy()
        L_0x006d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.c.c.i.f.a(int, int):java.util.List");
    }

    private static String a(int i2) {
        String[] strArr = {"*:V", "*:D", "*:I", "*:W", "*:E", "*:F"};
        return (i2 < 0 || i2 >= strArr.length) ? "*:V" : strArr[i2];
    }
}
