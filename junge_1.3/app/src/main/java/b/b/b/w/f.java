package b.b.b.w;

import b.a.a.a.a;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class f implements s<T> {

    /* renamed from: a  reason: collision with root package name */
    public final y f2439a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f2440b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Type f2441c;

    public f(g gVar, Class cls, Type type) {
        y yVar;
        this.f2440b = cls;
        this.f2441c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            yVar = new u(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    yVar = new v(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    yVar = new w(declaredMethod3);
                }
            } catch (Exception unused3) {
                yVar = new x();
            }
        }
        this.f2439a = yVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    @Override // b.b.b.w.s
    public T a() {
        try {
            return this.f2439a.a(this.f2440b);
        } catch (Exception e2) {
            StringBuilder i = a.i("Unable to invoke no-args constructor for ");
            i.append(this.f2441c);
            i.append(". ");
            i.append("Register an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(i.toString(), e2);
        }
    }
}
