package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.C17088m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bd */
/* loaded from: classes3.dex */
public class C16812bd extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16809ba f52789a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16812bd(C16809ba baVar) {
        this.f52789a = baVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "10053";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC16830bq bqVar;
        AbstractC16830bq bqVar2;
        Context context;
        bqVar = this.f52789a.f52783j;
        if (bqVar != null) {
            bqVar2 = this.f52789a.f52783j;
            context = this.f52789a.f52779f;
            bqVar2.m21273b(context);
            this.f52789a.m21309b("delete_time");
        }
    }
}
