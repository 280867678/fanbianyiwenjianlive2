package tencent.p243h2;

import java.util.HashMap;
import java.util.Map;
import tencent.p243h2.DataRewinder;

/* renamed from: tencent.h2.f */
/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: b */
    public static final DataRewinder.AbstractC2223a<?> f10057b = new C2224a();

    /* renamed from: a */
    public final Map<Class<?>, DataRewinder.AbstractC2223a<?>> f10058a = new HashMap();

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: tencent.h2.f$a */
    /* loaded from: classes.dex */
    public class C2224a implements DataRewinder.AbstractC2223a<Object> {
        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: a */
        public Class<Object> mo4442a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: b */
        public DataRewinder<Object> mo4441b(Object obj) {
            return new C2225b(obj);
        }
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: tencent.h2.f$b */
    /* loaded from: classes.dex */
    public static final class C2225b implements DataRewinder<Object> {

        /* renamed from: a */
        public final Object f10059a;

        public C2225b(Object obj) {
            this.f10059a = obj;
        }

        @Override // tencent.p243h2.DataRewinder
        /* renamed from: a */
        public Object mo4444a() {
            return this.f10059a;
        }

        @Override // tencent.p243h2.DataRewinder
        /* renamed from: b */
        public void mo4443b() {
        }
    }
}
