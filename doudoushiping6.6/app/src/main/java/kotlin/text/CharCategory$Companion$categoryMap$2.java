package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC19741t;
import kotlin.collections.C19225au;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.p505i.C19455o;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, m10020e = {"<anonymous>", "", "", "Lkotlin/text/CharCategory;", "invoke"})
/* loaded from: classes.dex */
final class CharCategory$Companion$categoryMap$2 extends Lambda implements AbstractC19517a<Map<Integer, ? extends CharCategory>> {
    public static final CharCategory$Companion$categoryMap$2 INSTANCE = new CharCategory$Companion$categoryMap$2();

    CharCategory$Companion$categoryMap$2() {
        super(0);
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    @AbstractC21186d
    public final Map<Integer, ? extends CharCategory> invoke() {
        CharCategory[] values = CharCategory.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19455o.m11083c(C19225au.m13765a(values.length), 16));
        for (CharCategory charCategory : values) {
            linkedHashMap.put(Integer.valueOf(charCategory.getValue()), charCategory);
        }
        return linkedHashMap;
    }
}
