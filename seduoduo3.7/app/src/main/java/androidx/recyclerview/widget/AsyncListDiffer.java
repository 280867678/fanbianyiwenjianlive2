package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class AsyncListDiffer<T> {

    /* renamed from: a */
    public static final Executor f4944a = new MainThreadExecutor();

    /* renamed from: b */
    public final ListUpdateCallback f4945b;

    /* renamed from: c */
    public final AsyncDifferConfig<T> f4946c;

    /* renamed from: d */
    public Executor f4947d;

    /* renamed from: e */
    public final List<ListListener<T>> f4948e;
    @Nullable

    /* renamed from: f */
    public List<T> f4949f;
    @NonNull

    /* renamed from: g */
    public List<T> f4950g;

    /* renamed from: h */
    public int f4951h;

    /* renamed from: androidx.recyclerview.widget.AsyncListDiffer$1 */
    /* loaded from: classes.dex */
    public class RunnableC05271 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f4952a;

        /* renamed from: b */
        public final /* synthetic */ List f4953b;

        /* renamed from: c */
        public final /* synthetic */ int f4954c;

        /* renamed from: d */
        public final /* synthetic */ Runnable f4955d;
        public final /* synthetic */ AsyncListDiffer this$0;

        @Override // java.lang.Runnable
        public void run() {
            final DiffUtil.DiffResult a = DiffUtil.m37863a(new DiffUtil.Callback() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.1
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* renamed from: a */
                public int mo31897a() {
                    return RunnableC05271.this.f4953b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* renamed from: b */
                public int mo31895b() {
                    return RunnableC05271.this.f4952a.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                @Nullable
                /* renamed from: c */
                public Object mo31893c(int i, int i2) {
                    Object obj = RunnableC05271.this.f4952a.get(i);
                    Object obj2 = RunnableC05271.this.f4953b.get(i2);
                    if (obj != null && obj2 != null) {
                        return RunnableC05271.this.this$0.f4946c.m37924a().mo32017c(obj, obj2);
                    }
                    throw new AssertionError();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* renamed from: a */
                public boolean mo31896a(int i, int i2) {
                    Object obj = RunnableC05271.this.f4952a.get(i);
                    Object obj2 = RunnableC05271.this.f4953b.get(i2);
                    if (obj != null && obj2 != null) {
                        return RunnableC05271.this.this$0.f4946c.m37924a().mo32019a(obj, obj2);
                    }
                    if (obj == null && obj2 == null) {
                        return true;
                    }
                    throw new AssertionError();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* renamed from: b */
                public boolean mo31894b(int i, int i2) {
                    Object obj = RunnableC05271.this.f4952a.get(i);
                    Object obj2 = RunnableC05271.this.f4953b.get(i2);
                    if (obj == null || obj2 == null) {
                        return obj == null && obj2 == null;
                    }
                    return RunnableC05271.this.this$0.f4946c.m37924a().mo32018b(obj, obj2);
                }
            });
            this.this$0.f4947d.execute(new Runnable() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.2
                @Override // java.lang.Runnable
                public void run() {
                    RunnableC05271 r0 = RunnableC05271.this;
                    AsyncListDiffer asyncListDiffer = r0.this$0;
                    if (asyncListDiffer.f4951h == r0.f4954c) {
                        asyncListDiffer.m37922a(r0.f4953b, a, r0.f4955d);
                    }
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public interface ListListener<T> {
        /* renamed from: a */
        void mo37637a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* loaded from: classes.dex */
    private static class MainThreadExecutor implements Executor {

        /* renamed from: a */
        public final Handler f4957a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f4957a.post(runnable);
        }
    }

    @NonNull
    /* renamed from: a */
    public List<T> m37923a() {
        return this.f4950g;
    }

    /* renamed from: a */
    public void m37922a(@NonNull List<T> list, @NonNull DiffUtil.DiffResult diffResult, @Nullable Runnable runnable) {
        List<T> list2 = this.f4950g;
        this.f4949f = list;
        this.f4950g = Collections.unmodifiableList(list);
        diffResult.m37856a(this.f4945b);
        m37921a(list2, runnable);
    }

    /* renamed from: a */
    public final void m37921a(@NonNull List<T> list, @Nullable Runnable runnable) {
        for (ListListener<T> listListener : this.f4948e) {
            listListener.mo37637a(list, this.f4950g);
        }
        if (runnable != null) {
            runnable.run();
        }
    }
}
