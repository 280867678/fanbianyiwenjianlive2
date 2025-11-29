package cn.jpush.android.p144d;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1333i;
import com.tencent.open.SocialConstants;
import com.wasai.apk.socket.ConnectManager;
import java.io.LineNumberReader;
import java.io.Serializable;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.d.d */
/* loaded from: classes.dex */
public class C1356d implements Serializable {

    /* renamed from: bo */
    private static HashMap<String, String> f6616bo = new HashMap<>();
    private static final long serialVersionUID = 8407025843324043625L;

    /* renamed from: A */
    public int f6617A;

    /* renamed from: B */
    public String f6618B;

    /* renamed from: C */
    public String f6619C;

    /* renamed from: F */
    public String f6622F;

    /* renamed from: G */
    public String f6623G;

    /* renamed from: H */
    public String f6624H;

    /* renamed from: I */
    public String f6625I;

    /* renamed from: J */
    public String f6626J;

    /* renamed from: K */
    public int f6627K;

    /* renamed from: L */
    public String f6628L;

    /* renamed from: M */
    public String f6629M;

    /* renamed from: O */
    public int f6631O;

    /* renamed from: P */
    public String f6632P;

    /* renamed from: Q */
    public String f6633Q;

    /* renamed from: R */
    public int f6634R;

    /* renamed from: U */
    public String f6637U;

    /* renamed from: V */
    public String f6638V;

    /* renamed from: W */
    public String f6639W;

    /* renamed from: X */
    public int f6640X;

    /* renamed from: Z */
    public int f6642Z;

    /* renamed from: a */
    public String f6643a;

    /* renamed from: ae */
    public Integer f6674ae;

    /* renamed from: af */
    public String f6675af;

    /* renamed from: ag */
    public long f6676ag;

    /* renamed from: ah */
    public String f6677ah;

    /* renamed from: ai */
    public boolean f6678ai;

    /* renamed from: aj */
    public boolean f6679aj;

    /* renamed from: ak */
    public long f6680ak;

    /* renamed from: an */
    public String f6683an;

    /* renamed from: ao */
    public String f6684ao;

    /* renamed from: ap */
    public String f6685ap;

    /* renamed from: aq */
    public String f6686aq;

    /* renamed from: ar */
    public String f6687ar;

    /* renamed from: as */
    public String f6688as;

    /* renamed from: at */
    public int f6689at;

    /* renamed from: au */
    public int f6690au;

    /* renamed from: b */
    public String f6696b;

    /* renamed from: ba */
    public String f6697ba;

    /* renamed from: bj */
    public int f6706bj;

    /* renamed from: bk */
    public int f6707bk;

    /* renamed from: bl */
    public boolean f6708bl;

    /* renamed from: bm */
    public boolean f6709bm;

    /* renamed from: bn */
    public String f6710bn;

    /* renamed from: c */
    public String f6711c;

    /* renamed from: d */
    public int f6712d;

    /* renamed from: e */
    public int f6713e;

    /* renamed from: f */
    public String f6714f;

    /* renamed from: g */
    public String f6715g;

    /* renamed from: h */
    public String f6716h;

    /* renamed from: i */
    public int f6717i;

    /* renamed from: j */
    public boolean f6718j;

    /* renamed from: k */
    public int f6719k;

    /* renamed from: m */
    public String f6721m;

    /* renamed from: n */
    public String f6722n;

    /* renamed from: o */
    public String f6723o;

    /* renamed from: p */
    public String f6724p;

    /* renamed from: q */
    public int f6725q;

    /* renamed from: r */
    public boolean f6726r;

    /* renamed from: s */
    public int f6727s;

    /* renamed from: t */
    public String f6728t;

    /* renamed from: u */
    public String f6729u;

    /* renamed from: v */
    public String f6730v;

    /* renamed from: w */
    public int f6731w;

    /* renamed from: x */
    public String f6732x;

    /* renamed from: y */
    public String f6733y;

    /* renamed from: z */
    public String f6734z;

    /* renamed from: l */
    public int f6720l = 0;

    /* renamed from: D */
    public int f6620D = -1;

    /* renamed from: E */
    public String f6621E = "";

    /* renamed from: N */
    public int f6630N = 0;

    /* renamed from: S */
    public boolean f6635S = false;

    /* renamed from: T */
    public boolean f6636T = false;

    /* renamed from: Y */
    public int f6641Y = 0;

    /* renamed from: aa */
    public ArrayList<String> f6670aa = new ArrayList<>();

    /* renamed from: ab */
    public String f6671ab = "";

    /* renamed from: ac */
    public String f6672ac = "";

    /* renamed from: ad */
    public byte f6673ad = 0;

    /* renamed from: al */
    public double f6681al = 200.0d;

    /* renamed from: am */
    public double f6682am = 200.0d;

    /* renamed from: av */
    public String f6691av = "";

    /* renamed from: aw */
    public String f6692aw = "";

    /* renamed from: ax */
    public String f6693ax = "";

    /* renamed from: ay */
    public String f6694ay = "";

    /* renamed from: az */
    public int f6695az = 1;

    /* renamed from: aA */
    public int f6644aA = 2;

    /* renamed from: aB */
    public int f6645aB = 0;

    /* renamed from: aC */
    public int f6646aC = 0;

    /* renamed from: aD */
    public int f6647aD = 0;

    /* renamed from: aE */
    public int f6648aE = 0;

    /* renamed from: aF */
    public int f6649aF = 1;

    /* renamed from: aG */
    public int f6650aG = 0;

    /* renamed from: aH */
    public String f6651aH = "";

    /* renamed from: aI */
    public int f6652aI = 0;

    /* renamed from: aJ */
    public long f6653aJ = 0;

    /* renamed from: aK */
    public int f6654aK = 0;

    /* renamed from: aL */
    public int f6655aL = 10;

    /* renamed from: aM */
    public int f6656aM = 0;

