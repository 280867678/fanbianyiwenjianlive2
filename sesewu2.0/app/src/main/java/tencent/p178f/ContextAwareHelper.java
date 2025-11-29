package tencent.p178f;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: tencent.f.a */
/* loaded from: classes.dex */
public final class ContextAwareHelper {

    /* renamed from: a */
    public final Set<OnContextAvailableListener> f8601a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public volatile Context f8602b;
}
