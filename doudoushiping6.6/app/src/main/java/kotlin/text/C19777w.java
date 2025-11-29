package kotlin.text;

import com.one.cucumber.constants.C8903d;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19424h;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.collections.AbstractC19220ap;
import kotlin.collections.AbstractC19255d;
import kotlin.collections.C19273l;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.AbstractC19478g;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19575aq;
import kotlin.p505i.C19448k;
import kotlin.sequences.C19713p;
import org.eclipse.jetty.http.C20551j;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0011\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0087\b\u001a\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0087\b\u001a\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\u0019\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087\b\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0087\b\u001a)\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0087\b\u001a\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0087\b\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0087\b\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0087\b\u001a\n\u0010\u0017\u001a\u00020\u0002*\u00020\u0002\u001a\u0014\u0010\u0017\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0007\u001a\u0015\u0010\u001a\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0011H\u0087\b\u001a\u0015\u0010\u001c\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0011H\u0087\b\u001a\u001d\u0010\u001d\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0087\b\u001a\u001c\u0010 \u001a\u00020\u0011*\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a\f\u0010$\u001a\u00020\u0002*\u00020\u0014H\u0007\u001a \u0010$\u001a\u00020\u0002*\u00020\u00142\b\b\u0002\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u0011H\u0007\u001a\u0015\u0010&\u001a\u00020#*\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0087\b\u001a\u0015\u0010&\u001a\u00020#*\u00020\u00022\u0006\u0010'\u001a\u00020(H\u0087\b\u001a\n\u0010)\u001a\u00020\u0002*\u00020\u0002\u001a\u0014\u0010)\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0007\u001a\f\u0010*\u001a\u00020\u0002*\u00020\rH\u0007\u001a*\u0010*\u001a\u00020\u0002*\u00020\r2\b\b\u0002\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020#H\u0007\u001a\f\u0010,\u001a\u00020\r*\u00020\u0002H\u0007\u001a*\u0010,\u001a\u00020\r*\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020#H\u0007\u001a\u001c\u0010-\u001a\u00020#*\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a \u0010/\u001a\u00020#*\u0004\u0018\u00010\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a2\u00100\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010302\"\u0004\u0018\u000103H\u0087\b¢\u0006\u0002\u00104\u001a*\u00100\u001a\u00020\u0002*\u00020\u00022\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010302\"\u0004\u0018\u000103H\u0087\b¢\u0006\u0002\u00105\u001a:\u00100\u001a\u00020\u0002*\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00022\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010302\"\u0004\u0018\u000103H\u0087\b¢\u0006\u0002\u00106\u001a2\u00100\u001a\u00020\u0002*\u00020\u00042\u0006\u00100\u001a\u00020\u00022\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010302\"\u0004\u0018\u000103H\u0087\b¢\u0006\u0002\u00107\u001a\r\u00108\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\n\u00109\u001a\u00020#*\u00020(\u001a\u001d\u0010:\u001a\u00020\u0011*\u00020\u00022\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0011H\u0081\b\u001a\u001d\u0010:\u001a\u00020\u0011*\u00020\u00022\u0006\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0011H\u0081\b\u001a\u001d\u0010?\u001a\u00020\u0011*\u00020\u00022\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0011H\u0081\b\u001a\u001d\u0010?\u001a\u00020\u0011*\u00020\u00022\u0006\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0011H\u0081\b\u001a\u001d\u0010@\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u0011H\u0087\b\u001a4\u0010B\u001a\u00020#*\u00020(2\u0006\u0010C\u001a\u00020\u00112\u0006\u0010!\u001a\u00020(2\u0006\u0010D\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020#\u001a4\u0010B\u001a\u00020#*\u00020\u00022\u0006\u0010C\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020#\u001a\u0012\u0010E\u001a\u00020\u0002*\u00020(2\u0006\u0010F\u001a\u00020\u0011\u001a$\u0010G\u001a\u00020\u0002*\u00020\u00022\u0006\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020<2\b\b\u0002\u0010\"\u001a\u00020#\u001a$\u0010G\u001a\u00020\u0002*\u00020\u00022\u0006\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a$\u0010L\u001a\u00020\u0002*\u00020\u00022\u0006\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020<2\b\b\u0002\u0010\"\u001a\u00020#\u001a$\u0010L\u001a\u00020\u0002*\u00020\u00022\u0006\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a\"\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020N*\u00020(2\u0006\u0010O\u001a\u00020P2\b\b\u0002\u0010Q\u001a\u00020\u0011\u001a\u001c\u0010R\u001a\u00020#*\u00020\u00022\u0006\u0010S\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#\u001a$\u0010R\u001a\u00020#*\u00020\u00022\u0006\u0010S\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020#\u001a\u0015\u0010T\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0011H\u0087\b\u001a\u001d\u0010T\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0087\b\u001a\u0017\u0010U\u001a\u00020\r*\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0087\b\u001a\r\u0010V\u001a\u00020\u0014*\u00020\u0002H\u0087\b\u001a3\u0010V\u001a\u00020\u0014*\u00020\u00022\u0006\u0010W\u001a\u00020\u00142\b\b\u0002\u0010X\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u0011H\u0087\b\u001a \u0010V\u001a\u00020\u0014*\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u0011H\u0007\u001a\r\u0010Y\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\u0015\u0010Y\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0087\b\u001a\u0017\u0010Z\u001a\u00020P*\u00020\u00022\b\b\u0002\u0010[\u001a\u00020\u0011H\u0087\b\u001a\r\u0010\\\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\u0015\u0010\\\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0087\b\"%\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006]"}, m10020e = {"CASE_INSENSITIVE_ORDER", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "Lkotlin/String$Companion;", "getCASE_INSENSITIVE_ORDER", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;", "String", "stringBuffer", "Ljava/lang/StringBuffer;", "stringBuilder", "Ljava/lang/StringBuilder;", C20551j.f63434i, "", "charset", "Ljava/nio/charset/Charset;", "offset", "", "length", "chars", "", "codePoints", "", "capitalize", "locale", "Ljava/util/Locale;", "codePointAt", C8903d.f28972f, "codePointBefore", "codePointCount", "beginIndex", "endIndex", "compareTo", "other", "ignoreCase", "", "concatToString", "startIndex", "contentEquals", "charSequence", "", "decapitalize", "decodeToString", "throwOnInvalidSequence", "encodeToByteArray", "endsWith", "suffix", "equals", "format", "args", "", "", "(Ljava/lang/String;Ljava/util/Locale;[Ljava/lang/Object;)Ljava/lang/String;", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "(Lkotlin/jvm/internal/StringCompanionObject;Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "(Lkotlin/jvm/internal/StringCompanionObject;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "intern", "isBlank", "nativeIndexOf", "ch", "", "fromIndex", "str", "nativeLastIndexOf", "offsetByCodePoints", "codePointOffset", "regionMatches", "thisOffset", "otherOffset", "repeat", "n", "replace", "oldChar", "newChar", "oldValue", "newValue", "replaceFirst", "split", "", "regex", "Ljava/util/regex/Pattern;", "limit", "startsWith", "prefix", "substring", "toByteArray", "toCharArray", "destination", "destinationOffset", "toLowerCase", "toPattern", "flags", "toUpperCase", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.w */
/* loaded from: classes3.dex */
public class C19777w extends C19776v {
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9807a(@AbstractC21186d String str, char c, int i) {
        if (str != null) {
            return str.indexOf(c, i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final int m9798a(@AbstractC21186d String str, String str2, int i) {
        if (str != null) {
            return str.indexOf(str2, i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final int m9767b(@AbstractC21186d String str, char c, int i) {
        if (str != null) {
            return str.lastIndexOf(c, i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final int m9765b(@AbstractC21186d String str, String str2, int i) {
        if (str != null) {
            return str.lastIndexOf(str2, i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m9792a(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9793a(str, str2, z);
    }

    /* renamed from: a */
    public static final boolean m9793a(@AbstractC21187e String str, @AbstractC21187e String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        if (!z) {
            return str.equals(str2);
        }
        return str.equalsIgnoreCase(str2);
    }

    /* renamed from: a */
    public static /* synthetic */ String m9808a(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return C19769o.m9809a(str, c, c2, z);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9809a(@AbstractC21186d String replace, char c, char c2, boolean z) {
        C19563ae.m10736f(replace, "$this$replace");
        if (z) {
            return C19713p.m10155a(C19769o.m9698a(replace, new char[]{c}, z, 0, 4, (Object) null), String.valueOf(c2), null, null, 0, null, null, 62, null);
        }
        String replace2 = replace.replace(c, c2);
        C19563ae.m10749b(replace2, "(this as java.lang.Strin…replace(oldChar, newChar)");
        return replace2;
    }

    /* renamed from: a */
    public static /* synthetic */ String m9794a(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return C19769o.m9795a(str, str2, str3, z);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9795a(@AbstractC21186d String replace, @AbstractC21186d String oldValue, @AbstractC21186d String newValue, boolean z) {
        C19563ae.m10736f(replace, "$this$replace");
        C19563ae.m10736f(oldValue, "oldValue");
        C19563ae.m10736f(newValue, "newValue");
        return C19713p.m10155a(C19769o.m9694a(replace, new String[]{oldValue}, z, 0, 4, (Object) null), newValue, null, null, 0, null, null, 62, null);
    }

    /* renamed from: b */
    public static /* synthetic */ String m9768b(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return C19769o.m9769b(str, c, c2, z);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9769b(@AbstractC21186d String replaceFirst, char c, char c2, boolean z) {
        C19563ae.m10736f(replaceFirst, "$this$replaceFirst");
        String str = replaceFirst;
        int a = C19769o.m9735a((CharSequence) str, c, 0, z, 2, (Object) null);
        return a < 0 ? replaceFirst : C19769o.m9728a((CharSequence) str, a, a + 1, (CharSequence) String.valueOf(c2)).toString();
    }

    /* renamed from: b */
    public static /* synthetic */ String m9763b(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return C19769o.m9764b(str, str2, str3, z);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9764b(@AbstractC21186d String replaceFirst, @AbstractC21186d String oldValue, @AbstractC21186d String newValue, boolean z) {
        C19563ae.m10736f(replaceFirst, "$this$replaceFirst");
        C19563ae.m10736f(oldValue, "oldValue");
        C19563ae.m10736f(newValue, "newValue");
        String str = replaceFirst;
        int a = C19769o.m9718a((CharSequence) str, oldValue, 0, z, 2, (Object) null);
        return a < 0 ? replaceFirst : C19769o.m9728a((CharSequence) str, a, oldValue.length() + a, (CharSequence) newValue).toString();
    }

    @AbstractC19477f
    /* renamed from: n */
    private static final String m9740n(@AbstractC21186d String str) {
        if (str != null) {
            String upperCase = str.toUpperCase();
            C19563ae.m10749b(upperCase, "(this as java.lang.String).toUpperCase()");
            return upperCase;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: o */
    private static final String m9739o(@AbstractC21186d String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase();
            C19563ae.m10749b(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final String m9773a(@AbstractC21186d char[] concatToString) {
        C19563ae.m10736f(concatToString, "$this$concatToString");
        return new String(concatToString);
    }

    /* renamed from: a */
    public static /* synthetic */ String m9771a(char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = cArr.length;
        }
        return C19769o.m9772a(cArr, i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final String m9772a(@AbstractC21186d char[] concatToString, int i, int i2) {
        C19563ae.m10736f(concatToString, "$this$concatToString");
        AbstractC19255d.f59850a.m13568b(i, i2, concatToString.length);
        return new String(concatToString, i, i2 - i);
    }

    /* renamed from: a */
    public static /* synthetic */ char[] m9805a(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return C19769o.m9806a(str, i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final char[] m9806a(@AbstractC21186d String toCharArray, int i, int i2) {
        C19563ae.m10736f(toCharArray, "$this$toCharArray");
        AbstractC19255d.f59850a.m13568b(i, i2, toCharArray.length());
        char[] cArr = new char[i2 - i];
        toCharArray.getChars(i, i2, cArr, 0);
        return cArr;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final String m9779a(@AbstractC21186d byte[] decodeToString) {
        C19563ae.m10736f(decodeToString, "$this$decodeToString");
        return new String(decodeToString, C19753d.f60377a);
    }

    /* renamed from: a */
    public static /* synthetic */ String m9775a(byte[] bArr, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9776a(bArr, i, i2, z);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final String m9776a(@AbstractC21186d byte[] decodeToString, int i, int i2, boolean z) {
        C19563ae.m10736f(decodeToString, "$this$decodeToString");
        AbstractC19255d.f59850a.m13568b(i, i2, decodeToString.length);
        if (!z) {
            return new String(decodeToString, i, i2 - i, C19753d.f60377a);
        }
        String charBuffer = C19753d.f60377a.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(decodeToString, i, i2 - i)).toString();
        C19563ae.m10749b(charBuffer, "decoder.decode(ByteBuffe…- startIndex)).toString()");
        return charBuffer;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: k */
    public static final byte[] m9743k(@AbstractC21186d String encodeToByteArray) {
        C19563ae.m10736f(encodeToByteArray, "$this$encodeToByteArray");
        byte[] bytes = encodeToByteArray.getBytes(C19753d.f60377a);
        C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: a */
    public static /* synthetic */ byte[] m9802a(String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9803a(str, i, i2, z);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    /* renamed from: a */
    public static final byte[] m9803a(@AbstractC21186d String encodeToByteArray, int i, int i2, boolean z) {
        C19563ae.m10736f(encodeToByteArray, "$this$encodeToByteArray");
        AbstractC19255d.f59850a.m13568b(i, i2, encodeToByteArray.length());
        if (!z) {
            String substring = encodeToByteArray.substring(i, i2);
            C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Charset charset = C19753d.f60377a;
            if (substring != null) {
                byte[] bytes = substring.getBytes(charset);
                C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
                return bytes;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        ByteBuffer encode = C19753d.f60377a.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).encode(CharBuffer.wrap(encodeToByteArray, i, i2));
        if (encode.hasArray() && encode.arrayOffset() == 0) {
            int remaining = encode.remaining();
            byte[] array = encode.array();
            if (array == null) {
                C19563ae.m10770a();
            }
            if (remaining == array.length) {
                byte[] array2 = encode.array();
                C19563ae.m10749b(array2, "byteBuffer.array()");
                return array2;
            }
        }
        byte[] bArr = new byte[encode.remaining()];
        encode.get(bArr);
        return bArr;
    }

    @AbstractC19477f
    /* renamed from: p */
    private static final char[] m9738p(@AbstractC21186d String str) {
        if (str != null) {
            char[] charArray = str.toCharArray();
            C19563ae.m10749b(charArray, "(this as java.lang.String).toCharArray()");
            return charArray;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    static /* synthetic */ char[] m9785a(String str, char[] cArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = str.length();
        }
        if (str != null) {
            str.getChars(i2, i3, cArr, i);
            return cArr;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final char[] m9786a(@AbstractC21186d String str, char[] cArr, int i, int i2, int i3) {
        if (str != null) {
            str.getChars(i2, i3, cArr, i);
            return cArr;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9784a(@AbstractC21186d String str, Object... objArr) {
        String format = String.format(str, Arrays.copyOf(objArr, objArr.length));
        C19563ae.m10749b(format, "java.lang.String.format(this, *args)");
        return format;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9781a(@AbstractC21186d C19575aq aqVar, String str, Object... objArr) {
        String format = String.format(str, Arrays.copyOf(objArr, objArr.length));
        C19563ae.m10749b(format, "java.lang.String.format(format, *args)");
        return format;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9787a(@AbstractC21186d String str, Locale locale, Object... objArr) {
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        C19563ae.m10749b(format, "java.lang.String.format(locale, this, *args)");
        return format;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9780a(@AbstractC21186d C19575aq aqVar, Locale locale, String str, Object... objArr) {
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        C19563ae.m10749b(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    /* renamed from: a */
    public static /* synthetic */ List m9810a(CharSequence charSequence, Pattern pattern, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return C19769o.m9811a(charSequence, pattern, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final List<String> m9811a(@AbstractC21186d CharSequence split, @AbstractC21186d Pattern regex, int i) {
        C19563ae.m10736f(split, "$this$split");
        C19563ae.m10736f(regex, "regex");
        if (i >= 0) {
            if (i == 0) {
                i = -1;
            }
            String[] split2 = regex.split(split, i);
            C19563ae.m10749b(split2, "regex.split(this, if (limit == 0) -1 else limit)");
            return C19273l.m13346d((Object[]) split2);
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final String m9747f(@AbstractC21186d String str, int i) {
        if (str != null) {
            String substring = str.substring(i);
            C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9766b(@AbstractC21186d String str, int i, int i2) {
        if (str != null) {
            String substring = str.substring(i, i2);
            C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m9761b(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9762b(str, str2, z);
    }

    /* renamed from: b */
    public static final boolean m9762b(@AbstractC21186d String startsWith, @AbstractC21186d String prefix, boolean z) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(prefix, "prefix");
        if (!z) {
            return startsWith.startsWith(prefix);
        }
        return C19769o.m9801a(startsWith, 0, prefix, 0, prefix.length(), z);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m9796a(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9797a(str, str2, i, z);
    }

    /* renamed from: a */
    public static final boolean m9797a(@AbstractC21186d String startsWith, @AbstractC21186d String prefix, int i, boolean z) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(prefix, "prefix");
        if (!z) {
            return startsWith.startsWith(prefix, i);
        }
        return C19769o.m9801a(startsWith, i, prefix, 0, prefix.length(), z);
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m9754c(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9755c(str, str2, z);
    }

    /* renamed from: c */
    public static final boolean m9755c(@AbstractC21186d String endsWith, @AbstractC21186d String suffix, boolean z) {
        C19563ae.m10736f(endsWith, "$this$endsWith");
        C19563ae.m10736f(suffix, "suffix");
        if (!z) {
            return endsWith.endsWith(suffix);
        }
        return C19769o.m9801a(endsWith, endsWith.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9777a(byte[] bArr, int i, int i2, Charset charset) {
        return new String(bArr, i, i2, charset);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9774a(byte[] bArr, Charset charset) {
        return new String(bArr, charset);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9778a(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, C19753d.f60377a);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9759b(byte[] bArr) {
        return new String(bArr, C19753d.f60377a);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9758b(char[] cArr) {
        return new String(cArr);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9757b(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9770a(int[] iArr, int i, int i2) {
        return new String(iArr, i, i2);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9783a(StringBuffer stringBuffer) {
        return new String(stringBuffer);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final String m9752c(StringBuilder sb) {
        return new String(sb);
    }

    @AbstractC19477f
    /* renamed from: g */
    private static final int m9746g(@AbstractC21186d String str, int i) {
        if (str != null) {
            return str.codePointAt(i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: h */
    private static final int m9745h(@AbstractC21186d String str, int i) {
        if (str != null) {
            return str.codePointBefore(i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final int m9756c(@AbstractC21186d String str, int i, int i2) {
        if (str != null) {
            return str.codePointCount(i, i2);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: d */
    public static /* synthetic */ int m9749d(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9750d(str, str2, z);
    }

    /* renamed from: d */
    public static final int m9750d(@AbstractC21186d String compareTo, @AbstractC21186d String other, boolean z) {
        C19563ae.m10736f(compareTo, "$this$compareTo");
        C19563ae.m10736f(other, "other");
        if (z) {
            return compareTo.compareToIgnoreCase(other);
        }
        return compareTo.compareTo(other);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m9799a(@AbstractC21186d String str, CharSequence charSequence) {
        if (str != null) {
            return str.contentEquals(charSequence);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m9791a(@AbstractC21186d String str, StringBuffer stringBuffer) {
        if (str != null) {
            return str.contentEquals(stringBuffer);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: q */
    private static final String m9737q(@AbstractC21186d String str) {
        if (str != null) {
            String intern = str.intern();
            C19563ae.m10749b(intern, "(this as java.lang.String).intern()");
            return intern;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    public static final boolean m9815a(@AbstractC21186d CharSequence isBlank) {
        boolean z;
        C19563ae.m10736f(isBlank, "$this$isBlank");
        if (isBlank.length() != 0) {
            C19448k f = C19769o.m9592f(isBlank);
            if (!(f instanceof Collection) || !((Collection) f).isEmpty()) {
                Iterator<Integer> it2 = f.iterator();
                while (it2.hasNext()) {
                    if (!C19746a.m9984a(isBlank.charAt(((AbstractC19220ap) it2).mo10610b()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final int m9751d(@AbstractC21186d String str, int i, int i2) {
        if (str != null) {
            return str.offsetByCodePoints(i, i2);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    public static final boolean m9813a(@AbstractC21186d CharSequence regionMatches, int i, @AbstractC21186d CharSequence other, int i2, int i3, boolean z) {
        C19563ae.m10736f(regionMatches, "$this$regionMatches");
        C19563ae.m10736f(other, "other");
        if (!(regionMatches instanceof String) || !(other instanceof String)) {
            return C19769o.m9669b(regionMatches, i, other, i2, i3, z);
        }
        return C19769o.m9801a((String) regionMatches, i, (String) other, i2, i3, z);
    }

    /* renamed from: a */
    public static final boolean m9801a(@AbstractC21186d String regionMatches, int i, @AbstractC21186d String other, int i2, int i3, boolean z) {
        C19563ae.m10736f(regionMatches, "$this$regionMatches");
        C19563ae.m10736f(other, "other");
        if (!z) {
            return regionMatches.regionMatches(i, other, i2, i3);
        }
        return regionMatches.regionMatches(z, i, other, i2, i3);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final String m9753c(@AbstractC21186d String str, Locale locale) {
        if (str != null) {
            String lowerCase = str.toLowerCase(locale);
            C19563ae.m10749b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final String m9748d(@AbstractC21186d String str, Locale locale) {
        if (str != null) {
            String upperCase = str.toUpperCase(locale);
            C19563ae.m10749b(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            return upperCase;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final byte[] m9790a(@AbstractC21186d String str, Charset charset) {
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    static /* synthetic */ byte[] m9789a(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: i */
    private static final Pattern m9744i(@AbstractC21186d String str, int i) {
        Pattern compile = Pattern.compile(str, i);
        C19563ae.m10749b(compile, "java.util.regex.Pattern.compile(this, flags)");
        return compile;
    }

    @AbstractC21186d
    /* renamed from: l */
    public static final String m9742l(@AbstractC21186d String capitalize) {
        C19563ae.m10736f(capitalize, "$this$capitalize");
        if (!(capitalize.length() > 0) || !Character.isLowerCase(capitalize.charAt(0))) {
            return capitalize;
        }
        StringBuilder sb = new StringBuilder();
        String substring = capitalize.substring(0, 1);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (substring != null) {
            String upperCase = substring.toUpperCase();
            C19563ae.m10749b(upperCase, "(this as java.lang.String).toUpperCase()");
            sb.append(upperCase);
            String substring2 = capitalize.substring(1);
            C19563ae.m10749b(substring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring2);
            return sb.toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    @AbstractC19478g
    /* renamed from: a */
    public static final String m9788a(@AbstractC21186d String capitalize, @AbstractC21186d Locale locale) {
        C19563ae.m10736f(capitalize, "$this$capitalize");
        C19563ae.m10736f(locale, "locale");
        if (capitalize.length() > 0) {
            char charAt = capitalize.charAt(0);
            if (Character.isLowerCase(charAt)) {
                StringBuilder sb = new StringBuilder();
                char titleCase = Character.toTitleCase(charAt);
                if (titleCase != Character.toUpperCase(charAt)) {
                    sb.append(titleCase);
                } else {
                    String substring = capitalize.substring(0, 1);
                    C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (substring != null) {
                        String upperCase = substring.toUpperCase(locale);
                        C19563ae.m10749b(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                        sb.append(upperCase);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                String substring2 = capitalize.substring(1);
                C19563ae.m10749b(substring2, "(this as java.lang.String).substring(startIndex)");
                sb.append(substring2);
                String sb2 = sb.toString();
                C19563ae.m10749b(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            }
        }
        return capitalize;
    }

    @AbstractC21186d
    /* renamed from: m */
    public static final String m9741m(@AbstractC21186d String decapitalize) {
        C19563ae.m10736f(decapitalize, "$this$decapitalize");
        if (!(decapitalize.length() > 0) || !Character.isUpperCase(decapitalize.charAt(0))) {
            return decapitalize;
        }
        StringBuilder sb = new StringBuilder();
        String substring = decapitalize.substring(0, 1);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (substring != null) {
            String lowerCase = substring.toLowerCase();
            C19563ae.m10749b(lowerCase, "(this as java.lang.String).toLowerCase()");
            sb.append(lowerCase);
            String substring2 = decapitalize.substring(1);
            C19563ae.m10749b(substring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring2);
            return sb.toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19424h
    @AbstractC19478g
    /* renamed from: b */
    public static final String m9760b(@AbstractC21186d String decapitalize, @AbstractC21186d Locale locale) {
        C19563ae.m10736f(decapitalize, "$this$decapitalize");
        C19563ae.m10736f(locale, "locale");
        if (!(decapitalize.length() > 0) || Character.isLowerCase(decapitalize.charAt(0))) {
            return decapitalize;
        }
        StringBuilder sb = new StringBuilder();
        String substring = decapitalize.substring(0, 1);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (substring != null) {
            String lowerCase = substring.toLowerCase(locale);
            C19563ae.m10749b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
            String substring2 = decapitalize.substring(1);
            C19563ae.m10749b(substring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring2);
            return sb.toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9814a(@AbstractC21186d CharSequence repeat, int i) {
        C19563ae.m10736f(repeat, "$this$repeat");
        int i2 = 1;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        } else if (i == 0) {
            return "";
        } else {
            if (i == 1) {
                return repeat.toString();
            }
            int length = repeat.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb = new StringBuilder(repeat.length() * i);
                if (1 <= i) {
                    while (true) {
                        sb.append(repeat);
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                String sb2 = sb.toString();
                C19563ae.m10749b(sb2, "sb.toString()");
                return sb2;
            }
            char charAt = repeat.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = charAt;
            }
            return new String(cArr);
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final Comparator<String> m9782a(@AbstractC21186d C19575aq CASE_INSENSITIVE_ORDER) {
        C19563ae.m10736f(CASE_INSENSITIVE_ORDER, "$this$CASE_INSENSITIVE_ORDER");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        C19563ae.m10749b(comparator, "java.lang.String.CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* renamed from: a */
    static /* synthetic */ Pattern m9804a(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Pattern compile = Pattern.compile(str, i);
        C19563ae.m10749b(compile, "java.util.regex.Pattern.compile(this, flags)");
        return compile;
    }
}
