package androidx.activity.result.contract;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class ActivityResultContract<I, O> {

    /* loaded from: classes.dex */
    public static final class SynchronousResult<T> {
        @SuppressLint({"UnknownNullness"})

        /* renamed from: a */
        public final T f86a;

        public SynchronousResult(@SuppressLint({"UnknownNullness"}) T t) {
            this.f86a = t;
        }

        @SuppressLint({"UnknownNullness"})
        /* renamed from: a */
        public T m42752a() {
            return this.f86a;
        }
    }

    @NonNull
    /* renamed from: a */
    public abstract Intent mo38471a(@NonNull Context context, @SuppressLint({"UnknownNullness"}) I i);

    @SuppressLint({"UnknownNullness"})
    /* renamed from: a */
    public abstract O mo38473a(int i, @Nullable Intent intent);

    @Nullable
    /* renamed from: b */
    public SynchronousResult<O> mo42724b(@NonNull Context context, @SuppressLint({"UnknownNullness"}) I i) {
        return null;
    }
}
