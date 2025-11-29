package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.service.C17126ae;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ao */
/* loaded from: classes3.dex */
public class C16706ao extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ C16702al f52511a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16706ao(C16702al alVar, Handler handler) {
        super(handler);
        this.f52511a = alVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Context context;
        Integer num;
        Context context2;
        Context context3;
        C16702al alVar = this.f52511a;
        context = alVar.f52498c;
        alVar.f52505l = Integer.valueOf(C17126ae.m19468a(context).m19467b());
        num = this.f52511a.f52505l;
        if (num.intValue() != 0) {
            context2 = this.f52511a.f52498c;
            context2.getContentResolver().unregisterContentObserver(this);
            context3 = this.f52511a.f52498c;
            if (C16790am.m21398c(context3)) {
                this.f52511a.m21813d();
            }
        }
    }
}
