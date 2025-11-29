package com.google.android.material.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.PathParser;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.transition.PathMotion;
import androidx.transition.PatternPathMotion;
import androidx.transition.Transition;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes.dex */
public class TransitionUtils {

    /* renamed from: a */
    public static final RectF f24171a = new RectF();

    /* loaded from: classes.dex */
    interface CanvasOperation {
        /* renamed from: a */
        void mo19263a(Canvas canvas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface CornerSizeBinaryOperator {
        @NonNull
        /* renamed from: a */
        CornerSize mo19262a(@NonNull CornerSize cornerSize, @NonNull CornerSize cornerSize2);
    }

    /* renamed from: a */
    public static float m19288a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m19271a(@Nullable T t, @NonNull T t2) {
        return t != null ? t : t2;
    }

    /* renamed from: a */
    public static boolean m19275a(Transition transition, Context context, @AttrRes int i, TimeInterpolator timeInterpolator) {
        if (i == 0 || transition.m36505f() != null) {
            return false;
        }
        transition.mo36485a(m19282a(context, i, timeInterpolator));
        return true;
    }

    /* renamed from: b */
    public static boolean m19266b(Transition transition, Context context, @AttrRes int i) {
        PathMotion a;
        if (i == 0 || (a = m19283a(context, i)) == null) {
            return false;
        }
        transition.mo19338a(a);
        return true;
    }

    /* renamed from: b */
    public static boolean m19264b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("(");
        return str.startsWith(sb.toString()) && str.endsWith(")");
    }

    /* renamed from: a */
    public static boolean m19276a(Transition transition, Context context, @AttrRes int i) {
        int a;
        if (i == 0 || transition.m36509c() != -1 || (a = MaterialAttributes.m20261a(context, i, -1)) == -1) {
            return false;
        }
        transition.mo36486a(a);
        return true;
    }

    /* renamed from: b */
    public static boolean m19265b(ShapeAppearanceModel shapeAppearanceModel, RectF rectF) {
        return (shapeAppearanceModel.m20115k().mo20138a(rectF) == 0.0f && shapeAppearanceModel.m20113m().mo20138a(rectF) == 0.0f && shapeAppearanceModel.m20120f().mo20138a(rectF) == 0.0f && shapeAppearanceModel.m20122d().mo20138a(rectF) == 0.0f) ? false : true;
    }

