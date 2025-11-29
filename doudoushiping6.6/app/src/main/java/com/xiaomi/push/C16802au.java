package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p447b.C16671b;
import com.xiaomi.push.C17088m;

/* renamed from: com.xiaomi.push.au */
/* loaded from: classes3.dex */
public class C16802au extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    private Context f52769a;

    public C16802au(Context context) {
        this.f52769a = context;
    }

    /* renamed from: b */
    private boolean m21341b() {
        return C16671b.m21971a(this.f52769a).m21973a().m22005d();
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "100887";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m21341b()) {
                C16671b.m21971a(this.f52769a).m21955d();
                AbstractC16662c.m22015c(this.f52769a.getPackageName() + "perf  begin upload");
            }
        } catch (Exception e) {
            AbstractC16662c.m22013d("fail to send perf data. " + e);
        }
    }
}
