package kotlin.text;

import java.nio.charset.Charset;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\b¨\u0006\u0004"}, m10020e = {"charset", "Ljava/nio/charset/Charset;", "charsetName", "", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "CharsetsKt")
/* renamed from: kotlin.text.e */
/* loaded from: classes.dex */
public final class C19754e {
    @AbstractC19477f
    /* renamed from: a */
    private static final Charset m9956a(String str) {
        Charset forName = Charset.forName(str);
        C19563ae.m10749b(forName, "Charset.forName(charsetName)");
        return forName;
    }
}
