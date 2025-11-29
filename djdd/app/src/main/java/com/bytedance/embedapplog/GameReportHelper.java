package com.bytedance.embedapplog;

import com.bytedance.embedapplog.util.h;
import com.bytedance.embedapplog.util.i;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GameReportHelper {
    public static final String ACCESS_ACCOUNT = "access_account";
    public static final String ACCESS_PAYMENT_CHANNEL = "access_payment_channel";
    public static final String ADD_CART = "add_cart";
    public static final String ADD_TO_FAVORITE = "add_to_favourite";
    public static final String CHECK_OUT = "check_out";
    public static final String CREATE_GAMEROLE = "create_gamerole";
    public static final String LOG_IN = "log_in";
    public static final String PURCHASE = "purchase";
    public static final String QUEST = "quest";
    public static final String REGISTER = "register";
    public static final String UPDATE_LEVEL = "update_level";
    public static final String VIEW_CONTENT = "view_content";

    public static void onEventAccessAccount(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧺끙师ﾐ䧮끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧺끙师ﾚ䧨끉帴ﾞ䧸끙帄ﾊ䧵끎").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventAccessPaymentChannel(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧫끛帒ﾒ䧾끔帟ﾠ䧸끒帊ﾑ䧵끟帇").intern(), str);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧺끙师ﾚ䧨끉帴ﾏ䧺끃帆ﾚ䧵끎帴ﾜ䧳끛帅ﾑ䧾끖").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventAddCart(String str, String str2, String str3, int i2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끛帆ﾚ").intern(), str2);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧲끞").intern(), str3);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끏帆").intern(), i2);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧺끞帏ﾠ䧸끛帙ﾋ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventAddToFavorite(String str, String str2, String str3, int i2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끛帆ﾚ").intern(), str2);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧲끞").intern(), str3);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끏帆").intern(), i2);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧺끞帏ﾠ䧯끕帴ﾙ䧺끌帄ﾊ䧩끓帟ﾚ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventCheckOut(String str, String str2, String str3, int i2, boolean z, String str4, String str5, boolean z2, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끛帆ﾚ").intern(), str2);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧲끞").intern(), str3);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끏帆").intern(), i2);
            jSONObject.put(m578("䧲끉帴ﾉ䧲끈帟ﾊ䧺끖帴ﾜ䧮끈帙ﾚ䧵끙帒").intern(), i.a(z));
            jSONObject.put(m578("䧭끓帙ﾋ䧮끛帇ﾠ䧸끏帙ﾍ䧾끔师ﾆ").intern(), str4);
            jSONObject.put(m578("䧸끏帙ﾍ䧾끔师ﾆ").intern(), str5);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z2));
            jSONObject.put(m578("䧸끏帙ﾍ䧾끔师ﾆ䧄끛帆ﾐ䧮끔帟").intern(), i3);
            AppLog.onEventV3(m578("䧸끒帎ﾜ䧰끥帄ﾊ䧯").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventCreateGameRole(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧼끛帆ﾚ䧩끕帇ﾚ䧄끓帏").intern(), str);
            AppLog.onEventV3(m578("䧸끈帎ﾞ䧯끟帴ﾘ䧺끗帎ﾍ䧴끖帎").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventLogin(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧶끟帟ﾗ䧴끞").intern(), str);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧷끕希ﾠ䧲끔").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventPurchase(String str, String str2, String str3, int i2, String str4, String str5, boolean z, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끛帆ﾚ").intern(), str2);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧲끞").intern(), str3);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끏帆").intern(), i2);
            jSONObject.put(m578("䧫끛帒ﾒ䧾끔帟ﾠ䧸끒帊ﾑ䧵끟帇").intern(), str4);
            jSONObject.put(m578("䧸끏帙ﾍ䧾끔师ﾆ").intern(), str5);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            jSONObject.put(m578("䧸끏帙ﾍ䧾끔师ﾆ䧄끛帆ﾐ䧮끔帟").intern(), i3);
            AppLog.onEventV3(m578("䧫끏帙ﾜ䧳끛帘ﾚ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventQuest(String str, String str2, String str3, int i2, boolean z, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧪끏帎ﾌ䧯끥市ﾛ").intern(), str);
            jSONObject.put(m578("䧪끏帎ﾌ䧯끥帟ﾆ䧫끟").intern(), str2);
            jSONObject.put(m578("䧪끏帎ﾌ䧯끥帅ﾞ䧶끟").intern(), str3);
            jSONObject.put(m578("䧪끏帎ﾌ䧯끥帅ﾐ").intern(), i2);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            jSONObject.put(m578("䧿끟帘ﾜ䧩끓帛ﾋ䧲끕帅").intern(), str4);
            AppLog.onEventV3(m578("䧪끏帎ﾌ䧯").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventRegister(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧶끟帟ﾗ䧴끞").intern(), str);
            jSONObject.put(m578("䧲끉帴ﾌ䧮끙师ﾚ䧨끉").intern(), i.a(z));
            AppLog.onEventV3(m578("䧩끟希ﾖ䧨끎帎ﾍ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventUpdateLevel(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧷끟帝ﾚ䧷").intern(), i2);
            AppLog.onEventV3(m578("䧮끊帏ﾞ䧯끟帴ﾓ䧾끌帎ﾓ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    public static void onEventViewContent(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧯끃帛ﾚ").intern(), str);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧵끛帆ﾚ").intern(), str2);
            jSONObject.put(m578("䧸끕帅ﾋ䧾끔帟ﾠ䧲끞").intern(), str3);
            AppLog.onEventV3(m578("䧭끓帎ﾈ䧄끙帄ﾑ䧯끟帅ﾋ").intern(), jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
    }

    /* renamed from: ًًًًٌٍُُُُّّّّْْْٟٜٕٖٜٖٖٕٟ٘ٓٞٗٛٓٙٗٝٝٔٔٚٔ  reason: not valid java name and contains not printable characters */
    private static int m577(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 46867840;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍََُُُُُّّّْْٕٕٟٟٜٕٜٙٛٚٙٝٗٞٝٗٝٝٔٗٞٔٞٚ  reason: not valid java name and contains not printable characters */
    private static String m578(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18843));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45114));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24171));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
