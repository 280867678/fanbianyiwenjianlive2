package android.databinding.p008a;

import android.annotation.TargetApi;
import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.view.View;
import com.android.databinding.library.baseAdapters.C3090R;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = View.class, m72310b = "android:backgroundTint", m72309c = "setBackgroundTintList"), @AbstractC0173g(m72311a = View.class, m72310b = "android:fadeScrollbars", m72309c = "setScrollbarFadingEnabled"), @AbstractC0173g(m72311a = View.class, m72310b = "android:getOutline", m72309c = "setOutlineProvider"), @AbstractC0173g(m72311a = View.class, m72310b = "android:nextFocusForward", m72309c = "setNextFocusForwardId"), @AbstractC0173g(m72311a = View.class, m72310b = "android:nextFocusLeft", m72309c = "setNextFocusLeftId"), @AbstractC0173g(m72311a = View.class, m72310b = "android:nextFocusRight", m72309c = "setNextFocusRightId"), @AbstractC0173g(m72311a = View.class, m72310b = "android:nextFocusUp", m72309c = "setNextFocusUpId"), @AbstractC0173g(m72311a = View.class, m72310b = "android:nextFocusDown", m72309c = "setNextFocusDownId"), @AbstractC0173g(m72311a = View.class, m72310b = "android:requiresFadingEdge", m72309c = "setVerticalFadingEdgeEnabled"), @AbstractC0173g(m72311a = View.class, m72310b = "android:scrollbarDefaultDelayBeforeFade", m72309c = "setScrollBarDefaultDelayBeforeFade"), @AbstractC0173g(m72311a = View.class, m72310b = "android:scrollbarFadeDuration", m72309c = "setScrollBarFadeDuration"), @AbstractC0173g(m72311a = View.class, m72310b = "android:scrollbarSize", m72309c = "setScrollBarSize"), @AbstractC0173g(m72311a = View.class, m72310b = "android:scrollbarStyle", m72309c = "setScrollBarStyle"), @AbstractC0173g(m72311a = View.class, m72310b = "android:transformPivotX", m72309c = "setPivotX"), @AbstractC0173g(m72311a = View.class, m72310b = "android:transformPivotY", m72309c = "setPivotY"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onDrag", m72309c = "setOnDragListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onClick", m72309c = "setOnClickListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onApplyWindowInsets", m72309c = "setOnApplyWindowInsetsListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onCreateContextMenu", m72309c = "setOnCreateContextMenuListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onFocusChange", m72309c = "setOnFocusChangeListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onGenericMotion", m72309c = "setOnGenericMotionListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onHover", m72309c = "setOnHoverListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onKey", m72309c = "setOnKeyListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onLongClick", m72309c = "setOnLongClickListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onSystemUiVisibilityChange", m72309c = "setOnSystemUiVisibilityChangeListener"), @AbstractC0173g(m72311a = View.class, m72310b = "android:onTouch", m72309c = "setOnTouchListener")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.aj */
/* loaded from: classes3.dex */
public class C0104aj {

    /* renamed from: a */
    public static final int f149a = 0;

    /* renamed from: b */
    public static final int f150b = 1;

    /* renamed from: c */
    public static final int f151c = 2;

    @TargetApi(12)
    /* renamed from: android.databinding.a.aj$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0106a {
        /* renamed from: a */
        void m72376a(View view);
    }

    @TargetApi(12)
    /* renamed from: android.databinding.a.aj$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0107b {
        /* renamed from: a */
        void m72375a(View view);
    }

    /* renamed from: a */
    private static int m72392a(float f) {
        int i = (int) (0.5f + f);
        if (i != 0) {
            return i;
        }
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    @AbstractC0170d(m72314a = {"android:padding"})
    /* renamed from: a */
    public static void m72391a(View view, float f) {
        int a = m72392a(f);
        view.setPadding(a, a, a, a);
    }

    @AbstractC0170d(m72314a = {"android:paddingBottom"})
    /* renamed from: b */
    public static void m72384b(View view, float f) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), m72392a(f));
    }

    @AbstractC0170d(m72314a = {"android:paddingEnd"})
    /* renamed from: c */
    public static void m72381c(View view, float f) {
        int a = m72392a(f);
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), a, view.getPaddingBottom());
        } else {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), a, view.getPaddingBottom());
        }
    }

    @AbstractC0170d(m72314a = {"android:paddingLeft"})
    /* renamed from: d */
    public static void m72380d(View view, float f) {
        view.setPadding(m72392a(f), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"android:paddingRight"})
    /* renamed from: e */
    public static void m72379e(View view, float f) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), m72392a(f), view.getPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"android:paddingStart"})
    /* renamed from: f */
    public static void m72378f(View view, float f) {
        int a = m72392a(f);
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(a, view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        } else {
            view.setPadding(a, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    @AbstractC0170d(m72314a = {"android:paddingTop"})
    /* renamed from: g */
    public static void m72377g(View view, float f) {
        view.setPadding(view.getPaddingLeft(), m72392a(f), view.getPaddingRight(), view.getPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"android:requiresFadingEdge"})
    /* renamed from: a */
    public static void m72390a(View view, int i) {
        boolean z = false;
        boolean z2 = (i & 2) != 0;
        if ((i & 1) != 0) {
            z = true;
        }
        view.setVerticalFadingEdgeEnabled(z2);
        view.setHorizontalFadingEdgeEnabled(z);
    }

    @AbstractC0170d(m72314a = {"android:onClickListener", "android:clickable"})
    /* renamed from: a */
    public static void m72387a(View view, View.OnClickListener onClickListener, boolean z) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
    }

    @AbstractC0170d(m72314a = {"android:onClick", "android:clickable"})
    /* renamed from: b */
    public static void m72383b(View view, View.OnClickListener onClickListener, boolean z) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
    }

    @AbstractC0170d(m72314a = {"android:onLongClickListener", "android:longClickable"})
    /* renamed from: a */
    public static void m72385a(View view, View.OnLongClickListener onLongClickListener, boolean z) {
        view.setOnLongClickListener(onLongClickListener);
        view.setLongClickable(z);
    }

    @AbstractC0170d(m72314a = {"android:onLongClick", "android:longClickable"})
    /* renamed from: b */
    public static void m72382b(View view, View.OnLongClickListener onLongClickListener, boolean z) {
        view.setOnLongClickListener(onLongClickListener);
        view.setLongClickable(z);
    }

    @AbstractC0170d(m72314a = {"android:onViewDetachedFromWindow", "android:onViewAttachedToWindow"}, m72313b = false)
    /* renamed from: a */
    public static void m72389a(View view, final AbstractC0107b bVar, final AbstractC0106a aVar) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = (bVar == null && aVar == null) ? null : new View.OnAttachStateChangeListener() { // from class: android.databinding.a.aj.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                AbstractC0106a aVar2 = AbstractC0106a.this;
                if (aVar2 != null) {
                    aVar2.m72376a(view2);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                AbstractC0107b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.m72375a(view2);
                }
            }
        };
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = (View.OnAttachStateChangeListener) C0144r.m72335a(view, onAttachStateChangeListener, C3090R.C3092id.onAttachStateChangeListener);
        if (onAttachStateChangeListener2 != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener2);
        }
        if (onAttachStateChangeListener != null) {
            view.addOnAttachStateChangeListener(onAttachStateChangeListener);
        }
    }

    @AbstractC0170d(m72314a = {"android:onLayoutChange"})
    /* renamed from: a */
    public static void m72386a(View view, View.OnLayoutChangeListener onLayoutChangeListener, View.OnLayoutChangeListener onLayoutChangeListener2) {
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        if (onLayoutChangeListener2 != null) {
            view.addOnLayoutChangeListener(onLayoutChangeListener2);
        }
    }

    @AbstractC0170d(m72314a = {"android:background"})
    /* renamed from: a */
    public static void m72388a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }
}
