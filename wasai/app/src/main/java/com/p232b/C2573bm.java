package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.zhihu.matisse.filter.Filter;

/* compiled from: MobileUpdateStrategy.java */
/* renamed from: com.b.bm */
/* loaded from: classes.dex */
public final class C2573bm extends AbstractC2576bp {

    /* renamed from: b */
    private Context f12568b;

    /* renamed from: c */
    private boolean f12569c;

    /* renamed from: d */
    private int f12570d;

    /* renamed from: e */
    private int f12571e;

    public C2573bm(Context context, boolean z, int i, int i2) {
        this.f12568b = context;
        this.f12569c = z;
        this.f12570d = i;
        this.f12571e = i2;
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    public final void mo12404a(int i) {
        if (C2641dh.m11803r(this.f12568b) != 1) {
            String a = C2653do.m11731a(System.currentTimeMillis(), "yyyyMMdd");
            String a2 = C2661i.m11691a(this.f12568b, "iKey");
            if (!TextUtils.isEmpty(a2)) {
                String[] split = a2.split("\\|");
                if (split == null || split.length < 2) {
                    C2661i.m11687b(this.f12568b, "iKey");
                } else if (a.equals(split[0])) {
                    i += Integer.parseInt(split[1]);
                }
            }
            Context context = this.f12568b;
            C2661i.m11690a(context, "iKey", a + "|" + i);
        }
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    protected final boolean mo12400a() {
        if (C2641dh.m11803r(this.f12568b) == 1) {
            return true;
        }
        if (!this.f12569c) {
            return false;
        }
        String a = C2661i.m11691a(this.f12568b, "iKey");
        if (TextUtils.isEmpty(a)) {
            return true;
        }
        String[] split = a.split("\\|");
        if (split == null || split.length < 2) {
            C2661i.m11687b(this.f12568b, "iKey");
            return true;
        }
        return !C2653do.m11731a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f12571e;
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: b */
    public final int mo12402b() {
        int i;
        if (C2641dh.m11803r(this.f12568b) == 1 || (i = this.f12570d) <= 0) {
            i = Filter.MAX;
        }
        return this.f12577a != null ? Math.max(i, this.f12577a.mo12402b()) : i;
    }
}
