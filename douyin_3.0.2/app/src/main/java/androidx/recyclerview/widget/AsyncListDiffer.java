package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
public class AsyncListDiffer<T> {

    /* renamed from: e */
    private static final Executor f6428e = new ExecutorC0855a();

    /* renamed from: a */
    final AsyncDifferConfig<T> f6429a;

    /* renamed from: b */
    final Executor f6430b;

    /* renamed from: c */
    int f6431c;

    /* renamed from: d */
    private final ListUpdateCallback f6432d;
    @Nullable

    /* renamed from: f */
    private List<T> f6433f;
    @NonNull

    /* renamed from: g */
    private List<T> f6434g;

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$a */
    /* loaded from: classes.dex */
    private static class ExecutorC0855a implements Executor {

        /* renamed from: a */
        final Handler f6442a = new Handler(Looper.getMainLooper());

        ExecutorC0855a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f6442a.post(runnable);
        }
    }

    public AsyncListDiffer(@NonNull RecyclerView.AbstractC0805a aVar, @NonNull DiffUtil.AbstractC0875c<T> cVar) {
        this(new AdapterListUpdateCallback(aVar), new AsyncDifferConfig.C0851a(cVar).m32270a());
    }

    public AsyncListDiffer(@NonNull ListUpdateCallback tVar, @NonNull AsyncDifferConfig<T> cVar) {
        this.f6434g = Collections.emptyList();
        this.f6432d = tVar;
        this.f6429a = cVar;
        if (cVar.m32273a() != null) {
            this.f6430b = cVar.m32273a();
        } else {
            this.f6430b = f6428e;
        }
    }

    @NonNull
    /* renamed from: a */
    public List<T> m32267a() {
        return this.f6434g;
    }

    /* renamed from: a */
    public void m32266a(@Nullable final List<T> list) {
        final int i = this.f6431c + 1;
        this.f6431c = i;
        final List<T> list2 = this.f6433f;
        if (list != list2) {
            if (list == null) {
                int size = list2.size();
                this.f6433f = null;
                this.f6434g = Collections.emptyList();
                this.f6432d.mo32015b(0, size);
            } else if (list2 == null) {
                this.f6433f = list;
                this.f6434g = Collections.unmodifiableList(list);
                this.f6432d.mo32017a(0, list.size());
            } else {
                this.f6429a.m32272b().execute(new Runnable() { // from class: androidx.recyclerview.widget.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        final DiffUtil.C0874b a = DiffUtil.m32180a(new DiffUtil.AbstractC0873a() { // from class: androidx.recyclerview.widget.d.1.1
                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
                            /* renamed from: a */
                            public int mo9839a() {
                                return list2.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
                            /* renamed from: b */
                            public int mo9836b() {
                                return list.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
                            /* renamed from: a */
                            public boolean mo9838a(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj == null || obj2 == null) {
                                    return obj == null && obj2 == null;
                                }
                                return AsyncListDiffer.this.f6429a.m32271c().m32163a(obj, obj2);
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
                            /* renamed from: b */
                            public boolean mo9835b(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj != null && obj2 != null) {
                                    return AsyncListDiffer.this.f6429a.m32271c().m32162b(obj, obj2);
                                }
                                if (obj == null && obj2 == null) {
                                    return true;
                                }
                                throw new AssertionError();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
                            @Nullable
                            /* renamed from: c */
                            public Object mo9832c(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj != null && obj2 != null) {
                                    return AsyncListDiffer.this.f6429a.m32271c().m32161c(obj, obj2);
                                }
                                throw new AssertionError();
                            }
                        });
                        AsyncListDiffer.this.f6430b.execute(new Runnable() { // from class: androidx.recyclerview.widget.d.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AsyncListDiffer.this.f6431c == i) {
                                    AsyncListDiffer.this.m32265a(list, a);
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    /* renamed from: a */
    void m32265a(@NonNull List<T> list, @NonNull DiffUtil.C0874b bVar) {
        this.f6433f = list;
        this.f6434g = Collections.unmodifiableList(list);
        bVar.m32171a(this.f6432d);
    }
}
