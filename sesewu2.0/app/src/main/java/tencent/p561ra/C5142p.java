package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;

/* compiled from: TypeAdapters.java */
/* renamed from: tencent.ra.p */
/* loaded from: classes.dex */
public class C5142p implements TypeAdapterFactory {

    /* renamed from: a */
    public final /* synthetic */ Class f19842a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC4102z f19843b;

    public C5142p(Class cls, AbstractC4102z zVar) {
        this.f19842a = cls;
        this.f19843b = zVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        if (aVar.getRawType() == this.f19842a) {
            return this.f19843b;
        }
        return null;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Factory[type=");
        T.append(this.f19842a.getName());
        T.append(",adapter=");
        T.append(this.f19843b);
        T.append("]");
        return T.toString();
    }
}
