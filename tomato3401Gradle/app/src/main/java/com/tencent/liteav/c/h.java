package com.tencent.liteav.c;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ThumbnailConfig.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static h f972a;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<Long> f973b;
    private int c;
    private a.k d;
    private int e;
    private int f;
    private boolean g;

    public static h a() {
        if (f972a == null) {
            f972a = new h();
        }
        return f972a;
    }

    public void a(a.k kVar) {
        this.d = kVar;
    }

    public void a(ArrayList<Long> arrayList) {
        this.f973b = arrayList;
    }

    public void a(long j) {
        if (j >= 0) {
            this.f973b = new ArrayList<>();
            a.k kVar = this.d;
            if (kVar != null && kVar.f1221a > 0) {
                c a2 = c.a();
                long f = a2.f();
                long g = a2.g();
                TXCLog.i("ThumbnailConfig", "calculateThumbnailList startTimeUs : " + f + ", endTimeUs : " + g);
                long j2 = g - f;
                if (j2 <= 0) {
                    j2 = j;
                }
                long j3 = j2 / this.d.f1221a;
                for (int i = 0; i < this.d.f1221a; i++) {
                    long j4 = (i * j3) + f;
                    if (g <= 0 || g >= j) {
                        if (j4 > j) {
                            j4 = j;
                        }
                    } else if (j4 > g) {
                        j4 = g;
                    }
                    TXCLog.i("ThumbnailConfig", "calculateThumbnailList frameTime : " + j4);
                    this.f973b.add(Long.valueOf(j4));
                }
            }
        }
    }

    public List<Long> b() {
        return this.f973b;
    }

    public int c() {
        a.k kVar = this.d;
        if (kVar == null) {
            return 0;
        }
        return kVar.f1221a;
    }

    public g d() {
        int i;
        g gVar = new g();
        a.k kVar = this.d;
        if (kVar != null) {
            gVar.f1001a = kVar.f1222b;
            gVar.f1002b = kVar.c;
        } else {
            int i2 = this.f;
            if (!(i2 == 0 || (i = this.e) == 0)) {
                gVar.f1002b = i2;
                gVar.f1001a = i;
            }
        }
        return gVar;
    }

    public boolean e() {
        ArrayList<Long> arrayList = this.f973b;
        return arrayList == null || arrayList.size() <= 0;
    }

    public long f() {
        return this.f973b.get(0).longValue();
    }

    public long g() {
        this.c++;
        return this.f973b.remove(0).longValue();
    }

    public int h() {
        return this.c;
    }

    public void i() {
        this.c = 0;
        this.f973b = null;
        this.g = false;
    }

    public void j() {
        i();
        this.d = null;
    }

    public void a(int i) {
        this.e = i;
        a.k kVar = this.d;
        if (kVar != null) {
            kVar.f1222b = i;
        }
    }

    public void b(int i) {
        this.f = i;
        a.k kVar = this.d;
        if (kVar != null) {
            kVar.c = i;
        }
    }

    public boolean k() {
        return this.g;
    }

    public void a(boolean z) {
        this.g = z;
    }
}
