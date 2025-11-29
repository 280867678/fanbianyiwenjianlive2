package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17135am;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.an */
/* loaded from: classes5.dex */
class RunnableC17137an implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C17135am f54601a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17137an(C17135am amVar) {
        this.f54601a = amVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap;
        try {
            concurrentHashMap = this.f54601a.f54598e;
            for (C17135am.AbstractRunnableC17136a aVar : concurrentHashMap.values()) {
                aVar.run();
            }
        } catch (Exception e) {
            AbstractC16662c.m22023a("Sync job exception :" + e.getMessage());
        }
        this.f54601a.f54597d = false;
    }
}
