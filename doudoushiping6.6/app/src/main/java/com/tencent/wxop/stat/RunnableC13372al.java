package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.al */
/* loaded from: classes5.dex */
public final class RunnableC13372al implements Runnable {

    /* renamed from: a */
    final /* synthetic */ StatAccount f46780a;

    /* renamed from: b */
    final /* synthetic */ Context f46781b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46782c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13372al(StatAccount statAccount, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46780a = statAccount;
        this.f46781b = context;
        this.f46782c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        StatAccount statAccount = this.f46780a;
        if (statAccount == null || statAccount.getAccount().trim().length() == 0) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26283w("account is null or empty.");
            return;
        }
        StatConfig.setQQ(this.f46781b, this.f46780a.getAccount());
        StatServiceImpl.m26370b(this.f46781b, this.f46780a, this.f46782c);
    }
}
