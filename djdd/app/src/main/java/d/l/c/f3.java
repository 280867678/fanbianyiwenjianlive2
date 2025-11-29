package d.l.c;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;

/* loaded from: classes.dex */
public class f3 extends b3 {
    public f3(Context context, int i2) {
        super(context, i2);
    }

    private double a(double d2) {
        int i2 = 1;
        while (true) {
            double d3 = i2;
            if (d3 >= d2) {
                return d3;
            }
            i2 <<= 1;
        }
    }

    private long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSize() * statFs.getBlockCount();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        if (r1 == null) goto L_0x0072;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String b() {
        /*
            r8 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/proc/meminfo"
            r0.<init>(r1)
            boolean r0 = r0.exists()
            java.lang.String r2 = "0"
            if (r0 == 0) goto L_0x0072
            r0 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: all -> 0x0063, Exception -> 0x0068
            r3.<init>(r1)     // Catch: all -> 0x0063, Exception -> 0x0068
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: all -> 0x0063, Exception -> 0x0068
            r4 = 8192(0x2000, float:1.14794E-41)
            r1.<init>(r3, r4)     // Catch: all -> 0x0063, Exception -> 0x0068
            java.lang.String r0 = r1.readLine()     // Catch: all -> 0x0061, Exception -> 0x0069
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch: all -> 0x0061, Exception -> 0x0069
            if (r3 != 0) goto L_0x005d
            java.lang.String r3 = "\\s+"
            java.lang.String[] r0 = r0.split(r3)     // Catch: all -> 0x0061, Exception -> 0x0069
            if (r0 == 0) goto L_0x005d
            int r3 = r0.length     // Catch: all -> 0x0061, Exception -> 0x0069
            r4 = 2
            if (r3 < r4) goto L_0x005d
            r3 = 1
            r0 = r0[r3]     // Catch: all -> 0x0061, Exception -> 0x0069
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: all -> 0x0061, Exception -> 0x0069
            double r3 = r0.doubleValue()     // Catch: all -> 0x0061, Exception -> 0x0069
            r5 = 4652218415073722368(0x4090000000000000, double:1024.0)
            double r3 = r3 / r5
            double r3 = r3 / r5
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x004b
            double r3 = java.lang.Math.ceil(r3)     // Catch: all -> 0x0061, Exception -> 0x0069
        L_0x004b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0061, Exception -> 0x0069
            r0.<init>()     // Catch: all -> 0x0061, Exception -> 0x0069
            r0.append(r3)     // Catch: all -> 0x0061, Exception -> 0x0069
            java.lang.String r3 = ""
            r0.append(r3)     // Catch: all -> 0x0061, Exception -> 0x0069
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0061, Exception -> 0x0069
            r2 = r0
        L_0x005d:
            r1.close()     // Catch: IOException -> 0x0072
            goto L_0x0072
        L_0x0061:
            r0 = move-exception
            goto L_0x006c
        L_0x0063:
            r1 = move-exception
            r7 = r1
            r1 = r0
            r0 = r7
            goto L_0x006c
        L_0x0068:
            r1 = r0
        L_0x0069:
            if (r1 == 0) goto L_0x0072
            goto L_0x005d
        L_0x006c:
            if (r1 == 0) goto L_0x0071
            r1.close()     // Catch: IOException -> 0x0071
        L_0x0071:
            throw r0
        L_0x0072:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r1 = "GB"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.f3.b():java.lang.String");
    }

    private String c() {
        double a2 = a(Environment.getDataDirectory());
        Double.isNaN(a2);
        return a(((a2 / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 23;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.Storage;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        return "ram:" + b() + ",rom:" + c();
    }
}
