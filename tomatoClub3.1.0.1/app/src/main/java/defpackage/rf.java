package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.Map;

/* compiled from: TtmlRenderUtil.java */
/* renamed from: rf  reason: default package */
/* loaded from: classes.dex */
final class rf {
    public static sf a(sf sfVar, String[] strArr, Map<String, sf> map) {
        if (sfVar == null && strArr == null) {
            return null;
        }
        int i = 0;
        if (sfVar == null && strArr.length == 1) {
            return map.get(strArr[0]);
        }
        if (sfVar == null && strArr.length > 1) {
            sf sfVar2 = new sf();
            int length = strArr.length;
            while (i < length) {
                sfVar2.a(map.get(strArr[i]));
                i++;
            }
            return sfVar2;
        } else if (sfVar == null || strArr == null || strArr.length != 1) {
            if (!(sfVar == null || strArr == null || strArr.length <= 1)) {
                int length2 = strArr.length;
                while (i < length2) {
                    sfVar.a(map.get(strArr[i]));
                    i++;
                }
            }
            return sfVar;
        } else {
            sfVar.a(map.get(strArr[0]));
            return sfVar;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, sf sfVar) {
        if (sfVar.g() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(sfVar.g()), i, i2, 33);
        }
        if (sfVar.k()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (sfVar.l()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (sfVar.j()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(sfVar.b()), i, i2, 33);
        }
        if (sfVar.i()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(sfVar.a()), i, i2, 33);
        }
        if (sfVar.c() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(sfVar.c()), i, i2, 33);
        }
        if (sfVar.h() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(sfVar.h()), i, i2, 33);
        }
        int e = sfVar.e();
        if (e == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) sfVar.d(), true), i, i2, 33);
        } else if (e == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(sfVar.d()), i, i2, 33);
        } else if (e == 3) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(sfVar.d() / 100.0f), i, i2, 33);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }
}
