package com.chad.library.adapter.base.x;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.i;
import androidx.recyclerview.widget.t;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.c0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahAsyncDiffer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001/B%\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u0013J(\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J \u0010(\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0013\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000eJ\u0014\u0010-\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ$\u0010.\u001a\u00020\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0007R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", ExifInterface.d5, "Lcom/chad/library/adapter/base/diff/DifferImp;", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "config", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;)V", "mListeners", "", "Lcom/chad/library/adapter/base/diff/ListChangeListener;", "mMainThreadExecutor", "Ljava/util/concurrent/Executor;", "mMaxScheduledGeneration", "", "mUpdateCallback", "Landroidx/recyclerview/widget/ListUpdateCallback;", "sMainThreadExecutor", "addData", "", "data", "(Ljava/lang/Object;)V", FirebaseAnalytics.b.Y, "(ILjava/lang/Object;)V", "addList", "list", "", "addListListener", c0.a.f5970a, "changeData", "newData", "payload", "(ILjava/lang/Object;Ljava/lang/Object;)V", "clearAllListListener", "latchList", "newList", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "commitCallback", "Ljava/lang/Runnable;", "onCurrentListChanged", "previousList", "remove", "t", "removeAt", "removeListListener", "submitList", "MainThreadExecutor", "com.github.CymChad.brvah"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class a<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final t f4304a;

    /* renamed from: b  reason: collision with root package name */
    private Executor f4305b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f4306c = new ExecutorC0169a();

    /* renamed from: d  reason: collision with root package name */
    private final List<e<T>> f4307d;
    private int e;
    private final BaseQuickAdapter<T, ?> f;
    private final com.chad.library.adapter.base.x.b<T> g;

    /* compiled from: BrvahAsyncDiffer.kt */
    /* renamed from: com.chad.library.adapter.base.x.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class ExecutorC0169a implements Executor {
        @NotNull
        private final Handler o0 = new Handler(Looper.getMainLooper());

        @NotNull
        public final Handler a() {
            return this.o0;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NotNull Runnable command) {
            Intrinsics.checkParameterIsNotNull(command, "command");
            this.o0.post(command);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BrvahAsyncDiffer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", ExifInterface.d5, "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class b implements Runnable {
        final /* synthetic */ List p0;
        final /* synthetic */ List q0;
        final /* synthetic */ int r0;
        final /* synthetic */ Runnable s0;

        /* compiled from: BrvahAsyncDiffer.kt */
        /* renamed from: com.chad.library.adapter.base.x.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class RunnableC0170a implements Runnable {
            final /* synthetic */ i.e p0;

            RunnableC0170a(i.e eVar) {
                this.p0 = eVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = a.this.e;
                b bVar = b.this;
                if (i == bVar.r0) {
                    a.this.a(bVar.q0, this.p0, bVar.s0);
                }
            }
        }

        /* compiled from: BrvahAsyncDiffer.kt */
        /* renamed from: com.chad.library.adapter.base.x.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0171b extends i.b {
            C0171b() {
            }

            @Override // androidx.recyclerview.widget.i.b
            public int a() {
                return b.this.q0.size();
            }

            @Override // androidx.recyclerview.widget.i.b
            public int b() {
                return b.this.p0.size();
            }

            @Override // androidx.recyclerview.widget.i.b
            @Nullable
            public Object c(int i, int i2) {
                Object obj = b.this.p0.get(i);
                Object obj2 = b.this.q0.get(i2);
                if (obj != null && obj2 != null) {
                    return a.this.g.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.i.b
            public boolean a(int i, int i2) {
                Object obj = b.this.p0.get(i);
                Object obj2 = b.this.q0.get(i2);
                if (obj != null && obj2 != null) {
                    return a.this.g.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.i.b
            public boolean b(int i, int i2) {
                Object obj = b.this.p0.get(i);
                Object obj2 = b.this.q0.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return a.this.g.b().b(obj, obj2);
            }
        }

        b(List list, List list2, int i, Runnable runnable) {
            this.p0 = list;
            this.q0 = list2;
            this.r0 = i;
            this.s0 = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.e a2 = i.a(new C0171b());
            Intrinsics.checkExpressionValueIsNotNull(a2, "DiffUtil.calculateDiff(o…         }\n            })");
            a.this.f4305b.execute(new RunnableC0170a(a2));
        }
    }

    public a(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull com.chad.library.adapter.base.x.b<T> config) {
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.f = adapter;
        this.g = config;
        this.f4304a = new c(this.f);
        Executor c2 = this.g.c();
        this.f4305b = c2 == null ? this.f4306c : c2;
        this.f4307d = new CopyOnWriteArrayList();
    }

    @JvmOverloads
    public final void b(@Nullable List<T> list) {
        a(this, list, null, 2, null);
    }

    public final void b(T t) {
        List<? extends T> data = this.f.getData();
        int indexOf = this.f.getData().indexOf(t);
        if (indexOf != -1) {
            this.f.getData().remove(indexOf);
            this.f4304a.c(indexOf, 1);
            b(data, null);
        }
    }

    public final void a(int i, T t) {
        List<? extends T> data = this.f.getData();
        this.f.getData().add(i, t);
        this.f4304a.b(i, 1);
        b(data, null);
    }

    private final void b(List<? extends T> list, Runnable runnable) {
        for (e<T> eVar : this.f4307d) {
            eVar.a(list, this.f.getData());
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void a(T t) {
        List<? extends T> data = this.f.getData();
        this.f.getData().add(t);
        this.f4304a.b(data.size(), 1);
        b(data, null);
    }

    public final void b(@NotNull e<T> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f4307d.remove(listener);
    }

    public final void a(@Nullable List<? extends T> list) {
        if (list != null) {
            List<? extends T> data = this.f.getData();
            this.f.getData().addAll(list);
            this.f4304a.b(data.size(), list.size());
            b(data, null);
        }
    }

    public final void a(int i, T t, @Nullable T t2) {
        List<? extends T> data = this.f.getData();
        this.f.getData().set(i, t);
        this.f4304a.a(i, 1, t2);
        b(data, null);
    }

    public final void a(int i) {
        List<? extends T> data = this.f.getData();
        this.f.getData().remove(i);
        this.f4304a.c(i, 1);
        b(data, null);
    }

    public static /* synthetic */ void a(a aVar, List list, Runnable runnable, int i, Object obj) {
        if ((i & 2) != 0) {
            runnable = null;
        }
        aVar.a(list, runnable);
    }

    @JvmOverloads
    public final void a(@Nullable List<T> list, @Nullable Runnable runnable) {
        this.e++;
        int i = this.e;
        if (list != this.f.getData()) {
            List<? extends T> data = this.f.getData();
            if (list == null) {
                int size = this.f.getData().size();
                this.f.a((List) new ArrayList());
                this.f4304a.c(0, size);
                b(data, runnable);
            } else if (this.f.getData().isEmpty()) {
                this.f.a((List) list);
                this.f4304a.b(0, list.size());
                b(data, runnable);
            } else {
                this.g.a().execute(new b(data, list, i, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<T> list, i.e eVar, Runnable runnable) {
        List<? extends T> data = this.f.getData();
        this.f.a((List) list);
        eVar.a(this.f4304a);
        b(data, runnable);
    }

    @Override // com.chad.library.adapter.base.x.d
    public void a(@NotNull e<T> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f4307d.add(listener);
    }

    public final void a() {
        this.f4307d.clear();
    }
}
