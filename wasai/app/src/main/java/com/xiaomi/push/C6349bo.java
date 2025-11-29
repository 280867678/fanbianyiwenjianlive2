package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p451b.C6197b;
import com.xiaomi.push.C6302ai;

/* renamed from: com.xiaomi.push.bo */
/* loaded from: classes2.dex */
public class C6349bo extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    private Context f24108a;

    public C6349bo(Context context) {
        this.f24108a = context;
    }

    /* renamed from: a */
    private boolean m2508a() {
        return C6197b.m3125a(this.f24108a).m3127a().m3155d();
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "100887";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m2508a()) {
                C6197b.m3125a(this.f24108a).m3109d();
                AbstractC6188c.m3165c(this.f24108a.getPackageName() + "perf  begin upload");
            }
        } catch (Exception e) {
            AbstractC6188c.m3163d("fail to send perf data. " + e);
        }
    }
}
