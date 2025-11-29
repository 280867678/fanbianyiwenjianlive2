package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.C0627t;
import androidx.savedstate.AbstractC0769b;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* renamed from: androidx.lifecycle.r */
/* loaded from: classes.dex */
public final class C0625r extends C0627t.AbstractC0630c {

    /* renamed from: a */
    private static final Class<?>[] f3346a = {Application.class, C0623q.class};

    /* renamed from: b */
    private static final Class<?>[] f3347b = {C0623q.class};

    /* renamed from: c */
    private final Application f3348c;

    /* renamed from: d */
    private final C0627t.C0628a f3349d;

    /* renamed from: e */
    private final Bundle f3350e;

    /* renamed from: f */
    private final AbstractC0605e f3351f;

    /* renamed from: g */
    private final SavedStateRegistry f3352g;

    @SuppressLint({"LambdaLast"})
    public C0625r(Application application, AbstractC0769b abstractC0769b, Bundle bundle) {
        this.f3352g = abstractC0769b.getSavedStateRegistry();
        this.f3351f = abstractC0769b.getLifecycle();
        this.f3350e = bundle;
        this.f3348c = application;
        this.f3349d = C0627t.C0628a.m3325b(application);
    }

    /* renamed from: d */
    private static <T> Constructor<T> m3314d(Class<T> cls, Class<?>[] clsArr) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            Constructor<T> constructor2 = (Constructor<T>) constructor;
            if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                return constructor2;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.C0627t.AbstractC0630c, androidx.lifecycle.C0627t.AbstractC0629b
    /* renamed from: a */
    public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo3613c(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C0627t.C0632e
    /* renamed from: b */
    void mo3612b(AbstractC0626s abstractC0626s) {
        SavedStateHandleController.m3245h(abstractC0626s, this.f3352g, this.f3351f);
    }

    @Override // androidx.lifecycle.C0627t.AbstractC0630c
    /* renamed from: c */
    public <T extends AbstractC0626s> T mo3613c(String str, Class<T> cls) {
        boolean isAssignableFrom = C0599a.class.isAssignableFrom(cls);
        Constructor m3314d = isAssignableFrom ? m3314d(cls, f3346a) : m3314d(cls, f3347b);
        if (m3314d == null) {
            return (T) this.f3349d.mo3413a(cls);
        }
        SavedStateHandleController m3246j = SavedStateHandleController.m3246j(this.f3352g, this.f3351f, str, this.f3350e);
        try {
            T t = (T) (isAssignableFrom ? m3314d.newInstance(this.f3348c, m3246j.mo3562k()) : m3314d.newInstance(m3246j.mo3562k()));
            t.mo3616e("androidx.lifecycle.savedstate.vm.tag", m3246j);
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
