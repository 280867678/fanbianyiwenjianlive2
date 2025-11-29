package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6696bk;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.bl */
/* loaded from: classes2.dex */
class RunnableC6698bl implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6696bk f26002a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6698bl(C6696bk bkVar) {
        this.f26002a = bkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap;
        try {
            concurrentHashMap = this.f26002a.f25998a;
            for (C6696bk.AbstractRunnableC6697a aVar : concurrentHashMap.values()) {
                aVar.run();
            }
        } catch (Exception e) {
            AbstractC6188c.m3173a("Sync job exception :" + e.getMessage());
        }
        this.f26002a.f25999a = false;
    }
}
