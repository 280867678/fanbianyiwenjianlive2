package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* compiled from: TypeAdapters.java */
/* renamed from: tencent.ra.s */
/* loaded from: classes.dex */
public class C5145s implements TypeAdapterFactory {

    /* renamed from: a */
    public final /* synthetic */ Class f19850a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC4102z f19851b;

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.s$a */
    /* loaded from: classes.dex */
    public class C5146a extends AbstractC4102z<T1> {

        /* renamed from: a */
        public final /* synthetic */ Class f19852a;

        public C5146a(Class cls) {
            this.f19852a = cls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public T1 mo3803a(JsonReader aVar) {
            ?? a = C5145s.this.f19851b.mo3803a(aVar);
            if (a == 0 || this.f19852a.isInstance(a)) {
                return a;
            }
            StringBuilder T = outline.m3646T("Expected a ");
            T.append(this.f19852a.getName());
            T.append(" but was ");
            T.append(a.getClass().getName());
            throw new JsonSyntaxException(T.toString());
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, T1 t1) {
            C5145s.this.f19851b.mo3802b(cVar, t1);
        }
    }

    public C5145s(Class cls, AbstractC4102z zVar) {
        this.f19850a = cls;
        this.f19851b = zVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T2> AbstractC4102z<T2> mo3804a(C4098j jVar, TypeToken<T2> aVar) {
        Class<? super T2> rawType = aVar.getRawType();
        if (!this.f19850a.isAssignableFrom(rawType)) {
            return null;
        }
        return new C5146a(rawType);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Factory[typeHierarchy=");
        T.append(this.f19850a.getName());
        T.append(",adapter=");
        T.append(this.f19851b);
        T.append("]");
        return T.toString();
    }
}
