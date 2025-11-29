package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.tencent.connect.common.Constants;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.service.C6669at;

/* renamed from: com.xiaomi.mipush.sdk.bc */
/* loaded from: classes2.dex */
final class C6249bc extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6570ie f23888a;

    /* renamed from: b */
    final /* synthetic */ Context f23889b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6249bc(C6570ie ieVar, Context context) {
        this.f23888a = ieVar;
        this.f23889b = context;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return Constants.VIA_REPORT_TYPE_DATALINE;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6570ie ieVar = this.f23888a;
        if (ieVar != null) {
            ieVar.m1267a(C6669at.m663a());
            C6222af.m3023a(this.f23889b.getApplicationContext()).m3010a((C6222af) this.f23888a, EnumC6544hf.Notification, true, (C6557hs) null, true);
        }
    }
}
