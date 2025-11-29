package android.support.p022v7.recyclerview.extensions;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.p022v7.util.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: android.support.v7.recyclerview.extensions.AsyncDifferConfig */
/* loaded from: classes2.dex */
public final class AsyncDifferConfig<T> {
    @AbstractC0208af
    private final Executor mBackgroundThreadExecutor;
    @AbstractC0208af
    private final DiffUtil.ItemCallback<T> mDiffCallback;
    @AbstractC0208af
    private final Executor mMainThreadExecutor;

    AsyncDifferConfig(@AbstractC0208af Executor executor, @AbstractC0208af Executor executor2, @AbstractC0208af DiffUtil.ItemCallback<T> itemCallback) {
        this.mMainThreadExecutor = executor;
        this.mBackgroundThreadExecutor = executor2;
        this.mDiffCallback = itemCallback;
    }

    @AbstractC0208af
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public Executor getMainThreadExecutor() {
        return this.mMainThreadExecutor;
    }

    @AbstractC0208af
    public Executor getBackgroundThreadExecutor() {
        return this.mBackgroundThreadExecutor;
    }

    @AbstractC0208af
    public DiffUtil.ItemCallback<T> getDiffCallback() {
        return this.mDiffCallback;
    }

    /* renamed from: android.support.v7.recyclerview.extensions.AsyncDifferConfig$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder<T> {
        private Executor mBackgroundThreadExecutor;
        private final DiffUtil.ItemCallback<T> mDiffCallback;
        private Executor mMainThreadExecutor;
        private static final Object sExecutorLock = new Object();
        private static Executor sDiffExecutor = null;

        public Builder(@AbstractC0208af DiffUtil.ItemCallback<T> itemCallback) {
            this.mDiffCallback = itemCallback;
        }

        @AbstractC0208af
        @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
        public Builder<T> setMainThreadExecutor(Executor executor) {
            this.mMainThreadExecutor = executor;
            return this;
        }

        @AbstractC0208af
        public Builder<T> setBackgroundThreadExecutor(Executor executor) {
            this.mBackgroundThreadExecutor = executor;
            return this;
        }

        @AbstractC0208af
        public AsyncDifferConfig<T> build() {
            if (this.mBackgroundThreadExecutor == null) {
                synchronized (sExecutorLock) {
                    if (sDiffExecutor == null) {
                        sDiffExecutor = Executors.newFixedThreadPool(2);
                    }
                }
                this.mBackgroundThreadExecutor = sDiffExecutor;
            }
            return new AsyncDifferConfig<>(this.mMainThreadExecutor, this.mBackgroundThreadExecutor, this.mDiffCallback);
        }
    }
}
