package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.service.C6687bc;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ai */
/* loaded from: classes2.dex */
public class C6226ai extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ C6222af f23834a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6226ai(C6222af afVar, Handler handler) {
        super(handler);
        this.f23834a = afVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Context context;
        Integer num;
        Context context2;
        Context context3;
        C6222af afVar = this.f23834a;
        context = afVar.f23821c;
        afVar.f23828l = Integer.valueOf(C6687bc.m612a(context).m615a());
        num = this.f23834a.f23828l;
        if (num.intValue() != 0) {
            context2 = this.f23834a.f23821c;
            context2.getContentResolver().unregisterContentObserver(this);
            context3 = this.f23834a.f23821c;
            if (C6337bg.m2563b(context3)) {
                this.f23834a.m2993d();
            }
        }
    }
}
