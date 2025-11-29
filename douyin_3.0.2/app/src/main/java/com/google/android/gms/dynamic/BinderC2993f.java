package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.AbstractC2989d;
import java.lang.reflect.Field;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.f */
/* loaded from: classes.dex */
public final class BinderC2993f<T> extends AbstractC2989d.AbstractBinderC2990a {

    /* renamed from: a */
    private final T f19816a;

    private BinderC2993f(T t) {
        this.f19816a = t;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> AbstractC2989d m18337a(T t) {
        return new BinderC2993f(t);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> T m18338a(AbstractC2989d dVar) {
        if (dVar instanceof BinderC2993f) {
            return ((BinderC2993f) dVar).f19816a;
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
