package tencent.p305j2;

import java.util.HashMap;
import java.util.Map;
import tencent.p212g2.Key;

/* renamed from: tencent.j2.t */
/* loaded from: classes.dex */
public final class Jobs {

    /* renamed from: a */
    public final Map<Key, EngineJob<?>> f11332a = new HashMap();

    /* renamed from: b */
    public final Map<Key, EngineJob<?>> f11333b = new HashMap();

    /* renamed from: a */
    public final Map<Key, EngineJob<?>> m7894a(boolean z) {
        return z ? this.f11333b : this.f11332a;
    }
}
