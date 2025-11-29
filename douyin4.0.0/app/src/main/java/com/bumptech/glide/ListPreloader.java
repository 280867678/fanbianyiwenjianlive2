package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p155a.SizeReadyCallback;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2281l;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {

    /* renamed from: a */
    private final int f13054a;

    /* renamed from: b */
    private final C2035d f13055b;

    /* renamed from: c */
    private final RequestManager f13056c;

    /* renamed from: d */
    private final AbstractC2032a<T> f13057d;

    /* renamed from: e */
    private final AbstractC2033b<T> f13058e;

    /* renamed from: f */
    private int f13059f;

    /* renamed from: g */
    private int f13060g;

    /* renamed from: i */
    private int f13062i;

    /* renamed from: h */
    private int f13061h = -1;

    /* renamed from: j */
    private boolean f13063j = true;

    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2032a<U> {
        @Nullable
        /* renamed from: a */
        RequestBuilder<?> m28557a(@NonNull U u);

        @NonNull
        /* renamed from: a */
        List<U> m28558a(int i);
    }

    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC2033b<T> {
        @Nullable
        /* renamed from: a */
        int[] mo27292a(@NonNull T t, int i, int i2);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    public ListPreloader(@NonNull RequestManager iVar, @NonNull AbstractC2032a<T> aVar, @NonNull AbstractC2033b<T> bVar, int i) {
        this.f13056c = iVar;
        this.f13057d = aVar;
        this.f13058e = bVar;
        this.f13054a = i;
        this.f13055b = new C2035d(i + 1);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.f13062i = i3;
        int i4 = this.f13061h;
        if (i > i4) {
            m28561a(i2 + i, true);
        } else if (i < i4) {
            m28561a(i, false);
        }
        this.f13061h = i;
    }

    /* renamed from: a */
    private void m28561a(int i, boolean z) {
        if (this.f13063j != z) {
            this.f13063j = z;
            m28563a();
        }
        m28562a(i, (z ? this.f13054a : -this.f13054a) + i);
    }

    /* renamed from: a */
    private void m28562a(int i, int i2) {
        int i3;
        int i4;
        if (i < i2) {
            i3 = Math.max(this.f13059f, i);
            i4 = i2;
        } else {
            i4 = Math.min(this.f13060g, i);
            i3 = i2;
        }
        int min = Math.min(this.f13062i, i4);
        int min2 = Math.min(this.f13062i, Math.max(0, i3));
        if (i < i2) {
            for (int i5 = min2; i5 < min; i5++) {
                m28559a((List) this.f13057d.m28558a(i5), i5, true);
            }
        } else {
            for (int i6 = min - 1; i6 >= min2; i6--) {
                m28559a((List) this.f13057d.m28558a(i6), i6, false);
            }
        }
        this.f13060g = min2;
        this.f13059f = min;
    }

    /* renamed from: a */
    private void m28559a(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                m28560a((ListPreloader<T>) list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            m28560a((ListPreloader<T>) list.get(i3), i, i3);
        }
    }

    /* renamed from: a */
    private void m28560a(@Nullable T t, int i, int i2) {
        int[] a;
        RequestBuilder<?> a2;
        if (t != null && (a = this.f13058e.mo27292a(t, i, i2)) != null && (a2 = this.f13057d.m28557a((AbstractC2032a<T>) t)) != null) {
            a2.m28498a((RequestBuilder<?>) this.f13055b.m28556a(a[0], a[1]));
        }
    }

    /* renamed from: a */
    private void m28563a() {
        for (int i = 0; i < this.f13055b.f13067a.size(); i++) {
            this.f13056c.m28479a((Target<?>) this.f13055b.m28556a(0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$d */
    /* loaded from: classes.dex */
    public static final class C2035d {

        /* renamed from: a */
        final Queue<C2034c> f13067a;

        C2035d(int i) {
            this.f13067a = C2281l.m27314a(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f13067a.offer(new C2034c());
            }
        }

        /* renamed from: a */
        public C2034c m28556a(int i, int i2) {
            C2034c poll = this.f13067a.poll();
            this.f13067a.offer(poll);
            poll.f13065b = i;
            poll.f13064a = i2;
            return poll;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* renamed from: com.bumptech.glide.f$c */
    /* loaded from: classes.dex */
    public static final class C2034c implements Target<Object> {

        /* renamed from: a */
        int f13064a;

        /* renamed from: b */
        int f13065b;
        @Nullable

        /* renamed from: d */
        private Request f13066d;

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo27462a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo7038a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: b */
        public void mo27458b() {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: b */
        public void mo7037b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: b */
        public void mo27457b(@NonNull SizeReadyCallback oVar) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: c */
        public void mo27456c() {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: c */
        public void mo27455c(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: d */
        public void mo27454d() {
        }

        C2034c() {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo27461a(@NonNull SizeReadyCallback oVar) {
            oVar.mo27294a(this.f13065b, this.f13064a);
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo27460a(@Nullable Request dVar) {
            this.f13066d = dVar;
        }

        @Override // com.bumptech.glide.request.p155a.Target
        @Nullable
        /* renamed from: a */
        public Request mo27463a() {
            return this.f13066d;
        }
    }
}
