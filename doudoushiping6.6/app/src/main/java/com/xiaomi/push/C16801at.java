package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p447b.C16671b;
import com.xiaomi.push.C17088m;

/* renamed from: com.xiaomi.push.at */
/* loaded from: classes3.dex */
public class C16801at extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    private Context f52768a;

    public C16801at(Context context) {
        this.f52768a = context;
    }

    /* renamed from: b */
    private boolean m21342b() {
        return C16671b.m21971a(this.f52768a).m21973a().m22006c();
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "100886";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m21342b()) {
                AbstractC16662c.m22015c(this.f52768a.getPackageName() + " begin upload event");
                C16671b.m21971a(this.f52768a).m21957c();
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }
}
