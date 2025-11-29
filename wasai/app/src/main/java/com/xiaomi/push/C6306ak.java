package com.xiaomi.push;

import com.xiaomi.push.C6302ai;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ak */
/* loaded from: classes2.dex */
public class C6306ak extends C6302ai.RunnableC6304b {

    /* renamed from: a */
    final /* synthetic */ C6302ai f23999a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6306ak(C6302ai aiVar, C6302ai.AbstractRunnableC6303a aVar) {
        super(aVar);
        this.f23999a = aiVar;
    }

    @Override // com.xiaomi.push.C6302ai.RunnableC6304b
    /* renamed from: b */
    void mo2672b() {
        Object obj;
        Map map;
        obj = this.f23999a.f23992a;
        synchronized (obj) {
            map = this.f23999a.f23993a;
            map.remove(this.f23995a.mo26299a());
        }
    }
}
