package tencent.p555r4;

import java.util.Objects;

/* renamed from: tencent.r4.f0 */
/* loaded from: classes.dex */
public final class EventStoreModule_StoreConfigFactory implements Object<EventStoreConfig> {

    /* compiled from: EventStoreModule_StoreConfigFactory.java */
    /* renamed from: tencent.r4.f0$a */
    /* loaded from: classes.dex */
    public static final class C4735a {

        /* renamed from: a */
        public static final EventStoreModule_StoreConfigFactory f18498a = new EventStoreModule_StoreConfigFactory();
    }

    public Object get() {
        EventStoreConfig b0Var = EventStoreConfig.f18488a;
        Objects.requireNonNull(b0Var, "Cannot return null from a non-@Nullable @Provides method");
        return b0Var;
    }
}
