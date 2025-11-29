package e.j.a.a.w0;

import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: ColorParser.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f10856a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f10857b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f10858c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: d  reason: collision with root package name */
    public static final Map<String, Integer> f10859d = new HashMap();

    static {
        f10859d.put("aliceblue", -984833);
        f10859d.put("antiquewhite", -332841);
        f10859d.put("aqua", -16711681);
        f10859d.put("aquamarine", -8388652);
        f10859d.put("azure", -983041);
        f10859d.put("beige", -657956);
        f10859d.put("bisque", -6972);
        f10859d.put("black", -16777216);
        f10859d.put("blanchedalmond", -5171);
        f10859d.put("blue", -16776961);
        f10859d.put("blueviolet", -7722014);
        f10859d.put("brown", -5952982);
        f10859d.put("burlywood", -2180985);
        f10859d.put("cadetblue", -10510688);
        f10859d.put("chartreuse", -8388864);
        f10859d.put("chocolate", -2987746);
        f10859d.put("coral", -32944);
        f10859d.put("cornflowerblue", -10185235);
        f10859d.put("cornsilk", -1828);
        f10859d.put("crimson", -2354116);
        f10859d.put("cyan", -16711681);
        f10859d.put("darkblue", -16777077);
        f10859d.put("darkcyan", -16741493);
        f10859d.put("darkgoldenrod", -4684277);
        f10859d.put("darkgray", -5658199);
        f10859d.put("darkgreen", -16751616);
        f10859d.put("darkgrey", -5658199);
        f10859d.put("darkkhaki", -4343957);
        f10859d.put("darkmagenta", -7667573);
        f10859d.put("darkolivegreen", -11179217);
        f10859d.put("darkorange", -29696);
        f10859d.put("darkorchid", -6737204);
        f10859d.put("darkred", -7667712);
        f10859d.put("darksalmon", -1468806);
        f10859d.put("darkseagreen", -7357297);
        f10859d.put("darkslateblue", -12042869);
        f10859d.put("darkslategray", -13676721);
        f10859d.put("darkslategrey", -13676721);
        f10859d.put("darkturquoise", -16724271);
        f10859d.put("darkviolet", -7077677);
        f10859d.put("deeppink", -60269);
        f10859d.put("deepskyblue", -16728065);
        f10859d.put("dimgray", -9868951);
        f10859d.put("dimgrey", -9868951);
        f10859d.put("dodgerblue", -14774017);
        f10859d.put("firebrick", -5103070);
        f10859d.put("floralwhite", -1296);
        f10859d.put("forestgreen", -14513374);
        f10859d.put("fuchsia", -65281);
        f10859d.put("gainsboro", -2302756);
        f10859d.put("ghostwhite", -460545);
        f10859d.put("gold", -10496);
        f10859d.put("goldenrod", -2448096);
        f10859d.put("gray", -8355712);
        f10859d.put("green", -16744448);
        f10859d.put("greenyellow", -5374161);
        f10859d.put("grey", -8355712);
        f10859d.put("honeydew", -983056);
        f10859d.put("hotpink", -38476);
        f10859d.put("indianred", -3318692);
        f10859d.put("indigo", -11861886);
        f10859d.put("ivory", -16);
        f10859d.put("khaki", -989556);
        f10859d.put("lavender", -1644806);
        f10859d.put("lavenderblush", -3851);
        f10859d.put("lawngreen", -8586240);
        f10859d.put("lemonchiffon", -1331);
        f10859d.put("lightblue", -5383962);
        f10859d.put("lightcoral", -1015680);
        f10859d.put("lightcyan", -2031617);
        f10859d.put("lightgoldenrodyellow", -329006);
        f10859d.put("lightgray", -2894893);
        f10859d.put("lightgreen", -7278960);
        f10859d.put("lightgrey", -2894893);
        f10859d.put("lightpink", -18751);
        f10859d.put("lightsalmon", -24454);
        f10859d.put("lightseagreen", -14634326);
        f10859d.put("lightskyblue", -7876870);
        f10859d.put("lightslategray", -8943463);
        f10859d.put("lightslategrey", -8943463);
        f10859d.put("lightsteelblue", -5192482);
        f10859d.put("lightyellow", -32);
        f10859d.put("lime", -16711936);
        f10859d.put("limegreen", -13447886);
        f10859d.put("linen", -331546);
        f10859d.put("magenta", -65281);
        f10859d.put("maroon", -8388608);
        f10859d.put("mediumaquamarine", -10039894);
        f10859d.put("mediumblue", -16777011);
        f10859d.put("mediumorchid", -4565549);
        f10859d.put("mediumpurple", -7114533);
        f10859d.put("mediumseagreen", -12799119);
        f10859d.put("mediumslateblue", -8689426);
        f10859d.put("mediumspringgreen", -16713062);
        f10859d.put("mediumturquoise", -12004916);
        f10859d.put("mediumvioletred", -3730043);
        f10859d.put("midnightblue", -15132304);
        f10859d.put("mintcream", -655366);
        f10859d.put("mistyrose", -6943);
        f10859d.put("moccasin", -6987);
        f10859d.put("navajowhite", -8531);
        f10859d.put("navy", -16777088);
        f10859d.put("oldlace", -133658);
        f10859d.put("olive", -8355840);
        f10859d.put("olivedrab", -9728477);
        f10859d.put("orange", -23296);
        f10859d.put("orangered", -47872);
        f10859d.put("orchid", -2461482);
        f10859d.put("palegoldenrod", -1120086);
        f10859d.put("palegreen", -6751336);
        f10859d.put("paleturquoise", -5247250);
        f10859d.put("palevioletred", -2396013);
        f10859d.put("papayawhip", -4139);
        f10859d.put("peachpuff", -9543);
        f10859d.put("peru", -3308225);
        f10859d.put("pink", -16181);
        f10859d.put("plum", -2252579);
        f10859d.put("powderblue", -5185306);
        f10859d.put("purple", -8388480);
        f10859d.put("rebeccapurple", -10079335);
        f10859d.put("red", -65536);
        f10859d.put("rosybrown", -4419697);
        f10859d.put("royalblue", -12490271);
        f10859d.put("saddlebrown", -7650029);
        f10859d.put("salmon", -360334);
        f10859d.put("sandybrown", -744352);
        f10859d.put("seagreen", -13726889);
        f10859d.put("seashell", -2578);
        f10859d.put("sienna", -6270419);
        f10859d.put("silver", -4144960);
        f10859d.put("skyblue", -7876885);
        f10859d.put("slateblue", -9807155);
        f10859d.put("slategray", -9404272);
        f10859d.put("slategrey", -9404272);
        f10859d.put("snow", -1286);
        f10859d.put("springgreen", -16711809);
        f10859d.put("steelblue", -12156236);
        f10859d.put("tan", -2968436);
        f10859d.put("teal", -16744320);
        f10859d.put("thistle", -2572328);
        f10859d.put("tomato", -40121);
        f10859d.put("transparent", 0);
        f10859d.put("turquoise", -12525360);
        f10859d.put("violet", -1146130);
        f10859d.put("wheat", -663885);
        f10859d.put("white", -1);
        f10859d.put("whitesmoke", -657931);
        f10859d.put("yellow", -256);
        f10859d.put("yellowgreen", -6632142);
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static int a(String str) {
        return a(str, true);
    }

    public static int b(String str) {
        return a(str, false);
    }

    public static int a(String str, boolean z) {
        int i2;
        e.a(!TextUtils.isEmpty(str));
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
            Matcher matcher = (z ? f10858c : f10857b).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    i2 = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i2 = Integer.parseInt(matcher.group(4), 10);
                }
                return a(i2, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (replace.startsWith("rgb")) {
            Matcher matcher2 = f10856a.matcher(replace);
            if (matcher2.matches()) {
                return a(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = f10859d.get(i0.j(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    public static int a(int i2, int i3, int i4) {
        return a(255, i2, i3, i4);
    }
}
