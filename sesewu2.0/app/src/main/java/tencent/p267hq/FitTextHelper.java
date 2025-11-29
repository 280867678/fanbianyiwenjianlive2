package tencent.p267hq;

import android.annotation.TargetApi;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import com.qq.ssw.widgets.fittext.FitTextView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.hq.b */
/* loaded from: classes.dex */
public class FitTextHelper {

    /* renamed from: b */
    public static final List<CharSequence> f10424b;

    /* renamed from: a */
    public BaseTextView f10425a;

    static {
        ArrayList arrayList = new ArrayList();
        f10424b = arrayList;
        arrayList.add(",");
        arrayList.add(".");
        arrayList.add(";");
        arrayList.add("'");
        arrayList.add("\"");
        arrayList.add(":");
        arrayList.add("?");
        arrayList.add("~");
        arrayList.add("!");
        arrayList.add("‘");
        arrayList.add("’");
        arrayList.add("”");
        arrayList.add("“");
        arrayList.add("；");
        arrayList.add("：");
        arrayList.add("，");
        arrayList.add("。");
        arrayList.add("？");
        arrayList.add("！");
        arrayList.add("(");
        arrayList.add(")");
        arrayList.add("[");
        arrayList.add("]");
        arrayList.add("@");
        arrayList.add("/");
        arrayList.add("#");
        arrayList.add("$");
        arrayList.add("%");
        arrayList.add("^");
        arrayList.add("&");
        arrayList.add("*");
        arrayList.add("<");
        arrayList.add(">");
        arrayList.add("+");
        arrayList.add("-");
        arrayList.add("·");
    }

    public FitTextHelper(BaseTextView aVar) {
        this.f10425a = aVar;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static Layout.Alignment m8232a(TextView textView) {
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

    /* renamed from: c */
    public static StaticLayout m8230c(TextView textView, CharSequence charSequence, TextPaint textPaint) {
        StaticLayout staticLayout;
        if (textView instanceof FitTextView) {
            FitTextView fitTextView = (FitTextView) textView;
            staticLayout = new StaticLayout(charSequence, textPaint, m8229d(textView), m8232a(fitTextView), fitTextView.getLineSpacingMultiplierCompat(), fitTextView.getLineSpacingExtraCompat(), fitTextView.getIncludeFontPaddingCompat());
        } else {
            staticLayout = new StaticLayout(charSequence, textPaint, m8229d(textView), m8232a(textView), textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }
        boolean z = false;
        if (textView != null) {
            if (textView instanceof BaseTextView) {
                z = ((BaseTextView) textView).isSingleLine();
            } else if ((textView.getInputType() & 131072) == 131072) {
                z = true;
            }
        }
        if (z) {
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

    /* renamed from: d */
    public static int m8229d(TextView textView) {
        return (textView.getMeasuredWidth() - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight();
    }

    /* renamed from: b */
    public CharSequence m8231b(CharSequence charSequence, TextPaint textPaint) {
        int textWidth = this.f10425a.getTextWidth();
        boolean z = this.f10425a.f10423h;
        if (textWidth <= 0 || z) {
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
}
