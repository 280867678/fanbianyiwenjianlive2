package p067e.p170j.p171a.p172a.p205s0.p211q;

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
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.Map;

/* renamed from: e.j.a.a.s0.q.d */
/* loaded from: classes.dex */
public final class TtmlRenderUtil {
    /* renamed from: a */
    public static TtmlStyle m6799a(TtmlStyle eVar, String[] strArr, Map<String, TtmlStyle> map) {
        if (eVar == null && strArr == null) {
            return null;
        }
        int i = 0;
        if (eVar == null && strArr.length == 1) {
            return map.get(strArr[0]);
        }
        if (eVar == null && strArr.length > 1) {
            TtmlStyle eVar2 = new TtmlStyle();
            int length = strArr.length;
            while (i < length) {
                eVar2.m6793a(map.get(strArr[i]));
                i++;
            }
            return eVar2;
        } else if (eVar == null || strArr == null || strArr.length != 1) {
            if (!(eVar == null || strArr == null || strArr.length <= 1)) {
                int length2 = strArr.length;
                while (i < length2) {
                    eVar.m6793a(map.get(strArr[i]));
                    i++;
                }
            }
            return eVar;
        } else {
            eVar.m6793a(map.get(strArr[0]));
            return eVar;
        }
    }

    /* renamed from: a */
    public static void m6800a(SpannableStringBuilder spannableStringBuilder, int i, int i2, TtmlStyle eVar) {
        if (eVar.m6778g() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(eVar.m6778g()), i, i2, 33);
        }
        if (eVar.m6774k()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (eVar.m6773l()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (eVar.m6775j()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.m6789b()), i, i2, 33);
        }
        if (eVar.m6776i()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(eVar.m6797a()), i, i2, 33);
        }
        if (eVar.m6785c() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(eVar.m6785c()), i, i2, 33);
        }
        if (eVar.m6777h() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(eVar.m6777h()), i, i2, 33);
        }
        int e = eVar.m6780e();
        if (e == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) eVar.m6782d(), true), i, i2, 33);
        } else if (e == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.m6782d()), i, i2, 33);
        } else if (e == 3) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.m6782d() / 100.0f), i, i2, 33);
        }
    }

    /* renamed from: a */
    public static void m6801a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    /* renamed from: a */
    public static String m6798a(String str) {
        return str.replaceAll("\r\n", IOUtils.LINE_SEPARATOR_UNIX).replaceAll(" *\n *", IOUtils.LINE_SEPARATOR_UNIX).replaceAll(IOUtils.LINE_SEPARATOR_UNIX, ConstantUtils.PLACEHOLDER_STR_ONE).replaceAll("[ \t\\x0B\f\r]+", ConstantUtils.PLACEHOLDER_STR_ONE);
    }
}
