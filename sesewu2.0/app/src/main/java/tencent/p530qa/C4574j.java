package tencent.p530qa;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;
import tencent.p468oa.JsonIOException;
import tencent.p583s1.outline;

/* compiled from: ConstructorConstructor.java */
/* renamed from: tencent.qa.j */
/* loaded from: classes.dex */
public class C4574j implements ObjectConstructor<T> {

    /* renamed from: a */
    public final /* synthetic */ Type f18072a;

    public C4574j(C4569g gVar, Type type) {
        this.f18072a = type;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
    @Override // tencent.p530qa.ObjectConstructor
    /* renamed from: a */
    public T mo4551a() {
        Type type = this.f18072a;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            StringBuilder T = outline.m3646T("Invalid EnumSet type: ");
            T.append(this.f18072a.toString());
            throw new JsonIOException(T.toString());
        }
        StringBuilder T2 = outline.m3646T("Invalid EnumSet type: ");
        T2.append(this.f18072a.toString());
        throw new JsonIOException(T2.toString());
    }
}
