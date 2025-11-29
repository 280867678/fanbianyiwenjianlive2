package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Property;
import androidx.annotation.NonNull;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    public IntProperty() {
        super(Integer.class, null);
    }

    /* renamed from: a */
    public abstract void mo7443a(@NonNull T t, int i);

    /* renamed from: a */
    public final void m7442a(@NonNull T t, @NonNull Integer num) {
        mo7443a((IntProperty<T>) t, num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(@NonNull Object obj, @NonNull Integer num) {
        m7442a((IntProperty<T>) obj, num);
    }

    @NonNull
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Property<T, Integer> m7444a() {
        return Build.VERSION.SDK_INT > 18 ? new android.util.IntProperty<T>(null) { // from class: com.transitionseverywhere.utils.IntProperty.1
            @Override // android.util.IntProperty
            public void setValue(@NonNull T t, int i) {
                IntProperty.this.mo7443a((IntProperty) t, i);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.util.IntProperty, android.util.Property
            @NonNull
            public Integer get(@NonNull T t) {
                return IntProperty.this.get((IntProperty) t);
            }
        } : this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    @NonNull
    public Integer get(T t) {
        return 0;
    }
}
