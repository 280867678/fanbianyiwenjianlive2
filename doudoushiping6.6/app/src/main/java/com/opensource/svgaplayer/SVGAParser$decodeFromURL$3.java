package com.opensource.svgaplayer;

import com.opensource.svgaplayer.C11180g;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "", "it", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invoke"})
/* loaded from: classes4.dex */
public final class SVGAParser$decodeFromURL$3 extends Lambda implements AbstractC19518b<Exception, C19193bi> {
    final /* synthetic */ C11180g.AbstractC11184c $callback;
    final /* synthetic */ C11180g this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$3(C11180g gVar, C11180g.AbstractC11184c cVar) {
        super(1);
        this.this$0 = gVar;
        this.$callback = cVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* bridge */ /* synthetic */ C19193bi invoke(Exception exc) {
        invoke2(exc);
        return C19193bi.f59810a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@AbstractC21186d Exception it2) {
        C19563ae.m10736f(it2, "it");
        this.this$0.m34355a(it2, this.$callback);
    }
}
