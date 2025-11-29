package android.util;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public FloatProperty(@Nullable String str) {
        super(Float.class, str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    @NonNull
    public abstract Float get(@NonNull T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* bridge */ /* synthetic */ void set(@NonNull Object obj, @NonNull Float f) {
        set2((FloatProperty<T>) obj, f);
    }

    public abstract void setValue(@NonNull T t, float f);

    @SuppressLint({"NewApi"})
    /* renamed from: set  reason: avoid collision after fix types in other method */
    public final void set2(@NonNull T t, @NonNull Float f) {
        setValue(t, f.floatValue());
    }
}
