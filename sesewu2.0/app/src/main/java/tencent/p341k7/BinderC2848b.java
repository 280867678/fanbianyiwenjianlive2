package tencent.p341k7;

import android.os.IBinder;
import java.lang.reflect.Field;
import java.util.Objects;
import tencent.p341k7.AbstractC2846a;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.k7.b */
/* loaded from: classes.dex */
public final class BinderC2848b<T> extends AbstractC2846a.AbstractBinderC2847a {

    /* renamed from: a */
    public final T f12618a;

    public BinderC2848b(T t) {
        this.f12618a = t;
    }

    /* renamed from: C */
    public static <T> T m7446C(AbstractC2846a aVar) {
        if (aVar instanceof BinderC2848b) {
            return ((BinderC2848b) aVar).f12618a;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i == 1) {
            Objects.requireNonNull(field, "null reference");
            if (!field.isAccessible()) {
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
        } else {
            throw new IllegalArgumentException(outline.m3609p(64, "Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
        }
    }
}
