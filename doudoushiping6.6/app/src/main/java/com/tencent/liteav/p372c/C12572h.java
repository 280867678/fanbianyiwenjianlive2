package com.tencent.liteav.p372c;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p378i.C12757a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.c.h */
/* loaded from: classes5.dex */
public class C12572h {

    /* renamed from: a */
    private static C12572h f43343a;

    /* renamed from: b */
    private ArrayList<Long> f43344b;

    /* renamed from: c */
    private int f43345c;

    /* renamed from: d */
    private C12757a.C12768k f43346d;

    /* renamed from: e */
    private int f43347e;

    /* renamed from: f */
    private int f43348f;

    /* renamed from: g */
    private boolean f43349g;

    /* renamed from: a */
    public static C12572h m29476a() {
        if (f43343a == null) {
            f43343a = new C12572h();
        }
        return f43343a;
    }

    /* renamed from: a */
    public void m29473a(C12757a.C12768k kVar) {
        this.f43346d = kVar;
    }

    /* renamed from: a */
    public void m29472a(ArrayList<Long> arrayList) {
        this.f43344b = arrayList;
    }

    /* renamed from: a */
    public void m29474a(long j) {
        if (j >= 0) {
            this.f43344b = new ArrayList<>();
            C12757a.C12768k kVar = this.f43346d;
            if (kVar != null && kVar.f44381a > 0) {
                C12567c a = C12567c.m29503a();
                long f = a.m29496f();
                long g = a.m29495g();
                TXCLog.m29915i("ThumbnailConfig", "calculateThumbnailList startTimeUs : " + f + ", endTimeUs : " + g);
                long j2 = g - f;
                if (j2 <= 0) {
                    j2 = j;
                }
                long j3 = j2 / this.f43346d.f44381a;
                for (int i = 0; i < this.f43346d.f44381a; i++) {
                    long j4 = (i * j3) + f;
                    if (g <= 0 || g >= j) {
                        if (j4 > j) {
                            j4 = j;
                        }
                    } else if (j4 > g) {
                        j4 = g;
                    }
                    TXCLog.m29915i("ThumbnailConfig", "calculateThumbnailList frameTime : " + j4);
                    this.f43344b.add(Long.valueOf(j4));
                }
            }
        }
    }

    /* renamed from: b */
    public List<Long> m29470b() {
        return this.f43344b;
    }

    /* renamed from: c */
    public int m29468c() {
        C12757a.C12768k kVar = this.f43346d;
        if (kVar == null) {
            return 0;
        }
        return kVar.f44381a;
    }

    /* renamed from: d */
    public C12588g m29467d() {
        int i;
        C12588g gVar = new C12588g();
        C12757a.C12768k kVar = this.f43346d;
        if (kVar != null) {
            gVar.f43455a = kVar.f44382b;
            gVar.f43456b = this.f43346d.f44383c;
        } else {
            int i2 = this.f43348f;
            if (!(i2 == 0 || (i = this.f43347e) == 0)) {
                gVar.f43456b = i2;
                gVar.f43455a = i;
            }
        }
        return gVar;
    }

    /* renamed from: e */
    public boolean m29466e() {
        ArrayList<Long> arrayList = this.f43344b;
        return arrayList == null || arrayList.size() <= 0;
    }

    /* renamed from: f */
    public long m29465f() {
        return this.f43344b.get(0).longValue();
    }

    /* renamed from: g */
    public long m29464g() {
        this.f43345c++;
        return this.f43344b.remove(0).longValue();
    }

    /* renamed from: h */
    public int m29463h() {
        return this.f43345c;
    }

    /* renamed from: i */
    public void m29462i() {
        this.f43345c = 0;
        this.f43344b = null;
        this.f43349g = false;
    }

    /* renamed from: j */
    public void m29461j() {
        m29462i();
        this.f43346d = null;
    }

    /* renamed from: a */
    public void m29475a(int i) {
        this.f43347e = i;
        C12757a.C12768k kVar = this.f43346d;
        if (kVar != null) {
            kVar.f44382b = i;
        }
    }

    /* renamed from: b */
    public void m29469b(int i) {
        this.f43348f = i;
        C12757a.C12768k kVar = this.f43346d;
        if (kVar != null) {
            kVar.f44383c = i;
        }
    }

    /* renamed from: k */
    public boolean m29460k() {
        return this.f43349g;
    }

    /* renamed from: a */
    public void m29471a(boolean z) {
        this.f43349g = z;
    }
}
