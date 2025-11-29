package kotlin.text;

import kotlin.jvm.internal.Lambda;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;
import p509g.p518j.C6248j;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements AbstractC6237b<C6248j, String> {
    public final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$splitToSequence$1(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    public final String invoke(C6248j jVar) {
        Intrinsics.m373b(jVar, "it");
        return StringsKt__StringsKt.m77a(this.$this_splitToSequence, jVar);
    }
}
