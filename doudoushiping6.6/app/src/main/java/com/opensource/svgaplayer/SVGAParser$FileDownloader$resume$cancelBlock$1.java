package com.opensource.svgaplayer;

import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19517a;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "invoke"})
/* loaded from: classes4.dex */
final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements AbstractC19517a<C19193bi> {
    final /* synthetic */ Ref.BooleanRef $cancelled;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$FileDownloader$resume$cancelBlock$1(Ref.BooleanRef booleanRef) {
        super(0);
        this.$cancelled = booleanRef;
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$cancelled.element = true;
    }
}
