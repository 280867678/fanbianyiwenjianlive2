package com.google.android.exoplayer2.util;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: com.google.android.exoplayer2.util.d */
/* loaded from: classes3.dex */
public final class C1305d {
    public static final C1305d OooO00o = new C1305d();

    /* renamed from: com.google.android.exoplayer2.util.d$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Class<VB>, VB> {
        public final /* synthetic */ LayoutInflater OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(LayoutInflater layoutInflater) {
            super(1);
            this.OooO0Oo = layoutInflater;
        }

        /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Class<TVB;>;)TVB; */
        /* renamed from: OooO0O0 */
        public final ViewBinding invoke(Class cls) {
            C1907tw.OooO0o0(cls, "clazz");
            Object invoke = cls.getMethod("inflate", LayoutInflater.class).invoke(null, this.OooO0Oo);
            if (invoke != null) {
                return (ViewBinding) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type VB");
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.d$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<Class<VB>, VB> {
        public final /* synthetic */ LayoutInflater OooO0Oo;
        public final /* synthetic */ boolean OooO0o;
        public final /* synthetic */ ViewGroup OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
            super(1);
            this.OooO0Oo = layoutInflater;
            this.OooO0o0 = viewGroup;
            this.OooO0o = z;
        }

        /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Class<TVB;>;)TVB; */
        /* renamed from: OooO0O0 */
        public final ViewBinding invoke(Class cls) {
            C1907tw.OooO0o0(cls, "clazz");
            Object invoke = cls.getMethod("inflate", LayoutInflater.class, ViewGroup.class, Boolean.TYPE).invoke(null, this.OooO0Oo, this.OooO0o0, Boolean.valueOf(this.OooO0o));
            if (invoke != null) {
                return (ViewBinding) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type VB");
        }
    }

    public static final <VB extends ViewBinding> VB OooO00o(Object obj, LayoutInflater layoutInflater) {
        C1907tw.OooO0o0(obj, "genericOwner");
        C1907tw.OooO0o0(layoutInflater, "layoutInflater");
        return (VB) OooO00o.OooO0OO(obj, new OooO00o(layoutInflater));
    }

    public static final <VB extends ViewBinding> VB OooO0O0(Object obj, LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        C1907tw.OooO0o0(obj, "genericOwner");
        C1907tw.OooO0o0(layoutInflater, "layoutInflater");
        return (VB) OooO00o.OooO0OO(obj, new OooO0O0(layoutInflater, viewGroup, z));
    }

    public final <VB extends ViewBinding> VB OooO0OO(Object obj, AbstractC2015wv<? super Class<VB>, ? extends VB> wvVar) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        for (Class<? super Object> superclass = obj.getClass().getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (genericSuperclass instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                C1907tw.OooO0Oo(actualTypeArguments, "genericSuperclass.actualTypeArguments");
                for (Type type : actualTypeArguments) {
                    try {
                        if (type != null) {
                            return wvVar.invoke((Class) type);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<VB>");
                    } catch (ClassCastException | NoSuchMethodException unused) {
                    } catch (InvocationTargetException e) {
                        Throwable targetException = e.getTargetException();
                        C1907tw.OooO0Oo(targetException, "e.targetException");
                        throw targetException;
                    }
                }
                continue;
            }
            genericSuperclass = superclass.getGenericSuperclass();
        }
        throw new IllegalArgumentException("There is no generic of ViewBinding.");
    }
}
