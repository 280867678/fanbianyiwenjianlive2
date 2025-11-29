package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bv */
/* loaded from: classes2.dex */
public class C6356bv extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6355bu f24126a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6356bv(C6355bu buVar) {
        this.f24126a = buVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "10052";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC6378ck ckVar;
        AbstractC6378ck ckVar2;
        Context context;
        AbstractC6188c.m3165c("exec== mUploadJob");
        ckVar = this.f24126a.f24117a;
        if (ckVar != null) {
            ckVar2 = this.f24126a.f24117a;
            context = this.f24126a.f24114a;
            ckVar2.m2398a(context);
            this.f24126a.m2479b("upload_time");
        }
    }
}
