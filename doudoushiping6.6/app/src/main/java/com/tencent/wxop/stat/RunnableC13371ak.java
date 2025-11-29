package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ak */
/* loaded from: classes5.dex */
public final class RunnableC13371ak implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f46777a;

    /* renamed from: b */
    final /* synthetic */ Context f46778b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46779c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13371ak(String str, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46777a = str;
        this.f46778b = context;
        this.f46779c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        String str = this.f46777a;
        if (str == null || str.trim().length() == 0) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26283w("qq num is null or empty.");
            return;
        }
        String str2 = this.f46777a;
        StatConfig.f46696f = str2;
        StatServiceImpl.m26370b(this.f46778b, new StatAccount(str2), this.f46779c);
    }
}
