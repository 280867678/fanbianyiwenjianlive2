package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.AbstractC3352d;
import java.lang.reflect.Field;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.f */
/* loaded from: classes.dex */
public final class BinderC3356f<T> extends AbstractC3352d.AbstractBinderC3353a {

    /* renamed from: a */
    private final T f21842a;

    private BinderC3356f(T t) {
        this.f21842a = t;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> AbstractC3352d m20922a(T t) {
        return new BinderC3356f(t);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> T m20923a(AbstractC3352d dVar) {
        if (dVar instanceof BinderC3356f) {
            return ((BinderC3356f) dVar).f21842a;
        }
        IBinder asBinder = dVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            StringBuilder sb = new StringBuilder(64);
            sb.append("Unexpected number of IObjectWrapper declared fields: ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        } else if (!field.isAccessible()) {
            field.setAccessible(true);
            try {
                return (T) field.get(asBinder);
            } catch (IllegalAccessException e) {
                throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
            } catch (NullPointerException e2) {
                throw new IllegalArgumentException("Binder object is null.", e2);
            }
        } else {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
    }
}
