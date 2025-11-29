package tencent.p240h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* renamed from: tencent.h.a */
/* loaded from: classes.dex */
public abstract class ActivityResultContract<I, O> {

    /* compiled from: ActivityResultContract.java */
    /* renamed from: tencent.h.a$a */
    /* loaded from: classes.dex */
    public static final class C2217a<T> {
        @SuppressLint({"UnknownNullness"})

        /* renamed from: a */
        public final T f10027a;

        public C2217a(@SuppressLint({"UnknownNullness"}) T t) {
            this.f10027a = t;
        }
    }

    /* renamed from: a */
    public abstract Intent mo1023a(Context context, @SuppressLint({"UnknownNullness"}) I i);

    /* renamed from: b */
    public C2217a<O> mo8385b(Context context, @SuppressLint({"UnknownNullness"}) I i) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    /* renamed from: c */
    public abstract O mo1022c(int i, Intent intent);
}
