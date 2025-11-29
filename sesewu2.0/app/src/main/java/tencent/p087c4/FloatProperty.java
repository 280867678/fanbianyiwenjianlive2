package tencent.p087c4;

import android.util.Property;

/* renamed from: tencent.c4.a */
/* loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public FloatProperty(String str) {
        super(Float.class, str);
    }

    /* renamed from: a */
    public abstract void mo8943a(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public void set(Object obj, Float f) {
        mo8943a(obj, f.floatValue());
    }
}
