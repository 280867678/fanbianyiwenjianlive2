package com.seven.movie.player.mvp.uitls;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;
import java.util.Hashtable;
import org.jetbrains.annotations.NotNull;

@RequiresApi(14)
/* loaded from: classes3.dex */
public class TextViewUtils {
    private static final long BASE_HEIGHT = 1000;
    private static final long DURATION = 600;
    private static final long MAX_DURATION = 1000;
    private static final long MIN_DURATION = 200;
    private static final String TAG = "TextViewUtils";
    private static final int VERY_WIDE = 1048576;
    private static TextPaint sTempTextPaint;
    private static Hashtable<String, Method> sTextViewMethodByNameCache = new Hashtable<>();
    private static RectF TEMP_RECT_F = new RectF();

    @Nullable
    public static ValueAnimator setMaxLinesWithAnimation(@NotNull final TextView textView, final int i) {
        measureTextHeight(textView, textView.getText().toString());
        int measureTextHeight = measureTextHeight(textView, textView.getText(), i);
        if (measureTextHeight < 0) {
            textView.setMaxLines(i);
            return null;
        }
        final int minLines = textView.getMinLines();
        return animatorToHeight(textView, measureTextHeight + textView.getCompoundPaddingBottom() + textView.getCompoundPaddingTop(), new AnimatorListenerAdapter() { // from class: com.seven.movie.player.mvp.uitls.TextViewUtils.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                textView.setMinLines(minLines);
                textView.setMaxLines(i);
            }
        });
    }

    @Nullable
    public static ValueAnimator animatorToHeight(@NotNull final TextView textView, int i, @Nullable Animator.AnimatorListener animatorListener) {
        int height = textView.getHeight();
        if (height == i) {
            return null;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(height, i);
        valueAnimator.setDuration(makeDuration(i, height));
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.uitls.TextViewUtils.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                textView.setHeight(((Integer) valueAnimator2.getAnimatedValue()).intValue());
            }
        });
        if (animatorListener != null) {
            valueAnimator.addListener(animatorListener);
        }
        valueAnimator.start();
        return valueAnimator;
    }

    private static long makeDuration(int i, int i2) {
        return Math.max((long) MIN_DURATION, Math.min(((Math.abs(i - i2) * 1.0f) / 1000.0f) * 600.0f, 1000L));
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence) {
        return measureTextHeight(textView, charSequence, Build.VERSION.SDK_INT >= 16 ? textView.getMaxLines() : Integer.MAX_VALUE);
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence, int i) {
        if (sTempTextPaint == null) {
            sTempTextPaint = new TextPaint();
        }
        sTempTextPaint.set(textView.getPaint());
        sTempTextPaint.setTextSize(textView.getTextSize());
        int measureTextHeight = measureTextHeight(textView, charSequence, sTempTextPaint, i);
        sTempTextPaint.reset();
        return measureTextHeight;
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence, @NotNull TextPaint textPaint, int i) {
        int measuredWidth = ((Boolean) invokeAndReturnWithDefault(textView, "getHorizontallyScrolling", false)).booleanValue() ? 1048576 : (textView.getMeasuredWidth() - textView.getTotalPaddingLeft()) - textView.getTotalPaddingRight();
        int height = (textView.getHeight() - textView.getCompoundPaddingBottom()) - textView.getCompoundPaddingTop();
        if (measuredWidth <= 0 || height <= 0) {
            return -1;
        }
        TEMP_RECT_F.setEmpty();
        RectF rectF = TEMP_RECT_F;
        rectF.right = measuredWidth;
        rectF.bottom = 1048576.0f;
        StaticLayout createStaticLayoutForMeasuringCompat = createStaticLayoutForMeasuringCompat(charSequence, (Layout.Alignment) invokeAndReturnWithDefault(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(TEMP_RECT_F.right), Integer.MAX_VALUE, textPaint, textView);
        return createStaticLayoutForMeasuringCompat.getLineTop(Math.min(createStaticLayoutForMeasuringCompat.getLineCount(), i));
    }

    private static StaticLayout createStaticLayoutForMeasuringCompat(CharSequence charSequence, Layout.Alignment alignment, int i, int i2, TextPaint textPaint, TextView textView) {
        if (Build.VERSION.SDK_INT >= 23) {
            return createStaticLayoutForMeasuring(charSequence, alignment, i, i2, textPaint, textView);
        }
        return createStaticLayoutForMeasuringPre23(charSequence, alignment, i, textPaint, textView);
    }

    @RequiresApi(23)
    private static StaticLayout createStaticLayoutForMeasuring(CharSequence charSequence, Layout.Alignment alignment, int i, int i2, TextPaint textPaint, TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic = (TextDirectionHeuristic) invokeAndReturnWithDefault(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        return hyphenationFrequency.setMaxLines(i2).setTextDirection(textDirectionHeuristic).build();
    }

    @RequiresApi(14)
    private static StaticLayout createStaticLayoutForMeasuringPre23(CharSequence charSequence, Layout.Alignment alignment, int i, TextPaint textPaint, TextView textView) {
        boolean z;
        float f;
        float f2;
        if (Build.VERSION.SDK_INT >= 16) {
            f2 = textView.getLineSpacingMultiplier();
            f = textView.getLineSpacingExtra();
            z = textView.getIncludeFontPadding();
        } else {
            f2 = ((Float) invokeAndReturnWithDefault(textView, "getLineSpacingMultiplier", Float.valueOf(1.0f))).floatValue();
            f = ((Float) invokeAndReturnWithDefault(textView, "getLineSpacingExtra", Float.valueOf(0.0f))).floatValue();
            z = ((Boolean) invokeAndReturnWithDefault(textView, "getIncludeFontPadding", true)).booleanValue();
        }
        return new StaticLayout(charSequence, textPaint, i, alignment, f2, f, z);
    }

    private static <T> T invokeAndReturnWithDefault(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            Method textViewMethod = getTextViewMethod(str);
            return textViewMethod != null ? (T) textViewMethod.invoke(obj, new Object[0]) : null;
        } catch (Exception e) {
            Log.w(TAG, "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    @Nullable
    @SuppressLint({"PrivateApi"})
    private static Method getTextViewMethod(@NonNull String str) {
        try {
            Method method = sTextViewMethodByNameCache.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                sTextViewMethodByNameCache.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w(TAG, "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }
}
