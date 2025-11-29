package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17088m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bb */
/* loaded from: classes3.dex */
public class C16810bb extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16809ba f52787a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16810bb(C16809ba baVar) {
        this.f52787a = baVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "10052";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC16830bq bqVar;
        AbstractC16830bq bqVar2;
        Context context;
        AbstractC16662c.m22015c("exec== mUploadJob");
        bqVar = this.f52787a.f52783j;
        if (bqVar != null) {
            bqVar2 = this.f52787a.f52783j;
            context = this.f52787a.f52779f;
            bqVar2.m21274a(context);
            this.f52787a.m21309b("upload_time");
        }
    }
}
