package kotlin.text;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p505i.C19448k;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m10020e = {"<anonymous>", "", "it", "Lkotlin/ranges/IntRange;", "invoke"})
/* loaded from: classes.dex */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements AbstractC19518b<C19448k, String> {
    final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$splitToSequence$1(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    @AbstractC21186d
    public final String invoke(@AbstractC21186d C19448k it2) {
        C19563ae.m10736f(it2, "it");
        return C19769o.m9660b(this.$this_splitToSequence, it2);
    }
}
