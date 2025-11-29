package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

@SuppressLint({"ViewConstructor"})
/* renamed from: androidx.transition.e */
/* loaded from: classes.dex */
class GhostViewApi14 extends View implements GhostViewImpl {

    /* renamed from: a */
    final View f7406a;

    /* renamed from: b */
    ViewGroup f7407b;

    /* renamed from: c */
    View f7408c;

    /* renamed from: d */
    int f7409d;

    /* renamed from: e */
    Matrix f7410e;

    /* renamed from: f */
    private int f7411f;

    /* renamed from: g */
    private int f7412g;

    /* renamed from: h */
    private final Matrix f7413h = new Matrix();

    /* renamed from: i */
    private final ViewTreeObserver.OnPreDrawListener f7414i = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.e.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            GhostViewApi14 eVar = GhostViewApi14.this;
            eVar.f7410e = eVar.f7406a.getMatrix();
            ViewCompat.m35217h(GhostViewApi14.this);
            if (GhostViewApi14.this.f7407b == null || GhostViewApi14.this.f7408c == null) {
                return true;
            }
            GhostViewApi14.this.f7407b.endViewTransition(GhostViewApi14.this.f7408c);
            ViewCompat.m35217h(GhostViewApi14.this.f7407b);
            GhostViewApi14 eVar2 = GhostViewApi14.this;
            eVar2.f7407b = null;
            eVar2.f7408c = null;
            return true;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GhostViewImpl m31457a(View view, ViewGroup viewGroup) {
        GhostViewApi14 b = m31454b(view);
        if (b == null) {
            FrameLayout a = m31455a(viewGroup);
            if (a == null) {
                return null;
            }
            b = new GhostViewApi14(view);
            a.addView(b);
        }
        b.f7409d++;
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31458a(View view) {
        GhostViewApi14 b = m31454b(view);
        if (b != null) {
            b.f7409d--;
            if (b.f7409d <= 0) {
                ViewParent parent = b.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    viewGroup.endViewTransition(b);
                    viewGroup.removeView(b);
                }
            }
        }
    }

    /* renamed from: a */
    private static FrameLayout m31455a(ViewGroup viewGroup) {
        while (!(viewGroup instanceof FrameLayout)) {
            ViewParent parent = viewGroup.getParent();
            if (!(parent instanceof ViewGroup)) {
                return null;
            }
            viewGroup = (ViewGroup) parent;
        }
        return (FrameLayout) viewGroup;
    }

    GhostViewApi14(View view) {
        super(view.getContext());
        this.f7406a = view;
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m31456a(this.f7406a, this);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        this.f7406a.getLocationOnScreen(r0);
        int[] iArr2 = {(int) (iArr2[0] - this.f7406a.getTranslationX()), (int) (iArr2[1] - this.f7406a.getTranslationY())};
        this.f7411f = iArr2[0] - iArr[0];
        this.f7412g = iArr2[1] - iArr[1];
        this.f7406a.getViewTreeObserver().addOnPreDrawListener(this.f7414i);
        this.f7406a.setVisibility(4);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f7406a.getViewTreeObserver().removeOnPreDrawListener(this.f7414i);
        this.f7406a.setVisibility(0);
        m31456a(this.f7406a, (GhostViewApi14) null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f7413h.set(this.f7410e);
        this.f7413h.postTranslate(this.f7411f, this.f7412g);
        canvas.setMatrix(this.f7413h);
        this.f7406a.draw(canvas);
    }

    @Override // android.view.View, androidx.transition.GhostViewImpl
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f7406a.setVisibility(i == 0 ? 4 : 0);
    }

    @Override // androidx.transition.GhostViewImpl
    /* renamed from: a */
    public void mo31448a(ViewGroup viewGroup, View view) {
        this.f7407b = viewGroup;
        this.f7408c = view;
    }

    /* renamed from: a */
    private static void m31456a(@NonNull View view, GhostViewApi14 eVar) {
        view.setTag(C0984R.C0986id.ghost_view, eVar);
    }

    /* renamed from: b */
    static GhostViewApi14 m31454b(@NonNull View view) {
        return (GhostViewApi14) view.getTag(C0984R.C0986id.ghost_view);
    }
}
