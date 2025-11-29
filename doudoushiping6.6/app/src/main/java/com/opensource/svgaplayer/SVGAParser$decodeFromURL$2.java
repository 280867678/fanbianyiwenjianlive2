package com.opensource.svgaplayer;

import com.opensource.svgaplayer.C11180g;
import java.io.InputStream;
import java.net.URL;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m10020e = {"<anonymous>", "", "it", "Ljava/io/InputStream;", "invoke"})
/* loaded from: classes4.dex */
public final class SVGAParser$decodeFromURL$2 extends Lambda implements AbstractC19518b<InputStream, C19193bi> {
    final /* synthetic */ C11180g.AbstractC11184c $callback;
    final /* synthetic */ URL $url;
    final /* synthetic */ C11180g this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$2(C11180g gVar, URL url, C11180g.AbstractC11184c cVar) {
        super(1);
        this.this$0 = gVar;
        this.$url = url;
        this.$callback = cVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* bridge */ /* synthetic */ C19193bi invoke(InputStream inputStream) {
        invoke2(inputStream);
        return C19193bi.f59810a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@AbstractC21186d InputStream it2) {
        C19563ae.m10736f(it2, "it");
        C11180g gVar = this.this$0;
        C11180g.m34365a(gVar, it2, gVar.m34352a(this.$url), this.$callback, false, 8, null);
    }
}
