package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.zhihu.matisse.filter.Filter;

/* compiled from: MobileUpdateStrategy.java */
/* renamed from: com.amap.api.b.a.cg */
/* loaded from: classes.dex */
public class C2315cg extends AbstractC2318cj {

    /* renamed from: b */
    private Context f11217b;

    /* renamed from: c */
    private boolean f11218c;

    /* renamed from: d */
    private int f11219d;

    /* renamed from: e */
    private int f11220e;

    public C2315cg(Context context, boolean z, int i, int i2) {
        this.f11217b = context;
        this.f11218c = z;
        this.f11219d = i;
        this.f11220e = i2;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    protected boolean mo13330a() {
        if (C2357m.m13169r(this.f11217b) == 1) {
            return true;
        }
        if (!this.f11218c) {
            return false;
        }
        String a = C2223ac.m13685a(this.f11217b, "iKey");
        if (TextUtils.isEmpty(a)) {
            return true;
        }
        String[] split = a.split("\\|");
        if (split == null || split.length < 2) {
            C2223ac.m13681b(this.f11217b, "iKey");
            return true;
        }
        return !C2369s.m13092a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f11220e;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: b */
    public int mo13333b() {
        int i;
        if (C2357m.m13169r(this.f11217b) == 1 || (i = this.f11219d) <= 0) {
            i = Filter.MAX;
        }
        return this.f11226a != null ? Math.max(i, this.f11226a.mo13333b()) : i;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    public void mo13335a(int i) {
        if (C2357m.m13169r(this.f11217b) != 1) {
            String a = C2369s.m13092a(System.currentTimeMillis(), "yyyyMMdd");
            String a2 = C2223ac.m13685a(this.f11217b, "iKey");
            if (!TextUtils.isEmpty(a2)) {
                String[] split = a2.split("\\|");
                if (split == null || split.length < 2) {
                    C2223ac.m13681b(this.f11217b, "iKey");
                } else if (a.equals(split[0])) {
                    i += Integer.parseInt(split[1]);
                }
            }
            Context context = this.f11217b;
            C2223ac.m13684a(context, "iKey", a + "|" + i);
        }
    }
}