    /* renamed from: aN */
    public int f6657aN = 1;

    /* renamed from: aO */
    public String f6658aO = "#FFFFFFFF";

    /* renamed from: aP */
    public String f6659aP = "#FF000000";

    /* renamed from: aQ */
    public String f6660aQ = "#FF000000";

    /* renamed from: aR */
    public int f6661aR = 14;

    /* renamed from: aS */
    public int f6662aS = 14;

    /* renamed from: aT */
    public int f6663aT = 9;

    /* renamed from: aU */
    public int f6664aU = 5;

    /* renamed from: aV */
    public float f6665aV = 0.5f;

    /* renamed from: aW */
    public float f6666aW = 0.5f;

    /* renamed from: aX */
    public String f6667aX = "";

    /* renamed from: aY */
    public int f6668aY = 2;

    /* renamed from: aZ */
    public int f6669aZ = 2;

    /* renamed from: bb */
    public String f6698bb = "";

    /* renamed from: bc */
    public String f6699bc = "";

    /* renamed from: bd */
    public float f6700bd = 0.6f;

    /* renamed from: be */
    public String f6701be = "";

    /* renamed from: bf */
    public String f6702bf = "";

    /* renamed from: bg */
    public ArrayList<String> f6703bg = new ArrayList<>();

    /* renamed from: bh */
    public int f6704bh = 0;

    /* renamed from: bi */
    public int f6705bi = 180;

