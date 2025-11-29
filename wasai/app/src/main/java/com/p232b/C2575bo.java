package com.p232b;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: TimeUpdateStrategy.java */
/* renamed from: com.b.bo */
/* loaded from: classes.dex */
public final class C2575bo extends AbstractC2576bp {

    /* renamed from: b */
    private int f12573b;

    /* renamed from: c */
    private long f12574c;

    /* renamed from: d */
    private String f12575d;

    /* renamed from: e */
    private Context f12576e;

    public C2575bo(Context context, int i, String str, AbstractC2576bp bpVar) {
        super(bpVar);
        this.f12573b = i;
        this.f12575d = str;
        this.f12576e = context;
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    public final void mo12403a(boolean z) {
        super.mo12403a(z);
        if (z) {
            String str = this.f12575d;
            long currentTimeMillis = System.currentTimeMillis();
            this.f12574c = currentTimeMillis;
            C2661i.m11690a(this.f12576e, str, String.valueOf(currentTimeMillis));
        }
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    protected final boolean mo12400a() {
        long j = 0;
        if (this.f12574c == 0) {
            String a = C2661i.m11691a(this.f12576e, this.f12575d);
            if (!TextUtils.isEmpty(a)) {
                j = Long.parseLong(a);
            }
            this.f12574c = j;
        }
        return System.currentTimeMillis() - this.f12574c >= ((long) this.f12573b);
    }
}
