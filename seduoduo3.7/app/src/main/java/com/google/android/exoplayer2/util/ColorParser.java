package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.google.common.base.Ascii;
import com.tencent.smtt.sdk.WebView;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ColorParser {

    /* renamed from: a */
    public static final Pattern f19439a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: b */
    public static final Pattern f19440b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: c */
    public static final Pattern f19441c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: d */
    public static final Map<String, Integer> f19442d = new HashMap();

    static {
        f19442d.put("aliceblue", -984833);
        f19442d.put("antiquewhite", -332841);
        f19442d.put("aqua", -16711681);
        f19442d.put("aquamarine", -8388652);
        f19442d.put("azure", -983041);
        f19442d.put("beige", -657956);
        f19442d.put("bisque", -6972);
        f19442d.put("black", Integer.valueOf((int) WebView.NIGHT_MODE_COLOR));
        f19442d.put("blanchedalmond", -5171);
        f19442d.put("blue", -16776961);
        f19442d.put("blueviolet", -7722014);
        f19442d.put("brown", -5952982);
        f19442d.put("burlywood", -2180985);
        f19442d.put("cadetblue", -10510688);
        f19442d.put("chartreuse", -8388864);
        f19442d.put("chocolate", -2987746);
        f19442d.put("coral", -32944);
        f19442d.put("cornflowerblue", -10185235);
        f19442d.put("cornsilk", -1828);
        f19442d.put("crimson", -2354116);
        f19442d.put("cyan", -16711681);
        f19442d.put("darkblue", -16777077);
        f19442d.put("darkcyan", -16741493);
        f19442d.put("darkgoldenrod", -4684277);
        f19442d.put("darkgray", -5658199);
        f19442d.put("darkgreen", -16751616);
        f19442d.put("darkgrey", -5658199);
        f19442d.put("darkkhaki", -4343957);
        f19442d.put("darkmagenta", -7667573);
        f19442d.put("darkolivegreen", -11179217);
        f19442d.put("darkorange", -29696);
        f19442d.put("darkorchid", -6737204);
        f19442d.put("darkred", -7667712);
        f19442d.put("darksalmon", -1468806);
        f19442d.put("darkseagreen", -7357297);
        f19442d.put("darkslateblue", -12042869);
        f19442d.put("darkslategray", -13676721);
        f19442d.put("darkslategrey", -13676721);
        f19442d.put("darkturquoise", -16724271);
        f19442d.put("darkviolet", -7077677);
        f19442d.put("deeppink", -60269);
        f19442d.put("deepskyblue", -16728065);
        f19442d.put("dimgray", -9868951);
        f19442d.put("dimgrey", -9868951);
        f19442d.put("dodgerblue", -14774017);
        f19442d.put("firebrick", -5103070);
        f19442d.put("floralwhite", -1296);
        f19442d.put("forestgreen", -14513374);
        f19442d.put("fuchsia", -65281);
        f19442d.put("gainsboro", -2302756);
        f19442d.put("ghostwhite", -460545);
        f19442d.put("gold", -10496);
        f19442d.put("goldenrod", -2448096);
        f19442d.put("gray", -8355712);
        f19442d.put("green", -16744448);
        f19442d.put("greenyellow", -5374161);
        f19442d.put("grey", -8355712);
        f19442d.put("honeydew", -983056);
        f19442d.put("hotpink", -38476);
        f19442d.put("indianred", -3318692);
        f19442d.put("indigo", -11861886);
        f19442d.put("ivory", -16);
        f19442d.put("khaki", -989556);
        f19442d.put("lavender", -1644806);
        f19442d.put("lavenderblush", -3851);
        f19442d.put("lawngreen", -8586240);
        f19442d.put("lemonchiffon", -1331);
        f19442d.put("lightblue", -5383962);
        f19442d.put("lightcoral", -1015680);
        f19442d.put("lightcyan", -2031617);
        f19442d.put("lightgoldenrodyellow", -329006);
        f19442d.put("lightgray", -2894893);
        f19442d.put("lightgreen", -7278960);
        f19442d.put("lightgrey", -2894893);
        f19442d.put("lightpink", -18751);
        f19442d.put("lightsalmon", -24454);
        f19442d.put("lightseagreen", -14634326);
        f19442d.put("lightskyblue", -7876870);
        f19442d.put("lightslategray", -8943463);
        f19442d.put("lightslategrey", -8943463);
        f19442d.put("lightsteelblue", -5192482);
        f19442d.put("lightyellow", -32);
        f19442d.put("lime", -16711936);
        f19442d.put("limegreen", -13447886);
        f19442d.put("linen", -331546);
        f19442d.put("magenta", -65281);
        f19442d.put("maroon", -8388608);
        f19442d.put("mediumaquamarine", -10039894);
        f19442d.put("mediumblue", -16777011);
        f19442d.put("mediumorchid", -4565549);
        f19442d.put("mediumpurple", -7114533);
        f19442d.put("mediumseagreen", -12799119);
        f19442d.put("mediumslateblue", -8689426);
        f19442d.put("mediumspringgreen", -16713062);
        f19442d.put("mediumturquoise", -12004916);
        f19442d.put("mediumvioletred", -3730043);
        f19442d.put("midnightblue", -15132304);
        f19442d.put("mintcream", -655366);
        f19442d.put("mistyrose", -6943);
        f19442d.put("moccasin", -6987);
        f19442d.put("navajowhite", -8531);
        f19442d.put("navy", -16777088);
        f19442d.put("oldlace", -133658);
        f19442d.put("olive", -8355840);
        f19442d.put("olivedrab", -9728477);
        f19442d.put("orange", -23296);
        f19442d.put("orangered", -47872);
        f19442d.put("orchid", -2461482);
        f19442d.put("palegoldenrod", -1120086);
        f19442d.put("palegreen", -6751336);
        f19442d.put("paleturquoise", -5247250);
        f19442d.put("palevioletred", -2396013);
        f19442d.put("papayawhip", -4139);
        f19442d.put("peachpuff", -9543);
        f19442d.put("peru", -3308225);
        f19442d.put("pink", -16181);
        f19442d.put("plum", -2252579);
        f19442d.put("powderblue", -5185306);
        f19442d.put("purple", -8388480);
        f19442d.put("rebeccapurple", -10079335);
        f19442d.put("red", -65536);
        f19442d.put("rosybrown", -4419697);
        f19442d.put("royalblue", -12490271);
        f19442d.put("saddlebrown", -7650029);
        f19442d.put("salmon", -360334);
        f19442d.put("sandybrown", -744352);
        f19442d.put("seagreen", -13726889);
        f19442d.put("seashell", -2578);
        f19442d.put("sienna", -6270419);
        f19442d.put("silver", -4144960);
        f19442d.put("skyblue", -7876885);
        f19442d.put("slateblue", -9807155);
        f19442d.put("slategray", -9404272);
        f19442d.put("slategrey", -9404272);
        f19442d.put("snow", -1286);
        f19442d.put("springgreen", -16711809);
        f19442d.put("steelblue", -12156236);
        f19442d.put("tan", -2968436);
        f19442d.put("teal", -16744320);
        f19442d.put("thistle", -2572328);
        f19442d.put("tomato", -40121);
        f19442d.put("transparent", 0);
        f19442d.put("turquoise", -12525360);
        f19442d.put("violet", -1146130);
        f19442d.put("wheat", -663885);
        f19442d.put("white", -1);
        f19442d.put("whitesmoke", -657931);
        f19442d.put("yellow", -256);
        f19442d.put("yellowgreen", -6632142);
    }

    @ColorInt
    /* renamed from: a */
    public static int m25693a(String str) {
        return m25692a(str, true);
    }

    @ColorInt
    /* renamed from: b */
    public static int m25691b(String str) {
        return m25692a(str, false);
    }

    @ColorInt
    /* renamed from: a */
    public static int m25692a(String str, boolean z) {
        int i;
        Assertions.m25714a(!TextUtils.isEmpty(str));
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
        if (replace.startsWith("rgba")) {
            Matcher matcher = (z ? f19441c : f19440b).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    String group = matcher.group(4);
                    Assertions.m25717a(group);
                    i = (int) (Float.parseFloat(group) * 255.0f);
                } else {
                    String group2 = matcher.group(4);
                    Assertions.m25717a(group2);
                    i = Integer.parseInt(group2, 10);
                }
                String group3 = matcher.group(1);
                Assertions.m25717a(group3);
                int parseInt = Integer.parseInt(group3, 10);
                String group4 = matcher.group(2);
                Assertions.m25717a(group4);
                int parseInt2 = Integer.parseInt(group4, 10);
                String group5 = matcher.group(3);
                Assertions.m25717a(group5);
                return Color.argb(i, parseInt, parseInt2, Integer.parseInt(group5, 10));
            }
        } else if (replace.startsWith("rgb")) {
            Matcher matcher2 = f19439a.matcher(replace);
            if (matcher2.matches()) {
                String group6 = matcher2.group(1);
                Assertions.m25717a(group6);
                int parseInt3 = Integer.parseInt(group6, 10);
                String group7 = matcher2.group(2);
                Assertions.m25717a(group7);
                int parseInt4 = Integer.parseInt(group7, 10);
                String group8 = matcher2.group(3);
                Assertions.m25717a(group8);
                return Color.rgb(parseInt3, parseInt4, Integer.parseInt(group8, 10));
            }
        } else {
            Integer num = f19442d.get(Ascii.m19140a(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
