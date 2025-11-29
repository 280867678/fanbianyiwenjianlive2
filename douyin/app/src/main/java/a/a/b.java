package a.a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.util.Property;

/* compiled from: IntProperty.java */
@TargetApi(14)
/* loaded from: classes.dex */
public abstract class b<T> extends Property<T, Integer> {
    public b(String str) {
        super(Integer.class, str);
    }

    public abstract void a(T t, int i);

    @SuppressLint({"NewApi"})
    public final void a(T t, Integer num) {
        a((b<T>) t, num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* bridge */ /* synthetic */ void set(Object obj, Integer num) {
        a((b<T>) obj, num);
    }
}
