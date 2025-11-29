package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.core.p023d.p024a.SupportMenu;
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
    private static final String f18361a = "rgb";

    /* renamed from: b */
    private static final String f18362b = "rgba";

    /* renamed from: c */
    private static final Pattern f18363c = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: d */
    private static final Pattern f18364d = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: e */
    private static final Pattern f18365e = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: f */
    private static final Map<String, Integer> f18366f = new HashMap();

    /* renamed from: a */
    private static int m20290a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    static {
        f18366f.put("aliceblue", -984833);
        f18366f.put("antiquewhite", -332841);
        f18366f.put("aqua", -16711681);
        f18366f.put("aquamarine", -8388652);
        f18366f.put("azure", -983041);
        f18366f.put("beige", -657956);
        f18366f.put("bisque", -6972);
        f18366f.put("black", Integer.valueOf((int) ViewCompat.f3799s));
        f18366f.put("blanchedalmond", -5171);
        f18366f.put("blue", -16776961);
        f18366f.put("blueviolet", -7722014);
        f18366f.put("brown", -5952982);
        f18366f.put("burlywood", -2180985);
        f18366f.put("cadetblue", -10510688);
        f18366f.put("chartreuse", -8388864);
        f18366f.put("chocolate", -2987746);
        f18366f.put("coral", -32944);
        f18366f.put("cornflowerblue", -10185235);
        f18366f.put("cornsilk", -1828);
        f18366f.put("crimson", -2354116);
        f18366f.put("cyan", -16711681);
        f18366f.put("darkblue", -16777077);
        f18366f.put("darkcyan", -16741493);
        f18366f.put("darkgoldenrod", -4684277);
        f18366f.put("darkgray", -5658199);
        f18366f.put("darkgreen", -16751616);
        f18366f.put("darkgrey", -5658199);
        f18366f.put("darkkhaki", -4343957);
        f18366f.put("darkmagenta", -7667573);
        f18366f.put("darkolivegreen", -11179217);
        f18366f.put("darkorange", -29696);
        f18366f.put("darkorchid", -6737204);
        f18366f.put("darkred", -7667712);
        f18366f.put("darksalmon", -1468806);
        f18366f.put("darkseagreen", -7357297);
        f18366f.put("darkslateblue", -12042869);
        f18366f.put("darkslategray", -13676721);
        f18366f.put("darkslategrey", -13676721);
        f18366f.put("darkturquoise", -16724271);
        f18366f.put("darkviolet", -7077677);
        f18366f.put("deeppink", -60269);
        f18366f.put("deepskyblue", -16728065);
        f18366f.put("dimgray", -9868951);
        f18366f.put("dimgrey", -9868951);
        f18366f.put("dodgerblue", -14774017);
        f18366f.put("firebrick", -5103070);
        f18366f.put("floralwhite", -1296);
        f18366f.put("forestgreen", -14513374);
        f18366f.put("fuchsia", -65281);
        f18366f.put("gainsboro", -2302756);
        f18366f.put("ghostwhite", -460545);
        f18366f.put("gold", -10496);
        f18366f.put("goldenrod", -2448096);
        f18366f.put("gray", -8355712);
        f18366f.put("green", -16744448);
        f18366f.put("greenyellow", -5374161);
        f18366f.put("grey", -8355712);
        f18366f.put("honeydew", -983056);
        f18366f.put("hotpink", -38476);
        f18366f.put("indianred", -3318692);
        f18366f.put("indigo", -11861886);
        f18366f.put("ivory", -16);
        f18366f.put("khaki", -989556);
        f18366f.put("lavender", -1644806);
        f18366f.put("lavenderblush", -3851);
        f18366f.put("lawngreen", -8586240);
        f18366f.put("lemonchiffon", -1331);
        f18366f.put("lightblue", -5383962);
        f18366f.put("lightcoral", -1015680);
        f18366f.put("lightcyan", -2031617);
        f18366f.put("lightgoldenrodyellow", -329006);
        f18366f.put("lightgray", -2894893);
        f18366f.put("lightgreen", -7278960);
        f18366f.put("lightgrey", -2894893);
        f18366f.put("lightpink", -18751);
        f18366f.put("lightsalmon", -24454);
        f18366f.put("lightseagreen", -14634326);
        f18366f.put("lightskyblue", -7876870);
        f18366f.put("lightslategray", -8943463);
        f18366f.put("lightslategrey", -8943463);
        f18366f.put("lightsteelblue", -5192482);
        f18366f.put("lightyellow", -32);
        f18366f.put("lime", -16711936);
        f18366f.put("limegreen", -13447886);
        f18366f.put("linen", -331546);
        f18366f.put("magenta", -65281);
        f18366f.put("maroon", -8388608);
        f18366f.put("mediumaquamarine", -10039894);
        f18366f.put("mediumblue", -16777011);
        f18366f.put("mediumorchid", -4565549);
        f18366f.put("mediumpurple", -7114533);
        f18366f.put("mediumseagreen", -12799119);
        f18366f.put("mediumslateblue", -8689426);
        f18366f.put("mediumspringgreen", -16713062);
        f18366f.put("mediumturquoise", -12004916);
        f18366f.put("mediumvioletred", -3730043);
        f18366f.put("midnightblue", -15132304);
        f18366f.put("mintcream", -655366);
        f18366f.put("mistyrose", -6943);
        f18366f.put("moccasin", -6987);
        f18366f.put("navajowhite", -8531);
        f18366f.put("navy", -16777088);
        f18366f.put("oldlace", -133658);
        f18366f.put("olive", -8355840);
        f18366f.put("olivedrab", -9728477);
        f18366f.put("orange", -23296);
        f18366f.put("orangered", -47872);
        f18366f.put("orchid", -2461482);
        f18366f.put("palegoldenrod", -1120086);
        f18366f.put("palegreen", -6751336);
        f18366f.put("paleturquoise", -5247250);
        f18366f.put("palevioletred", -2396013);
        f18366f.put("papayawhip", -4139);
        f18366f.put("peachpuff", -9543);
        f18366f.put("peru", -3308225);
        f18366f.put("pink", -16181);
        f18366f.put("plum", -2252579);
        f18366f.put("powderblue", -5185306);
        f18366f.put("purple", -8388480);
        f18366f.put("rebeccapurple", -10079335);
        f18366f.put("red", Integer.valueOf((int) SupportMenu.f3362f));
        f18366f.put("rosybrown", -4419697);
        f18366f.put("royalblue", -12490271);
        f18366f.put("saddlebrown", -7650029);
        f18366f.put("salmon", -360334);
        f18366f.put("sandybrown", -744352);
        f18366f.put("seagreen", -13726889);
        f18366f.put("seashell", -2578);
        f18366f.put("sienna", -6270419);
        f18366f.put("silver", -4144960);
        f18366f.put("skyblue", -7876885);
        f18366f.put("slateblue", -9807155);
        f18366f.put("slategray", -9404272);
        f18366f.put("slategrey", -9404272);
        f18366f.put("snow", -1286);
        f18366f.put("springgreen", -16711809);
        f18366f.put("steelblue", -12156236);
        f18366f.put("tan", -2968436);
        f18366f.put("teal", -16744320);
        f18366f.put("thistle", -2572328);
        f18366f.put("tomato", -40121);
        f18366f.put("transparent", 0);
        f18366f.put("turquoise", -12525360);
        f18366f.put("violet", -1146130);
        f18366f.put("wheat", -663885);
        f18366f.put("white", -1);
        f18366f.put("whitesmoke", -657931);
        f18366f.put("yellow", Integer.valueOf((int) InputDeviceCompat.f4092u));
        f18366f.put("yellowgreen", -6632142);
    }

    /* renamed from: a */
    public static int m20289a(String str) {
        return m20288a(str, false);
    }

    /* renamed from: b */
    public static int m20287b(String str) {
        return m20288a(str, true);
    }

    /* renamed from: a */
    private static int m20288a(String str, boolean z) {
        int i;
        Assertions.m20402a(!TextUtils.isEmpty(str));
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
        if (replace.startsWith(f18362b)) {
            Matcher matcher = (z ? f18365e : f18364d).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    i = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i = Integer.parseInt(matcher.group(4), 10);
                }
                return m20290a(i, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (replace.startsWith(f18361a)) {
            Matcher matcher2 = f18363c.matcher(replace);
            if (matcher2.matches()) {
                return m20291a(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = f18366f.get(C2493ab.m20329d(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static int m20291a(int i, int i2, int i3) {
        return m20290a(255, i, i2, i3);
    }

    private ColorParser() {
    }
}
