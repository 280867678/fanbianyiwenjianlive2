package org.jsoup.nodes;

import com.google.android.exoplayer2.C6011c;
import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.text.C19749ac;
import org.jsoup.SerializationException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21346a;
import org.jsoup.parser.C21350e;

/* loaded from: classes.dex */
public class Entities {

    /* renamed from: a */
    static final int f65907a = 36;

    /* renamed from: b */
    private static final int f65908b = -1;

    /* renamed from: c */
    private static final String f65909c = "";

    /* renamed from: d */
    private static final char[] f65910d = {',', ';'};

    /* renamed from: e */
    private static final HashMap<String, String> f65911e = new HashMap<>();

    /* renamed from: f */
    private static final Document.OutputSettings f65912f = new Document.OutputSettings();

    /* loaded from: classes.dex */
    public enum EscapeMode {
        xhtml(C21236g.f65943a, 4),
        base(C21236g.f65944b, 106),
        extended(C21236g.f65945c, 2125);
        
        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        EscapeMode(String str, int i) {
            Entities.m2156b(this, str, i);
        }

        int codepointForName(String str) {
            int binarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (binarySearch >= 0) {
                return this.codeVals[binarySearch];
            }
            return -1;
        }

        String nameForCodepoint(int i) {
            int binarySearch = Arrays.binarySearch(this.codeKeys, i);
            if (binarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (binarySearch < strArr.length - 1) {
                int i2 = binarySearch + 1;
                if (this.codeKeys[i2] == i) {
                    return strArr[i2];
                }
            }
            return this.nameVals[binarySearch];
        }

        /* renamed from: a */
        private int m2152a() {
            return this.nameKeys.length;
        }
    }

    private Entities() {
    }

    /* renamed from: a */
    public static boolean m2163a(String str) {
        return EscapeMode.extended.codepointForName(str) != -1;
    }

    /* renamed from: b */
    public static boolean m2157b(String str) {
        return EscapeMode.base.codepointForName(str) != -1;
    }

    /* renamed from: c */
    public static String m2155c(String str) {
        String str2 = f65911e.get(str);
        if (str2 != null) {
            return str2;
        }
        int codepointForName = EscapeMode.extended.codepointForName(str);
        return codepointForName != -1 ? new String(new int[]{codepointForName}, 0, 1) : "";
    }

    /* renamed from: a */
    public static int m2160a(String str, int[] iArr) {
        String str2 = f65911e.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int codepointForName = EscapeMode.extended.codepointForName(str);
        if (codepointForName == -1) {
            return 0;
        }
        iArr[0] = codepointForName;
        return 1;
    }

    /* renamed from: a */
    public static String m2162a(String str, Document.OutputSettings outputSettings) {
        if (str == null) {
            return "";
        }
        StringBuilder a = C21201c.m2528a();
        try {
            m2165a(a, str, outputSettings, false, false, false);
            return C21201c.m2523a(a);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    /* renamed from: d */
    public static String m2154d(String str) {
        return m2162a(str, f65912f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2165a(Appendable appendable, String str, Document.OutputSettings outputSettings, boolean z, boolean z2, boolean z3) throws IOException {
        EscapeMode a = outputSettings.m2290a();
        CharsetEncoder d = outputSettings.m2280d();
        CoreCharset coreCharset = outputSettings.f65886a;
        int length = str.length();
        int i = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (z2) {
                if (C21201c.m2517b(codePointAt)) {
                    if ((!z3 || z4) && !z5) {
                        appendable.append(' ');
                        z5 = true;
                    }
                    i += Character.charCount(codePointAt);
                } else {
                    z4 = true;
                    z5 = false;
                }
            }
            if (codePointAt < 65536) {
                char c = (char) codePointAt;
                if (c != '\"') {
                    if (c == '&') {
                        appendable.append("&amp;");
                    } else if (c != '<') {
                        if (c != '>') {
                            if (c != 160) {
                                if (m2159a(coreCharset, c, d)) {
                                    appendable.append(c);
                                } else {
                                    m2164a(appendable, a, codePointAt);
                                }
                            } else if (a != EscapeMode.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (!z) {
                            appendable.append("&gt;");
                        } else {
                            appendable.append(c);
                        }
                    } else if (!z || a == EscapeMode.xhtml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c);
                }
            } else {
                String str2 = new String(Character.toChars(codePointAt));
                if (d.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    m2164a(appendable, a, codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    private static void m2164a(Appendable appendable, EscapeMode escapeMode, int i) throws IOException {
        String nameForCodepoint = escapeMode.nameForCodepoint(i);
        if (!"".equals(nameForCodepoint)) {
            appendable.append(C19749ac.f60353c).append(nameForCodepoint).append(';');
        } else {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        }
    }

    /* renamed from: e */
    public static String m2153e(String str) {
        return m2161a(str, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2161a(String str, boolean z) {
        return C21350e.m1802a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.nodes.Entities$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C212251 {

        /* renamed from: a */
        static final /* synthetic */ int[] f65913a = new int[CoreCharset.values().length];

        static {
            try {
                f65913a[CoreCharset.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65913a[CoreCharset.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m2159a(CoreCharset coreCharset, char c, CharsetEncoder charsetEncoder) {
        int i = C212251.f65913a[coreCharset.ordinal()];
        if (i == 1) {
            return c < 128;
        }
        if (i != 2) {
            return charsetEncoder.canEncode(c);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum CoreCharset {
        ascii,
        utf,
        fallback;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static CoreCharset byName(String str) {
            if (str.equals(C6011c.f17781i)) {
                return ascii;
            }
            if (str.startsWith("UTF-")) {
                return utf;
            }
            return fallback;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2156b(EscapeMode escapeMode, String str, int i) {
        int i2;
        escapeMode.nameKeys = new String[i];
        escapeMode.codeVals = new int[i];
        escapeMode.codeKeys = new int[i];
        escapeMode.nameVals = new String[i];
        C21346a aVar = new C21346a(str);
        boolean z = false;
        int i3 = 0;
        while (!aVar.m1913c()) {
            String b = aVar.m1916b('=');
            aVar.m1902g();
            int parseInt = Integer.parseInt(aVar.m1920a(f65910d), 36);
            char d = aVar.m1909d();
            aVar.m1902g();
            if (d == ',') {
                i2 = Integer.parseInt(aVar.m1916b(';'), 36);
                aVar.m1902g();
            } else {
                i2 = -1;
            }
            int parseInt2 = Integer.parseInt(aVar.m1916b(C19749ac.f60353c), 36);
            aVar.m1902g();
            escapeMode.nameKeys[i3] = b;
            escapeMode.codeVals[i3] = parseInt;
            escapeMode.codeKeys[parseInt2] = parseInt;
            escapeMode.nameVals[parseInt2] = b;
            if (i2 != -1) {
                f65911e.put(b, new String(new int[]{parseInt, i2}, 0, 2));
            }
            i3++;
        }
        if (i3 == i) {
            z = true;
        }
        C21220c.m2332a(z, "Unexpected count of entities loaded");
    }
}
