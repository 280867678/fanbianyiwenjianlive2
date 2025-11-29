package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p451b.C6197b;
import com.xiaomi.push.C6302ai;

/* renamed from: com.xiaomi.push.bn */
/* loaded from: classes2.dex */
public class C6348bn extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    private Context f24107a;

    public C6348bn(Context context) {
        this.f24107a = context;
    }

    /* renamed from: a */
    private boolean m2509a() {
        return C6197b.m3125a(this.f24107a).m3127a().m3156c();
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "100886";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m2509a()) {
                AbstractC6188c.m3165c(this.f24107a.getPackageName() + " begin upload event");
                C6197b.m3125a(this.f24107a).m3111c();
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }
}
