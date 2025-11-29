package kotlin.text;

import java.util.Set;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087\b\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¨\u0006\u0007"}, m10020e = {"toRegex", "Lkotlin/text/Regex;", "", "options", "", "Lkotlin/text/RegexOption;", "option", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.r */
/* loaded from: classes3.dex */
public class C19772r extends C19771q {
    @AbstractC19477f
    /* renamed from: b */
    private static final Regex m9877b(@AbstractC21186d String str) {
        return new Regex(str);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Regex m9878a(@AbstractC21186d String str, RegexOption regexOption) {
        return new Regex(str, regexOption);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Regex m9879a(@AbstractC21186d String str, Set<? extends RegexOption> set) {
        return new Regex(str, set);
    }
}
