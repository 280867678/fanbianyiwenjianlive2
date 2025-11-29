package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;

/* compiled from: TypeAdapters.java */
/* renamed from: tencent.ra.r */
/* loaded from: classes.dex */
public class C5144r implements TypeAdapterFactory {

    /* renamed from: a */
    public final /* synthetic */ Class f19847a;

    /* renamed from: b */
    public final /* synthetic */ Class f19848b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC4102z f19849c;

    public C5144r(Class cls, Class cls2, AbstractC4102z zVar) {
        this.f19847a = cls;
        this.f19848b = cls2;
        this.f19849c = zVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (rawType == this.f19847a || rawType == this.f19848b) {
            return this.f19849c;
        }
        return null;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Factory[type=");
        T.append(this.f19847a.getName());
        T.append("+");
        T.append(this.f19848b.getName());
        T.append(",adapter=");
        T.append(this.f19849c);
        T.append("]");
        return T.toString();
    }
}
