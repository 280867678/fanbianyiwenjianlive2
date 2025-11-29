package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.service.C17223v;

/* renamed from: com.xiaomi.mipush.sdk.bh */
/* loaded from: classes3.dex */
final class C16728bh extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C17048ie f52559a;

    /* renamed from: b */
    final /* synthetic */ Context f52560b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16728bh(C17048ie ieVar, Context context) {
        this.f52559a = ieVar;
        this.f52560b = context;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        C17048ie ieVar = this.f52559a;
        if (ieVar != null) {
            ieVar.m19971a(C17223v.m19084a());
            C16702al.m21843a(this.f52560b.getApplicationContext()).m21830a((C16702al) this.f52559a, EnumC17022hf.Notification, true, (C17035hs) null, true);
        }
    }
}
