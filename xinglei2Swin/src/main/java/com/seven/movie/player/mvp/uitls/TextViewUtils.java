package com.seven.movie.player.mvp.uitls;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.SuppressLint;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.text.Layout.Alignment;
import android.text.StaticLayout;
import android.text.StaticLayout.Builder;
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
public class TextViewUtils {
    private static final long BASE_HEIGHT = 1000;
    private static final long DURATION = 600;
    private static final long MAX_DURATION = 1000;
    private static final long MIN_DURATION = 200;
    private static final String TAG = "TextViewUtils";
    private static RectF TEMP_RECT_F = new RectF();
    private static final int VERY_WIDE = 1048576;
    private static TextPaint sTempTextPaint;
    private static Hashtable<String, Method> sTextViewMethodByNameCache = new Hashtable();

    @Nullable
    public static ValueAnimator setMaxLinesWithAnimation(@NotNull final TextView textView, final int i) {
        measureTextHeight(textView, textView.getText().toString());
        int measureTextHeight = measureTextHeight(textView, textView.getText(), i);
        if (measureTextHeight < 0) {
            textView.setMaxLines(i);
            return null;
        }
        final int minLines = textView.getMinLines();
        return animatorToHeight(textView, (measureTextHeight + textView.getCompoundPaddingBottom()) + textView.getCompoundPaddingTop(), new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }

            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                textView.setMinLines(minLines);
                textView.setMaxLines(i);
            }
        });
    }

    @Nullable
    public static ValueAnimator animatorToHeight(@NotNull final TextView textView, int i, @Nullable AnimatorListener animatorListener) {
        int height = textView.getHeight();
        if (height == i) {
            return null;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(new int[]{height, i});
        valueAnimator.setDuration(makeDuration(i, height));
        valueAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                textView.setHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        if (animatorListener != null) {
            valueAnimator.addListener(animatorListener);
        }
        valueAnimator.start();
        return valueAnimator;
    }

    private static long makeDuration(int i, int i2) {
        return Math.max(MIN_DURATION, Math.min((long) (((((float) Math.abs(i - i2)) * 1065353216) / 1148846080) * 1142292480), 1000));
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence) {
        return measureTextHeight(textView, charSequence, VERSION.SDK_INT >= 16 ? textView.getMaxLines() : Integer.MAX_VALUE);
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence, int i) {
        if (sTempTextPaint == null) {
            sTempTextPaint = new TextPaint();
        }
        sTempTextPaint.set(textView.getPaint());
        sTempTextPaint.setTextSize(textView.getTextSize());
        textView = measureTextHeight(textView, charSequence, sTempTextPaint, i);
        sTempTextPaint.reset();
        return textView;
    }

    public static int measureTextHeight(@NotNull TextView textView, @NotNull CharSequence charSequence, @NotNull TextPaint textPaint, int i) {
        int i2;
        if (((Boolean) invokeAndReturnWithDefault(textView, "getHorizontallyScrolling", Boolean.valueOf(false))).booleanValue()) {
            i2 = 1048576;
        } else {
            i2 = (textView.getMeasuredWidth() - textView.getTotalPaddingLeft()) - textView.getTotalPaddingRight();
        }
        int height = (textView.getHeight() - textView.getCompoundPaddingBottom()) - textView.getCompoundPaddingTop();
        if (i2 > 0) {
            if (height > 0) {
                TEMP_RECT_F.setEmpty();
                RectF rectF = TEMP_RECT_F;
                rectF.right = (float) i2;
                rectF.bottom = 1048576.0f;
                CharSequence charSequence2 = charSequence;
                textView = createStaticLayoutForMeasuringCompat(charSequence2, (Alignment) invokeAndReturnWithDefault(textView, "getLayoutAlignment", Alignment.ALIGN_NORMAL), Math.round(TEMP_RECT_F.right), Integer.MAX_VALUE, textPaint, textView);
                return textView.getLineTop(Math.min(textView.getLineCount(), i));
            }
        }
        return -1;
    }

    private static StaticLayout createStaticLayoutForMeasuringCompat(CharSequence charSequence, Alignment alignment, int i, int i2, TextPaint textPaint, TextView textView) {
        if (VERSION.SDK_INT >= 23) {
            return createStaticLayoutForMeasuring(charSequence, alignment, i, i2, textPaint, textView);
        }
        return createStaticLayoutForMeasuringPre23(charSequence, alignment, i, textPaint, textView);
    }

    @RequiresApi(23)
    private static StaticLayout createStaticLayoutForMeasuring(CharSequence charSequence, Alignment alignment, int i, int i2, TextPaint textPaint, TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic = (TextDirectionHeuristic) invokeAndReturnWithDefault(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
        charSequence = Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        return charSequence.setMaxLines(i2).setTextDirection(textDirectionHeuristic).build();
    }

    @RequiresApi(14)
    private static StaticLayout createStaticLayoutForMeasuringPre23(CharSequence charSequence, Alignment alignment, int i, TextPaint textPaint, TextView textView) {
        float lineSpacingMultiplier;
        float lineSpacingExtra;
        if (VERSION.SDK_INT >= 16) {
            lineSpacingMultiplier = textView.getLineSpacingMultiplier();
            lineSpacingExtra = textView.getLineSpacingExtra();
            textView = textView.getIncludeFontPadding();
        } else {
            lineSpacingMultiplier = ((Float) invokeAndReturnWithDefault(textView, "getLineSpacingMultiplier", Float.valueOf(1.0f))).floatValue();
            lineSpacingExtra = ((Float) invokeAndReturnWithDefault(textView, "getLineSpacingExtra", Float.valueOf(0.0f))).floatValue();
            textView = ((Boolean) invokeAndReturnWithDefault(textView, "getIncludeFontPadding", Boolean.valueOf(true))).booleanValue();
        }
        return new StaticLayout(charSequence, textPaint, i, alignment, lineSpacingMultiplier, lineSpacingExtra, textView);
    }

    private static <T> T invokeAndReturnWithDefault(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            Method textViewMethod = getTextViewMethod(str);
            return textViewMethod != null ? textViewMethod.invoke(obj, new Object[0]) : null;
        } catch (Object obj2) {
            String str2 = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to invoke TextView#");
            stringBuilder.append(str);
            stringBuilder.append("() method");
            Log.w(str2, stringBuilder.toString(), obj2);
            return t;
        }
    }

    @SuppressLint({"PrivateApi"})
    @Nullable
    private static Method getTextViewMethod(@NonNull String str) {
        try {
            Method method = (Method) sTextViewMethodByNameCache.get(str);
            if (method == null) {
                method = TextView.class.getDeclaredMethod(str, new Class[0]);
                if (method != null) {
                    method.setAccessible(true);
                    sTextViewMethodByNameCache.put(str, method);
                }
            }
            return method;
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to retrieve TextView#");
            stringBuilder.append(str);
            stringBuilder.append("() method");
            Log.w(TAG, stringBuilder.toString(), e);
            return null;
        }
    }
}
