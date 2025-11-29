package androidx.core.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.AbstractC0031Px;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1944ux;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2054xx;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.C2127zx;

/* loaded from: classes3.dex */
public final class ViewKt {
    public static final void doOnAttach(final View view, final AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        if (ViewCompat.isAttachedToWindow(view)) {
            wvVar.invoke(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.core.view.ViewKt$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    C1907tw.OooO0o0(view2, "view");
                    view.removeOnAttachStateChangeListener(this);
                    wvVar.invoke(view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    C1907tw.OooO0o0(view2, "view");
                }
            });
        }
    }

    public static final void doOnDetach(final View view, final AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        if (!ViewCompat.isAttachedToWindow(view)) {
            wvVar.invoke(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.core.view.ViewKt$doOnDetach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    C1907tw.OooO0o0(view2, "view");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    C1907tw.OooO0o0(view2, "view");
                    view.removeOnAttachStateChangeListener(this);
                    wvVar.invoke(view2);
                }
            });
        }
    }

    public static final void doOnLayout(View view, final AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.core.view.ViewKt$doOnLayout$$inlined$doOnNextLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    C1907tw.OooO0o0(view2, "view");
                    view2.removeOnLayoutChangeListener(this);
                    AbstractC2015wv.this.invoke(view2);
                }
            });
        } else {
            wvVar.invoke(view);
        }
    }

    public static final void doOnNextLayout(View view, final AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.core.view.ViewKt$doOnNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C1907tw.OooO0o0(view2, "view");
                view2.removeOnLayoutChangeListener(this);
                wvVar.invoke(view2);
            }
        });
    }

    public static final OneShotPreDrawListener doOnPreDraw(final View view, final AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        OneShotPreDrawListener add = OneShotPreDrawListener.add(view, new Runnable() { // from class: androidx.core.view.ViewKt$doOnPreDraw$1
            @Override // java.lang.Runnable
            public final void run() {
                wvVar.invoke(view);
            }
        });
        C1907tw.OooO0Oo(add, "View.doOnPreDraw(\n    crossinline action: (view: View) -> Unit\n): OneShotPreDrawListener = OneShotPreDrawListener.add(this) { action(this) }");
        return add;
    }

    public static final Bitmap drawToBitmap(View view, Bitmap.Config config) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(config, "config");
        if (ViewCompat.isLaidOut(view)) {
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), config);
            C1907tw.OooO0Oo(createBitmap, "createBitmap(width, height, config)");
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(-view.getScrollX(), -view.getScrollY());
            view.draw(canvas);
            return createBitmap;
        }
        throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
    }

    public static /* synthetic */ Bitmap drawToBitmap$default(View view, Bitmap.Config config, int i, Object obj) {
        if ((i & 1) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return drawToBitmap(view, config);
    }

    public static final AbstractC1944ux<View> getAllViews(View view) {
        C1907tw.OooO0o0(view, "<this>");
        return C2054xx.OooO0O0(new ViewKt$allViews$1(view, null));
    }

    public static final AbstractC1944ux<ViewParent> getAncestors(View view) {
        C1907tw.OooO0o0(view, "<this>");
        return C2127zx.OooO0o0(view.getParent(), ViewKt$ancestors$1.INSTANCE);
    }

    public static final int getMarginBottom(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return 0;
        }
        return marginLayoutParams.bottomMargin;
    }

    public static final int getMarginEnd(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return 0;
    }

    public static final int getMarginLeft(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return 0;
        }
        return marginLayoutParams.leftMargin;
    }

    public static final int getMarginRight(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return 0;
        }
        return marginLayoutParams.rightMargin;
    }

    public static final int getMarginStart(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return 0;
    }

    public static final int getMarginTop(View view) {
        C1907tw.OooO0o0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return 0;
        }
        return marginLayoutParams.topMargin;
    }

    public static final boolean isGone(View view) {
        C1907tw.OooO0o0(view, "<this>");
        return view.getVisibility() == 8;
    }

    public static final boolean isInvisible(View view) {
        C1907tw.OooO0o0(view, "<this>");
        return view.getVisibility() == 4;
    }

    public static final boolean isVisible(View view) {
        C1907tw.OooO0o0(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final Runnable postDelayed(View view, long j, final AbstractC1618lv<C2122zs> lvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(lvVar, "action");
        Runnable viewKt$postDelayed$runnable$1 = new Runnable() { // from class: androidx.core.view.ViewKt$postDelayed$runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                lvVar.invoke();
            }
        };
        view.postDelayed(viewKt$postDelayed$runnable$1, j);
        return viewKt$postDelayed$runnable$1;
    }

    @RequiresApi(16)
    public static final Runnable postOnAnimationDelayed(View view, long j, final AbstractC1618lv<C2122zs> lvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(lvVar, "action");
        Runnable viewKt$postOnAnimationDelayed$runnable$1 = new Runnable() { // from class: androidx.core.view.ViewKt$postOnAnimationDelayed$runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                lvVar.invoke();
            }
        };
        view.postOnAnimationDelayed(viewKt$postOnAnimationDelayed$runnable$1, j);
        return viewKt$postOnAnimationDelayed$runnable$1;
    }

    public static final void setGone(View view, boolean z) {
        C1907tw.OooO0o0(view, "<this>");
        view.setVisibility(z ? 8 : 0);
    }

    public static final void setInvisible(View view, boolean z) {
        C1907tw.OooO0o0(view, "<this>");
        view.setVisibility(z ? 4 : 0);
    }

    public static final void setPadding(View view, @AbstractC0031Px int i) {
        C1907tw.OooO0o0(view, "<this>");
        view.setPadding(i, i, i, i);
    }

    public static final void setVisible(View view, boolean z) {
        C1907tw.OooO0o0(view, "<this>");
        view.setVisibility(z ? 0 : 8);
    }

    public static final void updateLayoutParams(View view, AbstractC2015wv<? super ViewGroup.LayoutParams, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            wvVar.invoke(layoutParams);
            view.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final /* synthetic */ <T extends ViewGroup.LayoutParams> void updateLayoutParamsTyped(View view, AbstractC2015wv<? super T, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        view.getLayoutParams();
        C1907tw.OooO(1, "T");
        throw null;
    }

    public static final void updatePadding(View view, @AbstractC0031Px int i, @AbstractC0031Px int i2, @AbstractC0031Px int i3, @AbstractC0031Px int i4) {
        C1907tw.OooO0o0(view, "<this>");
        view.setPadding(i, i2, i3, i4);
    }

    public static /* synthetic */ void updatePadding$default(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingLeft();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingRight();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        C1907tw.OooO0o0(view, "<this>");
        view.setPadding(i, i2, i3, i4);
    }

    @RequiresApi(17)
    public static final void updatePaddingRelative(View view, @AbstractC0031Px int i, @AbstractC0031Px int i2, @AbstractC0031Px int i3, @AbstractC0031Px int i4) {
        C1907tw.OooO0o0(view, "<this>");
        view.setPaddingRelative(i, i2, i3, i4);
    }

    public static /* synthetic */ void updatePaddingRelative$default(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingStart();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        C1907tw.OooO0o0(view, "<this>");
        view.setPaddingRelative(i, i2, i3, i4);
    }
}
