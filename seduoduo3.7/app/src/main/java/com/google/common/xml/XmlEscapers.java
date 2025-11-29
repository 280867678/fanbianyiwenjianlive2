package com.google.common.xml;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public class XmlEscapers {

    /* renamed from: a */
    public static final Escaper f26703a;

    /* renamed from: b */
    public static final Escaper f26704b;

    /* renamed from: c */
    public static final Escaper f26705c;

    static {
        Escapers.Builder a = Escapers.m17511a();
        a.m17508a((char) 0, (char) 65533);
        a.m17505a("�");
        for (char c = 0; c <= 31; c = (char) (c + 1)) {
            if (!(c == '\t' || c == '\n' || c == '\r')) {
                a.m17507a(c, "�");
            }
        }
        a.m17507a('&', "&amp;");
        a.m17507a('<', "&lt;");
        a.m17507a('>', "&gt;");
        f26704b = a.m17509a();
        a.m17507a('\'', "&apos;");
        a.m17507a('\"', "&quot;");
        f26703a = a.m17509a();
        a.m17507a('\t', "&#x9;");
        a.m17507a('\n', "&#xA;");
        a.m17507a('\r', "&#xD;");
        f26705c = a.m17509a();
    }
}
