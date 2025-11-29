package b.b.b.w;

import b.a.a.a.a;
import b.b.b.m;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* loaded from: classes.dex */
public class j implements s<T> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Type f2448a;

    public j(g gVar, Type type) {
        this.f2448a = type;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
    @Override // b.b.b.w.s
    public T a() {
        Type type = this.f2448a;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            StringBuilder i = a.i("Invalid EnumSet type: ");
            i.append(this.f2448a.toString());
            throw new m(i.toString());
        }
        StringBuilder i2 = a.i("Invalid EnumSet type: ");
        i2.append(this.f2448a.toString());
        throw new m(i2.toString());
    }
}
