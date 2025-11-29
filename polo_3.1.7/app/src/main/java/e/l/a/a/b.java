package e.l.a.a;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;

/* compiled from: ParseCharStream.java */
/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f11448a = {'.', '-', '_', ':'};

    /* renamed from: b  reason: collision with root package name */
    public static final boolean[] f11449b = new boolean[128];

    static {
        for (char c2 = 0; c2 < 128; c2 = (char) (c2 + 1)) {
            f11449b[c2] = c(c2);
        }
        "<!--".toCharArray();
        "-->".toCharArray();
        "<?".toCharArray();
        "?>".toCharArray();
        "<!DOCTYPE".toCharArray();
        "<?xml".toCharArray();
        "encoding".toCharArray();
        LitePalParser.NODE_VERSION.toCharArray();
        "<!".toCharArray();
        "&#".toCharArray();
        "<!ENTITY".toCharArray();
        "NDATA".toCharArray();
        "SYSTEM".toCharArray();
        "PUBLIC".toCharArray();
        "<![CDATA[".toCharArray();
        "]]>".toCharArray();
        "/>".toCharArray();
        "</".toCharArray();
    }

    public static boolean a(char c2) {
        if (c2 == 183 || c2 == 903 || c2 == 1600 || c2 == 3654 || c2 == 3782 || c2 == 12293 || c2 == 720 || c2 == 721 || c2 == 12445 || c2 == 12446) {
            return true;
        }
        switch (c2) {
            case 12337:
            case 12338:
            case 12339:
            case 12340:
            case 12341:
                return true;
            default:
                switch (c2) {
                    case 12540:
                    case 12541:
                    case 12542:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public static final boolean a(char c2, char[] cArr) {
        for (char c3 : cArr) {
            if (c2 == c3) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(char c2) {
        return "abcdefghijklmnopqrstuvwxyz".indexOf(Character.toLowerCase(c2)) != -1;
    }

    public static boolean c(char c2) {
        return Character.isDigit(c2) || b(c2) || a(c2, f11448a) || a(c2);
    }

    public c a() {
        throw null;
    }
}
