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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
public class AsyncListDiffer<T> {

    /* renamed from: e */
    private static final Executor f7710e = new ExecutorC0996b();

    /* renamed from: a */
    final AsyncDifferConfig<T> f7711a;

    /* renamed from: b */
    Executor f7712b;

    /* renamed from: c */
    int f7713c;

    /* renamed from: d */
    private final ListUpdateCallback f7714d;

    /* renamed from: f */
    private final List<AbstractC0995a<T>> f7715f;
    @Nullable

    /* renamed from: g */
    private List<T> f7716g;
    @NonNull

    /* renamed from: h */
    private List<T> f7717h;

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0995a<T> {
        /* renamed from: a */
        void mo36091a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$b */
    /* loaded from: classes.dex */
    private static class ExecutorC0996b implements Executor {

        /* renamed from: a */
        final Handler f7726a = new Handler(Looper.getMainLooper());

        ExecutorC0996b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f7726a.post(runnable);
        }
    }

    public AsyncListDiffer(@NonNull RecyclerView.Adapter adapter, @NonNull DiffUtil.AbstractC1018e<T> eVar) {
        this(new AdapterListUpdateCallback(adapter), new AsyncDifferConfig.C0991a(eVar).m36335a());
    }

    public AsyncListDiffer(@NonNull ListUpdateCallback tVar, @NonNull AsyncDifferConfig<T> cVar) {
        this.f7715f = new CopyOnWriteArrayList();
        this.f7717h = Collections.emptyList();
        this.f7714d = tVar;
        this.f7711a = cVar;
        if (cVar.m36338a() != null) {
            this.f7712b = cVar.m36338a();
        } else {
            this.f7712b = f7710e;
        }
    }

    @NonNull
    /* renamed from: a */
    public List<T> m36332a() {
        return this.f7717h;
    }

    /* renamed from: a */
    public void m36330a(@Nullable List<T> list) {
        m36328a(list, null);
    }

    /* renamed from: a */
    public void m36328a(@Nullable final List<T> list, @Nullable final Runnable runnable) {
        final int i = this.f7713c + 1;
        this.f7713c = i;
        final List<T> list2 = this.f7716g;
        if (list != list2) {
            List<T> list3 = this.f7717h;
            if (list == null) {
                int size = list2.size();
                this.f7716g = null;
                this.f7717h = Collections.emptyList();
                this.f7714d.mo27024b(0, size);
                m36326b(list3, runnable);
            } else if (list2 == null) {
                this.f7716g = list;
                this.f7717h = Collections.unmodifiableList(list);
                this.f7714d.mo27026a(0, list.size());
                m36326b(list3, runnable);
            } else {
                this.f7711a.m36337b().execute(new Runnable() { // from class: androidx.recyclerview.widget.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        final DiffUtil.C1017d a = DiffUtil.m36241a(new DiffUtil.AbstractC1014a() { // from class: androidx.recyclerview.widget.d.1.1
                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
                            /* renamed from: a */
                            public int mo12262a() {
                                return list2.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
                            /* renamed from: b */
                            public int mo12259b() {
                                return list.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
                            /* renamed from: a */
                            public boolean mo12261a(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj == null || obj2 == null) {
                                    return obj == null && obj2 == null;
                                }
                                return AsyncListDiffer.this.f7711a.m36336c().mo27161a(obj, obj2);
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
                            /* renamed from: b */
                            public boolean mo12258b(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj != null && obj2 != null) {
                                    return AsyncListDiffer.this.f7711a.m36336c().mo27160b(obj, obj2);
                                }
                                if (obj == null && obj2 == null) {
                                    return true;
                                }
                                throw new AssertionError();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
                            @Nullable
                            /* renamed from: c */
                            public Object mo12255c(int i2, int i3) {
                                Object obj = list2.get(i2);
                                Object obj2 = list.get(i3);
                                if (obj != null && obj2 != null) {
                                    return AsyncListDiffer.this.f7711a.m36336c().mo27159c(obj, obj2);
                                }
                                throw new AssertionError();
                            }
                        });
                        AsyncListDiffer.this.f7712b.execute(new Runnable() { // from class: androidx.recyclerview.widget.d.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AsyncListDiffer.this.f7713c == i) {
                                    AsyncListDiffer.this.m36329a(list, a, runnable);
                                }
                            }
                        });
                    }
                });
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    void m36329a(@NonNull List<T> list, @NonNull DiffUtil.C1017d dVar, @Nullable Runnable runnable) {
        List<T> list2 = this.f7717h;
        this.f7716g = list;
        this.f7717h = Collections.unmodifiableList(list);
        dVar.m36226a(this.f7714d);
        m36326b(list2, runnable);
    }

    /* renamed from: b */
    private void m36326b(@NonNull List<T> list, @Nullable Runnable runnable) {
        for (AbstractC0995a<T> aVar : this.f7715f) {
            aVar.mo36091a(list, this.f7717h);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public void m36331a(@NonNull AbstractC0995a<T> aVar) {
        this.f7715f.add(aVar);
    }

    /* renamed from: b */
    public void m36327b(@NonNull AbstractC0995a<T> aVar) {
        this.f7715f.remove(aVar);
    }
}
