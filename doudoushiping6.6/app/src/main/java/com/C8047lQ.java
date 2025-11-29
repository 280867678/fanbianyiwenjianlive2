package com;

import arm.di;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: ۖۖۖۖۢۖۖۖۢۖۖۢۖۢۖۢۢۢۢۖۖۖۢۢۢۖۖۢۢۢ */
/* renamed from: com.lQ */
/* loaded from: classes6.dex */
public class C8047lQ implements di<T> {

    /* renamed from: a */
    public final AbstractC4372dL f26184a;

    /* renamed from: b */
    public final /* synthetic */ Class f26185b;

    /* renamed from: c */
    public final /* synthetic */ Type f26186c;

    public C8047lQ(C8087mD mDVar, Class cls, Type type) {
        AbstractC4372dL dLVar;
        this.f26185b = cls;
        this.f26186c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            dLVar = new C4373dM(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    dLVar = new C4605ew(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    dLVar = new C5137fk(declaredMethod3);
                }
            } catch (Exception unused3) {
                dLVar = new C4680fV();
            }
        }
        this.f26184a = dLVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* renamed from: a */
    public T m43548a() {
        try {
            return this.f26184a.mo52492a(this.f26185b);
        } catch (Exception e) {
            StringBuilder a = C7565hQ.m44562a("Unable to invoke no-args constructor for ");
            a.append(this.f26186c);
            a.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(a.toString(), e);
        }
    }
}