    /* renamed from: a */
    public static TimeInterpolator m19282a(Context context, @AttrRes int i, @NonNull TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (m19264b(valueOf, "cubic-bezier")) {
                String[] split = m19270a(valueOf, "cubic-bezier").split(",");
                if (split.length == 4) {
                    return PathInterpolatorCompat.m39322a(m19269a(split, 0), m19269a(split, 1), m19269a(split, 2), m19269a(split, 3));
                }
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
            } else if (m19264b(valueOf, "path")) {
                return PathInterpolatorCompat.m39321a(PathParser.m40033b(m19270a(valueOf, "path")));
            } else {
                throw new IllegalArgumentException("Invalid motion easing type: " + valueOf);
            }
        } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be a string");
        }
    }

    /* renamed from: b */
    public static View m19267b(View view, @IdRes int i) {
        View findViewById = view.findViewById(i);
        return findViewById != null ? findViewById : m19277a(view, i);
    }

    /* renamed from: b */
    public static RectF m19268b(View view) {
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* renamed from: a */
    public static String m19270a(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* renamed from: a */
    public static float m19269a(String[] strArr, int i) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    @Nullable
    /* renamed from: a */
    public static PathMotion m19283a(Context context, @AttrRes int i) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.type;
        if (i2 == 16) {
            int i3 = typedValue.data;
            if (i3 == 0) {
                return null;
            }
            if (i3 == 1) {
                return new MaterialArcMotion();
            }
            throw new IllegalArgumentException("Invalid motion path type: " + i3);
        } else if (i2 == 3) {
            return new PatternPathMotion(PathParser.m40033b(String.valueOf(typedValue.string)));
        } else {
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19274a(ShapeAppearanceModel shapeAppearanceModel, final RectF rectF) {
        return shapeAppearanceModel.m20125a(new ShapeAppearanceModel.CornerSizeUnaryOperator() { // from class: com.google.android.material.transition.TransitionUtils.1
            @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
            @NonNull
            /* renamed from: a */
            public CornerSize mo19151a(@NonNull CornerSize cornerSize) {
                return cornerSize instanceof RelativeCornerSize ? cornerSize : new RelativeCornerSize(cornerSize.mo20138a(rectF) / rectF.height());
            }
        });
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19272a(ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, CornerSizeBinaryOperator cornerSizeBinaryOperator) {
        return (m19265b(shapeAppearanceModel, rectF) ? shapeAppearanceModel : shapeAppearanceModel2).m20112n().m20090d(cornerSizeBinaryOperator.mo19262a(shapeAppearanceModel.m20115k(), shapeAppearanceModel2.m20115k())).m20086e(cornerSizeBinaryOperator.mo19262a(shapeAppearanceModel.m20113m(), shapeAppearanceModel2.m20113m())).m20101b(cornerSizeBinaryOperator.mo19262a(shapeAppearanceModel.m20122d(), shapeAppearanceModel2.m20122d())).m20095c(cornerSizeBinaryOperator.mo19262a(shapeAppearanceModel.m20120f(), shapeAppearanceModel2.m20120f())).m20111a();
    }

    /* renamed from: a */
    public static float m19287a(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, @FloatRange(from = 0.0d, to = 1.0d) float f4, @FloatRange(from = 0.0d, to = 1.0d) float f5) {
        return m19286a(f, f2, f3, f4, f5, false);
    }

    /* renamed from: a */
    public static float m19286a(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, @FloatRange(from = 0.0d, to = 1.0d) float f4, @FloatRange(from = 0.0d) float f5, boolean z) {
        if (!z || (f5 >= 0.0f && f5 <= 1.0f)) {
            return f5 < f3 ? f : f5 > f4 ? f2 : m19288a(f, f2, (f5 - f3) / (f4 - f3));
        }
        return m19288a(f, f2, f5);
    }

    /* renamed from: a */
    public static int m19284a(int i, int i2, @FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return f3 < f ? i : f3 > f2 ? i2 : (int) m19288a(i, i2, (f3 - f) / (f2 - f));
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19273a(ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, final RectF rectF, final RectF rectF2, @FloatRange(from = 0.0d, to = 1.0d) final float f, @FloatRange(from = 0.0d, to = 1.0d) final float f2, @FloatRange(from = 0.0d, to = 1.0d) final float f3) {
        return f3 < f ? shapeAppearanceModel : f3 > f2 ? shapeAppearanceModel2 : m19272a(shapeAppearanceModel, shapeAppearanceModel2, rectF, new CornerSizeBinaryOperator() { // from class: com.google.android.material.transition.TransitionUtils.2
            @Override // com.google.android.material.transition.TransitionUtils.CornerSizeBinaryOperator
            @NonNull
            /* renamed from: a */
            public CornerSize mo19262a(@NonNull CornerSize cornerSize, @NonNull CornerSize cornerSize2) {
                return new AbsoluteCornerSize(TransitionUtils.m19287a(cornerSize.mo20138a(rectF), cornerSize2.mo20138a(rectF2), f, f2, f3));
            }
        });
    }

    /* renamed from: a */
    public static Shader m19285a(@ColorInt int i) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i, i, Shader.TileMode.CLAMP);
    }

    /* renamed from: a */
    public static View m19277a(View view, @IdRes int i) {
        String resourceName = view.getResources().getResourceName(i);
        while (view != null) {
            if (view.getId() != i) {
                ViewParent parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(resourceName + " is not a valid ancestor");
    }

    /* renamed from: a */
    public static RectF m19278a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new RectF(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    /* renamed from: a */
    public static float m19279a(@NonNull RectF rectF) {
        return rectF.width() * rectF.height();
    }

    /* renamed from: a */
    public static int m19280a(Canvas canvas, Rect rect, int i) {
        f24171a.set(rect);
        if (Build.VERSION.SDK_INT >= 21) {
            return canvas.saveLayerAlpha(f24171a, i);
        }
        RectF rectF = f24171a;
        return canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, i, 31);
    }

    /* renamed from: a */
    public static void m19281a(Canvas canvas, Rect rect, float f, float f2, float f3, int i, CanvasOperation canvasOperation) {
        if (i > 0) {
            int save = canvas.save();
            canvas.translate(f, f2);
            canvas.scale(f3, f3);
            if (i < 255) {
                m19280a(canvas, rect, i);
            }
            canvasOperation.mo19263a(canvas);
            canvas.restoreToCount(save);
        }
    }
}
