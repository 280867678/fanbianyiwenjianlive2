package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.C2809R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {
    @IdRes

    /* renamed from: a */
    public static final int f12274a = C2809R.C2812id.glide_custom_view_target_tag;

    /* renamed from: b */
    public final SizeDeterminer f12275b;

    /* renamed from: c */
    public final T f12276c;
    @Nullable

    /* renamed from: d */
    public View.OnAttachStateChangeListener f12277d;

    /* renamed from: e */
    public boolean f12278e;

    /* renamed from: f */
    public boolean f12279f;

    /* renamed from: com.bumptech.glide.request.target.CustomViewTarget$1 */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC28771 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ CustomViewTarget this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.this$0.m32176h();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.this$0.m32177g();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public final void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
        this.f12275b.m32167b(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public final void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
        this.f12275b.m32170a(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.Target
    @Nullable
    /* renamed from: c */
    public final Request mo32144c() {
        Object d = m32181d();
        if (d == null) {
            return null;
        }
        if (d instanceof Request) {
            return (Request) d;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Nullable
    /* renamed from: d */
    public final Object m32181d() {
        return this.f12276c.getTag(f12274a);
    }

    /* renamed from: d */
    public abstract void mo32048d(@Nullable Drawable drawable);

    /* renamed from: e */
    public final void m32180e() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12277d;
        if (onAttachStateChangeListener != null && !this.f12279f) {
            this.f12276c.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12279f = true;
        }
    }

    /* renamed from: e */
    public void m32179e(@Nullable Drawable drawable) {
    }

    /* renamed from: f */
    public final void m32178f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12277d;
        if (onAttachStateChangeListener != null && this.f12279f) {
            this.f12276c.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12279f = false;
        }
    }

    /* renamed from: g */
    public final void m32177g() {
        Request c = mo32144c();
        if (c != null) {
            this.f12278e = true;
            c.clear();
            this.f12278e = false;
        }
    }

    /* renamed from: h */
    public final void m32176h() {
        Request c = mo32144c();
        if (c != null && c.mo32194d()) {
            c.mo32192e();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    public String toString() {
        return "Target for: " + this.f12276c;
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    static final class SizeDeterminer {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        public static Integer f12280a;

        /* renamed from: b */
        public final View f12281b;

        /* renamed from: c */
        public final List<SizeReadyCallback> f12282c;

        /* renamed from: d */
        public boolean f12283d;
        @Nullable

        /* renamed from: e */
        public SizeDeterminerLayoutListener f12284e;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<SizeDeterminer> f12285a;

            public SizeDeterminerLayoutListener(@NonNull SizeDeterminer sizeDeterminer) {
                this.f12285a = new WeakReference<>(sizeDeterminer);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                SizeDeterminer sizeDeterminer = this.f12285a.get();
                if (sizeDeterminer == null) {
                    return true;
                }
                sizeDeterminer.m32175a();
                return true;
            }
        }

        /* renamed from: a */
        public static int m32171a(@NonNull Context context) {
            if (f12280a == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Preconditions.m32081a(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f12280a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f12280a.intValue();
        }

        /* renamed from: a */
        public final boolean m32174a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: b */
        public final void m32168b(int i, int i2) {
            Iterator it = new ArrayList(this.f12282c).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo32052a(i, i2);
            }
        }

        /* renamed from: c */
        public final int m32166c() {
            int paddingTop = this.f12281b.getPaddingTop() + this.f12281b.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f12281b.getLayoutParams();
            return m32172a(this.f12281b.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        public final int m32165d() {
            int paddingLeft = this.f12281b.getPaddingLeft() + this.f12281b.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f12281b.getLayoutParams();
            return m32172a(this.f12281b.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: b */
        public void m32167b(@NonNull SizeReadyCallback sizeReadyCallback) {
            this.f12282c.remove(sizeReadyCallback);
        }

        /* renamed from: b */
        public void m32169b() {
            ViewTreeObserver viewTreeObserver = this.f12281b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f12284e);
            }
            this.f12284e = null;
            this.f12282c.clear();
        }

        /* renamed from: a */
        public void m32175a() {
            if (!this.f12282c.isEmpty()) {
                int d = m32165d();
                int c = m32166c();
                if (m32173a(d, c)) {
                    m32168b(d, c);
                    m32169b();
                }
            }
        }

        /* renamed from: a */
        public void m32170a(@NonNull SizeReadyCallback sizeReadyCallback) {
            int d = m32165d();
            int c = m32166c();
            if (m32173a(d, c)) {
                sizeReadyCallback.mo32052a(d, c);
                return;
            }
            if (!this.f12282c.contains(sizeReadyCallback)) {
                this.f12282c.add(sizeReadyCallback);
            }
            if (this.f12284e == null) {
                ViewTreeObserver viewTreeObserver = this.f12281b.getViewTreeObserver();
                this.f12284e = new SizeDeterminerLayoutListener(this);
                viewTreeObserver.addOnPreDrawListener(this.f12284e);
            }
        }

        /* renamed from: a */
        public final boolean m32173a(int i, int i2) {
            return m32174a(i) && m32174a(i2);
        }

        /* renamed from: a */
        public final int m32172a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f12283d && this.f12281b.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f12281b.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m32171a(this.f12281b.getContext());
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public final void mo32150a(@Nullable Drawable drawable) {
        m32180e();
        m32179e(drawable);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public final void mo32146b(@Nullable Drawable drawable) {
        this.f12275b.m32169b();
        mo32048d(drawable);
        if (!this.f12278e) {
            m32178f();
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public final void mo32149a(@Nullable Request request) {
        m32182a((Object) request);
    }

    /* renamed from: a */
    public final void m32182a(@Nullable Object obj) {
        this.f12276c.setTag(f12274a, obj);
    }
}
