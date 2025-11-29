package tencent.p561ra;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p561ra.C5103j;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.n */
/* loaded from: classes.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends AbstractC4102z<T> {

    /* renamed from: a */
    public final C4098j f19784a;

    /* renamed from: b */
    public final AbstractC4102z<T> f19785b;

    /* renamed from: c */
    public final Type f19786c;

    public TypeAdapterRuntimeTypeWrapper(C4098j jVar, AbstractC4102z<T> zVar, Type type) {
        this.f19784a = jVar;
        this.f19785b = zVar;
        this.f19786c = type;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public T mo3803a(JsonReader aVar) {
        return this.f19785b.mo3803a(aVar);
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, T t) {
        AbstractC4102z<T> zVar = this.f19785b;
        Type type = this.f19786c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f19786c) {
            zVar = this.f19784a.m5367d(TypeToken.get(type));
            if (zVar instanceof C5103j.C5104a) {
                AbstractC4102z<T> zVar2 = this.f19785b;
                if (!(zVar2 instanceof C5103j.C5104a)) {
                    zVar = zVar2;
                }
            }
        }
        zVar.mo3802b(cVar, t);
    }
}
