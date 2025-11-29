package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;

@GwtCompatible
/* loaded from: classes2.dex */
public final class UrlEscapers {

    /* renamed from: a */
    public static final Escaper f26220a = new PercentEscaper("-_.*", true);

    /* renamed from: b */
    public static final Escaper f26221b = new PercentEscaper("-._~!$'()*,;&=@:+", false);

    /* renamed from: c */
    public static final Escaper f26222c = new PercentEscaper("-._~!$'()*,;&=@:+/?", false);
}
