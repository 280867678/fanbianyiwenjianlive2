package tencent.p530qa;

import java.util.Collections;
import java.util.List;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.ExclusionStrategy;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.qa.o */
/* loaded from: classes.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {

    /* renamed from: c */
    public static final Excluder f18073c = new Excluder();

    /* renamed from: a */
    public List<ExclusionStrategy> f18074a = Collections.emptyList();

    /* renamed from: b */
    public List<ExclusionStrategy> f18075b = Collections.emptyList();

    /* compiled from: Excluder.java */
    /* renamed from: tencent.qa.o$a */
    /* loaded from: classes.dex */
    public class C4579a extends AbstractC4102z<T> {

        /* renamed from: a */
        public AbstractC4102z<T> f18076a;

        /* renamed from: b */
        public final /* synthetic */ boolean f18077b;

        /* renamed from: c */
        public final /* synthetic */ boolean f18078c;

        /* renamed from: d */
        public final /* synthetic */ C4098j f18079d;

        /* renamed from: e */
        public final /* synthetic */ TypeToken f18080e;

        public C4579a(boolean z, boolean z2, C4098j jVar, TypeToken aVar) {
            this.f18077b = z;
            this.f18078c = z2;
            this.f18079d = jVar;
            this.f18080e = aVar;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public T mo3803a(JsonReader aVar) {
            if (this.f18077b) {
                aVar.mo2280B0();
                return null;
            }
            AbstractC4102z zVar = this.f18076a;
            if (zVar == null) {
                zVar = this.f18079d.m5366e(Excluder.this, this.f18080e);
                this.f18076a = zVar;
            }
            return zVar.mo3803a(aVar);
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, T t) {
            if (this.f18078c) {
                cVar.mo2247d0();
                return;
            }
            AbstractC4102z zVar = this.f18076a;
            if (zVar == null) {
                zVar = this.f18079d.m5366e(Excluder.this, this.f18080e);
                this.f18076a = zVar;
            }
            zVar.mo3802b(cVar, t);
        }
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean c = m4561c(rawType);
        boolean z = c || m4562b(rawType, true);
        boolean z2 = c || m4562b(rawType, false);
        if (z || z2) {
            return new C4579a(z2, z, jVar, aVar);
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m4562b(Class<?> cls, boolean z) {
        for (ExclusionStrategy aVar : z ? this.f18074a : this.f18075b) {
            if (aVar.m5375a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m4561c(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
