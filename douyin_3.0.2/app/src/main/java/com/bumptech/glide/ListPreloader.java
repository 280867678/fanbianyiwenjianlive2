package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p148a.SizeReadyCallback;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1996l;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {

    /* renamed from: a */
    private final int f11310a;

    /* renamed from: b */
    private final C1751d f11311b;

    /* renamed from: c */
    private final RequestManager f11312c;

    /* renamed from: d */
    private final AbstractC1748a<T> f11313d;

    /* renamed from: e */
    private final AbstractC1749b<T> f11314e;

    /* renamed from: f */
    private int f11315f;

    /* renamed from: g */
    private int f11316g;

    /* renamed from: i */
    private int f11318i;

    /* renamed from: h */
    private int f11317h = -1;

    /* renamed from: j */
    private boolean f11319j = true;

    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC1748a<U> {
        @Nullable
        /* renamed from: a */
        RequestBuilder<?> m25424a(@NonNull U u);

        @NonNull
        /* renamed from: a */
        List<U> m25425a(int i);
    }

    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC1749b<T> {
        @Nullable
        /* renamed from: a */
        int[] mo24159a(@NonNull T t, int i, int i2);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    public ListPreloader(@NonNull RequestManager iVar, @NonNull AbstractC1748a<T> aVar, @NonNull AbstractC1749b<T> bVar, int i) {
        this.f11312c = iVar;
        this.f11313d = aVar;
        this.f11314e = bVar;
        this.f11310a = i;
        this.f11311b = new C1751d(i + 1);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.f11318i = i3;
        int i4 = this.f11317h;
        if (i > i4) {
            m25428a(i2 + i, true);
        } else if (i < i4) {
            m25428a(i, false);
        }
        this.f11317h = i;
    }

    /* renamed from: a */
    private void m25428a(int i, boolean z) {
        if (this.f11319j != z) {
            this.f11319j = z;
            m25430a();
        }
        m25429a(i, (z ? this.f11310a : -this.f11310a) + i);
    }

    /* renamed from: a */
    private void m25429a(int i, int i2) {
        int i3;
        int i4;
        if (i < i2) {
            i3 = Math.max(this.f11315f, i);
            i4 = i2;
        } else {
            i4 = Math.min(this.f11316g, i);
            i3 = i2;
        }
        int min = Math.min(this.f11318i, i4);
        int min2 = Math.min(this.f11318i, Math.max(0, i3));
        if (i < i2) {
            for (int i5 = min2; i5 < min; i5++) {
                m25426a((List) this.f11313d.m25425a(i5), i5, true);
            }
        } else {
            for (int i6 = min - 1; i6 >= min2; i6--) {
                m25426a((List) this.f11313d.m25425a(i6), i6, false);
            }
        }
        this.f11316g = min2;
        this.f11315f = min;
    }

    /* renamed from: a */
    private void m25426a(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                m25427a((ListPreloader<T>) list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            m25427a((ListPreloader<T>) list.get(i3), i, i3);
        }
    }

    /* renamed from: a */
    private void m25427a(@Nullable T t, int i, int i2) {
        int[] a;
        RequestBuilder<?> a2;
        if (t != null && (a = this.f11314e.mo24159a(t, i, i2)) != null && (a2 = this.f11313d.m25424a((AbstractC1748a<T>) t)) != null) {
            a2.m25365a((RequestBuilder<?>) this.f11311b.m25423a(a[0], a[1]));
        }
    }

    /* renamed from: a */
    private void m25430a() {
        for (int i = 0; i < this.f11311b.f11323a.size(); i++) {
            this.f11312c.m25346a((Target<?>) this.f11311b.m25423a(0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$d */
    /* loaded from: classes.dex */
    public static final class C1751d {

        /* renamed from: a */
        final Queue<C1750c> f11323a;

        C1751d(int i) {
            this.f11323a = C1996l.m24181a(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f11323a.offer(new C1750c());
            }
        }

        /* renamed from: a */
        public C1750c m25423a(int i, int i2) {
            C1750c poll = this.f11323a.poll();
            this.f11323a.offer(poll);
            poll.f11321b = i;
            poll.f11320a = i2;
            return poll;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$c */
    /* loaded from: classes.dex */
    public static final class C1750c implements Target<Object> {

        /* renamed from: a */
        int f11320a;

        /* renamed from: b */
        int f11321b;
        @Nullable

        /* renamed from: d */
        private Request f11322d;

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo24329a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo7619a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: b */
        public void mo24325b() {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: b */
        public void mo24158b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: b */
        public void mo24324b(@NonNull SizeReadyCallback oVar) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: c */
        public void mo24323c() {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: c */
        public void mo24322c(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: d */
        public void mo24321d() {
        }

        C1750c() {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo24328a(@NonNull SizeReadyCallback oVar) {
            oVar.mo24161a(this.f11321b, this.f11320a);
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo24327a(@Nullable Request dVar) {
            this.f11322d = dVar;
        }

        @Override // com.bumptech.glide.request.p148a.Target
        @Nullable
        /* renamed from: a */
        public Request mo24330a() {
            return this.f11322d;
        }
    }
}
