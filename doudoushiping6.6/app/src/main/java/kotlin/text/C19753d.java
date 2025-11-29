package kotlin.text;

import com.google.android.exoplayer2.C6011c;
import java.nio.charset.Charset;
import kotlin.AbstractC19741t;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.eclipse.jetty.util.C20975u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0010\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m10020e = {"Lkotlin/text/Charsets;", "", "()V", "ISO_8859_1", "Ljava/nio/charset/Charset;", "US_ASCII", "UTF_16", "UTF_16BE", "UTF_16LE", "UTF_32", "UTF32", "()Ljava/nio/charset/Charset;", "UTF_32BE", "UTF32_BE", "UTF_32LE", "UTF32_LE", "UTF_8", "utf_32", "utf_32be", "utf_32le", "kotlin-stdlib"})
/* renamed from: kotlin.text.d */
/* loaded from: classes.dex */
public final class C19753d {
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: a */
    public static final Charset f60377a;
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: b */
    public static final Charset f60378b;
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: c */
    public static final Charset f60379c;
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: d */
    public static final Charset f60380d;
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: e */
    public static final Charset f60381e;
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: f */
    public static final Charset f60382f;

    /* renamed from: g */
    public static final C19753d f60383g = new C19753d();

    /* renamed from: h */
    private static Charset f60384h;

    /* renamed from: i */
    private static Charset f60385i;

    /* renamed from: j */
    private static Charset f60386j;

    static {
        Charset forName = Charset.forName("UTF-8");
        C19563ae.m10749b(forName, "Charset.forName(\"UTF-8\")");
        f60377a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        C19563ae.m10749b(forName2, "Charset.forName(\"UTF-16\")");
        f60378b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        C19563ae.m10749b(forName3, "Charset.forName(\"UTF-16BE\")");
        f60379c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        C19563ae.m10749b(forName4, "Charset.forName(\"UTF-16LE\")");
        f60380d = forName4;
        Charset forName5 = Charset.forName(C6011c.f17781i);
        C19563ae.m10749b(forName5, "Charset.forName(\"US-ASCII\")");
        f60381e = forName5;
        Charset forName6 = Charset.forName(C20975u.f65395d);
        C19563ae.m10749b(forName6, "Charset.forName(\"ISO-8859-1\")");
        f60382f = forName6;
    }

    private C19753d() {
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "UTF32")
    /* renamed from: a */
    public final Charset m9959a() {
        Charset charset = f60384h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32");
        C19563ae.m10749b(forName, "Charset.forName(\"UTF-32\")");
        f60384h = forName;
        return forName;
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "UTF32_LE")
    /* renamed from: b */
    public final Charset m9958b() {
        Charset charset = f60385i;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C19563ae.m10749b(forName, "Charset.forName(\"UTF-32LE\")");
        f60385i = forName;
        return forName;
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "UTF32_BE")
    /* renamed from: c */
    public final Charset m9957c() {
        Charset charset = f60386j;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C19563ae.m10749b(forName, "Charset.forName(\"UTF-32BE\")");
        f60386j = forName;
        return forName;
    }
}
