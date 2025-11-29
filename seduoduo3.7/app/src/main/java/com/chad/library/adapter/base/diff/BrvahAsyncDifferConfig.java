package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahAsyncDifferConfig.kt */
/* loaded from: classes.dex */
public final class BrvahAsyncDifferConfig<T> {
    @Nullable

    /* renamed from: a */
    public final Executor f12476a;
    @NotNull

    /* renamed from: b */
    public final Executor f12477b;
    @NotNull

    /* renamed from: c */
    public final DiffUtil.ItemCallback<T> f12478c;

    /* compiled from: BrvahAsyncDifferConfig.kt */
    /* loaded from: classes.dex */
    public static final class Builder<T> {

        /* renamed from: b */
        public static Executor f12480b;

        /* renamed from: d */
        public Executor f12482d;

        /* renamed from: e */
        public Executor f12483e;

        /* renamed from: f */
        public final DiffUtil.ItemCallback<T> f12484f;

        /* renamed from: c */
        public static final Companion f12481c = new Companion(null);

        /* renamed from: a */
        public static final Object f12479a = new Object();

        /* compiled from: BrvahAsyncDifferConfig.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Builder(@NotNull DiffUtil.ItemCallback<T> mDiffCallback) {
            Intrinsics.m3921d(mDiffCallback, "mDiffCallback");
            this.f12484f = mDiffCallback;
        }

        @NotNull
        /* renamed from: a */
        public final BrvahAsyncDifferConfig<T> m31890a() {
            if (this.f12483e == null) {
                synchronized (f12479a) {
                    if (f12480b == null) {
                        f12480b = Executors.newFixedThreadPool(2);
                    }
                    Unit unit = Unit.f40224a;
                }
                this.f12483e = f12480b;
            }
            Executor executor = this.f12482d;
            Executor executor2 = this.f12483e;
            if (executor2 != null) {
                return new BrvahAsyncDifferConfig<>(executor, executor2, this.f12484f);
            }
            Intrinsics.m3927b();
            throw null;
        }
    }

    public BrvahAsyncDifferConfig(@Nullable Executor executor, @NotNull Executor backgroundThreadExecutor, @NotNull DiffUtil.ItemCallback<T> diffCallback) {
        Intrinsics.m3921d(backgroundThreadExecutor, "backgroundThreadExecutor");
        Intrinsics.m3921d(diffCallback, "diffCallback");
        this.f12476a = executor;
        this.f12477b = backgroundThreadExecutor;
        this.f12478c = diffCallback;
    }

    @NotNull
    /* renamed from: a */
    public final DiffUtil.ItemCallback<T> m31892a() {
        return this.f12478c;
    }

    @Nullable
    /* renamed from: b */
    public final Executor m31891b() {
        return this.f12476a;
    }
}
