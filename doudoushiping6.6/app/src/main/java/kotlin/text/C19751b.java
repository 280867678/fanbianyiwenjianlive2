package kotlin.text;

import kotlin.AbstractC19145ae;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.p505i.C19448k;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0001\u001a\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000\u001a\r\u0010\u000e\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0010\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0011\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0012\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0013\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0014\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0015\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0016\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0017\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0018\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u0019\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u001a\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\r\u0010\u001b\u001a\u00020\u000f*\u00020\u0002H\u0087\b\u001a\n\u0010\u001c\u001a\u00020\u000f*\u00020\u0002\u001a\r\u0010\u001d\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\u001e\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\u001f\u001a\u00020\u0002*\u00020\u0002H\u0087\b\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006 "}, m10020e = {"category", "Lkotlin/text/CharCategory;", "", "getCategory", "(C)Lkotlin/text/CharCategory;", "directionality", "Lkotlin/text/CharDirectionality;", "getDirectionality", "(C)Lkotlin/text/CharDirectionality;", "checkRadix", "", "radix", "digitOf", "char", "isDefined", "", "isDigit", "isHighSurrogate", "isISOControl", "isIdentifierIgnorable", "isJavaIdentifierPart", "isJavaIdentifierStart", "isLetter", "isLetterOrDigit", "isLowSurrogate", "isLowerCase", "isTitleCase", "isUpperCase", "isWhitespace", "toLowerCase", "toTitleCase", "toUpperCase", "kotlin-stdlib"}, m10019f = "kotlin/text/CharsKt", m10017h = 1)
/* renamed from: kotlin.text.b */
/* loaded from: classes.dex */
public class C19751b {
    @AbstractC19477f
    /* renamed from: d */
    private static final boolean m9979d(char c) {
        return Character.isDefined(c);
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final boolean m9978e(char c) {
        return Character.isLetter(c);
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final boolean m9977f(char c) {
        return Character.isLetterOrDigit(c);
    }

    @AbstractC19477f
    /* renamed from: g */
    private static final boolean m9976g(char c) {
        return Character.isDigit(c);
    }

    @AbstractC19477f
    /* renamed from: h */
    private static final boolean m9975h(char c) {
        return Character.isIdentifierIgnorable(c);
    }

    @AbstractC19477f
    /* renamed from: i */
    private static final boolean m9974i(char c) {
        return Character.isISOControl(c);
    }

    @AbstractC19477f
    /* renamed from: j */
    private static final boolean m9973j(char c) {
        return Character.isJavaIdentifierPart(c);
    }

    @AbstractC19477f
    /* renamed from: k */
    private static final boolean m9972k(char c) {
        return Character.isJavaIdentifierStart(c);
    }

    /* renamed from: a */
    public static final boolean m9984a(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    @AbstractC19477f
    /* renamed from: l */
    private static final boolean m9971l(char c) {
        return Character.isUpperCase(c);
    }

    @AbstractC19477f
    /* renamed from: m */
    private static final boolean m9970m(char c) {
        return Character.isLowerCase(c);
    }

    @AbstractC19477f
    /* renamed from: n */
    private static final char m9969n(char c) {
        return Character.toUpperCase(c);
    }

    @AbstractC19477f
    /* renamed from: o */
    private static final char m9968o(char c) {
        return Character.toLowerCase(c);
    }

    @AbstractC19477f
    /* renamed from: p */
    private static final boolean m9967p(char c) {
        return Character.isTitleCase(c);
    }

    @AbstractC19477f
    /* renamed from: q */
    private static final char m9966q(char c) {
        return Character.toTitleCase(c);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharCategory m9981b(char c) {
        return CharCategory.Companion.m10015a(Character.getType(c));
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharDirectionality m9980c(char c) {
        return CharDirectionality.Companion.m10013a(Character.getDirectionality(c));
    }

    @AbstractC19477f
    /* renamed from: r */
    private static final boolean m9965r(char c) {
        return Character.isHighSurrogate(c);
    }

    @AbstractC19477f
    /* renamed from: s */
    private static final boolean m9964s(char c) {
        return Character.isLowSurrogate(c);
    }

    /* renamed from: a */
    public static final int m9983a(char c, int i) {
        return Character.digit((int) c, i);
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final int m9982a(int i) {
        if (2 <= i && 36 >= i) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C19448k(2, 36));
    }
}
