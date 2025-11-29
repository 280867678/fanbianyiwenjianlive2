package tencent.p530qa;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import tencent.p583s1.outline;

/* compiled from: ConstructorConstructor.java */
/* renamed from: tencent.qa.f */
/* loaded from: classes.dex */
public class C4568f implements ObjectConstructor<T> {

    /* renamed from: a */
    public final AbstractC4590y f18062a;

    /* renamed from: b */
    public final /* synthetic */ Class f18063b;

    /* renamed from: c */
    public final /* synthetic */ Type f18064c;

    public C4568f(C4569g gVar, Class cls, Type type) {
        AbstractC4590y yVar;
        this.f18063b = cls;
        this.f18064c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            yVar = new UnsafeAllocator(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    yVar = new C4587v(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    yVar = new C4588w(declaredMethod3);
                }
            } catch (Exception unused3) {
                yVar = new C4589x();
            }
        }
        this.f18062a = yVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    @Override // tencent.p530qa.ObjectConstructor
    /* renamed from: a */
    public T mo4551a() {
        try {
            return this.f18062a.mo4549b(this.f18063b);
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("Unable to invoke no-args constructor for ");
            T.append(this.f18064c);
            T.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(T.toString(), e);
        }
    }
}
