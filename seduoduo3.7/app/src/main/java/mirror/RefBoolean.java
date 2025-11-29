package mirror;

import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class RefBoolean {
    public Field field;

    public RefBoolean(Class<?> cls, Field field) throws NoSuchFieldException {
        this.field = cls.getDeclaredField(field.getName());
        this.field.setAccessible(true);
    }

    public boolean get(Object obj) {
        try {
            return this.field.getBoolean(obj);
        } catch (Exception unused) {
            return false;
        }
    }

    public void set(Object obj, boolean z) {
        try {
            this.field.setBoolean(obj, z);
        } catch (Exception unused) {
        }
    }
}
