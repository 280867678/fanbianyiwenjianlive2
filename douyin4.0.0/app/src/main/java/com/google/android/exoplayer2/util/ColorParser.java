package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.util.e */
/* loaded from: classes.dex */
public final class ColorParser {

    /* renamed from: a */
    private static final String f20387a = "rgb";

    /* renamed from: b */
    private static final String f20388b = "rgba";

    /* renamed from: c */
    private static final Pattern f20389c = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: d */
    private static final Pattern f20390d = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: e */
    private static final Pattern f20391e = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: f */
    private static final Map<String, Integer> f20392f = new HashMap();

    /* renamed from: a */
    private static int m22875a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    static {
        f20392f.put("aliceblue", -984833);
        f20392f.put("antiquewhite", -332841);
        f20392f.put("aqua", -16711681);
        f20392f.put("aquamarine", -8388652);
        f20392f.put("azure", -983041);
        f20392f.put("beige", -657956);
        f20392f.put("bisque", -6972);
        f20392f.put("black", Integer.valueOf((int) ViewCompat.f5179s));
        f20392f.put("blanchedalmond", -5171);
        f20392f.put("blue", -16776961);
        f20392f.put("blueviolet", -7722014);
        f20392f.put("brown", -5952982);
        f20392f.put("burlywood", -2180985);
        f20392f.put("cadetblue", -10510688);
        f20392f.put("chartreuse", -8388864);
        f20392f.put("chocolate", -2987746);
        f20392f.put("coral", -32944);
        f20392f.put("cornflowerblue", -10185235);
        f20392f.put("cornsilk", -1828);
        f20392f.put("crimson", -2354116);
        f20392f.put("cyan", -16711681);
        f20392f.put("darkblue", -16777077);
        f20392f.put("darkcyan", -16741493);
        f20392f.put("darkgoldenrod", -4684277);
        f20392f.put("darkgray", -5658199);
        f20392f.put("darkgreen", -16751616);
        f20392f.put("darkgrey", -5658199);
        f20392f.put("darkkhaki", -4343957);
        f20392f.put("darkmagenta", -7667573);
        f20392f.put("darkolivegreen", -11179217);
        f20392f.put("darkorange", -29696);
        f20392f.put("darkorchid", -6737204);
        f20392f.put("darkred", -7667712);
        f20392f.put("darksalmon", -1468806);
        f20392f.put("darkseagreen", -7357297);
        f20392f.put("darkslateblue", -12042869);
        f20392f.put("darkslategray", -13676721);
        f20392f.put("darkslategrey", -13676721);
        f20392f.put("darkturquoise", -16724271);
        f20392f.put("darkviolet", -7077677);
        f20392f.put("deeppink", -60269);
        f20392f.put("deepskyblue", -16728065);
        f20392f.put("dimgray", -9868951);
        f20392f.put("dimgrey", -9868951);
        f20392f.put("dodgerblue", -14774017);
        f20392f.put("firebrick", -5103070);
        f20392f.put("floralwhite", -1296);
        f20392f.put("forestgreen", -14513374);
        f20392f.put("fuchsia", -65281);
        f20392f.put("gainsboro", -2302756);
        f20392f.put("ghostwhite", -460545);
        f20392f.put("gold", -10496);
        f20392f.put("goldenrod", -2448096);
        f20392f.put("gray", -8355712);
        f20392f.put("green", -16744448);
        f20392f.put("greenyellow", -5374161);
        f20392f.put("grey", -8355712);
        f20392f.put("honeydew", -983056);
        f20392f.put("hotpink", -38476);
        f20392f.put("indianred", -3318692);
        f20392f.put("indigo", -11861886);
        f20392f.put("ivory", -16);
        f20392f.put("khaki", -989556);
        f20392f.put("lavender", -1644806);
        f20392f.put("lavenderblush", -3851);
        f20392f.put("lawngreen", -8586240);
        f20392f.put("lemonchiffon", -1331);
        f20392f.put("lightblue", -5383962);
        f20392f.put("lightcoral", -1015680);
        f20392f.put("lightcyan", -2031617);
        f20392f.put("lightgoldenrodyellow", -329006);
        f20392f.put("lightgray", -2894893);
        f20392f.put("lightgreen", -7278960);
        f20392f.put("lightgrey", -2894893);
        f20392f.put("lightpink", -18751);
        f20392f.put("lightsalmon", -24454);
        f20392f.put("lightseagreen", -14634326);
        f20392f.put("lightskyblue", -7876870);
        f20392f.put("lightslategray", -8943463);
        f20392f.put("lightslategrey", -8943463);
        f20392f.put("lightsteelblue", -5192482);
        f20392f.put("lightyellow", -32);
        f20392f.put("lime", -16711936);
        f20392f.put("limegreen", -13447886);
        f20392f.put("linen", -331546);
        f20392f.put("magenta", -65281);
        f20392f.put("maroon", -8388608);
        f20392f.put("mediumaquamarine", -10039894);
        f20392f.put("mediumblue", -16777011);
        f20392f.put("mediumorchid", -4565549);
        f20392f.put("mediumpurple", -7114533);
        f20392f.put("mediumseagreen", -12799119);
        f20392f.put("mediumslateblue", -8689426);
        f20392f.put("mediumspringgreen", -16713062);
        f20392f.put("mediumturquoise", -12004916);
        f20392f.put("mediumvioletred", -3730043);
        f20392f.put("midnightblue", -15132304);
        f20392f.put("mintcream", -655366);
        f20392f.put("mistyrose", -6943);
        f20392f.put("moccasin", -6987);
        f20392f.put("navajowhite", -8531);
        f20392f.put("navy", -16777088);
        f20392f.put("oldlace", -133658);
        f20392f.put("olive", -8355840);
        f20392f.put("olivedrab", -9728477);
        f20392f.put("orange", -23296);
        f20392f.put("orangered", -47872);
        f20392f.put("orchid", -2461482);
        f20392f.put("palegoldenrod", -1120086);
        f20392f.put("palegreen", -6751336);
        f20392f.put("paleturquoise", -5247250);
        f20392f.put("palevioletred", -2396013);
        f20392f.put("papayawhip", -4139);
        f20392f.put("peachpuff", -9543);
        f20392f.put("peru", -3308225);
        f20392f.put("pink", -16181);
        f20392f.put("plum", -2252579);
        f20392f.put("powderblue", -5185306);
        f20392f.put("purple", -8388480);
        f20392f.put("rebeccapurple", -10079335);
        f20392f.put("red", Integer.valueOf((int) SupportMenu.f4723f));
        f20392f.put("rosybrown", -4419697);
        f20392f.put("royalblue", -12490271);
        f20392f.put("saddlebrown", -7650029);
        f20392f.put("salmon", -360334);
        f20392f.put("sandybrown", -744352);
        f20392f.put("seagreen", -13726889);
        f20392f.put("seashell", -2578);
        f20392f.put("sienna", -6270419);
        f20392f.put("silver", -4144960);
        f20392f.put("skyblue", -7876885);
        f20392f.put("slateblue", -9807155);
        f20392f.put("slategray", -9404272);
        f20392f.put("slategrey", -9404272);
        f20392f.put("snow", -1286);
        f20392f.put("springgreen", -16711809);
        f20392f.put("steelblue", -12156236);
        f20392f.put("tan", -2968436);
        f20392f.put("teal", -16744320);
        f20392f.put("thistle", -2572328);
        f20392f.put("tomato", -40121);
        f20392f.put("transparent", 0);
        f20392f.put("turquoise", -12525360);
        f20392f.put("violet", -1146130);
        f20392f.put("wheat", -663885);
        f20392f.put("white", -1);
        f20392f.put("whitesmoke", -657931);
        f20392f.put("yellow", Integer.valueOf((int) InputDeviceCompat.f5520u));
        f20392f.put("yellowgreen", -6632142);
    }

    /* renamed from: a */
    public static int m22874a(String str) {
        return m22873a(str, false);
    }

    /* renamed from: b */
    public static int m22872b(String str) {
        return m22873a(str, true);
    }

    /* renamed from: a */
    private static int m22873a(String str, boolean z) {
        int i;
        Assertions.m22987a(!TextUtils.isEmpty(str));
        String replace = str.replace(" ", "");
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
        if (replace.startsWith(f20388b)) {
            Matcher matcher = (z ? f20391e : f20390d).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    i = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i = Integer.parseInt(matcher.group(4), 10);
                }
                return m22875a(i, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (replace.startsWith(f20387a)) {
            Matcher matcher2 = f20389c.matcher(replace);
            if (matcher2.matches()) {
                return m22876a(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = f20392f.get(C2855ab.m22914d(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static int m22876a(int i, int i2, int i3) {
        return m22875a(255, i, i2, i3);
    }

    private ColorParser() {
    }
}