    /* renamed from: a */
    public static C1356d m18430a(Context context, C1356d dVar) {
        try {
            JSONObject optJSONObject = new JSONObject(dVar.f6716h).optJSONObject("inapp");
            if (optJSONObject == null) {
                return null;
            }
            dVar.m18431a(context);
            dVar.f6693ax = dVar.f6728t;
            dVar.f6694ay = dVar.f6730v;
            dVar.f6655aL = optJSONObject.optInt("inapp_delay_display_time", 10);
            dVar.f6699bc = optJSONObject.optString("inapp_h5_tpl_url", "");
            dVar.f6707bk = optJSONObject.optInt("inapp_priority", 2);
            dVar.f6708bl = optJSONObject.optInt("inapp_display_direct", 0) == 1;
            dVar.f6645aB = optJSONObject.optInt("inapp_show_pos", 0);
            dVar.f6664aU = optJSONObject.optInt("inapp_show_threshold_time", 5);
            String str = dVar.f6625I;
            if (!TextUtils.isEmpty(str)) {
                dVar.f6703bg.add(str);
            }
            dVar.f6688as = optJSONObject.optString("inapp_end_time", "");
            dVar.f6689at = optJSONObject.optInt("inapp_max_cache_numb", 10);
            dVar.f6654aK = optJSONObject.optInt("inapp_msg_to_user", 1);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("in_title", dVar.f6693ax);
            jSONObject.put("in_body_content", dVar.f6694ay);
            jSONObject.put("in_pic_path1", str);
            dVar.f6701be = jSONObject.toString();
            return dVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static C1356d m18429a(Context context, String str, String str2) {
        C1356d dVar = new C1356d();
        byte b = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar.f6711c = jSONObject.optString("_jmsgid_");
            if (dVar.f6711c.isEmpty()) {
                dVar.f6711c = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            }
            dVar.f6714f = m18425a(dVar.f6711c, jSONObject);
            dVar.f6673ad = (byte) jSONObject.optInt("rom_type");
            int optInt = jSONObject.optInt("show_type", -1);
            JSONObject optJSONObject = jSONObject.optJSONObject("m_content");
            if (optJSONObject != null) {
                dVar.f6730v = optJSONObject.optString("n_content");
                dVar.f6728t = optJSONObject.optString("n_title");
                dVar.f6619C = optJSONObject.optString("n_extras");
                dVar.f6621E = optJSONObject.optString("n_channel_id");
                dVar.f6622F = optJSONObject.optString("n_display_foreground");
                dVar.f6620D = optJSONObject.optInt("n_alert_type");
                dVar.f6617A = optJSONObject.optInt("n_priority");
                dVar.f6622F = optJSONObject.optString("n_display_foreground");
                dVar.f6685ap = optJSONObject.optString("n_sound");
                dVar.f6727s = optJSONObject.optInt("n_flag", 1);
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("rich_content");
                if (optJSONObject2 != null) {
                    dVar.f6636T = true;
                    dVar.m18424a(optJSONObject2);
                    dVar.f6717i = 3;
                } else {
                    dVar.f6717i = 4;
                    dVar.f6641Y = -1;
                }
            } else {
                dVar.f6730v = jSONObject.optString("n_content");
                dVar.f6728t = jSONObject.optString("n_title");
                dVar.f6619C = jSONObject.optString("n_extras");
                dVar.f6621E = jSONObject.optString("n_channel_id");
                dVar.f6622F = jSONObject.optString("n_display_foreground");
                dVar.f6620D = jSONObject.optInt("n_alert_type");
                dVar.f6617A = jSONObject.optInt("n_priority");
                dVar.f6622F = jSONObject.optString("n_display_foreground");
                dVar.f6673ad = (byte) jSONObject.optInt("rom_type");
                dVar.f6685ap = jSONObject.optString("n_sound");
            }
            if (optInt != -1) {
                dVar.f6717i = optInt;
            }
            dVar.f6725q = 0;
            dVar.f6726r = true;
            dVar.f6643a = context.getPackageName();
            return dVar;
        } catch (Throwable th) {
            Logger.m18396e("PushEntity", "parseContent error:" + th);
            String str3 = "NO MSGID";
            if (!TextUtils.isEmpty(dVar.f6711c)) {
                str3 = dVar.f6711c;
                b = dVar.f6673ad;
            }
            C1374c.m18375a(str3, str2, b, 996, context);
            return null;
        }
    }

    /* renamed from: a */
    public static C1356d m18428a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C1356d dVar = new C1356d();
            dVar.f6643a = jSONObject.optString("appId");
            dVar.f6696b = jSONObject.optString("senderId");
            dVar.f6711c = jSONObject.optString("messageId");
            dVar.f6714f = m18425a(dVar.f6711c, jSONObject);
            dVar.f6712d = jSONObject.optInt("notificationId");
            dVar.f6713e = jSONObject.optInt("messageType");
            dVar.f6715g = jSONObject.optString("overrideMessageId");
            dVar.f6717i = jSONObject.optInt("messageVersion");
            dVar.f6718j = jSONObject.optBoolean("notificationOnly");
            dVar.f6719k = jSONObject.optInt("notificationBuilderId");
            dVar.f6720l = jSONObject.optInt("notificationType");
            dVar.f6721m = jSONObject.optString(ConnectManager.MESSAGE);
            dVar.f6722n = jSONObject.optString("contentType");
            dVar.f6723o = jSONObject.optString("title");
            dVar.f6724p = jSONObject.optString("extras");
            dVar.f6725q = jSONObject.optInt("type");
            dVar.f6726r = jSONObject.optBoolean("isFullScreen");
            dVar.f6727s = jSONObject.optInt("notificationRemoveMode");
            dVar.f6728t = jSONObject.optString("notificationTitle");
            dVar.f6729u = jSONObject.optString("notificationAppName");
            dVar.f6730v = jSONObject.optString("notificationContent");
            dVar.f6731w = jSONObject.optInt("notificationStyle");
            dVar.f6732x = jSONObject.optString("notificationBigText");
            dVar.f6733y = jSONObject.optString("notificationBigPicPath");
            dVar.f6734z = jSONObject.optString("notificationInbox");
            dVar.f6617A = jSONObject.optInt("notificationPriority");
            dVar.f6618B = jSONObject.optString("notificationCategory");
            dVar.f6619C = jSONObject.optString("notificationExtra");
            dVar.f6620D = jSONObject.optInt("notificationAlertType");
            dVar.f6621E = jSONObject.optString("notificationChannelId");
            dVar.f6622F = jSONObject.optString("displayForeground");
            dVar.f6623G = jSONObject.optString(SocialConstants.PARAM_SOURCE);
            dVar.f6624H = jSONObject.optString("smallIcon");
            dVar.f6625I = jSONObject.optString("largeIcon");
            dVar.f6626J = jSONObject.optString("deeplink");
            dVar.f6627K = jSONObject.optInt("failedAction");
            dVar.f6628L = jSONObject.optString("failedLink");
            dVar.f6629M = jSONObject.optString("targetPkgName");
            dVar.f6631O = jSONObject.optInt("deeplinkBuilderId");
            dVar.f6636T = jSONObject.optBoolean("isRichPush");
            dVar.f6637U = jSONObject.optString("showUrl");
            dVar.f6638V = jSONObject.optString("showTitle");
            dVar.f6639W = jSONObject.optString("_webPagePath");
            dVar.f6640X = jSONObject.optInt("jumpMode");
            dVar.f6641Y = jSONObject.optInt("richType");
            dVar.f6642Z = jSONObject.optInt("showMode");
            String optString = jSONObject.optString("showResourceList");
            if (!TextUtils.isEmpty(optString)) {
                dVar.f6670aa = new ArrayList<>(Arrays.asList(optString.split(",")));
            }
            dVar.f6671ab = jSONObject.optString("fromNum");
            dVar.f6672ac = jSONObject.optString("toNum");
            dVar.f6673ad = (byte) jSONObject.optInt("platform");
            if (jSONObject.has("badgeAddNum")) {
                dVar.f6674ae = Integer.valueOf(jSONObject.optInt("badgeAddNum"));
            }
            dVar.f6675af = jSONObject.optString("geofenceid");
            dVar.f6676ag = jSONObject.optLong("radius");
            dVar.f6677ah = jSONObject.optString("status");
            dVar.f6678ai = jSONObject.optBoolean("repeat");
            dVar.f6679aj = jSONObject.optBoolean("hasShow");
            dVar.f6680ak = jSONObject.optLong("expiration");
            dVar.f6681al = jSONObject.optDouble("longitude");
            dVar.f6682am = jSONObject.optDouble("latitude");
            dVar.f6683an = jSONObject.optString("lastGeoStatus");
            dVar.f6684ao = jSONObject.optString("developerArg0");
            dVar.f6685ap = jSONObject.optString("sound");
            dVar.f6686aq = jSONObject.optString("showBeginTime");
            dVar.f6687ar = jSONObject.optString("showEndTime");
            dVar.f6635S = jSONObject.optBoolean("isWmDeepLink");
            dVar.f6632P = jSONObject.optString("wxAppId");
            dVar.f6633Q = jSONObject.optString("miniOriginid");
            dVar.f6634R = jSONObject.optInt("miniType");
            dVar.f6692aw = jSONObject.optString("inAppMsgContent");
            dVar.f6691av = jSONObject.optString("inAppIntent");
            dVar.f6693ax = jSONObject.optString("inAppMsgTitle");
            dVar.f6694ay = jSONObject.optString("inAppMsgContentBody");
            dVar.f6695az = jSONObject.optInt("inAppMsgType");
            dVar.f6644aA = jSONObject.optInt("inAppMsgShowType");
            dVar.f6645aB = jSONObject.optInt("inAppMsgShowPos");
            dVar.f6646aC = jSONObject.optInt("inAppMsgShowAniAction");
            dVar.f6647aD = jSONObject.optInt("inAppMsgDismissAniAction");
            dVar.f6648aE = jSONObject.optInt("inAppMsgShowBackground");
            dVar.f6649aF = jSONObject.optInt("inAppMsgAllowIntercept");
            dVar.f6650aG = jSONObject.optInt("inAppMsgFilterMsg");
            dVar.f6651aH = jSONObject.optString("inAppMsgPicPath");
            dVar.f6652aI = jSONObject.optInt("inAppMsgCountLmt");
            dVar.f6653aJ = jSONObject.optInt("inAppMsgGap");
            dVar.f6654aK = jSONObject.optInt("inAppMsgToUser");
            dVar.f6655aL = jSONObject.optInt("inAppMsgDelayDisplayTime");
            dVar.f6656aM = jSONObject.optInt("inAppMsgReportPageName");
            dVar.f6657aN = jSONObject.optInt("inAppUseSysAlert");
            dVar.f6658aO = jSONObject.optString("inAppMsgBackgroundColor");
            dVar.f6659aP = jSONObject.optString("inAppMsgTitleColor");
            dVar.f6660aQ = jSONObject.optString("inAppMsgContentColor");
            dVar.f6661aR = jSONObject.optInt("inAppMsgTitleSize");
            dVar.f6662aS = jSONObject.optInt("inAppMsgContentSize");
            dVar.f6663aT = jSONObject.optInt("inAppMsgCircularSize");
            dVar.f6664aU = jSONObject.optInt("inAppMsgShowTime");
            dVar.f6665aV = (float) jSONObject.optDouble("inAppMsgShowElapseTime");
            dVar.f6666aW = (float) jSONObject.optDouble("inAppMsgDismissElapseTime");
            dVar.f6667aX = jSONObject.optString("inAppWebPageUrl");
            dVar.f6668aY = jSONObject.optInt("inAppProtocolVer");
            dVar.f6705bi = jSONObject.optInt("inAppSSPGap");
            dVar.f6669aZ = jSONObject.optInt("inAppCheckIntent");
            dVar.f6697ba = jSONObject.optString("inAppTplContent");
            dVar.f6698bb = jSONObject.optString("inAppTplId");
            dVar.f6699bc = jSONObject.optString("inAppTplUrl");
            dVar.f6700bd = (float) jSONObject.optDouble("inAppMarginY");
            dVar.f6701be = jSONObject.optString("inAppTplData");
            dVar.f6702bf = jSONObject.optString("inAppIntentActions");
            dVar.f6706bj = jSONObject.optInt("inAppType");
            dVar.f6688as = jSONObject.optString("notifyInAppEndTime");
            dVar.f6689at = jSONObject.optInt("notifyInAppCacheNumb");
            dVar.f6690au = jSONObject.optInt("notifyInAppMsgType");
            dVar.f6707bk = jSONObject.optInt("inAppPriority");
            dVar.f6708bl = jSONObject.optBoolean("inAppIsDisplayDirect");
            dVar.f6710bn = jSONObject.optString("inAppBlackConf");
            dVar.f6709bm = jSONObject.optBoolean("inAppFixed");
            String optString2 = jSONObject.optString("inAppShowResList");
            if (!TextUtils.isEmpty(optString2)) {
                dVar.f6703bg = new ArrayList<>(Arrays.asList(optString2.split(",")));
            }
            return dVar;
        } catch (Throwable th) {
            Logger.m18388w("PushEntity", "parseJSONString e:" + th);
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static C1356d m18426a(String str, String str2, String str3, long j) {
        JSONObject optJSONObject;
        String str4 = "NO MSGID";
        C1356d dVar = null;
        try {
            Logger.m18398d("PushEntity", "parse in app message, data: " + str);
            JSONObject jSONObject = new JSONObject(str);
            C1356d dVar2 = new C1356d();
            String optString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID, "");
            if (TextUtils.isEmpty(optString)) {
                optString = jSONObject.optString("ad_id", "");
            }
            if (TextUtils.isEmpty(optString)) {
                optString = jSONObject.optString("_jmsgid_", "");
            }
            if (TextUtils.isEmpty(optString)) {
                str4 = j + "";
            } else {
                str4 = optString;
            }
            dVar2.f6711c = str4;
            dVar2.f6643a = str2;
            dVar2.f6696b = str3;
            dVar2.f6714f = m18425a(str4, jSONObject);
            dVar2.f6692aw = jSONObject.optString("in_content");
            JSONObject jSONObject2 = new JSONObject(dVar2.f6692aw);
            int i = 0;
            dVar2.f6648aE = jSONObject2.optInt("in_show_background", 0);
            boolean z = true;
            dVar2.f6649aF = jSONObject2.optInt("in_allow_intercept", 1);
            dVar2.f6650aG = jSONObject2.optInt("in_filter_msg", 0);
            dVar2.f6652aI = jSONObject2.optInt("in_msgcount_limit", 5);
            dVar2.f6653aJ = jSONObject2.optLong("in_msg_gap", 1800L);
            dVar2.f6654aK = jSONObject2.optInt("in_msg_to_user", 0);
            dVar2.f6655aL = jSONObject2.optInt("in_delay_display_time", 10);
            dVar2.f6656aM = jSONObject2.optInt("in_report_page_name", 0);
            dVar2.f6657aN = jSONObject2.optInt("in_use_sys_alert", 1);
            dVar2.f6668aY = jSONObject2.optInt("in_protocol_ver", 0);
            dVar2.f6669aZ = jSONObject2.optInt("in_check_intent_action", 0);
            dVar2.f6705bi = jSONObject2.optInt("in_ssp_gap", 180);
            dVar2.f6702bf = jSONObject2.optString("in_intent_actions", "");
            dVar2.f6697ba = jSONObject2.optString("in_template_content", "");
            dVar2.f6707bk = jSONObject2.optInt("in_priority", 3);
            dVar2.f6708bl = jSONObject2.optInt("in_display_direct", 0) == 1;
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("in_template_content");
            if (optJSONObject2 != null) {
                dVar2.f6664aU = optJSONObject2.optInt("ein_show_threshold_time", 5);
                dVar2.f6665aV = (float) optJSONObject2.optDouble("ein_toshow_threshold_time", 0.5d);
                dVar2.f6666aW = (float) optJSONObject2.optDouble("ein_todismiss_threshold_time", 0.5d);
                dVar2.f6695az = optJSONObject2.optInt("in_message_type", 1);
                if (jSONObject2.optInt("in_msg_fixed", dVar2.f6695az == 1 ? 0 : 1) == 0) {
                    z = false;
                }
                dVar2.f6709bm = z;
                dVar2.f6645aB = optJSONObject2.optInt("in_show_pos", 0);
                dVar2.f6646aC = optJSONObject2.optInt("in_show_ani_action", 0);
                dVar2.f6647aD = optJSONObject2.optInt("in_dismiss_ani_action", 0);
                dVar2.f6698bb = optJSONObject2.optString("in_h5_template_id", "");
                dVar2.f6699bc = optJSONObject2.optString("in_h5_template_url", "");
                dVar2.f6701be = optJSONObject2.optString("in_h5_template_data", "");
                dVar2.f6700bd = (float) optJSONObject2.optDouble("in_margin_y", 0.6000000238418579d);
                dVar2.f6667aX = dVar2.f6699bc;
                if (!TextUtils.isEmpty(dVar2.f6701be) && (optJSONObject = optJSONObject2.optJSONObject("in_h5_template_data")) != null) {
                    dVar2.f6693ax = optJSONObject.optString("in_title", "");
                    dVar2.f6694ay = optJSONObject.optString("in_body_content", "");
                    dVar2.f6704bh = optJSONObject.optInt("in_pic_count", 0);
                    while (i < dVar2.f6704bh) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("in_pic_path");
                        i++;
                        sb.append(i);
                        String optString2 = optJSONObject.optString(sb.toString(), "");
                        if (!TextUtils.isEmpty(optString2)) {
                            dVar2.f6703bg.add(optString2);
                        }
                    }
                }
                dVar = dVar2;
            } else {
                Logger.m18388w("PushEntity", "in-app message in_template_content json content is null");
                Logger.m18387ww("PushEntity", "in-msg tpl content is null");
            }
        } catch (Throwable th) {
            Logger.m18388w("PushEntity", "parse in app message error, " + th.getMessage());
            Logger.m18387ww("PushEntity", "parse in-msg failed");
        }
        C1374c.m18377a(str4, dVar != null ? 1205 : 1279, JPushConstants.mApplicationContext);
        return dVar;
    }

    /* renamed from: a */
    private static String m18425a(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                String optString = jSONObject.optString("_j_data_", "");
                Logger.m18398d("PushEntity", "parse jdata:" + optString);
                m18427a(str, optString);
                return optString;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m18427a(String str, String str2) {
        if (f6616bo != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            f6616bo.put(str, str2);
        }
    }

    /* renamed from: a */
    private void m18424a(JSONObject jSONObject) {
        this.f6636T = true;
        this.f6637U = jSONObject.optString("e_url", "").trim();
        this.f6638V = jSONObject.optString("e_title", "").trim();
        if (!TextUtils.isEmpty(this.f6637U) && !C1320a.m18649c(this.f6637U)) {
            this.f6637U = JPushConstants.HTTPS_PRE + this.f6637U;
            Logger.m18392i("PushEntity", "Add http to non-prefix url: " + this.f6637U);
        }
        this.f6641Y = jSONObject.optInt("e_rich_type", 0);
        this.f6640X = jSONObject.optInt("e_jump_mode", 0);
        this.f6642Z = jSONObject.optInt("e_show", 0);
        int i = this.f6641Y;
        if (3 == i || 2 == i || 1 == i) {
            this.f6670aa = C1333i.m18574a(jSONObject.optJSONArray("e_eres"));
        }
        this.f6671ab = jSONObject.optString("from_num", "");
        this.f6672ac = jSONObject.optString("to_num", "");
    }

    /* renamed from: b */
    public static C1356d m18421b(String str, String str2, String str3, long j) {
        Throwable th;
        C1356d dVar = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C1356d();
            try {
                String optString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID, "");
                if (TextUtils.isEmpty(optString)) {
                    optString = jSONObject.optString("ad_id", "");
                }
                if (TextUtils.isEmpty(optString)) {
                    optString = jSONObject.optString("_jmsgid_", "");
                }
                if (TextUtils.isEmpty(optString)) {
                    optString = j + "";
                }
                Logger.m18398d("PushEntity", "preParseOriginalMsgMessage msgId = " + optString);
                dVar.f6711c = optString;
                dVar.f6643a = str2;
                dVar.f6696b = str3;
                dVar.f6714f = m18425a(dVar.f6711c, jSONObject);
                boolean z = true;
                if (jSONObject.optInt("n_only", 0) != 1) {
                    z = false;
                }
                int optInt = z ? jSONObject.optInt("n_builder_id", 0) : 0;
                dVar.f6718j = z;
                dVar.f6719k = optInt;
                dVar.f6716h = str;
                dVar.f6717i = jSONObject.optInt("show_type", 3);
                dVar.f6720l = jSONObject.optInt("notificaion_type", 0);
                dVar.f6715g = jSONObject.optString("override_msg_id", "");
                dVar.f6721m = jSONObject.optString(ConnectManager.MESSAGE, "");
                dVar.f6722n = jSONObject.optString("content_type", "");
                dVar.f6723o = jSONObject.optString("title", "");
                dVar.f6724p = jSONObject.optString("extras", "");
            } catch (Throwable th2) {
                th = th2;
                Logger.m18388w("PushEntity", "processMessage failed:" + th.getMessage());
                return dVar;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return dVar;
    }

    /* renamed from: b */
    public static String m18422b(String str) {
        HashMap<String, String> hashMap = f6616bo;
        return hashMap != null ? hashMap.get(str) : "";
    }

    /* renamed from: c */
    public static String m18419c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(str));
                String readLine = lineNumberReader.readLine();
                String readLine2 = lineNumberReader.readLine();
                if (readLine == null) {
                    Logger.m18396e("PushEntity", "NO appId");
                    return null;
                } else if (readLine2 == null) {
                    Logger.m18396e("PushEntity", "NO senderId");
                    return null;
                } else {
                    int length = readLine.length() + readLine2.length() + 2;
                    if (str.length() > length + 1) {
                        String optString = new JSONObject(str.substring(length)).optString("_j_data_", "");
                        Logger.m18398d("PushEntity", "get jdata from push msg:" + optString);
                        return optString;
                    }
                    Logger.m18398d("PushEntity", "No msgContent");
                    return null;
                }
            } catch (Throwable th) {
                Logger.m18398d("PushEntity", "get jdata from push msg error:" + th.getMessage());
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public C1353a m18432a() {
        return new C1353a(this);
    }

    /* renamed from: a */
    public void m18431a(Context context) {
        try {
            JSONObject optJSONObject = new JSONObject(this.f6716h).optJSONObject("m_content");
            int optInt = optJSONObject.optInt("ad_t", 0);
            this.f6725q = optInt;
            if (optInt == 0) {
                this.f6726r = optJSONObject.optInt("full_screen", 0) >= 1;
                this.f6727s = optJSONObject.optInt("n_flag", 1);
                this.f6728t = optJSONObject.optString("n_title", "");
                this.f6729u = optJSONObject.optString("n_app_name", "");
                this.f6730v = optJSONObject.optString("n_content", "");
                this.f6731w = optJSONObject.optInt("n_style", 0);
                this.f6732x = optJSONObject.optString("n_big_text", "");
                this.f6733y = optJSONObject.optString("n_big_pic_path", "");
                this.f6734z = optJSONObject.optString("n_inbox", "");
                this.f6619C = optJSONObject.optString("n_extras", "");
                this.f6617A = optJSONObject.optInt("n_priority", 0);
                this.f6618B = optJSONObject.optString("n_category", "");
                this.f6620D = optJSONObject.optInt("n_alert_type", -1);
                this.f6621E = optJSONObject.optString("n_channel_id");
                this.f6622F = optJSONObject.optString("n_display_foreground");
                this.f6624H = optJSONObject.optString("n_small_icon", "");
                this.f6625I = optJSONObject.optString("n_large_icon", "");
                this.f6623G = optJSONObject.optString("n_source", "");
                this.f6691av = optJSONObject.optString("n_intent");
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("n_intent");
                if (optJSONObject2 != null) {
                    this.f6626J = optJSONObject2.optString("n_url", "");
                    this.f6627K = optJSONObject2.optInt("n_fail_handle_type", 0);
                    this.f6628L = optJSONObject2.optString("n_fail_handle_url", "");
                    this.f6629M = optJSONObject2.optString("n_package_name", "");
                    this.f6631O = optJSONObject2.optInt("n_builder_id", 0);
                    this.f6632P = optJSONObject2.optString("wx_app_id", "");
                    this.f6633Q = optJSONObject2.optString("mini_originid", "");
                    this.f6634R = optJSONObject2.optInt("mini_type", 0);
                }
                if (TextUtils.isEmpty(this.f6728t)) {
                    Logger.m18397dd("PushEntity", "Not found notificaiton title for developer mode. Use the application name.");
                    this.f6728t = C1320a.m18659b(context);
                }
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("ad_content");
                if (!optJSONObject.isNull("ad_content") && optJSONObject3 != null) {
                    m18424a(optJSONObject3);
                }
                if (optJSONObject.has("n_badge_add_num")) {
                    this.f6674ae = Integer.valueOf(optJSONObject.optInt("n_badge_add_num"));
                } else {
                    this.f6674ae = null;
                }
                this.f6685ap = optJSONObject.optString("n_sound");
                this.f6686aq = optJSONObject.optString("n_show_begin_time");
                this.f6687ar = optJSONObject.optString("n_show_end_time");
            }
        } catch (Throwable th) {
            Logger.m18387ww("PushEntity", "parse notification failed:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public NotificationMessage m18423b() {
        NotificationMessage notificationMessage = new NotificationMessage();
        notificationMessage.appkey = this.f6696b;
        notificationMessage.msgId = this.f6711c;
        notificationMessage.notificationAlertType = this.f6620D;
        notificationMessage.notificationBigPicPath = this.f6733y;
        notificationMessage.notificationBigText = this.f6732x;
        notificationMessage.notificationBuilderId = this.f6719k;
        notificationMessage.notificationCategory = this.f6618B;
        notificationMessage.notificationContent = this.f6730v;
        notificationMessage.notificationExtras = this.f6619C;
        notificationMessage.notificationId = this.f6712d;
        notificationMessage.notificationInbox = this.f6734z;
        notificationMessage.notificationLargeIcon = this.f6625I;
        notificationMessage.notificationPriority = this.f6617A;
        notificationMessage.notificationSmallIcon = this.f6624H;
        notificationMessage.notificationStyle = this.f6731w;
        notificationMessage.notificationTitle = this.f6728t;
        notificationMessage.appId = this.f6643a;
        notificationMessage.notificationType = this.f6720l;
        notificationMessage.developerArg0 = this.f6684ao;
        notificationMessage.notificationChannelId = this.f6621E;
        notificationMessage.isRichPush = this.f6636T;
        notificationMessage.richType = this.f6641Y;
        notificationMessage._webPagePath = this.f6639W;
        notificationMessage.showResourceList = this.f6670aa;
        notificationMessage.platform = this.f6673ad;
        try {
            notificationMessage.deeplink = this.f6626J;
            notificationMessage.failedAction = this.f6627K;
            notificationMessage.failedLink = this.f6628L;
            notificationMessage.targetPkgName = this.f6629M;
            notificationMessage.displayForeground = this.f6622F;
            notificationMessage.sspWxAppId = this.f6632P;
            notificationMessage.sspWmOriginId = this.f6633Q;
            notificationMessage.sspWmType = this.f6634R;
            notificationMessage.isWmDeepLink = this.f6635S;
            notificationMessage.inAppMsgTitle = this.f6693ax;
            notificationMessage.inAppMsgContentBody = this.f6694ay;
            notificationMessage.inAppMsgType = this.f6695az;
            notificationMessage.inAppMsgShowType = this.f6644aA;
            notificationMessage.inAppMsgShowPos = this.f6645aB;
            notificationMessage.inAppType = this.f6706bj;
        } catch (Throwable th) {
            Logger.m18388w("PushEntity", "pushEntry toNotificationMessage error" + th.getMessage());
        }
        return notificationMessage;
    }

    /* renamed from: c */
    public String m18420c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", this.f6643a);
            jSONObject.put("senderId", this.f6696b);
            jSONObject.put("messageId", this.f6711c);
            jSONObject.put("_j_data_", this.f6714f);
            jSONObject.put("notificationId", this.f6712d);
            jSONObject.put("messageType", this.f6713e);
            jSONObject.put("overrideMessageId", this.f6715g);
            jSONObject.put("messageVersion", this.f6717i);
            jSONObject.put("notificationOnly", this.f6718j);
            jSONObject.put("notificationBuilderId", this.f6719k);
            jSONObject.put("notificationType", this.f6720l);
            jSONObject.put(ConnectManager.MESSAGE, this.f6721m);
            jSONObject.put("contentType", this.f6722n);
            jSONObject.put("title", this.f6723o);
            jSONObject.put("extras", this.f6724p);
            jSONObject.put("type", this.f6725q);
            jSONObject.put("isFullScreen", this.f6726r);
            jSONObject.put("notificationRemoveMode", this.f6727s);
            jSONObject.put("notificationTitle", this.f6728t);
            jSONObject.put("notificationAppName", this.f6729u);
            jSONObject.put("notificationContent", this.f6730v);
            jSONObject.put("notificationStyle", this.f6731w);
            jSONObject.put("notificationBigText", this.f6732x);
            jSONObject.put("notificationBigPicPath", this.f6733y);
            jSONObject.put("notificationInbox", this.f6734z);
            jSONObject.put("notificationPriority", this.f6617A);
            jSONObject.put("notificationCategory", this.f6618B);
            jSONObject.put("notificationExtra", this.f6619C);
            jSONObject.put("notificationAlertType", this.f6620D);
            jSONObject.put("notificationChannelId", this.f6621E);
            jSONObject.put("displayForeground", this.f6622F);
            jSONObject.put(SocialConstants.PARAM_SOURCE, this.f6623G);
            jSONObject.put("smallIcon", this.f6624H);
            jSONObject.put("largeIcon", this.f6625I);
            jSONObject.put("deeplink", this.f6626J);
            jSONObject.put("failedAction", this.f6627K);
            jSONObject.put("failedLink", this.f6628L);
            jSONObject.put("targetPkgName", this.f6629M);
            jSONObject.put("deeplinkBuilderId", this.f6631O);
            jSONObject.put("isRichPush", this.f6636T);
            jSONObject.put("showUrl", this.f6637U);
            jSONObject.put("showTitle", this.f6638V);
            jSONObject.put("_webPagePath", this.f6639W);
            jSONObject.put("jumpMode", this.f6640X);
            jSONObject.put("richType", this.f6641Y);
            jSONObject.put("showMode", this.f6642Z);
            jSONObject.put("showResourceList", C1333i.m18575a(this.f6670aa, ","));
            jSONObject.put("fromNum", this.f6671ab);
            jSONObject.put("toNum", this.f6672ac);
            jSONObject.put("platform", (int) this.f6673ad);
            jSONObject.put("badgeAddNum", this.f6674ae);
            jSONObject.put("geofenceid", this.f6675af);
            jSONObject.put("radius", this.f6676ag);
            jSONObject.put("status", this.f6677ah);
            jSONObject.put("repeat", this.f6678ai);
            jSONObject.put("hasShow", this.f6679aj);
            jSONObject.put("expiration", this.f6680ak);
            jSONObject.put("longitude", this.f6681al);
            jSONObject.put("latitude", this.f6682am);
            jSONObject.put("lastGeoStatus", this.f6683an);
            jSONObject.put("developerArg0", this.f6684ao);
            jSONObject.put("sound", this.f6685ap);
            jSONObject.put("showBeginTime", this.f6686aq);
            jSONObject.put("showEndTime", this.f6687ar);
            jSONObject.put("isWmDeepLink", this.f6635S);
            jSONObject.put("wxAppId", this.f6632P);
            jSONObject.put("miniOriginid", this.f6633Q);
            jSONObject.put("miniType", this.f6634R);
            jSONObject.put("inAppMsgContent", this.f6692aw);
            jSONObject.put("inAppIntent", this.f6691av);
            jSONObject.put("inAppMsgTitle", this.f6693ax);
            jSONObject.put("inAppMsgContentBody", this.f6694ay);
            jSONObject.put("inAppMsgType", this.f6695az);
            jSONObject.put("inAppMsgShowType", this.f6644aA);
            jSONObject.put("inAppMsgShowPos", this.f6645aB);
            jSONObject.put("inAppMsgShowAniAction", this.f6646aC);
            jSONObject.put("inAppMsgDismissAniAction", this.f6647aD);
            jSONObject.put("inAppMsgShowBackground", this.f6648aE);
            jSONObject.put("inAppMsgAllowIntercept", this.f6649aF);
            jSONObject.put("inAppMsgFilterMsg", this.f6650aG);
            jSONObject.put("inAppMsgPicPath", this.f6651aH);
            jSONObject.put("inAppMsgCountLmt", this.f6652aI);
            jSONObject.put("inAppMsgGap", this.f6653aJ);
            jSONObject.put("inAppMsgToUser", this.f6654aK);
            jSONObject.put("inAppMsgDelayDisplayTime", this.f6655aL);
            jSONObject.put("inAppMsgReportPageName", this.f6656aM);
            jSONObject.put("inAppUseSysAlert", this.f6657aN);
            jSONObject.put("inAppMsgBackgroundColor", this.f6658aO);
            jSONObject.put("inAppMsgTitleColor", this.f6659aP);
            jSONObject.put("inAppMsgContentColor", this.f6660aQ);
            jSONObject.put("inAppMsgTitleSize", this.f6661aR);
            jSONObject.put("inAppMsgContentSize", this.f6662aS);
            jSONObject.put("inAppMsgCircularSize", this.f6663aT);
            jSONObject.put("inAppMsgShowTime", this.f6664aU);
            jSONObject.put("inAppMsgShowElapseTime", this.f6665aV);
            jSONObject.put("inAppMsgDismissElapseTime", this.f6666aW);
            jSONObject.put("inAppWebPageUrl", this.f6667aX);
            jSONObject.put("inAppProtocolVer", this.f6668aY);
            jSONObject.put("inAppSSPGap", this.f6705bi);
            jSONObject.put("inAppCheckIntent", this.f6669aZ);
            jSONObject.put("inAppTplContent", this.f6697ba);
            jSONObject.put("inAppTplId", this.f6698bb);
            jSONObject.put("inAppTplUrl", this.f6699bc);
            jSONObject.put("inAppMarginY", this.f6700bd);
            jSONObject.put("inAppTplData", this.f6701be);
            jSONObject.put("inAppIntentActions", this.f6702bf);
            jSONObject.put("inAppShowResList", C1333i.m18575a(this.f6703bg, ","));
            jSONObject.put("inAppType", this.f6706bj);
            jSONObject.put("notifyInAppEndTime", this.f6688as);
            jSONObject.put("notifyInAppCacheNumb", this.f6689at);
            jSONObject.put("notifyInAppMsgType", this.f6690au);
            jSONObject.put("inAppPriority", this.f6707bk);
            jSONObject.put("inAppIsDisplayDirect", this.f6708bl);
            jSONObject.put("inAppFixed", this.f6709bm);
            jSONObject.put("inAppBlackConf", this.f6710bn);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String toString() {
        return "PushEntity{appId='" + this.f6643a + "', senderId='" + this.f6696b + "', messageId='" + this.f6711c + "', jData='" + this.f6714f + "', notificationId=" + this.f6712d + ", messageType=" + this.f6713e + ", overrideMessageId='" + this.f6715g + "', originalMessage='" + this.f6716h + "', messageVersion=" + this.f6717i + ", notificationOnly=" + this.f6718j + ", notificationBuilderId=" + this.f6719k + ", notificationType=" + this.f6720l + ", message='" + this.f6721m + "', contentType='" + this.f6722n + "', title='" + this.f6723o + "', extras='" + this.f6724p + "', type=" + this.f6725q + ", isFullScreen=" + this.f6726r + ", notificationRemoveMode=" + this.f6727s + ", notificationTitle='" + this.f6728t + "', notificationAppName='" + this.f6729u + "', notificationContent='" + this.f6730v + "', notificationStyle=" + this.f6731w + ", notificationBigText='" + this.f6732x + "', notificationBigPicPath='" + this.f6733y + "', notificationInbox='" + this.f6734z + "', notificationPriority=" + this.f6617A + ", notificationCategory='" + this.f6618B + "', notificationExtra='" + this.f6619C + "', notificationAlertType=" + this.f6620D + ", notificationChannelId='" + this.f6621E + "', displayForeground='" + this.f6622F + "', source='" + this.f6623G + "', smallIcon='" + this.f6624H + "', largeIcon='" + this.f6625I + "', deeplink='" + this.f6626J + "', failedAction=" + this.f6627K + ", failedLink='" + this.f6628L + "', targetPkgName='" + this.f6629M + "', deeplinkBuilderId=" + this.f6631O + ", isRichPush=" + this.f6636T + ", showUrl='" + this.f6637U + "', showTitle='" + this.f6638V + "', _webPagePath='" + this.f6639W + "', jumpMode=" + this.f6640X + ", richType=" + this.f6641Y + ", showMode=" + this.f6642Z + ", showResourceList=" + this.f6670aa + ", fromNum='" + this.f6671ab + "', toNum='" + this.f6672ac + "', platform=" + ((int) this.f6673ad) + ", badgeAddNum=" + this.f6674ae + ", geofenceid='" + this.f6675af + "', radius=" + this.f6676ag + ", status='" + this.f6677ah + "', repeat=" + this.f6678ai + ", hasShow=" + this.f6679aj + ", expiration=" + this.f6680ak + ", longitude=" + this.f6681al + ", latitude=" + this.f6682am + ", lastGeoStatus='" + this.f6683an + "', developerArg0='" + this.f6684ao + "', sound='" + this.f6685ap + "', showBeginTime='" + this.f6686aq + "', showEndTime='" + this.f6687ar + "', inAppMsgContent='" + this.f6692aw + "', inAppIntent='" + this.f6691av + ", inAppWebPageUrl = '" + this.f6667aX + "', inAppProtocolVer = '" + this.f6668aY + "', inAppSSPGap = '" + this.f6705bi + "', inAppCheckIntent = '" + this.f6669aZ + "', inAppTplContent = '" + this.f6697ba + "', inAppTplId = '" + this.f6698bb + "', inAppTplUrl = '" + this.f6699bc + "', inAppMarginY  = '" + this.f6700bd + "', inAppTplData = '" + this.f6701be + "', inAppIntentActions = '" + this.f6702bf + "', inAppType= '" + this.f6706bj + "', notifyInAppEndTime= '" + this.f6688as + "', notifyInAppEndTime= '" + this.f6689at + "', notifyInAppMsgType= '" + this.f6690au + "', inAppPriority= '" + this.f6707bk + "', inAppIsDisplayDirect= '" + this.f6708bl + "', inAppFixed= '" + this.f6709bm + "', inAppBlackConf= '" + this.f6710bn + "'}";
    }
}
