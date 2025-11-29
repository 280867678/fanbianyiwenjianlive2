package p067e.p170j.p171a.p172a.p219w0;

import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: e.j.a.a.w0.i */
/* loaded from: classes.dex */
public final class ColorParser {

    /* renamed from: a */
    public static final Pattern f16419a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: b */
    public static final Pattern f16420b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: c */
    public static final Pattern f16421c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: d */
    public static final Map<String, Integer> f16422d = new HashMap();

    static {
        f16422d.put("aliceblue", -984833);
        f16422d.put("antiquewhite", -332841);
        f16422d.put("aqua", -16711681);
        f16422d.put("aquamarine", -8388652);
        f16422d.put("azure", -983041);
        f16422d.put("beige", -657956);
        f16422d.put("bisque", -6972);
        f16422d.put("black", -16777216);
        f16422d.put("blanchedalmond", -5171);
        f16422d.put("blue", -16776961);
        f16422d.put("blueviolet", -7722014);
        f16422d.put("brown", -5952982);
        f16422d.put("burlywood", -2180985);
        f16422d.put("cadetblue", -10510688);
        f16422d.put("chartreuse", -8388864);
        f16422d.put("chocolate", -2987746);
        f16422d.put("coral", -32944);
        f16422d.put("cornflowerblue", -10185235);
        f16422d.put("cornsilk", -1828);
        f16422d.put("crimson", -2354116);
        f16422d.put("cyan", -16711681);
        f16422d.put("darkblue", -16777077);
        f16422d.put("darkcyan", -16741493);
        f16422d.put("darkgoldenrod", -4684277);
        f16422d.put("darkgray", -5658199);
        f16422d.put("darkgreen", -16751616);
        f16422d.put("darkgrey", -5658199);
        f16422d.put("darkkhaki", -4343957);
        f16422d.put("darkmagenta", -7667573);
        f16422d.put("darkolivegreen", -11179217);
        f16422d.put("darkorange", -29696);
        f16422d.put("darkorchid", -6737204);
        f16422d.put("darkred", -7667712);
        f16422d.put("darksalmon", -1468806);
        f16422d.put("darkseagreen", -7357297);
        f16422d.put("darkslateblue", -12042869);
        f16422d.put("darkslategray", -13676721);
        f16422d.put("darkslategrey", -13676721);
        f16422d.put("darkturquoise", -16724271);
        f16422d.put("darkviolet", -7077677);
        f16422d.put("deeppink", -60269);
        f16422d.put("deepskyblue", -16728065);
        f16422d.put("dimgray", -9868951);
        f16422d.put("dimgrey", -9868951);
        f16422d.put("dodgerblue", -14774017);
        f16422d.put("firebrick", -5103070);
        f16422d.put("floralwhite", -1296);
        f16422d.put("forestgreen", -14513374);
        f16422d.put("fuchsia", -65281);
        f16422d.put("gainsboro", -2302756);
        f16422d.put("ghostwhite", -460545);
        f16422d.put("gold", -10496);
        f16422d.put("goldenrod", -2448096);
        f16422d.put("gray", -8355712);
        f16422d.put("green", -16744448);
        f16422d.put("greenyellow", -5374161);
        f16422d.put("grey", -8355712);
        f16422d.put("honeydew", -983056);
        f16422d.put("hotpink", -38476);
        f16422d.put("indianred", -3318692);
        f16422d.put("indigo", -11861886);
        f16422d.put("ivory", -16);
        f16422d.put("khaki", -989556);
        f16422d.put("lavender", -1644806);
        f16422d.put("lavenderblush", -3851);
        f16422d.put("lawngreen", -8586240);
        f16422d.put("lemonchiffon", -1331);
        f16422d.put("lightblue", -5383962);
        f16422d.put("lightcoral", -1015680);
        f16422d.put("lightcyan", -2031617);
        f16422d.put("lightgoldenrodyellow", -329006);
        f16422d.put("lightgray", -2894893);
        f16422d.put("lightgreen", -7278960);
        f16422d.put("lightgrey", -2894893);
        f16422d.put("lightpink", -18751);
        f16422d.put("lightsalmon", -24454);
        f16422d.put("lightseagreen", -14634326);
        f16422d.put("lightskyblue", -7876870);
        f16422d.put("lightslategray", -8943463);
        f16422d.put("lightslategrey", -8943463);
        f16422d.put("lightsteelblue", -5192482);
        f16422d.put("lightyellow", -32);
        f16422d.put("lime", -16711936);
        f16422d.put("limegreen", -13447886);
        f16422d.put("linen", -331546);
        f16422d.put("magenta", -65281);
        f16422d.put("maroon", -8388608);
        f16422d.put("mediumaquamarine", -10039894);
        f16422d.put("mediumblue", -16777011);
        f16422d.put("mediumorchid", -4565549);
        f16422d.put("mediumpurple", -7114533);
        f16422d.put("mediumseagreen", -12799119);
        f16422d.put("mediumslateblue", -8689426);
        f16422d.put("mediumspringgreen", -16713062);
        f16422d.put("mediumturquoise", -12004916);
        f16422d.put("mediumvioletred", -3730043);
        f16422d.put("midnightblue", -15132304);
        f16422d.put("mintcream", -655366);
        f16422d.put("mistyrose", -6943);
        f16422d.put("moccasin", -6987);
        f16422d.put("navajowhite", -8531);
        f16422d.put("navy", -16777088);
        f16422d.put("oldlace", -133658);
        f16422d.put("olive", -8355840);
        f16422d.put("olivedrab", -9728477);
        f16422d.put("orange", -23296);
        f16422d.put("orangered", -47872);
        f16422d.put("orchid", -2461482);
        f16422d.put("palegoldenrod", -1120086);
        f16422d.put("palegreen", -6751336);
        f16422d.put("paleturquoise", -5247250);
        f16422d.put("palevioletred", -2396013);
        f16422d.put("papayawhip", -4139);
        f16422d.put("peachpuff", -9543);
        f16422d.put("peru", -3308225);
        f16422d.put("pink", -16181);
        f16422d.put("plum", -2252579);
        f16422d.put("powderblue", -5185306);
        f16422d.put("purple", -8388480);
        f16422d.put("rebeccapurple", -10079335);
        f16422d.put("red", -65536);
        f16422d.put("rosybrown", -4419697);
        f16422d.put("royalblue", -12490271);
        f16422d.put("saddlebrown", -7650029);
        f16422d.put("salmon", -360334);
        f16422d.put("sandybrown", -744352);
        f16422d.put("seagreen", -13726889);
        f16422d.put("seashell", -2578);
        f16422d.put("sienna", -6270419);
        f16422d.put("silver", -4144960);
        f16422d.put("skyblue", -7876885);
        f16422d.put("slateblue", -9807155);
        f16422d.put("slategray", -9404272);
        f16422d.put("slategrey", -9404272);
        f16422d.put("snow", -1286);
        f16422d.put("springgreen", -16711809);
        f16422d.put("steelblue", -12156236);
        f16422d.put("tan", -2968436);
        f16422d.put("teal", -16744320);
        f16422d.put("thistle", -2572328);
        f16422d.put("tomato", -40121);
        f16422d.put("transparent", 0);
        f16422d.put("turquoise", -12525360);
        f16422d.put("violet", -1146130);
        f16422d.put("wheat", -663885);
        f16422d.put("white", -1);
        f16422d.put("whitesmoke", -657931);
        f16422d.put("yellow", -256);
        f16422d.put("yellowgreen", -6632142);
    }

    /* renamed from: a */
    public static int m6291a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* renamed from: a */
    public static int m6290a(String str) {
        return m6289a(str, true);
    }

    /* renamed from: b */
    public static int m6288b(String str) {
        return m6289a(str, false);
    }

    /* renamed from: a */
    public static int m6289a(String str, boolean z) {
        int i;
        Assertions.m6343a(!TextUtils.isEmpty(str));
        String replace = str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
        if (replace.charAt(0) == '#') {
            int parseLong = (int) Long.parseLong(replace.substring(1), 16);
            if (replace.length() == 7) {
                return (-16777216) | parseLong;
            }
            if (replace.length() == 9) {
                return ((parseLong & 255) << 24) | (parseLong >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (replace.startsWith("rgba")) {
            Matcher matcher = (z ? f16421c : f16420b).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    i = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i = Integer.parseInt(matcher.group(4), 10);
                }
                return m6291a(i, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (replace.startsWith("rgb")) {
            Matcher matcher2 = f16419a.matcher(replace);
            if (matcher2.matches()) {
                return m6292a(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = f16422d.get(C4643i0.m6219j(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static int m6292a(int i, int i2, int i3) {
        return m6291a(255, i, i2, i3);
    }
}
