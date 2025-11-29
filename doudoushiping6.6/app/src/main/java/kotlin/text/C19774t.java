package kotlin.text;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001b\u0010\u0004\u001a\u0017\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\b\tH\u0087\b\u001a&\u0010\u0000\u001a\u00020\u00012\u001b\u0010\u0004\u001a\u0017\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\b\tH\u0087\b\u001a5\u0010\n\u001a\u0002H\u000b\"\f\b\u0000\u0010\u000b*\u00060\fj\u0002`\r*\u0002H\u000b2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a/\u0010\n\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00120\u000f\"\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013\u001a/\u0010\n\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000f\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0014\u001a9\u0010\u0015\u001a\u00020\b\"\u0004\b\u0000\u0010\u000b*\u00060\fj\u0002`\r2\u0006\u0010\u0016\u001a\u0002H\u000b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005H\u0000¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, m10020e = {"buildString", "", "capacity", "", "builderAction", "Lkotlin/Function1;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "Lkotlin/ExtensionFunctionType;", "append", C0460a.f1912er, "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "value", "", "", "(Ljava/lang/Appendable;[Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "", "(Ljava/lang/StringBuilder;[Ljava/lang/Object;)Ljava/lang/StringBuilder;", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)Ljava/lang/StringBuilder;", "appendElement", "element", "transform", "(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.t */
/* loaded from: classes3.dex */
public class C19774t extends C19773s {
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9851a(AbstractC19518b<? super StringBuilder, C19193bi> bVar) {
        StringBuilder sb = new StringBuilder();
        bVar.invoke(sb);
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9856a(int i, AbstractC19518b<? super StringBuilder, C19193bi> bVar) {
        StringBuilder sb = new StringBuilder(i);
        bVar.invoke(sb);
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Appendable> T m9854a(@AbstractC21186d T append, @AbstractC21186d CharSequence... value) {
        C19563ae.m10736f(append, "$this$append");
        C19563ae.m10736f(value, "value");
        for (CharSequence charSequence : value) {
            append.append(charSequence);
        }
        return append;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final StringBuilder m9852a(@AbstractC21186d StringBuilder append, @AbstractC21186d String... value) {
        C19563ae.m10736f(append, "$this$append");
        C19563ae.m10736f(value, "value");
        for (String str : value) {
            append.append(str);
        }
        return append;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final StringBuilder m9853a(@AbstractC21186d StringBuilder append, @AbstractC21186d Object... value) {
        C19563ae.m10736f(append, "$this$append");
        C19563ae.m10736f(value, "value");
        for (Object obj : value) {
            append.append(obj);
        }
        return append;
    }

    /* renamed from: a */
    public static final <T> void m9855a(@AbstractC21186d Appendable appendElement, T t, @AbstractC21187e AbstractC19518b<? super T, ? extends CharSequence> bVar) {
        C19563ae.m10736f(appendElement, "$this$appendElement");
        if (bVar != null) {
            appendElement.append(bVar.invoke(t));
            return;
        }
        if (t != null ? t instanceof CharSequence : true) {
            appendElement.append((CharSequence) t);
        } else if (t instanceof Character) {
            appendElement.append(((Character) t).charValue());
        } else {
            appendElement.append(String.valueOf(t));
        }
    }
}
