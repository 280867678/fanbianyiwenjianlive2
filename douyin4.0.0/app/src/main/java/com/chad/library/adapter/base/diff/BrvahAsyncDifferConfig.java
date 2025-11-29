package com.chad.library.adapter.base.diff;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahAsyncDifferConfig.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000eB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m3940d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;", ExifInterface.f6164ex, "", "mainThreadExecutor", "Ljava/util/concurrent/Executor;", "backgroundThreadExecutor", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "getBackgroundThreadExecutor", "()Ljava/util/concurrent/Executor;", "getDiffCallback", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "getMainThreadExecutor", "Builder", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.d.b  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public final class BrvahAsyncDifferConfig<T> {
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Nullable

    /* renamed from: a */
    private final Executor f14479a;
    @NotNull

    /* renamed from: b */
    private final Executor f14480b;
    @NotNull

    /* renamed from: c */
    private final DiffUtil.AbstractC1018e<T> f14481c;

    public BrvahAsyncDifferConfig(@Nullable Executor executor, @NotNull Executor backgroundThreadExecutor, @NotNull DiffUtil.AbstractC1018e<T> diffCallback) {
        Intrinsics.checkParameterIsNotNull(backgroundThreadExecutor, "backgroundThreadExecutor");
        Intrinsics.checkParameterIsNotNull(diffCallback, "diffCallback");
        this.f14479a = executor;
        this.f14480b = backgroundThreadExecutor;
        this.f14481c = diffCallback;
    }

    @Nullable
    /* renamed from: a */
    public final Executor m27032a() {
        return this.f14479a;
    }

    @NotNull
    /* renamed from: b */
    public final Executor m27031b() {
        return this.f14480b;
    }

    @NotNull
    /* renamed from: c */
    public final DiffUtil.AbstractC1018e<T> m27030c() {
        return this.f14481c;
    }

    /* compiled from: BrvahAsyncDifferConfig.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u000eB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m3940d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig$Builder;", ExifInterface.f6164ex, "", "mDiffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "mBackgroundThreadExecutor", "Ljava/util/concurrent/Executor;", "mMainThreadExecutor", "build", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;", "setBackgroundThreadExecutor", "executor", "setMainThreadExecutor", "Companion", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.d.b$a */
    /* loaded from: classes.dex */
    public static final class C2312a<T> {

        /* renamed from: a */
        public static final C2313a f14482a = new C2313a(null);

        /* renamed from: e */
        private static final Object f14483e = new Object();

        /* renamed from: f */
        private static Executor f14484f;

        /* renamed from: b */
        private Executor f14485b;

        /* renamed from: c */
        private Executor f14486c;

        /* renamed from: d */
        private final DiffUtil.AbstractC1018e<T> f14487d;

        public C2312a(@NotNull DiffUtil.AbstractC1018e<T> mDiffCallback) {
            Intrinsics.checkParameterIsNotNull(mDiffCallback, "mDiffCallback");
            this.f14487d = mDiffCallback;
        }

        @NotNull
        /* renamed from: a */
        public final C2312a<T> m27028a(@Nullable Executor executor) {
            this.f14485b = executor;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C2312a<T> m27027b(@Nullable Executor executor) {
            this.f14486c = executor;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final BrvahAsyncDifferConfig<T> m27029a() {
            if (this.f14486c == null) {
                synchronized (f14483e) {
                    if (f14484f == null) {
                        f14484f = Executors.newFixedThreadPool(2);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                this.f14486c = f14484f;
            }
            Executor executor = this.f14485b;
            Executor executor2 = this.f14486c;
            if (executor2 == null) {
                Intrinsics.throwNpe();
            }
            return new BrvahAsyncDifferConfig<>(executor, executor2, this.f14487d);
        }

        /* compiled from: BrvahAsyncDifferConfig.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig$Builder$Companion;", "", "()V", "sDiffExecutor", "Ljava/util/concurrent/Executor;", "sExecutorLock", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
        /* renamed from: com.chad.library.adapter.base.d.b$a$a */
        /* loaded from: classes.dex */
        public static final class C2313a {
            private C2313a() {
            }

            public /* synthetic */ C2313a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }
}
