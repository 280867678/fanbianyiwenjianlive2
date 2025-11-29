package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;

/* compiled from: TypeAdapters.java */
/* renamed from: tencent.ra.q */
/* loaded from: classes.dex */
public class C5143q implements TypeAdapterFactory {

    /* renamed from: a */
    public final /* synthetic */ Class f19844a;

    /* renamed from: b */
    public final /* synthetic */ Class f19845b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC4102z f19846c;

    public C5143q(Class cls, Class cls2, AbstractC4102z zVar) {
        this.f19844a = cls;
        this.f19845b = cls2;
        this.f19846c = zVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (rawType == this.f19844a || rawType == this.f19845b) {
            return this.f19846c;
        }
        return null;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Factory[type=");
        T.append(this.f19845b.getName());
        T.append("+");
        T.append(this.f19844a.getName());
        T.append(",adapter=");
        T.append(this.f19846c);
        T.append("]");
        return T.toString();
    }
}
