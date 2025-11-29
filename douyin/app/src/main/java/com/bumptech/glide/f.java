package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.k.o;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.util.l;
import java.util.List;
import java.util.Queue;

/* compiled from: ListPreloader.java */
/* loaded from: classes.dex */
public class f<T> implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    private final int f3673a;

    /* renamed from: b  reason: collision with root package name */
    private final d f3674b;

    /* renamed from: c  reason: collision with root package name */
    private final i f3675c;

    /* renamed from: d  reason: collision with root package name */
    private final a<T> f3676d;
    private final b<T> e;
    private int f;
    private int g;
    private int i;
    private int h = -1;
    private boolean j = true;

    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public interface a<U> {
        @Nullable
        h<?> a(@NonNull U u);

        @NonNull
        List<U> a(int i);
    }

    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        @Nullable
        int[] a(@NonNull T t, int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public static final class c implements p<Object> {
        int o0;
        int p0;
        @Nullable
        private com.bumptech.glide.request.d q0;

        c() {
        }

        @Override // com.bumptech.glide.manager.i
        public void a() {
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@Nullable com.bumptech.glide.request.d dVar) {
            this.q0 = dVar;
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@NonNull o oVar) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@NonNull Object obj, @Nullable com.bumptech.glide.request.l.f<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void b(@NonNull o oVar) {
            oVar.a(this.p0, this.o0);
        }

        @Override // com.bumptech.glide.request.k.p
        @Nullable
        public com.bumptech.glide.request.d c() {
            return this.q0;
        }

        @Override // com.bumptech.glide.request.k.p
        public void c(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.manager.i
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.i
        public void onStop() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final Queue<c> f3677a;

        d(int i) {
            this.f3677a = l.a(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f3677a.offer(new c());
            }
        }

        public c a(int i, int i2) {
            c poll = this.f3677a.poll();
            this.f3677a.offer(poll);
            poll.p0 = i;
            poll.o0 = i2;
            return poll;
        }
    }

    public f(@NonNull i iVar, @NonNull a<T> aVar, @NonNull b<T> bVar, int i) {
        this.f3675c = iVar;
        this.f3676d = aVar;
        this.e = bVar;
        this.f3673a = i;
        this.f3674b = new d(i + 1);
    }

    private void a(int i, boolean z) {
        if (this.j != z) {
            this.j = z;
            a();
        }
        a(i, (z ? this.f3673a : -this.f3673a) + i);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.i = i3;
        int i4 = this.h;
        if (i > i4) {
            a(i2 + i, true);
        } else if (i < i4) {
            a(i, false);
        }
        this.h = i;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    private void a(int i, int i2) {
        int i3;
        int i4;
        if (i < i2) {
            i3 = Math.max(this.f, i);
            i4 = i2;
        } else {
            i4 = Math.min(this.g, i);
            i3 = i2;
        }
        int min = Math.min(this.i, i4);
        int min2 = Math.min(this.i, Math.max(0, i3));
        if (i < i2) {
            for (int i5 = min2; i5 < min; i5++) {
                a((List) this.f3676d.a(i5), i5, true);
            }
        } else {
            for (int i6 = min - 1; i6 >= min2; i6--) {
                a((List) this.f3676d.a(i6), i6, false);
            }
        }
        this.g = min2;
        this.f = min;
    }

    private void a(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                a((f<T>) list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            a((f<T>) list.get(i3), i, i3);
        }
    }

    private void a(@Nullable T t, int i, int i2) {
        int[] a2;
        h<?> a3;
        if (t != null && (a2 = this.e.a(t, i, i2)) != null && (a3 = this.f3676d.a((a<T>) t)) != null) {
            a3.b((h<?>) this.f3674b.a(a2[0], a2[1]));
        }
    }

    private void a() {
        for (int i = 0; i < this.f3674b.f3677a.size(); i++) {
            this.f3675c.a((p<?>) this.f3674b.a(0, 0));
        }
    }
}
