package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.mipush.sdk.AbstractC6266g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.h */
/* loaded from: classes2.dex */
public final class RunnableC6271h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f23915a;

    /* renamed from: b */
    final /* synthetic */ String f23916b;

    /* renamed from: c */
    final /* synthetic */ String f23917c;

    /* renamed from: d */
    final /* synthetic */ AbstractC6266g.AbstractC6267a f23918d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6271h(String str, String str2, String str3, AbstractC6266g.AbstractC6267a aVar) {
        this.f23915a = str;
        this.f23916b = str2;
        this.f23917c = str3;
        this.f23918d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = AbstractC6266g.f23910a;
        AbstractC6266g.m2842b(context, this.f23915a, this.f23916b, null, this.f23917c, this.f23918d);
    }
}
