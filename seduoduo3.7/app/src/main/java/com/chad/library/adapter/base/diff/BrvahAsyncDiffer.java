package com.chad.library.adapter.base.diff;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrvahAsyncDiffer.kt */
/* loaded from: classes.dex */
public final class BrvahAsyncDiffer<T> implements DifferImp<T> {

    /* renamed from: a */
    public final ListUpdateCallback f12463a;

    /* renamed from: b */
    public Executor f12464b;

    /* renamed from: c */
    public final Executor f12465c = new MainThreadExecutor();

    /* renamed from: d */
    public final List<ListChangeListener<T>> f12466d;

    /* renamed from: e */
    public int f12467e;

    /* renamed from: f */
    public final BaseQuickAdapter<T, ?> f12468f;

    /* renamed from: g */
    public final BrvahAsyncDifferConfig<T> f12469g;

    /* compiled from: BrvahAsyncDiffer.kt */
    /* loaded from: classes.dex */
    private static final class MainThreadExecutor implements Executor {
        @NotNull

        /* renamed from: a */
        public final Handler f12470a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NotNull Runnable command) {
            Intrinsics.m3921d(command, "command");
            this.f12470a.post(command);
        }
    }

    public BrvahAsyncDiffer(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull BrvahAsyncDifferConfig<T> config) {
        Intrinsics.m3921d(adapter, "adapter");
        Intrinsics.m3921d(config, "config");
        this.f12468f = adapter;
        this.f12469g = config;
        this.f12463a = new BrvahListUpdateCallback(this.f12468f);
        Executor b = this.f12469g.m31891b();
        this.f12464b = b == null ? this.f12465c : b;
        this.f12466d = new CopyOnWriteArrayList();
    }

    /* renamed from: a */
    public final void m31901a(List<T> list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List<? extends T> j = this.f12468f.m31952j();
        this.f12468f.m31985a((List) list);
        diffResult.m37856a(this.f12463a);
        m31900a(j, runnable);
    }

    /* renamed from: a */
    public final void m31900a(List<? extends T> list, Runnable runnable) {
        for (ListChangeListener<T> listChangeListener : this.f12466d) {
            listChangeListener.m31885a(list, this.f12468f.m31952j());
        }
        if (runnable != null) {
            runnable.run();
        }
    }
}
