package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13418f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.am */
/* loaded from: classes5.dex */
public final class RunnableC13373am implements Runnable {

    /* renamed from: a */
    final /* synthetic */ StatGameUser f46783a;

    /* renamed from: b */
    final /* synthetic */ Context f46784b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46785c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13373am(StatGameUser statGameUser, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46783a = statGameUser;
        this.f46784b = context;
        this.f46785c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        StatLogger statLogger2;
        StatLogger statLogger3;
        StatGameUser statGameUser = this.f46783a;
        if (statGameUser == null) {
            statLogger3 = StatServiceImpl.f46738q;
            statLogger3.error("The gameUser of StatService.reportGameUser() can not be null!");
        } else if (statGameUser.getAccount() == null || this.f46783a.getAccount().length() == 0) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.error("The account of gameUser on StatService.reportGameUser() can not be null or empty!");
        } else {
            try {
                new C13377aq(new C13418f(this.f46784b, StatServiceImpl.m26375a(this.f46784b, false, this.f46785c), this.f46783a, this.f46785c)).m26335a();
            } catch (Throwable th) {
                statLogger2 = StatServiceImpl.f46738q;
                statLogger2.m26286e(th);
                StatServiceImpl.m26376a(this.f46784b, th);
            }
        }
    }
}
