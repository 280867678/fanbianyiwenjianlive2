package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.AbstractC13417e;
import com.tencent.wxop.stat.event.C13416d;
import java.lang.Thread;

/* renamed from: com.tencent.wxop.stat.ao */
/* loaded from: classes5.dex */
class C13375ao implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Context context;
        Context context2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        StatLogger statLogger;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        Context context3;
        Context context4;
        Context context5;
        StatLogger statLogger2;
        StatLogger statLogger3;
        if (StatConfig.isEnableStatService()) {
            context = StatServiceImpl.f46741t;
            if (context != null) {
                if (StatConfig.isAutoExceptionCaught()) {
                    context3 = StatServiceImpl.f46741t;
                    C13381au a = C13381au.m26324a(context3);
                    context4 = StatServiceImpl.f46741t;
                    context5 = StatServiceImpl.f46741t;
                    a.m26316a((AbstractC13417e) new C13416d(context4, StatServiceImpl.m26375a(context5, false, (StatSpecifyReportedInfo) null), 2, th, thread, null), (AbstractC13426h) null, false, true);
                    statLogger2 = StatServiceImpl.f46738q;
                    statLogger2.debug("MTA has caught the following uncaught exception:");
                    statLogger3 = StatServiceImpl.f46738q;
                    statLogger3.error(th);
                }
                context2 = StatServiceImpl.f46741t;
                StatServiceImpl.flushDataToDB(context2);
                uncaughtExceptionHandler = StatServiceImpl.f46739r;
                if (uncaughtExceptionHandler != null) {
                    statLogger = StatServiceImpl.f46738q;
                    statLogger.m26288d("Call the original uncaught exception handler.");
                    uncaughtExceptionHandler2 = StatServiceImpl.f46739r;
                    if (!(uncaughtExceptionHandler2 instanceof C13375ao)) {
                        uncaughtExceptionHandler3 = StatServiceImpl.f46739r;
                        uncaughtExceptionHandler3.uncaughtException(thread, th);
                    }
                }
            }
        }
    }
}
