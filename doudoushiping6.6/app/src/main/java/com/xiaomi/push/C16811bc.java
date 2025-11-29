package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17088m;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bc */
/* loaded from: classes3.dex */
public class C16811bc extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16809ba f52788a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16811bc(C16809ba baVar) {
        this.f52788a = baVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "10054";
    }

    @Override // java.lang.Runnable
    public void run() {
        String d;
        Context context;
        Context context2;
        AbstractC16662c.m22015c("exec== DbSizeControlJob");
        d = this.f52788a.m21306d();
        context = this.f52788a.f52779f;
        RunnableC16814bf bfVar = new RunnableC16814bf(d, new WeakReference(context));
        context2 = this.f52788a.f52779f;
        C16821bm.m21296a(context2).m21293a(bfVar);
        this.f52788a.m21309b("check_time");
    }
}
