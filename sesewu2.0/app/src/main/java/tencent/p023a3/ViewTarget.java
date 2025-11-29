package tencent.p023a3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p801z2.AbstractC7120c;
import tencent.p801z2.SingleRequest;

@Deprecated
/* renamed from: tencent.a3.i */
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: a */
    public final T f5325a;

    /* renamed from: b */
    public final C0844a f5326b;

    /* compiled from: ViewTarget.java */
    /* renamed from: tencent.a3.i$a */
    /* loaded from: classes.dex */
    public static final class C0844a {

        /* renamed from: d */
        public static Integer f5327d;

        /* renamed from: a */
        public final View f5328a;

        /* renamed from: b */
        public final List<SizeReadyCallback> f5329b = new ArrayList();

        /* renamed from: c */
        public ViewTreeObserver$OnPreDrawListenerC0845a f5330c;

        /* compiled from: ViewTarget.java */
        /* renamed from: tencent.a3.i$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC0845a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<C0844a> f5331a;

            public ViewTreeObserver$OnPreDrawListenerC0845a(C0844a aVar) {
                this.f5331a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C0844a aVar = this.f5331a.get();
                if (aVar == null || aVar.f5329b.isEmpty()) {
                    return true;
                }
                int d = aVar.m9914d();
                int c = aVar.m9915c();
                if (!aVar.m9913e(d, c)) {
                    return true;
                }
                Iterator it = new ArrayList(aVar.f5329b).iterator();
                while (it.hasNext()) {
                    ((SizeReadyCallback) it.next()).mo406b(d, c);
                }
                aVar.m9917a();
                return true;
            }
        }

        public C0844a(View view) {
            this.f5328a = view;
        }

        /* renamed from: a */
        public void m9917a() {
            ViewTreeObserver viewTreeObserver = this.f5328a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f5330c);
            }
            this.f5330c = null;
            this.f5329b.clear();
        }

        /* renamed from: b */
        public final int m9916b(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f5328a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            Context context = this.f5328a.getContext();
            if (f5327d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Objects.requireNonNull(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f5327d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f5327d.intValue();
        }

        /* renamed from: c */
        public final int m9915c() {
            int paddingBottom = this.f5328a.getPaddingBottom() + this.f5328a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f5328a.getLayoutParams();
            return m9916b(this.f5328a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        /* renamed from: d */
        public final int m9914d() {
            int paddingRight = this.f5328a.getPaddingRight() + this.f5328a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f5328a.getLayoutParams();
            return m9916b(this.f5328a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        /* renamed from: e */
        public final boolean m9913e(int i, int i2) {
            if (!(i > 0 || i == Integer.MIN_VALUE)) {
                return false;
            }
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
    }

    public ViewTarget(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f5325a = t;
        this.f5326b = new C0844a(t);
    }

    @Override // tencent.p023a3.Target
    /* renamed from: a */
    public void mo9922a(SizeReadyCallback gVar) {
        this.f5326b.f5329b.remove(gVar);
    }

    @Override // tencent.p023a3.Target
    /* renamed from: e */
    public void mo9921e(Drawable drawable) {
    }

    @Override // tencent.p023a3.Target
    /* renamed from: f */
    public AbstractC7120c mo9920f() {
        Object tag = this.f5325a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof AbstractC7120c) {
            return (AbstractC7120c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // tencent.p023a3.Target
    /* renamed from: g */
    public void mo3136g(Drawable drawable) {
        this.f5326b.m9917a();
    }

    @Override // tencent.p023a3.Target
    /* renamed from: h */
    public void mo9919h(SizeReadyCallback gVar) {
        C0844a aVar = this.f5326b;
        int d = aVar.m9914d();
        int c = aVar.m9915c();
        if (aVar.m9913e(d, c)) {
            ((SingleRequest) gVar).mo406b(d, c);
            return;
        }
        if (!aVar.f5329b.contains(gVar)) {
            aVar.f5329b.add(gVar);
        }
        if (aVar.f5330c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f5328a.getViewTreeObserver();
            C0844a.ViewTreeObserver$OnPreDrawListenerC0845a aVar2 = new C0844a.ViewTreeObserver$OnPreDrawListenerC0845a(aVar);
            aVar.f5330c = aVar2;
            viewTreeObserver.addOnPreDrawListener(aVar2);
        }
    }

    @Override // tencent.p023a3.Target
    /* renamed from: j */
    public void mo9918j(AbstractC7120c cVar) {
        this.f5325a.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Target for: ");
        T.append(this.f5325a);
        return T.toString();
    }
}
