package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final int f11220a;

    /* renamed from: b */
    public final PreloadTargetQueue f11221b;

    /* renamed from: c */
    public final RequestManager f11222c;

    /* renamed from: d */
    public final PreloadModelProvider<T> f11223d;

    /* renamed from: e */
    public final PreloadSizeProvider<T> f11224e;

    /* renamed from: f */
    public int f11225f;

    /* renamed from: g */
    public int f11226g;

    /* renamed from: h */
    public int f11227h;

    /* renamed from: i */
    public int f11228i;

    /* renamed from: j */
    public boolean f11229j;

    /* loaded from: classes.dex */
    public interface PreloadModelProvider<U> {
        @Nullable
        /* renamed from: a */
        RequestBuilder<?> m33176a(@NonNull U u);

        @NonNull
        /* renamed from: a */
        List<U> m33177a(int i);
    }

    /* loaded from: classes.dex */
    public interface PreloadSizeProvider<T> {
        @Nullable
        /* renamed from: a */
        int[] mo32051a(@NonNull T t, int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PreloadTarget implements Target<Object> {

        /* renamed from: a */
        public int f11230a;

        /* renamed from: b */
        public int f11231b;
        @Nullable

        /* renamed from: c */
        public Request f11232c;

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: a */
        public void mo32161a() {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public void mo32150a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public void mo32149a(@Nullable Request request) {
            this.f11232c = request;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public void mo32050a(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        /* renamed from: b */
        public void mo32160b() {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: b */
        public void mo32146b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: b */
        public void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
            sizeReadyCallback.mo32052a(this.f11231b, this.f11230a);
        }

        @Override // com.bumptech.glide.request.target.Target
        @Nullable
        /* renamed from: c */
        public Request mo32144c() {
            return this.f11232c;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: c */
        public void mo32049c(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onDestroy() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PreloadTargetQueue {

        /* renamed from: a */
        public final Queue<PreloadTarget> f11233a;

        /* renamed from: a */
        public PreloadTarget m33175a(int i, int i2) {
            PreloadTarget poll = this.f11233a.poll();
            this.f11233a.offer(poll);
            poll.f11231b = i;
            poll.f11230a = i2;
            return poll;
        }
    }

    /* renamed from: a */
    public final void m33180a(int i, boolean z) {
        if (this.f11229j != z) {
            this.f11229j = z;
            m33182a();
        }
        m33181a(i, (z ? this.f11220a : -this.f11220a) + i);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.f11228i = i3;
        int i4 = this.f11227h;
        if (i > i4) {
            m33180a(i2 + i, true);
        } else if (i < i4) {
            m33180a(i, false);
        }
        this.f11227h = i;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    /* renamed from: a */
    public final void m33181a(int i, int i2) {
        int i3;
        int i4;
        if (i < i2) {
            i3 = Math.max(this.f11225f, i);
            i4 = i2;
        } else {
            i4 = Math.min(this.f11226g, i);
            i3 = i2;
        }
        int min = Math.min(this.f11228i, i4);
        int min2 = Math.min(this.f11228i, Math.max(0, i3));
        if (i < i2) {
            for (int i5 = min2; i5 < min; i5++) {
                m33178a((List) this.f11223d.m33177a(i5), i5, true);
            }
        } else {
            for (int i6 = min - 1; i6 >= min2; i6--) {
                m33178a((List) this.f11223d.m33177a(i6), i6, false);
            }
        }
        this.f11226g = min2;
        this.f11225f = min;
    }

    /* renamed from: a */
    public final void m33178a(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                m33179a((ListPreloader<T>) list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            m33179a((ListPreloader<T>) list.get(i3), i, i3);
        }
    }

    /* renamed from: a */
    public final void m33179a(@Nullable T t, int i, int i2) {
        int[] a;
        RequestBuilder<?> a2;
        if (t != null && (a = this.f11224e.mo32051a(t, i, i2)) != null && (a2 = this.f11223d.m33176a((PreloadModelProvider<T>) t)) != null) {
            a2.m33152a((RequestBuilder<?>) this.f11221b.m33175a(a[0], a[1]));
        }
    }

    /* renamed from: a */
    public final void m33182a() {
        for (int i = 0; i < this.f11221b.f11233a.size(); i++) {
            this.f11222c.m33142a(this.f11221b.m33175a(0, 0));
        }
    }
}
