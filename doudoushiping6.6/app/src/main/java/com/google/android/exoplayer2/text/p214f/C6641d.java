package com.google.android.exoplayer2.text.p214f;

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
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.text.f.d */
/* loaded from: classes4.dex */
final class C6641d {
    /* renamed from: a */
    public static C6642e m48579a(C6642e eVar, String[] strArr, Map<String, C6642e> map) {
        if (eVar == null && strArr == null) {
            return null;
        }
        int i = 0;
        if (eVar == null && strArr.length == 1) {
            return map.get(strArr[0]);
        }
        if (eVar == null && strArr.length > 1) {
            C6642e eVar2 = new C6642e();
            int length = strArr.length;
            while (i < length) {
                eVar2.m48567b(map.get(strArr[i]));
                i++;
            }
            return eVar2;
        } else if (eVar != null && strArr != null && strArr.length == 1) {
            return eVar.m48567b(map.get(strArr[0]));
        } else {
            if (!(eVar == null || strArr == null || strArr.length <= 1)) {
                int length2 = strArr.length;
                while (i < length2) {
                    eVar.m48567b(map.get(strArr[i]));
                    i++;
                }
            }
            return eVar;
        }
    }

    /* renamed from: a */
    public static void m48580a(SpannableStringBuilder spannableStringBuilder, int i, int i2, C6642e eVar) {
        if (eVar.m48577a() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(eVar.m48577a()), i, i2, 33);
        }
        if (eVar.m48569b()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (eVar.m48564c()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (eVar.m48558f()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.m48559e()), i, i2, 33);
        }
        if (eVar.m48556h()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(eVar.m48557g()), i, i2, 33);
        }
        if (eVar.m48561d() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(eVar.m48561d()), i, i2, 33);
        }
        if (eVar.m48554j() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(eVar.m48554j()), i, i2, 33);
        }
        int k = eVar.m48553k();
        if (k == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) eVar.m48552l(), true), i, i2, 33);
        } else if (k == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.m48552l()), i, i2, 33);
        } else if (k == 3) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.m48552l() / 100.0f), i, i2, 33);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m48581a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m48578a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", ConstantUtils.PLACEHOLDER_STR_ONE).replaceAll("[ \t\\x0B\f\r]+", ConstantUtils.PLACEHOLDER_STR_ONE);
    }

    private C6641d() {
    }
}
