package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class AsyncDifferConfig<T> {
    @NonNull

    /* renamed from: a */
    public final DiffUtil.ItemCallback<T> f4941a;

    /* loaded from: classes.dex */
    public static final class Builder<T> {

        /* renamed from: a */
        public static final Object f4942a = new Object();

        /* renamed from: b */
        public static Executor f4943b = null;
    }

    @NonNull
    /* renamed from: a */
    public DiffUtil.ItemCallback<T> m37924a() {
        return this.f4941a;
    }
}
