package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GhostViewPort extends ViewGroup implements GhostView {

    /* renamed from: a */
    public ViewGroup f6025a;

    /* renamed from: b */
    public View f6026b;

    /* renamed from: c */
    public final View f6027c;

    /* renamed from: d */
    public int f6028d;
    @Nullable

    /* renamed from: e */
    public Matrix f6029e;

    /* renamed from: f */
    public final ViewTreeObserver.OnPreDrawListener f6030f = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.GhostViewPort.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            ViewCompat.m39662O(GhostViewPort.this);
            GhostViewPort ghostViewPort = GhostViewPort.this;
            ViewGroup viewGroup = ghostViewPort.f6025a;
            if (viewGroup == null || (view = ghostViewPort.f6026b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            ViewCompat.m39662O(GhostViewPort.this.f6025a);
            GhostViewPort ghostViewPort2 = GhostViewPort.this;
            ghostViewPort2.f6025a = null;
            ghostViewPort2.f6026b = null;
            return true;
        }
    };

    public GhostViewPort(View view) {
        super(view.getContext());
        this.f6027c = view;
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    /* renamed from: b */
    public static void m36553b(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        ViewUtils.m36434b(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        ViewUtils.m36432c(viewGroup, matrix);
    }

    /* renamed from: a */
    public void m36560a(@NonNull Matrix matrix) {
        this.f6029e = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m36556a(this.f6027c, this);
        this.f6027c.getViewTreeObserver().addOnPreDrawListener(this.f6030f);
        ViewUtils.m36438a(this.f6027c, 4);
        if (this.f6027c.getParent() != null) {
            ((View) this.f6027c.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f6027c.getViewTreeObserver().removeOnPreDrawListener(this.f6030f);
        ViewUtils.m36438a(this.f6027c, 0);
        m36556a(this.f6027c, (GhostViewPort) null);
        if (this.f6027c.getParent() != null) {
            ((View) this.f6027c.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        CanvasUtils.m36644a(canvas, true);
        canvas.setMatrix(this.f6029e);
        ViewUtils.m36438a(this.f6027c, 0);
        this.f6027c.invalidate();
        ViewUtils.m36438a(this.f6027c, 4);
        drawChild(canvas, this.f6027c, getDrawingTime());
        CanvasUtils.m36644a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (m36559a(this.f6027c) == this) {
            ViewUtils.m36438a(this.f6027c, i == 0 ? 4 : 0);
        }
    }

    @Override // androidx.transition.GhostView
    /* renamed from: a */
    public void mo36555a(ViewGroup viewGroup, View view) {
        this.f6025a = viewGroup;
        this.f6026b = view;
    }

    /* renamed from: a */
    public static void m36558a(View view, View view2) {
        ViewUtils.m36437a(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* renamed from: b */
    public static void m36554b(View view) {
        GhostViewPort a = m36559a(view);
        if (a != null) {
            a.f6028d--;
            if (a.f6028d <= 0) {
                ((GhostViewHolder) a.getParent()).removeView(a);
            }
        }
    }

    /* renamed from: a */
    public static GhostViewPort m36559a(View view) {
        return (GhostViewPort) view.getTag(C0661R.C0664id.ghost_view);
    }

    /* renamed from: a */
    public static void m36556a(@NonNull View view, @Nullable GhostViewPort ghostViewPort) {
        view.setTag(C0661R.C0664id.ghost_view, ghostViewPort);
    }

    /* renamed from: a */
    public static GhostViewPort m36557a(View view, ViewGroup viewGroup, Matrix matrix) {
        GhostViewHolder ghostViewHolder;
        if (view.getParent() instanceof ViewGroup) {
            GhostViewHolder a = GhostViewHolder.m36569a(viewGroup);
            GhostViewPort a2 = m36559a(view);
            int i = 0;
            if (!(a2 == null || (ghostViewHolder = (GhostViewHolder) a2.getParent()) == a)) {
                i = a2.f6028d;
                ghostViewHolder.removeView(a2);
                a2 = null;
            }
            if (a2 == null) {
                if (matrix == null) {
                    matrix = new Matrix();
                    m36553b(view, viewGroup, matrix);
                }
                a2 = new GhostViewPort(view);
                a2.m36560a(matrix);
                if (a == null) {
                    a = new GhostViewHolder(viewGroup);
                } else {
                    a.m36572a();
                }
                m36558a((View) viewGroup, (View) a);
                m36558a((View) viewGroup, (View) a2);
                a.m36568a(a2);
                a2.f6028d = i;
            } else if (matrix != null) {
                a2.m36560a(matrix);
            }
            a2.f6028d++;
            return a2;
        }
        throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
    }
}
