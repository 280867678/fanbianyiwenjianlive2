package cn.jiguang.d.h;

import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l extends s {
    @Override // cn.jiguang.d.h.s
    final ExecutorService a() {
        v a = v.a("BUILD_REPORT", 30);
        a.setRejectedExecutionHandler(new m(this));
        return a;
    }
}
