package com.p271e.p272a;

import java.io.PrintWriter;

/* renamed from: com.e.a.ab */
/* loaded from: classes.dex */
public class StatsSnapshot {

    /* renamed from: a */
    public final int f14599a;

    /* renamed from: b */
    public final int f14600b;

    /* renamed from: c */
    public final long f14601c;

    /* renamed from: d */
    public final long f14602d;

    /* renamed from: e */
    public final long f14603e;

    /* renamed from: f */
    public final long f14604f;

    /* renamed from: g */
    public final long f14605g;

    /* renamed from: h */
    public final long f14606h;

    /* renamed from: i */
    public final long f14607i;

    /* renamed from: j */
    public final long f14608j;

    /* renamed from: k */
    public final int f14609k;

    /* renamed from: l */
    public final int f14610l;

    /* renamed from: m */
    public final int f14611m;

    /* renamed from: n */
    public final long f14612n;

    public StatsSnapshot(int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i3, int i4, int i5, long j9) {
        this.f14599a = i;
        this.f14600b = i2;
        this.f14601c = j;
        this.f14602d = j2;
        this.f14603e = j3;
        this.f14604f = j4;
        this.f14605g = j5;
        this.f14606h = j6;
        this.f14607i = j7;
        this.f14608j = j8;
        this.f14609k = i3;
        this.f14610l = i4;
        this.f14611m = i5;
        this.f14612n = j9;
    }

    /* renamed from: a */
    public void m10216a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f14599a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f14600b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f14600b / this.f14599a) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f14601c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f14602d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f14609k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f14603e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f14606h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f14610l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f14604f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f14611m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f14605g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f14607i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f14608j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f14599a + ", size=" + this.f14600b + ", cacheHits=" + this.f14601c + ", cacheMisses=" + this.f14602d + ", downloadCount=" + this.f14609k + ", totalDownloadSize=" + this.f14603e + ", averageDownloadSize=" + this.f14606h + ", totalOriginalBitmapSize=" + this.f14604f + ", totalTransformedBitmapSize=" + this.f14605g + ", averageOriginalBitmapSize=" + this.f14607i + ", averageTransformedBitmapSize=" + this.f14608j + ", originalBitmapCount=" + this.f14610l + ", transformedBitmapCount=" + this.f14611m + ", timeStamp=" + this.f14612n + '}';
    }
}
