package kotlin.text;

import com.one.cucumber.constants.C8903d;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0005\n\u0002\u0010\u0019\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u0002\u001a\u001d\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0087\b\u001a\u0012\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u0007\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000bH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\fH\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\rH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000eH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000fH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0010H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0011H\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012H\u0087\b\u001a%\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u000e\u0010\u0003\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0087\b\u001a\u0014\u0010\u0013\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u0007H\u0007\u001a!\u0010\u0014\u001a\u00020\u0015*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\n¨\u0006\u0017"}, m10020e = {"appendln", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "value", "", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuffer;", "", "", "", "", "", "", "", "", "", "", "clear", "set", "", C8903d.f28972f, "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.s */
/* loaded from: classes3.dex */
class C19773s extends C19772r {
    @AbstractC19477f
    /* renamed from: a */
    private static final void m9867a(@AbstractC21186d StringBuilder set, int i, char c) {
        C19563ae.m10736f(set, "$this$set");
        set.setCharAt(i, c);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final StringBuilder m9873a(@AbstractC21186d StringBuilder clear) {
        C19563ae.m10736f(clear, "$this$clear");
        clear.setLength(0);
        return clear;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final Appendable m9876a(@AbstractC21186d Appendable appendln) {
        C19563ae.m10736f(appendln, "$this$appendln");
        Appendable append = appendln.append(C19747aa.f60335a);
        C19563ae.m10749b(append, "append(SystemProperties.LINE_SEPARATOR)");
        return append;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Appendable m9874a(@AbstractC21186d Appendable appendable, CharSequence charSequence) {
        Appendable append = appendable.append(charSequence);
        C19563ae.m10749b(append, "append(value)");
        return C19769o.m9876a(append);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Appendable m9875a(@AbstractC21186d Appendable appendable, char c) {
        Appendable append = appendable.append(c);
        C19563ae.m10749b(append, "append(value)");
        return C19769o.m9876a(append);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final StringBuilder m9857b(@AbstractC21186d StringBuilder appendln) {
        C19563ae.m10736f(appendln, "$this$appendln");
        appendln.append(C19747aa.f60335a);
        C19563ae.m10749b(appendln, "append(SystemProperties.LINE_SEPARATOR)");
        return appendln;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9862a(@AbstractC21186d StringBuilder sb, StringBuffer stringBuffer) {
        sb.append(stringBuffer);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9865a(@AbstractC21186d StringBuilder sb, CharSequence charSequence) {
        sb.append(charSequence);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9863a(@AbstractC21186d StringBuilder sb, String str) {
        sb.append(str);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9864a(@AbstractC21186d StringBuilder sb, Object obj) {
        sb.append(obj);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9861a(@AbstractC21186d StringBuilder sb, StringBuilder sb2) {
        sb.append((CharSequence) sb2);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9858a(@AbstractC21186d StringBuilder sb, char[] cArr) {
        sb.append(cArr);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9871a(@AbstractC21186d StringBuilder sb, char c) {
        sb.append(c);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9859a(@AbstractC21186d StringBuilder sb, boolean z) {
        sb.append(z);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9868a(@AbstractC21186d StringBuilder sb, int i) {
        sb.append(i);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9860a(@AbstractC21186d StringBuilder sb, short s) {
        sb.append((int) s);
        C19563ae.m10749b(sb, "append(value.toInt())");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9872a(@AbstractC21186d StringBuilder sb, byte b) {
        sb.append((int) b);
        C19563ae.m10749b(sb, "append(value.toInt())");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9866a(@AbstractC21186d StringBuilder sb, long j) {
        sb.append(j);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9869a(@AbstractC21186d StringBuilder sb, float f) {
        sb.append(f);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final StringBuilder m9870a(@AbstractC21186d StringBuilder sb, double d) {
        sb.append(d);
        C19563ae.m10749b(sb, "append(value)");
        return C19769o.m9857b(sb);
    }
}
