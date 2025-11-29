package b.b.b.w;

import b.a.a.a.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class h implements s<T> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Constructor f2447a;

    public h(g gVar, Constructor constructor) {
        this.f2447a = constructor;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    @Override // b.b.b.w.s
    public T a() {
        try {
            return this.f2447a.newInstance(null);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (InstantiationException e3) {
            StringBuilder i = a.i("Failed to invoke ");
            i.append(this.f2447a);
            i.append(" with no args");
            throw new RuntimeException(i.toString(), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder i2 = a.i("Failed to invoke ");
            i2.append(this.f2447a);
            i2.append(" with no args");
            throw new RuntimeException(i2.toString(), e4.getTargetException());
        }
    }
}
