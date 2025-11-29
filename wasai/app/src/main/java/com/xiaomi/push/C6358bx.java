package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.C6302ai;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bx */
/* loaded from: classes2.dex */
public class C6358bx extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6355bu f24128a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6358bx(C6355bu buVar) {
        this.f24128a = buVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "10053";
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC6378ck ckVar;
        AbstractC6378ck ckVar2;
        Context context;
        ckVar = this.f24128a.f24117a;
        if (ckVar != null) {
            ckVar2 = this.f24128a.f24117a;
            context = this.f24128a.f24114a;
            ckVar2.m2397b(context);
            this.f24128a.m2479b("delete_time");
        }
    }
}
