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
import androidx.annotation.CallSuper;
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

@Deprecated
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: b */
    public static boolean f12306b;

    /* renamed from: c */
    public static int f12307c = C2809R.C2812id.glide_custom_view_target_tag;

    /* renamed from: d */
    public final T f12308d;

    /* renamed from: e */
    public final SizeDeterminer f12309e;
    @Nullable

    /* renamed from: f */
    public View.OnAttachStateChangeListener f12310f;

    /* renamed from: g */
    public boolean f12311g;

    /* renamed from: h */
    public boolean f12312h;

    /* renamed from: com.bumptech.glide.request.target.ViewTarget$1 */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC28791 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ ViewTarget this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.this$0.m32139i();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.this$0.m32140h();
        }
    }

    public ViewTarget(@NonNull T t) {
        Preconditions.m32081a(t);
        this.f12308d = t;
        this.f12309e = new SizeDeterminer(t);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    @CallSuper
    /* renamed from: a */
    public void mo32150a(@Nullable Drawable drawable) {
        super.mo32150a(drawable);
        m32142f();
    }

    @Override // com.bumptech.glide.request.target.Target
    @CallSuper
    /* renamed from: b */
    public void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
        this.f12309e.m32133a(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    @Nullable
    /* renamed from: c */
    public Request mo32144c() {
        Object e = m32143e();
        if (e == null) {
            return null;
        }
        if (e instanceof Request) {
            return (Request) e;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Nullable
    /* renamed from: e */
    public final Object m32143e() {
        return this.f12308d.getTag(f12307c);
    }

    /* renamed from: f */
    public final void m32142f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12310f;
        if (onAttachStateChangeListener != null && !this.f12312h) {
            this.f12308d.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12312h = true;
        }
    }

    /* renamed from: g */
    public final void m32141g() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12310f;
        if (onAttachStateChangeListener != null && this.f12312h) {
            this.f12308d.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12312h = false;
        }
    }

    @NonNull
    public T getView() {
        return this.f12308d;
    }

    /* renamed from: h */
    public void m32140h() {
        Request c = mo32144c();
        if (c != null) {
            this.f12311g = true;
            c.clear();
            this.f12311g = false;
        }
    }

    /* renamed from: i */
    public void m32139i() {
        Request c = mo32144c();
        if (c != null && c.mo32194d()) {
            c.mo32192e();
        }
    }

    public String toString() {
        return "Target for: " + this.f12308d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class SizeDeterminer {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        public static Integer f12313a;

        /* renamed from: b */
        public final View f12314b;

        /* renamed from: c */
        public final List<SizeReadyCallback> f12315c = new ArrayList();

        /* renamed from: d */
        public boolean f12316d;
        @Nullable

        /* renamed from: e */
        public SizeDeterminerLayoutListener f12317e;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<SizeDeterminer> f12318a;

            public SizeDeterminerLayoutListener(@NonNull SizeDeterminer sizeDeterminer) {
                this.f12318a = new WeakReference<>(sizeDeterminer);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                SizeDeterminer sizeDeterminer = this.f12318a.get();
                if (sizeDeterminer == null) {
                    return true;
                }
                sizeDeterminer.m32138a();
                return true;
            }
        }

        public SizeDeterminer(@NonNull View view) {
            this.f12314b = view;
        }

        /* renamed from: a */
        public static int m32134a(@NonNull Context context) {
            if (f12313a == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Preconditions.m32081a(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f12313a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f12313a.intValue();
        }

        /* renamed from: a */
        public final boolean m32137a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: b */
        public final void m32131b(int i, int i2) {
            Iterator it = new ArrayList(this.f12315c).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo32052a(i, i2);
            }
        }

        /* renamed from: c */
        public final int m32129c() {
            int paddingTop = this.f12314b.getPaddingTop() + this.f12314b.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f12314b.getLayoutParams();
            return m32135a(this.f12314b.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        public final int m32128d() {
            int paddingLeft = this.f12314b.getPaddingLeft() + this.f12314b.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f12314b.getLayoutParams();
            return m32135a(this.f12314b.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: b */
        public void m32130b(@NonNull SizeReadyCallback sizeReadyCallback) {
            this.f12315c.remove(sizeReadyCallback);
        }

        /* renamed from: b */
        public void m32132b() {
            ViewTreeObserver viewTreeObserver = this.f12314b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f12317e);
            }
            this.f12317e = null;
            this.f12315c.clear();
        }

        /* renamed from: a */
        public void m32138a() {
            if (!this.f12315c.isEmpty()) {
                int d = m32128d();
                int c = m32129c();
                if (m32136a(d, c)) {
                    m32131b(d, c);
                    m32132b();
                }
            }
        }

        /* renamed from: a */
        public void m32133a(@NonNull SizeReadyCallback sizeReadyCallback) {
            int d = m32128d();
            int c = m32129c();
            if (m32136a(d, c)) {
                sizeReadyCallback.mo32052a(d, c);
                return;
            }
            if (!this.f12315c.contains(sizeReadyCallback)) {
                this.f12315c.add(sizeReadyCallback);
            }
            if (this.f12317e == null) {
                ViewTreeObserver viewTreeObserver = this.f12314b.getViewTreeObserver();
                this.f12317e = new SizeDeterminerLayoutListener(this);
                viewTreeObserver.addOnPreDrawListener(this.f12317e);
            }
        }

        /* renamed from: a */
        public final boolean m32136a(int i, int i2) {
            return m32137a(i) && m32137a(i2);
        }

        /* renamed from: a */
        public final int m32135a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f12316d && this.f12314b.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f12314b.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m32134a(this.f12314b.getContext());
        }
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    @CallSuper
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
        super.mo32146b(drawable);
        this.f12309e.m32132b();
        if (!this.f12311g) {
            m32141g();
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    @CallSuper
    /* renamed from: a */
    public void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
        this.f12309e.m32130b(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32149a(@Nullable Request request) {
        m32147a((Object) request);
    }

    /* renamed from: a */
    public final void m32147a(@Nullable Object obj) {
        f12306b = true;
        this.f12308d.setTag(f12307c, obj);
    }
}
