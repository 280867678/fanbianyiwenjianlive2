package tencent.p049at;

import java.nio.charset.Charset;
import tencent.p703vs.C5964j;

/* renamed from: tencent.at.a */
/* loaded from: classes.dex */
public final class Charsets {

    /* renamed from: a */
    public static final Charset f5648a;

    static {
        Charset forName = Charset.forName("UTF-8");
        C5964j.m2154d(forName, "forName(\"UTF-8\")");
        f5648a = forName;
        C5964j.m2154d(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        C5964j.m2154d(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        C5964j.m2154d(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        C5964j.m2154d(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        C5964j.m2154d(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
