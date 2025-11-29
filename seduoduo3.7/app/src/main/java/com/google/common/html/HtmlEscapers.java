package com.google.common.html;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

@GwtCompatible
/* loaded from: classes2.dex */
public final class HtmlEscapers {

    /* renamed from: a */
    public static final Escaper f25937a = Escapers.m17511a().m17507a('\"', "&quot;").m17507a('\'', "&#39;").m17507a('&', "&amp;").m17507a('<', "&lt;").m17507a('>', "&gt;").m17509a();
}
