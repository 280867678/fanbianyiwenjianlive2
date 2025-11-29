package kotlin.text;

import g.i.a.b;
import g.i.b.d;
import g.j.j;
import kotlin.jvm.internal.Lambda;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements b<j, String> {
    public final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$splitToSequence$1(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    public final String invoke(j jVar) {
        d.b(jVar, "it");
        return StringsKt__StringsKt.a(this.$this_splitToSequence, jVar);
    }
}
