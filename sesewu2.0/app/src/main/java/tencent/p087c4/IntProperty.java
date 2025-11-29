package tencent.p087c4;

import android.util.Property;

/* renamed from: tencent.c4.b */
/* loaded from: classes.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    public IntProperty(String str) {
        super(Integer.class, str);
    }

    /* renamed from: a */
    public abstract void mo8944a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public void set(Object obj, Integer num) {
        mo8944a(obj, num.intValue());
    }
}
