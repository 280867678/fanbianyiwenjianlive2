package com.xiaomi.push;

import com.xiaomi.push.C17088m;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.p */
/* loaded from: classes3.dex */
public class C17093p extends C17088m.RunnableC17090b {

    /* renamed from: b */
    final /* synthetic */ C17088m f54445b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17093p(C17088m mVar, C17088m.AbstractRunnableC17089a aVar) {
        super(aVar);
        this.f54445b = mVar;
    }

    @Override // com.xiaomi.push.C17088m.RunnableC17090b
    /* renamed from: b */
    void mo19598b() {
        Object obj;
        Map map;
        obj = this.f54445b.f54433d;
        synchronized (obj) {
            map = this.f54445b.f54432c;
            map.remove(this.f54435a.mo19187a());
        }
    }
}
