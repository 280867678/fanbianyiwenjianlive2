package p067e.p250l.p251a.p252a;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;

/* renamed from: e.l.a.a.b */
/* loaded from: classes.dex */
public class ParseCharStream implements AbstractC4706d {

    /* renamed from: a */
    public static final char[] f17144a = {'.', '-', '_', ':'};

    /* renamed from: b */
    public static final boolean[] f17145b = new boolean[128];

    static {
        for (char c = 0; c < 128; c = (char) (c + 1)) {
            f17145b[c] = m4983c(c);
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

    /* renamed from: a */
    public static boolean m4986a(char c) {
        if (c == 183 || c == 903 || c == 1600 || c == 3654 || c == 3782 || c == 12293 || c == 720 || c == 721 || c == 12445 || c == 12446) {
            return true;
        }
        switch (c) {
            case 12337:
            case 12338:
            case 12339:
            case 12340:
            case 12341:
                return true;
            default:
                switch (c) {
                    case 12540:
                    case 12541:
                    case 12542:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* renamed from: a */
    public static final boolean m4985a(char c, char[] cArr) {
        for (char c2 : cArr) {
            if (c == c2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m4984b(char c) {
        return "abcdefghijklmnopqrstuvwxyz".indexOf(Character.toLowerCase(c)) != -1;
    }

    /* renamed from: c */
    public static boolean m4983c(char c) {
        return Character.isDigit(c) || m4984b(c) || m4985a(c, f17144a) || m4986a(c);
    }

    /* renamed from: a */
    public ParseLog m4987a() {
        throw null;
    }
}
