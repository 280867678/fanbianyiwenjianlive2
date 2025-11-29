package com.google.android.exoplayer2.util;

import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.view.InputDeviceCompat;
import android.text.TextUtils;
import com.one.cucumber.constants.C8911g;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.util.e */
/* loaded from: classes4.dex */
public final class C6819e {

    /* renamed from: a */
    private static final String f22506a = "rgb";

    /* renamed from: b */
    private static final String f22507b = "rgba";

    /* renamed from: c */
    private static final Pattern f22508c = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: d */
    private static final Pattern f22509d = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* renamed from: e */
    private static final Pattern f22510e = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* renamed from: f */
    private static final Map<String, Integer> f22511f = new HashMap();

    /* renamed from: a */
    private static int m47698a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    static {
        f22511f.put("aliceblue", -984833);
        f22511f.put("antiquewhite", -332841);
        f22511f.put("aqua", -16711681);
        f22511f.put("aquamarine", -8388652);
        f22511f.put("azure", -983041);
        f22511f.put("beige", -657956);
        f22511f.put("bisque", -6972);
        f22511f.put("black", -16777216);
        f22511f.put("blanchedalmond", -5171);
        f22511f.put("blue", -16776961);
        f22511f.put("blueviolet", -7722014);
        f22511f.put("brown", -5952982);
        f22511f.put("burlywood", -2180985);
        f22511f.put("cadetblue", -10510688);
        f22511f.put("chartreuse", -8388864);
        f22511f.put("chocolate", -2987746);
        f22511f.put("coral", -32944);
        f22511f.put("cornflowerblue", -10185235);
        f22511f.put("cornsilk", -1828);
        f22511f.put("crimson", -2354116);
        f22511f.put("cyan", -16711681);
        f22511f.put("darkblue", -16777077);
        f22511f.put("darkcyan", -16741493);
        f22511f.put("darkgoldenrod", -4684277);
        f22511f.put("darkgray", -5658199);
        f22511f.put("darkgreen", -16751616);
        f22511f.put("darkgrey", -5658199);
        f22511f.put("darkkhaki", -4343957);
        f22511f.put("darkmagenta", -7667573);
        f22511f.put("darkolivegreen", -11179217);
        f22511f.put("darkorange", -29696);
        f22511f.put("darkorchid", -6737204);
        f22511f.put("darkred", -7667712);
        f22511f.put("darksalmon", -1468806);
        f22511f.put("darkseagreen", -7357297);
        f22511f.put("darkslateblue", -12042869);
        f22511f.put("darkslategray", -13676721);
        f22511f.put("darkslategrey", -13676721);
        f22511f.put("darkturquoise", -16724271);
        f22511f.put("darkviolet", -7077677);
        f22511f.put("deeppink", -60269);
        f22511f.put("deepskyblue", -16728065);
        f22511f.put("dimgray", -9868951);
        f22511f.put("dimgrey", -9868951);
        f22511f.put("dodgerblue", -14774017);
        f22511f.put("firebrick", -5103070);
        f22511f.put("floralwhite", -1296);
        f22511f.put("forestgreen", -14513374);
        f22511f.put("fuchsia", -65281);
        f22511f.put("gainsboro", -2302756);
        f22511f.put("ghostwhite", -460545);
        f22511f.put("gold", -10496);
        f22511f.put("goldenrod", -2448096);
        f22511f.put("gray", -8355712);
        f22511f.put("green", -16744448);
        f22511f.put("greenyellow", -5374161);
        f22511f.put("grey", -8355712);
        f22511f.put("honeydew", -983056);
        f22511f.put("hotpink", -38476);
        f22511f.put("indianred", -3318692);
        f22511f.put("indigo", -11861886);
        f22511f.put("ivory", -16);
        f22511f.put("khaki", -989556);
        f22511f.put("lavender", -1644806);
        f22511f.put("lavenderblush", -3851);
        f22511f.put("lawngreen", -8586240);
        f22511f.put("lemonchiffon", -1331);
        f22511f.put("lightblue", -5383962);
        f22511f.put("lightcoral", -1015680);
        f22511f.put("lightcyan", -2031617);
        f22511f.put("lightgoldenrodyellow", -329006);
        f22511f.put("lightgray", -2894893);
        f22511f.put("lightgreen", -7278960);
        f22511f.put("lightgrey", -2894893);
        f22511f.put("lightpink", -18751);
        f22511f.put("lightsalmon", -24454);
        f22511f.put("lightseagreen", -14634326);
        f22511f.put("lightskyblue", -7876870);
        f22511f.put("lightslategray", -8943463);
        f22511f.put("lightslategrey", -8943463);
        f22511f.put("lightsteelblue", -5192482);
        f22511f.put("lightyellow", -32);
        f22511f.put("lime", -16711936);
        f22511f.put("limegreen", -13447886);
        f22511f.put("linen", -331546);
        f22511f.put("magenta", -65281);
        f22511f.put("maroon", -8388608);
        f22511f.put("mediumaquamarine", -10039894);
        f22511f.put("mediumblue", -16777011);
        f22511f.put("mediumorchid", -4565549);
        f22511f.put("mediumpurple", -7114533);
        f22511f.put("mediumseagreen", -12799119);
        f22511f.put("mediumslateblue", -8689426);
        f22511f.put("mediumspringgreen", -16713062);
        f22511f.put("mediumturquoise", -12004916);
        f22511f.put("mediumvioletred", -3730043);
        f22511f.put("midnightblue", -15132304);
        f22511f.put("mintcream", -655366);
        f22511f.put("mistyrose", -6943);
        f22511f.put("moccasin", -6987);
        f22511f.put("navajowhite", -8531);
        f22511f.put("navy", -16777088);
        f22511f.put("oldlace", -133658);
        f22511f.put("olive", -8355840);
        f22511f.put("olivedrab", -9728477);
        f22511f.put("orange", -23296);
        f22511f.put("orangered", -47872);
        f22511f.put("orchid", -2461482);
        f22511f.put("palegoldenrod", -1120086);
        f22511f.put("palegreen", -6751336);
        f22511f.put("paleturquoise", -5247250);
        f22511f.put("palevioletred", -2396013);
        f22511f.put("papayawhip", -4139);
        f22511f.put("peachpuff", -9543);
        f22511f.put("peru", -3308225);
        f22511f.put("pink", -16181);
        f22511f.put("plum", -2252579);
        f22511f.put("powderblue", -5185306);
        f22511f.put("purple", -8388480);
        f22511f.put("rebeccapurple", -10079335);
        f22511f.put("red", Integer.valueOf((int) SupportMenu.CATEGORY_MASK));
        f22511f.put("rosybrown", -4419697);
        f22511f.put("royalblue", -12490271);
        f22511f.put("saddlebrown", -7650029);
        f22511f.put("salmon", -360334);
        f22511f.put("sandybrown", -744352);
        f22511f.put("seagreen", -13726889);
        f22511f.put("seashell", -2578);
        f22511f.put("sienna", -6270419);
        f22511f.put("silver", -4144960);
        f22511f.put("skyblue", -7876885);
        f22511f.put("slateblue", -9807155);
        f22511f.put("slategray", -9404272);
        f22511f.put("slategrey", -9404272);
        f22511f.put("snow", -1286);
        f22511f.put("springgreen", -16711809);
        f22511f.put("steelblue", -12156236);
        f22511f.put("tan", -2968436);
        f22511f.put("teal", -16744320);
        f22511f.put("thistle", -2572328);
        f22511f.put(C8911g.f28993C, -40121);
        f22511f.put("transparent", 0);
        f22511f.put("turquoise", -12525360);
        f22511f.put("violet", -1146130);
        f22511f.put("wheat", -663885);
        f22511f.put("white", -1);
        f22511f.put("whitesmoke", -657931);
        f22511f.put("yellow", Integer.valueOf((int) InputDeviceCompat.SOURCE_ANY));
        f22511f.put("yellowgreen", -6632142);
    }

    /* renamed from: a */
    public static int m47697a(String str) {
        return m47696a(str, false);
    }

    /* renamed from: b */
    public static int m47695b(String str) {
        return m47696a(str, true);
    }

    /* renamed from: a */
    private static int m47696a(String str, boolean z) {
        int i;
        C6808a.m47824a(!TextUtils.isEmpty(str));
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
        if (replace.startsWith(f22507b)) {
            Matcher matcher = (z ? f22510e : f22509d).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    i = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i = Integer.parseInt(matcher.group(4), 10);
                }
                return m47698a(i, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (replace.startsWith(f22506a)) {
            Matcher matcher2 = f22508c.matcher(replace);
            if (matcher2.matches()) {
                return m47699a(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = f22511f.get(C6812ad.m47737d(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static int m47699a(int i, int i2, int i3) {
        return m47698a(255, i, i2, i3);
    }

    private C6819e() {
    }
}
