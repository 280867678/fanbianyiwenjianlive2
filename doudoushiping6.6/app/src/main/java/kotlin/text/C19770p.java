package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import javax.xml.transform.OutputKeys;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.collections.C19309u;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.sequences.C19713p;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0002\b\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0002\b\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001aJ\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0082\b¢\u0006\u0002\b\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u001a\u001e\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u001a\n\u0010\u0013\u001a\u00020\u0002*\u00020\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002¨\u0006\u0015"}, m10020e = {"getIndentFunction", "Lkotlin/Function1;", "", OutputKeys.INDENT, "getIndentFunction$StringsKt__IndentKt", "indentWidth", "", "indentWidth$StringsKt__IndentKt", "prependIndent", "reindent", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "replaceIndent", "newIndent", "replaceIndentByMargin", "marginPrefix", "trimIndent", "trimMargin", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.p */
/* loaded from: classes3.dex */
public class C19770p {
    /* renamed from: a */
    public static /* synthetic */ String m9890a(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return C19769o.m9891a(str, str2);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9891a(@AbstractC21186d String trimMargin, @AbstractC21186d String marginPrefix) {
        C19563ae.m10736f(trimMargin, "$this$trimMargin");
        C19563ae.m10736f(marginPrefix, "marginPrefix");
        return C19769o.m9889a(trimMargin, "", marginPrefix);
    }

    /* renamed from: a */
    public static /* synthetic */ String m9888a(String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        if ((i & 2) != 0) {
            str3 = "|";
        }
        return C19769o.m9889a(str, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9889a(@AbstractC21186d String replaceIndentByMargin, @AbstractC21186d String newIndent, @AbstractC21186d String marginPrefix) {
        Appendable a;
        String str;
        int i;
        String invoke;
        C19563ae.m10736f(replaceIndentByMargin, "$this$replaceIndentByMargin");
        C19563ae.m10736f(newIndent, "newIndent");
        C19563ae.m10736f(marginPrefix, "marginPrefix");
        if (!C19769o.m9815a((CharSequence) marginPrefix)) {
            List<String> i2 = C19769o.m9589i((CharSequence) replaceIndentByMargin);
            int length = replaceIndentByMargin.length() + (newIndent.length() * i2.size());
            AbstractC19518b<String, String> c = m9883c(newIndent);
            int a2 = C19309u.m11543a((List) i2);
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj : i2) {
                i3++;
                if (i3 < 0) {
                    C19309u.m11533b();
                }
                String str2 = (String) obj;
                String str3 = null;
                if ((i3 == 0 || i3 == a2) && C19769o.m9815a((CharSequence) str2)) {
                    str2 = null;
                } else {
                    int length2 = str2.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i = -1;
                            break;
                        } else if (!C19746a.m9984a(str.charAt(i4))) {
                            i = i4;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i != -1) {
                        int i5 = i;
                        if (C19769o.m9796a(str2, marginPrefix, i, false, 4, (Object) null)) {
                            int length3 = i5 + marginPrefix.length();
                            if (str2 != null) {
                                str3 = str2.substring(length3);
                                C19563ae.m10749b(str3, "(this as java.lang.String).substring(startIndex)");
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    }
                    if (!(str3 == null || (invoke = c.invoke(str3)) == null)) {
                        str2 = invoke;
                    }
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            a = C19309u.m13970a(arrayList, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) != 0 ? "" : null, (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
            String sb = ((StringBuilder) a).toString();
            C19563ae.m10749b(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9892a(@AbstractC21186d String trimIndent) {
        C19563ae.m10736f(trimIndent, "$this$trimIndent");
        return C19769o.m9885b(trimIndent, "");
    }

    /* renamed from: b */
    public static /* synthetic */ String m9884b(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        return C19769o.m9885b(str, str2);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9885b(@AbstractC21186d String replaceIndent, @AbstractC21186d String newIndent) {
        Appendable a;
        String invoke;
        C19563ae.m10736f(replaceIndent, "$this$replaceIndent");
        C19563ae.m10736f(newIndent, "newIndent");
        List<String> i = C19769o.m9589i((CharSequence) replaceIndent);
        List<String> list = i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!C19769o.m9815a((CharSequence) ((String) obj))) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(C19309u.m11516a((Iterable) arrayList2, 10));
        for (String str : arrayList2) {
            arrayList3.add(Integer.valueOf(m9886b(str)));
        }
        Integer num = (Integer) C19309u.m14000F(arrayList3);
        int i2 = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = replaceIndent.length() + (newIndent.length() * i.size());
        AbstractC19518b<String, String> c = m9883c(newIndent);
        int a2 = C19309u.m11543a((List) i);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            i2++;
            if (i2 < 0) {
                C19309u.m11533b();
            }
            String str2 = (String) obj2;
            if ((i2 == 0 || i2 == a2) && C19769o.m9815a((CharSequence) str2)) {
                str2 = null;
            } else {
                String f = C19769o.m9499f(str2, intValue);
                if (!(f == null || (invoke = c.invoke(f)) == null)) {
                    str2 = invoke;
                }
            }
            if (str2 != null) {
                arrayList4.add(str2);
            }
        }
        a = C19309u.m13970a(arrayList4, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) != 0 ? "" : null, (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        String sb = ((StringBuilder) a).toString();
        C19563ae.m10749b(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    /* renamed from: c */
    public static /* synthetic */ String m9881c(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "    ";
        }
        return C19769o.m9882c(str, str2);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9882c(@AbstractC21186d String prependIndent, @AbstractC21186d String indent) {
        C19563ae.m10736f(prependIndent, "$this$prependIndent");
        C19563ae.m10736f(indent, "indent");
        return C19713p.m10155a(C19713p.m10067u(C19769o.m9590h((CharSequence) prependIndent), new StringsKt__IndentKt$prependIndent$1(indent)), "\n", null, null, 0, null, null, 62, null);
    }

    /* renamed from: b */
    private static final int m9886b(@AbstractC21186d String str) {
        String str2 = str;
        int length = str2.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!C19746a.m9984a(str2.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        return i == -1 ? str.length() : i;
    }

    /* renamed from: c */
    private static final AbstractC19518b<String, String> m9883c(String str) {
        return str.length() == 0 ? StringsKt__IndentKt$getIndentFunction$1.INSTANCE : new StringsKt__IndentKt$getIndentFunction$2(str);
    }

    /* renamed from: a */
    private static final String m9887a(@AbstractC21186d List<String> list, int i, AbstractC19518b<? super String, String> bVar, AbstractC19518b<? super String, String> bVar2) {
        Appendable a;
        String invoke;
        int a2 = C19309u.m11543a((List) list);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            i2++;
            if (i2 < 0) {
                if (C19484l.m10986a(1, 3, 0)) {
                    C19309u.m11533b();
                } else {
                    throw new ArithmeticException("Index overflow has happened.");
                }
            }
            String str = (String) obj;
            if ((i2 == 0 || i2 == a2) && C19769o.m9815a((CharSequence) str)) {
                str = null;
            } else {
                String invoke2 = bVar2.invoke(str);
                if (!(invoke2 == null || (invoke = bVar.invoke(invoke2)) == null)) {
                    str = invoke;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        a = C19309u.m13970a(arrayList, new StringBuilder(i), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) != 0 ? "" : null, (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        String sb = ((StringBuilder) a).toString();
        C19563ae.m10749b(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }
}
