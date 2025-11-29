package com.hex.wanshiwu.widgets.fittext;

import android.annotation.TargetApi;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import com.lody.virtual.remote.VParceledListSlice;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FitTextHelper {

    /* renamed from: a */
    public static final List<CharSequence> f32450a = new ArrayList();

    /* renamed from: b */
    public BaseTextView f32451b;

    /* renamed from: c */
    public volatile boolean f32452c = false;

    static {
        f32450a.add(",");
        f32450a.add(".");
        f32450a.add(";");
        f32450a.add("'");
        f32450a.add("\"");
        f32450a.add(":");
        f32450a.add("?");
        f32450a.add("~");
        f32450a.add("!");
        f32450a.add("‘");
        f32450a.add("’");
        f32450a.add("”");
        f32450a.add("“");
        f32450a.add("；");
        f32450a.add("：");
        f32450a.add("，");
        f32450a.add("。");
        f32450a.add("？");
        f32450a.add("！");
        f32450a.add("(");
        f32450a.add(")");
        f32450a.add("[");
        f32450a.add("]");
        f32450a.add("@");
        f32450a.add("/");
        f32450a.add("#");
        f32450a.add("$");
        f32450a.add("%");
        f32450a.add("^");
        f32450a.add("&");
        f32450a.add("*");
        f32450a.add("<");
        f32450a.add(">");
        f32450a.add("+");
        f32450a.add("-");
        f32450a.add("·");
    }

    public FitTextHelper(BaseTextView baseTextView) {
        this.f32451b = baseTextView;
    }

    /* renamed from: a */
    public static StaticLayout m8743a(TextView textView, CharSequence charSequence, TextPaint textPaint) {
        StaticLayout staticLayout;
        if (textView instanceof FitTextView) {
            FitTextView fitTextView = (FitTextView) textView;
            staticLayout = new StaticLayout(charSequence, textPaint, m8741b(textView), m8744a(fitTextView), fitTextView.getLineSpacingMultiplierCompat(), fitTextView.getLineSpacingExtraCompat(), fitTextView.getIncludeFontPaddingCompat());
        } else if (Build.VERSION.SDK_INT <= 16) {
            staticLayout = new StaticLayout(charSequence, textPaint, m8741b(textView), m8744a(textView), 0.0f, 0.0f, false);
        } else {
            staticLayout = new StaticLayout(charSequence, textPaint, m8741b(textView), m8744a(textView), textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }
        if (m8739c(textView)) {
            try {
                Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.set(staticLayout, 1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return staticLayout;
    }

    /* renamed from: b */
    public static int m8741b(TextView textView) {
        return (textView.getMeasuredWidth() - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight();
    }

    /* renamed from: c */
    public static boolean m8739c(TextView textView) {
        if (textView == null) {
            return false;
        }
        if (textView instanceof BaseTextView) {
            return ((BaseTextView) textView).isSingleLine();
        }
        return textView != null && (textView.getInputType() & VParceledListSlice.MAX_FIRST_IPC_SIZE) == 131072;
    }

    /* renamed from: b */
    public StaticLayout m8740b(CharSequence charSequence, TextPaint textPaint) {
        return m8743a(this.f32451b.getTextView(), charSequence, textPaint);
    }

    /* renamed from: c */
    public boolean m8738c(CharSequence charSequence, TextPaint textPaint) {
        boolean isSingleLine = this.f32451b.isSingleLine();
        int maxLinesCompat = this.f32451b.getMaxLinesCompat();
        float lineSpacingExtraCompat = this.f32451b.getLineSpacingExtraCompat() * this.f32451b.getLineSpacingMultiplierCompat();
        int textHeight = this.f32451b.getTextHeight();
        if (!isSingleLine) {
            textHeight += Math.round(lineSpacingExtraCompat);
        }
        int max = isSingleLine ? 1 : Math.max(1, maxLinesCompat);
        StaticLayout b = m8740b(charSequence, textPaint);
        return b.getLineCount() <= max && b.getHeight() <= textHeight;
    }

    /* renamed from: a */
    public float m8745a(TextPaint textPaint, CharSequence charSequence, float f, float f2) {
        if (TextUtils.isEmpty(charSequence)) {
            if (textPaint != null) {
                return textPaint.getTextSize();
            }
            BaseTextView baseTextView = this.f32451b;
            if (baseTextView != null) {
                return baseTextView.getTextSize();
            }
        }
        TextPaint textPaint2 = new TextPaint(textPaint);
        while (Math.abs(f - f2) > 0.001f) {
            textPaint2.setTextSize((f2 + f) / 2.0f);
            if (m8738c(m8742a(charSequence, textPaint2), textPaint2)) {
                f2 = textPaint2.getTextSize();
            } else {
                f = textPaint2.getTextSize();
            }
        }
        return f2;
    }

    /* renamed from: a */
    public CharSequence m8742a(CharSequence charSequence, TextPaint textPaint) {
        int textWidth = this.f32451b.getTextWidth();
        boolean b = this.f32451b.m8747b();
        if (textWidth <= 0 || b) {
            return charSequence;
        }
        int length = charSequence.length();
        int i = 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            if (TextUtils.equals(charSequence.subSequence(i3, i2), "\n")) {
                spannableStringBuilder.append(charSequence, i, i2);
            } else {
                int i4 = (textPaint.measureText(charSequence, i, i2) > textWidth ? 1 : (textPaint.measureText(charSequence, i, i2) == textWidth ? 0 : -1));
                if (i4 > 0) {
                    spannableStringBuilder.append(charSequence, i, i3);
                    if (i2 < length && !TextUtils.equals(charSequence.subSequence(i3, i2), "\n")) {
                        spannableStringBuilder.append('\n');
                    }
                    i = i3;
                } else if (i4 == 0) {
                    spannableStringBuilder.append(charSequence, i, i2);
                    if (i2 < length && !TextUtils.equals(charSequence.subSequence(i2, i2 + 1), "\n")) {
                        spannableStringBuilder.append('\n');
                    }
                } else if (i2 == length) {
                    spannableStringBuilder.append(charSequence, i, i2);
                }
            }
            i = i2;
        }
        return spannableStringBuilder;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static Layout.Alignment m8744a(TextView textView) {
        if (Build.VERSION.SDK_INT < 17) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        switch (textView.getTextAlignment()) {
            case 1:
                int gravity = textView.getGravity() & 8388615;
                if (gravity == 1) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (gravity == 3) {
                    return textView.getLayoutDirection() == 1 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                }
                if (gravity == 5) {
                    return textView.getLayoutDirection() == 1 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
                if (gravity == 8388611) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                if (gravity != 8388613) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 2:
                return Layout.Alignment.ALIGN_NORMAL;
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 4:
                return Layout.Alignment.ALIGN_CENTER;
            case 5:
                return Layout.Alignment.ALIGN_NORMAL;
            case 6:
                return Layout.Alignment.ALIGN_OPPOSITE;
            default:
                return Layout.Alignment.ALIGN_NORMAL;
        }
    }
}
