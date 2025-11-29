package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bw */
/* loaded from: classes2.dex */
public class C6357bw extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6355bu f24127a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6357bw(C6355bu buVar) {
        this.f24127a = buVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "10054";
    }

    @Override // java.lang.Runnable
    public void run() {
        String c;
        Context context;
        Context context2;
        AbstractC6188c.m3165c("exec== DbSizeControlJob");
        c = this.f24127a.m2478c();
        context = this.f24127a.f24114a;
        RunnableC6360bz bzVar = new RunnableC6360bz(c, new WeakReference(context));
        context2 = this.f24127a.f24114a;
        C6369cg.m2420a(context2).m2417a(bzVar);
        this.f24127a.m2479b("check_time");
    }
}
