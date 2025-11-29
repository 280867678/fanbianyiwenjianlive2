package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.C0640t;
import androidx.savedstate.AbstractC0793b;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* renamed from: androidx.lifecycle.r */
/* loaded from: classes.dex */
public final class C0638r extends C0640t.AbstractC0643c {

    /* renamed from: a */
    private static final Class<?>[] f3347a = {Application.class, C0636q.class};

    /* renamed from: b */
    private static final Class<?>[] f3348b = {C0636q.class};

    /* renamed from: c */
    private final Application f3349c;

    /* renamed from: d */
    private final C0640t.C0641a f3350d;

    /* renamed from: e */
    private final Bundle f3351e;

    /* renamed from: f */
    private final AbstractC0618e f3352f;

    /* renamed from: g */
    private final SavedStateRegistry f3353g;

    @SuppressLint({"LambdaLast"})
    public C0638r(Application application, AbstractC0793b abstractC0793b, Bundle bundle) {
        this.f3353g = abstractC0793b.getSavedStateRegistry();
        this.f3352f = abstractC0793b.getLifecycle();
        this.f3351e = bundle;
        this.f3349c = application;
        this.f3350d = C0640t.C0641a.m24952b(application);
    }

    /* renamed from: d */
    private static <T> Constructor<T> m24959d(Class<T> cls, Class<?>[] clsArr) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            Constructor<T> constructor2 = (Constructor<T>) constructor;
            if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                return constructor2;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.C0640t.AbstractC0643c, androidx.lifecycle.C0640t.AbstractC0642b
    /* renamed from: a */
    public <T extends AbstractC0639s> T mo22249a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo24951c(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C0640t.C0645e
    /* renamed from: b */
    void mo24950b(AbstractC0639s abstractC0639s) {
        SavedStateHandleController.m25018h(abstractC0639s, this.f3353g, this.f3352f);
    }

    @Override // androidx.lifecycle.C0640t.AbstractC0643c
    /* renamed from: c */
    public <T extends AbstractC0639s> T mo24951c(String str, Class<T> cls) {
        boolean isAssignableFrom = C0612a.class.isAssignableFrom(cls);
        Constructor m24959d = isAssignableFrom ? m24959d(cls, f3347a) : m24959d(cls, f3348b);
        if (m24959d == null) {
            return (T) this.f3350d.mo22249a(cls);
        }
        SavedStateHandleController m25016j = SavedStateHandleController.m25016j(this.f3353g, this.f3352f, str, this.f3351e);
        try {
            T t = (T) (isAssignableFrom ? m24959d.newInstance(this.f3349c, m25016j.m25015k()) : m24959d.newInstance(m25016j.m25015k()));
            t.m24955e("androidx.lifecycle.savedstate.vm.tag", m25016j);
            return t;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
