package com.tencent.liteav.c;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ThumbnailConfig.java */
/* loaded from: classes2.dex */
public class h {
    private static h a;
    private ArrayList<Long> b;
    private int c;
    private a.k d;
    private int e;
    private int f;
    private boolean g;

    public static h a() {
        if (a == null) {
            a = new h();
        }
        return a;
    }

    public List<Long> b() {
        return this.b;
    }

    public int c() {
        a.k kVar = this.d;
        if (kVar == null) {
            return 0;
        }
        return kVar.a;
    }

    public g d() {
        int i;
        g gVar = new g();
        a.k kVar = this.d;
        if (kVar != null) {
            gVar.a = kVar.b;
            gVar.b = kVar.c;
        } else {
            int i2 = this.f;
            if (!(i2 == 0 || (i = this.e) == 0)) {
                gVar.b = i2;
                gVar.a = i;
            }
        }
        return gVar;
    }

    public boolean e() {
        ArrayList<Long> arrayList = this.b;
        return arrayList == null || arrayList.size() <= 0;
    }

    public long f() {
        return this.b.get(0).longValue();
    }

    public long g() {
        this.c++;
        return this.b.remove(0).longValue();
    }

    public int h() {
        return this.c;
    }

    public void i() {
        this.c = 0;
        this.b = null;
        this.g = false;
    }

    public void j() {
        i();
        this.d = null;
    }

    public boolean k() {
        return this.g;
    }

    public void b(int i) {
        this.f = i;
        a.k kVar = this.d;
        if (kVar != null) {
            kVar.c = i;
        }
    }

    public void a(a.k kVar) {
        this.d = kVar;
    }

    public void a(ArrayList<Long> arrayList) {
        this.b = arrayList;
    }

    public void a(long j) {
        if (j >= 0) {
            this.b = new ArrayList<>();
            a.k kVar = this.d;
            if (kVar != null && kVar.a > 0) {
                c a2 = c.a();
                long f = a2.f();
                long g = a2.g();
                TXCLog.i("ThumbnailConfig", "calculateThumbnailList startTimeUs : " + f + ", endTimeUs : " + g);
                long j2 = g - f;
                if (j2 <= 0) {
                    j2 = j;
                }
                long j3 = j2 / this.d.a;
                for (int i = 0; i < this.d.a; i++) {
                    long j4 = (i * j3) + f;
                    if (g <= 0 || g >= j) {
                        if (j4 > j) {
                            j4 = j;
                        }
                    } else if (j4 > g) {
                        j4 = g;
                    }
                    TXCLog.i("ThumbnailConfig", "calculateThumbnailList frameTime : " + j4);
                    this.b.add(Long.valueOf(j4));
                }
            }
        }
    }

    public void a(int i) {
        this.e = i;
        a.k kVar = this.d;
        if (kVar != null) {
            kVar.b = i;
        }
    }

    public void a(boolean z) {
        this.g = z;
    }
}
