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
    final View f8792a;

    /* renamed from: b */
    ViewGroup f8793b;

    /* renamed from: c */
    View f8794c;

    /* renamed from: d */
    int f8795d;

    /* renamed from: e */
    Matrix f8796e;

    /* renamed from: f */
    private int f8797f;

    /* renamed from: g */
    private int f8798g;

    /* renamed from: h */
    private final Matrix f8799h = new Matrix();

    /* renamed from: i */
    private final ViewTreeObserver.OnPreDrawListener f8800i = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.e.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            GhostViewApi14 eVar = GhostViewApi14.this;
            eVar.f8796e = eVar.f8792a.getMatrix();
            ViewCompat.m38979h(GhostViewApi14.this);
            if (GhostViewApi14.this.f8793b == null || GhostViewApi14.this.f8794c == null) {
                return true;
            }
            GhostViewApi14.this.f8793b.endViewTransition(GhostViewApi14.this.f8794c);
            ViewCompat.m38979h(GhostViewApi14.this.f8793b);
            GhostViewApi14 eVar2 = GhostViewApi14.this;
            eVar2.f8793b = null;
            eVar2.f8794c = null;
            return true;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GhostViewImpl m35443a(View view, ViewGroup viewGroup) {
        GhostViewApi14 b = m35440b(view);
        if (b == null) {
            FrameLayout a = m35441a(viewGroup);
            if (a == null) {
                return null;
            }
            b = new GhostViewApi14(view);
            a.addView(b);
        }
        b.f8795d++;
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35444a(View view) {
        GhostViewApi14 b = m35440b(view);
        if (b != null) {
            b.f8795d--;
            if (b.f8795d <= 0) {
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
    private static FrameLayout m35441a(ViewGroup viewGroup) {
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
        this.f8792a = view;
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m35442a(this.f8792a, this);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        this.f8792a.getLocationOnScreen(r0);
        int[] iArr2 = {(int) (iArr2[0] - this.f8792a.getTranslationX()), (int) (iArr2[1] - this.f8792a.getTranslationY())};
        this.f8797f = iArr2[0] - iArr[0];
        this.f8798g = iArr2[1] - iArr[1];
        this.f8792a.getViewTreeObserver().addOnPreDrawListener(this.f8800i);
        this.f8792a.setVisibility(4);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f8792a.getViewTreeObserver().removeOnPreDrawListener(this.f8800i);
        this.f8792a.setVisibility(0);
        m35442a(this.f8792a, (GhostViewApi14) null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f8799h.set(this.f8796e);
        this.f8799h.postTranslate(this.f8797f, this.f8798g);
        canvas.setMatrix(this.f8799h);
        this.f8792a.draw(canvas);
    }

    @Override // android.view.View, androidx.transition.GhostViewImpl
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f8792a.setVisibility(i == 0 ? 4 : 0);
    }

    @Override // androidx.transition.GhostViewImpl
    /* renamed from: a */
    public void mo35434a(ViewGroup viewGroup, View view) {
        this.f8793b = viewGroup;
        this.f8794c = view;
    }

    /* renamed from: a */
    private static void m35442a(@NonNull View view, GhostViewApi14 eVar) {
        view.setTag(C1145R.C1147id.ghost_view, eVar);
    }

    /* renamed from: b */
    static GhostViewApi14 m35440b(@NonNull View view) {
        return (GhostViewApi14) view.getTag(C1145R.C1147id.ghost_view);
    }
}
