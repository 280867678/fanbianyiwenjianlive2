package tencent.p555r4;

import android.content.Context;
import java.util.Objects;
import tencent.p424ms.AbstractC3317a;

/* renamed from: tencent.r4.d0 */
/* loaded from: classes.dex */
public final class EventStoreModule_PackageNameFactory implements Object<String> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f18493a;

    public EventStoreModule_PackageNameFactory(AbstractC3317a<Context> aVar) {
        this.f18493a = aVar;
    }

    public Object get() {
        String packageName = this.f18493a.get().getPackageName();
        Objects.requireNonNull(packageName, "Cannot return null from a non-@Nullable @Provides method");
        return packageName;
    }
}
