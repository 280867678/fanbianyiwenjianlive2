package com.chad.library.adapter.base.diff;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.C3158ac;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001/B%\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u0013J(\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J \u0010(\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0013\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000eJ\u0014\u0010-\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ$\u0010.\u001a\u00020\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0007R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, m3940d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", ExifInterface.f6164ex, "Lcom/chad/library/adapter/base/diff/DifferImp;", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "config", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;)V", "mListeners", "", "Lcom/chad/library/adapter/base/diff/ListChangeListener;", "mMainThreadExecutor", "Ljava/util/concurrent/Executor;", "mMaxScheduledGeneration", "", "mUpdateCallback", "Landroidx/recyclerview/widget/ListUpdateCallback;", "sMainThreadExecutor", "addData", "", "data", "(Ljava/lang/Object;)V", FirebaseAnalytics.C4375b.f24937Y, "(ILjava/lang/Object;)V", "addList", "list", "", "addListListener", C3158ac.AbstractC3159a.f21455a, "changeData", "newData", "payload", "(ILjava/lang/Object;Ljava/lang/Object;)V", "clearAllListListener", "latchList", "newList", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "commitCallback", "Ljava/lang/Runnable;", "onCurrentListChanged", "previousList", "remove", "t", "removeAt", "removeListListener", "submitList", "MainThreadExecutor", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.d.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public final class BrvahAsyncDiffer<T> implements DifferImp<T> {

    /* renamed from: a */
    private final ListUpdateCallback f14463a;

    /* renamed from: b */
    private Executor f14464b;

    /* renamed from: c */
    private final Executor f14465c = new ExecutorC2308a();

    /* renamed from: d */
    private final List<ListChangeListener<T>> f14466d;

    /* renamed from: e */
    private int f14467e;

    /* renamed from: f */
    private final BaseQuickAdapter<T, ?> f14468f;

    /* renamed from: g */
    private final BrvahAsyncDifferConfig<T> f14469g;

    @JvmOverloads
    /* renamed from: b */
    public final void m27036b(@Nullable List<T> list) {
        m27045a(this, list, null, 2, null);
    }

    public BrvahAsyncDiffer(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull BrvahAsyncDifferConfig<T> config) {
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.f14468f = adapter;
        this.f14469g = config;
        this.f14463a = new BrvahListUpdateCallback(this.f14468f);
        Executor a = this.f14469g.m27032a();
        this.f14464b = a == null ? this.f14465c : a;
        this.f14466d = new CopyOnWriteArrayList();
    }

    /* compiled from: BrvahAsyncDiffer.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, m3940d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer$MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "execute", "", "command", "Ljava/lang/Runnable;", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.d.a$a */
    /* loaded from: classes.dex */
    private static final class ExecutorC2308a implements Executor {
        @NotNull

        /* renamed from: a */
        private final Handler f14470a = new Handler(Looper.getMainLooper());

        @NotNull
        /* renamed from: a */
        public final Handler m27033a() {
            return this.f14470a;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NotNull Runnable command) {
            Intrinsics.checkParameterIsNotNull(command, "command");
            this.f14470a.post(command);
        }
    }

    /* renamed from: a */
    public final void m27050a(int i, T t) {
        List<? extends T> b = this.f14468f.m27247b();
        this.f14468f.m27247b().add(i, t);
        this.f14463a.mo27026a(i, 1);
        m27035b(b, null);
    }

    /* renamed from: a */
    public final void m27043a(T t) {
        List<? extends T> b = this.f14468f.m27247b();
        this.f14468f.m27247b().add(t);
        this.f14463a.mo27026a(b.size(), 1);
        m27035b(b, null);
    }

    /* renamed from: a */
    public final void m27042a(@Nullable List<? extends T> list) {
        if (list != null) {
            List<? extends T> b = this.f14468f.m27247b();
            this.f14468f.m27247b().addAll(list);
            this.f14463a.mo27026a(b.size(), list.size());
            m27035b(b, null);
        }
    }

    /* renamed from: a */
    public final void m27049a(int i, T t, @Nullable T t2) {
        List<? extends T> b = this.f14468f.m27247b();
        this.f14468f.m27247b().set(i, t);
        this.f14463a.mo27025a(i, 1, t2);
        m27035b(b, null);
    }

    /* renamed from: a */
    public final void m27051a(int i) {
        List<? extends T> b = this.f14468f.m27247b();
        this.f14468f.m27247b().remove(i);
        this.f14463a.mo27024b(i, 1);
        m27035b(b, null);
    }

    /* renamed from: b */
    public final void m27037b(T t) {
        List<? extends T> b = this.f14468f.m27247b();
        int indexOf = this.f14468f.m27247b().indexOf(t);
        if (indexOf != -1) {
            this.f14468f.m27247b().remove(indexOf);
            this.f14463a.mo27024b(indexOf, 1);
            m27035b(b, null);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m27045a(BrvahAsyncDiffer aVar, List list, Runnable runnable, int i, Object obj) {
        if ((i & 2) != 0) {
            runnable = null;
        }
        aVar.m27040a(list, runnable);
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m27040a(@Nullable List<T> list, @Nullable Runnable runnable) {
        this.f14467e++;
        int i = this.f14467e;
        if (list != this.f14468f.m27247b()) {
            List<? extends T> b = this.f14468f.m27247b();
            if (list == null) {
                int size = this.f14468f.m27247b().size();
                this.f14468f.m27226c((List) new ArrayList());
                this.f14463a.mo27024b(0, size);
                m27035b(b, runnable);
            } else if (this.f14468f.m27247b().isEmpty()) {
                this.f14468f.m27226c((List) list);
                this.f14463a.mo27026a(0, list.size());
                m27035b(b, runnable);
            } else {
                this.f14469g.m27031b().execute(new RunnableC2309b(b, list, i, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BrvahAsyncDiffer.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "run"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.d.a$b */
    /* loaded from: classes.dex */
    public static final class RunnableC2309b implements Runnable {

        /* renamed from: b */
        final /* synthetic */ List f14472b;

        /* renamed from: c */
        final /* synthetic */ List f14473c;

        /* renamed from: d */
        final /* synthetic */ int f14474d;

        /* renamed from: e */
        final /* synthetic */ Runnable f14475e;

        RunnableC2309b(List list, List list2, int i, Runnable runnable) {
            this.f14472b = list;
            this.f14473c = list2;
            this.f14474d = i;
            this.f14475e = runnable;
        }

        /* compiled from: BrvahAsyncDiffer.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/chad/library/adapter/base/diff/BrvahAsyncDiffer$submitList$1$result$1", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "areContentsTheSame", "", "oldItemPosition", "", "newItemPosition", "areItemsTheSame", "getChangePayload", "", "getNewListSize", "getOldListSize", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
        /* renamed from: com.chad.library.adapter.base.d.a$b$a */
        /* loaded from: classes.dex */
        public static final class C2311a extends DiffUtil.AbstractC1014a {
            C2311a() {
            }

            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
            /* renamed from: a */
            public int mo12262a() {
                return RunnableC2309b.this.f14472b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
            /* renamed from: b */
            public int mo12259b() {
                return RunnableC2309b.this.f14473c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
            /* renamed from: a */
            public boolean mo12261a(int i, int i2) {
                Object obj = RunnableC2309b.this.f14472b.get(i);
                Object obj2 = RunnableC2309b.this.f14473c.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return BrvahAsyncDiffer.this.f14469g.m27030c().mo27161a(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
            /* renamed from: b */
            public boolean mo12258b(int i, int i2) {
                Object obj = RunnableC2309b.this.f14472b.get(i);
                Object obj2 = RunnableC2309b.this.f14473c.get(i2);
                if (obj != null && obj2 != null) {
                    return BrvahAsyncDiffer.this.f14469g.m27030c().mo27160b(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
            @Nullable
            /* renamed from: c */
            public Object mo12255c(int i, int i2) {
                Object obj = RunnableC2309b.this.f14472b.get(i);
                Object obj2 = RunnableC2309b.this.f14473c.get(i2);
                if (obj != null && obj2 != null) {
                    return BrvahAsyncDiffer.this.f14469g.m27030c().mo27159c(obj, obj2);
                }
                throw new AssertionError();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            final DiffUtil.C1017d a = DiffUtil.m36241a(new C2311a());
            Intrinsics.checkExpressionValueIsNotNull(a, "DiffUtil.calculateDiff(o…         }\n            })");
            BrvahAsyncDiffer.this.f14464b.execute(new Runnable() { // from class: com.chad.library.adapter.base.d.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (BrvahAsyncDiffer.this.f14467e == RunnableC2309b.this.f14474d) {
                        BrvahAsyncDiffer.this.m27041a(RunnableC2309b.this.f14473c, a, RunnableC2309b.this.f14475e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m27041a(List<T> list, DiffUtil.C1017d dVar, Runnable runnable) {
        List<? extends T> b = this.f14468f.m27247b();
        this.f14468f.m27226c((List) list);
        dVar.m36226a(this.f14463a);
        m27035b(b, runnable);
    }

    /* renamed from: b */
    private final void m27035b(List<? extends T> list, Runnable runnable) {
        for (ListChangeListener<T> eVar : this.f14466d) {
            eVar.m27021a(list, this.f14468f.m27247b());
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.chad.library.adapter.base.p162d.DifferImp
    /* renamed from: a */
    public void mo27022a(@NotNull ListChangeListener<T> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f14466d.add(listener);
    }

    /* renamed from: b */
    public final void m27038b(@NotNull ListChangeListener<T> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f14466d.remove(listener);
    }

    /* renamed from: a */
    public final void m27052a() {
        this.f14466d.clear();
    }
}
