package cn.jiguang.d.h;

import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class o extends s {
    @Override // cn.jiguang.d.h.s
    final ExecutorService a() {
        v a = v.a("REPORT_HISTORY", 3, 1);
        a.setRejectedExecutionHandler(new p(this));
        return a;
    }
}
