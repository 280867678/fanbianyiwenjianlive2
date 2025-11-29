package com.duoduo.util;

import android.app.Activity;
import android.content.Context;
import com.duoduo.data.model.q;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UMengUtil.java */
/* loaded from: classes.dex */
public class o0 {
    public static final String ACTION_CHANGESKIN = "换肤";
    public static final String ACTION_CLEAR_CACHE = "清除缓存";
    public static final String ACTION_COMMENT = "评论";
    public static final String ACTION_DOWN = "下载";
    public static final String ACTION_FAV = "收藏";
    public static final String ACTION_MVDOWNLOAD = "MV下载";
    public static final String ACTION_MVPLAY = "MV播放";
    public static final String ACTION_NOW_PLAYING = "正在播放页";
    public static final String ACTION_PLAY = "播放";
    public static final String ACTION_RELAMVPLAY = "相关MV播放";
    public static final String ACTION_SEARCH_HOT = "热词搜索";
    public static final String ACTION_SEARCH_INPUT = "输入搜索";
    public static final String ACTION_SETRING = "设置铃声";
    public static final String ACTION_SHARE = "分享";
    public static final String ACTION_SONG_DETAIL = "歌曲详情页";
    public static final String ACTION_VIDEO_FAV = "双击666";
    public static final String ACTION_VIDEO_PLAY = "播放短视频";
    public static final String EVENT_ACTION = "UserAction";
    public static final String EVENT_BUY_VIP_ALI_RESULT = "VipAlipayResult";
    public static final String EVENT_BUY_VIP_INFO = "buy_vip_info";
    public static final String EVENT_BUY_VIP_RESULT = "buy_vip_result";
    public static final String EVENT_BUY_VIP_WX_RESULT = "VipWeixinResult";
    public static final String EVENT_CHANGESKIN = "ChangeSkin";
    public static final String EVENT_CLEAR_CACHE = "CleanCache";
    public static final String EVENT_COMMENT = "Comment";
    public static final String EVENT_DLCNT = "DownloadCnt";
    public static final String EVENT_DLSRC = "DownloadSrc2";
    public static final String EVENT_ENTRY_VIP_SRC = "OpenBuyVipPage";
    public static final String EVENT_FAVSRC = "FavSrc2";
    public static final String EVENT_LUNCHSKIN = "LunchSkin";
    public static final String EVENT_MVPLAY = "MVPlay";
    public static final String EVENT_PLAY = "Play2";
    public static final String EVENT_PLAYCNT = "PlayCnt";
    public static final String EVENT_PLAYSRC = "PlaySrc3";
    public static final String EVENT_SCANRESULT = "ScanLocalRst";
    public static final String EVENT_SHARESRC = "ShareSrc2";
    public static final String EVENT_SIGN_WX_RESULT = "sign_wx_result";
    public static final String EVENT_SONG_LIST = "SongList";
    public static final String EVENT_VIDEO_FAVSRC = "SVFavSrc2";
    public static final String EVENT_VIDEO_PLAY = "VideoPlay";
    public static final String FIRST_EVENT_PLAYSRC = "FirstPlaySrc2";

    /* renamed from: a  reason: collision with root package name */
    private static final String f4920a = "UMENG";

    /* renamed from: b  reason: collision with root package name */
    private static Context f4921b;

    public static void a(String str, String str2) {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ue918誺").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("ﳔ誺").intern(), str);
        hashMap.put(m4013("\uf4a9涂").intern(), str2);
        MobclickAgent.onEvent(f4921b, m4013("訹\u0a76絡ﾑ訝\u0a7b絓ﾔ訓ੰ").intern(), hashMap);
    }

    public static void b(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("訉੬絣").intern(), str);
        hashMap.put(m4013("訜੬絯ﾒ").intern(), str2);
        hashMap.put(m4013("計\u0a7b絳ﾊ訖੪").intern(), str3);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("訝੬絯ﾊ訊").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("訨\u0a7b絷ﾞ計\u0a7a絁ﾛ証੬絯ﾒ訾ੱ絷ﾑ訖ੱ絡ﾛ").intern(), hashMap);
    }

    public static void c(String str, String str2, String str3) {
        e(0, str, str2, str3);
    }

    public static void d(int i2, String str, String str2, String str3) {
        p0.a(m4013("訉੨絟ﾙ訛੨").intern(), i2, str, str2, str3);
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ud9b6寥紶\uffc9詌").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\ued1f撎").intern(), str3);
        hashMap.put(m4013("\ud87c夤").intern(), str);
        hashMap.put(m4013("\uf601嶕").intern(), str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("\uf4be帖").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("訩ੈ絆ﾞ訌੍絲ﾜ詈").intern(), hashMap);
        a.c(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("\ud9b1糁ᠶ稰쓱䓨舚").intern() + str + intern + str2 + intern + str3);
    }

    public static void e(int i2, String str, String str2, String str3) {
        d.e.b.a.CUR_SRC = str;
        d.e.b.a.CUR_SONG_TYPE = str2;
        d.e.b.a.CUR_SONG_SUBTYPE = str3;
        d.e.b.a.CUR_SONG_LIST_ID = i2;
    }

    /* renamed from: ًٌٌٌٌَُِِِِِّّّْْٟٖٕٖٕٖٜٜٜٛٚ٘ٔٛٞٗٚٔٓٚٓٗٓ  reason: not valid java name and contains not printable characters */
    private static String m4013(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35450));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2590));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32000));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍََُُُُِِّْٟٖٖٖٟٟٖٞٝٛٛٛٙٝٛٞٝٙٓٗٓٞٔٞ  reason: not valid java name and contains not printable characters */
    private static int m4014(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1804329973;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void c(int i2, String str, String str2, String str3) {
        p0.a(m4013("訉\u0a76絡ﾍ訟").intern(), i2, str, str2, str3);
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ud87c䒵").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\ued1f撎").intern(), str3);
        hashMap.put(m4013("\ud87c夤").intern(), str);
        hashMap.put(m4013("\uf601嶕").intern(), str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("\uf4be帖").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("訩\u0a76絡ﾍ訟੍絲ﾜ詈").intern(), hashMap);
        a.c(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("\ud9b1糁⼆녔쓱䓨舚").intern() + str + intern + str2 + intern + str3);
    }

    public static void e(String str) {
        a.d(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("訯\u0a53絥ﾑ訝ਾ絅ﾉ訟ੰ絴ￅ詚").intern() + str);
        MobclickAgent.onEvent(f4921b, str);
    }

    public static void a(int i2, int i3) {
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("訾\u0a54").intern(), "" + ((i2 + 9) / 10));
        hashMap.put(m4013("訷੫絳ﾖ訙").intern(), "" + ((i3 + 9) / 10));
        StringBuilder sb = new StringBuilder();
        sb.append("");
        int i4 = i3 + i2;
        sb.append((i4 + 9) / 10);
        hashMap.put(m4013("訮ੱ絴ﾞ訖").intern(), sb.toString());
        MobclickAgent.onEventValue(f4921b, m4013("訩\u0a7d絡ﾑ訶ੱ絣ﾞ訖ੌ絳ﾋ").intern(), hashMap, i4);
    }

    public static void b(int i2, String str, String str2, String str3) {
        p0.a(m4013("訜\u0a7f絶").intern(), i2, str, str2, str3);
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\uef4c近").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\ued1f撎").intern(), str3);
        hashMap.put(m4013("\ud87c夤").intern(), str);
        hashMap.put(m4013("\uf601嶕").intern(), str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("\uf4be帖").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("証\u0a7f絶ﾬ計\u0a7d紲").intern(), hashMap);
        a.c(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("\ud9b1糁ᠶ稰쓱䓨舚").intern() + str + intern + str2 + intern + str3);
    }

    public static void d(String str) {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ueed7漠૭瘹ያ").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("訨\u0a7b絳ﾊ訖੪").intern(), str);
        MobclickAgent.onEvent(f4921b, m4013("訬\u0a77絤ﾚ訕\u0a4e絬ﾞ訃").intern(), hashMap);
    }

    public static void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("ﳔ誺").intern(), str);
        MobclickAgent.onEvent(f4921b, m4013("訶੫絮ﾜ訒੍絫ﾖ訔").intern(), hashMap);
    }

    public static void c() {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("Ǆ異\ue9c3꜏").intern());
    }

    public static void c(String str) {
        MobclickAgent.onPageStart(str);
    }

    public static void c(String str, String str2) {
        Context context = f4921b;
        MobclickAgent.reportError(context, str + m4013("詀").intern() + str2);
    }

    public static void a(int i2, int i3, String str, String str2, String str3) {
        if (!d.e.b.a.SET_PLAY_LOG_SENT.contains(Integer.valueOf(i3))) {
            d.e.b.a.SET_PLAY_LOG_SENT.add(Integer.valueOf(i3));
            if (String.valueOf(q.c.Songlist).equals(str3)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m4013("訶\u0a77絳ﾋ訳\u0a7a").intern(), i2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                p0.a(m4013("訊ੲ絡ﾆ").intern(), i3, str, str2, str3, jSONObject.toString());
            } else {
                p0.a(m4013("訊ੲ絡ﾆ").intern(), i3, str, str2, str3);
            }
            boolean z = d.e.b.a.IsFirstPlay;
            String intern = m4013("\uf4be帖").intern();
            String intern2 = m4013("\uf601嶕").intern();
            String intern3 = m4013("\ud87c夤").intern();
            String intern4 = m4013("\ued1f撎").intern();
            String intern5 = m4013("訥").intern();
            if (z) {
                HashMap hashMap = new HashMap();
                hashMap.put(intern4, str3);
                hashMap.put(intern3, str);
                hashMap.put(intern2, str2);
                hashMap.put(intern, str + intern5 + str2 + intern5 + str3);
                MobclickAgent.onEvent(f4921b, m4013("証\u0a77絲ﾌ討\u0a4e絬ﾞ訃੍絲ﾜ詈").intern(), hashMap);
                d.e.b.a.IsFirstPlay = false;
            }
            d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ueed7漠").intern());
            HashMap hashMap2 = new HashMap();
            hashMap2.put(intern4, str3);
            hashMap2.put(intern3, str);
            hashMap2.put(intern2, str2);
            hashMap2.put(intern, str + intern5 + str2 + intern5 + str3);
            MobclickAgent.onEvent(f4921b, m4013("訪ੲ絡ﾆ訩੬絣ￌ").intern(), hashMap2);
            a.c(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("\ud9b1糁\u19ad髁쓱䓨舚").intern() + str + intern5 + str2 + intern5 + str3);
        }
    }

    public static void d(String str, String str2) {
        a.b(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("訯\u0a53絥ﾑ訝ਾ絅ﾉ訟ੰ絴ￅ詚").intern() + str + m4013("詚ਲ਼素").intern() + str2);
        MobclickAgent.onEvent(f4921b, str, str2);
    }

    public static void b(String str, String str2) {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("ƾ膤").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\uf8cc樟").intern(), str2);
        hashMap.put(m4013("\ue11f邺").intern(), str);
        MobclickAgent.onEvent(f4921b, m4013("訹ੱ絭ﾒ訟ੰ絴").intern(), hashMap);
    }

    public static void b() {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ue136泬\uf6e6鼺ሏ").intern());
    }

    public static void b(Activity activity) {
        MobclickAgent.onResume(activity);
    }

    public static void b(String str) {
        MobclickAgent.onPageEnd(str);
    }

    public static void a(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("訉੬絣").intern(), str);
        hashMap.put(m4013("訜੬絯ﾒ").intern(), str2);
        hashMap.put(m4013("計\u0a7b絳ﾊ訖੪").intern(), str3);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("訝੬絯ﾊ訊").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("訨\u0a7b絷ﾞ計\u0a7a絁ﾛ").intern(), hashMap);
    }

    public static void a(int i2, String str, String str2, String str3) {
        p0.a(m4013("訞ੱ絷ﾑ訖ੱ絡ﾛ").intern(), i2, str, str2, str3);
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("쑱蕣").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\ued1f撎").intern(), str3);
        hashMap.put(m4013("\ud87c夤").intern(), str);
        hashMap.put(m4013("\uf601嶕").intern(), str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String intern = m4013("訥").intern();
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        sb.append(str3);
        hashMap.put(m4013("\uf4be帖").intern(), sb.toString());
        MobclickAgent.onEvent(f4921b, m4013("訾ੱ絷ﾑ訖ੱ絡ﾛ訩੬絣ￍ").intern(), hashMap);
        MobclickAgent.onEventValue(f4921b, m4013("訾ੱ絷ﾑ訖ੱ絡ﾛ訹ੰ絴").intern(), hashMap, 1);
        a.c(m4013("訯\u0a53絅ﾱ訽").intern(), m4013("\ud9b1糁㌋炂쓱䓨舚").intern() + str + intern + str2 + intern + str3);
    }

    public static void a(String str, String str2, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("訲ੱ絳ﾋ").intern(), str);
        hashMap.put(m4013("訨\u0a7b絳ﾊ訖੪").intern(), str2);
        MobclickAgent.onEventValue(f4921b, m4013("訩ੈ絩ﾛ訟ੱ結ﾓ訛੧絔ﾖ託\u0a7b").intern(), hashMap, i2);
    }

    public static void a(long j2) {
        d(m4013("訯੭絥ﾍ註\u0a7d絴ﾖ訕ੰ").intern(), m4013("\ue47f鱺ȓ꒧").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m4013("\ued1f撎").intern(), m4013("Ǆ異").intern());
        MobclickAgent.onEventValue(f4921b, m4013("訹ੲ絥ﾞ訔\u0a5d絡ﾜ訒\u0a7b").intern(), hashMap, (int) j2);
    }

    public static void a(Context context) {
        f4921b = context;
        UMConfigure.init(f4921b, 1, "");
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
    }

    public static void a() {
        MobclickAgent.onKillProcess(f4921b);
    }

    public static void a(Activity activity) {
        MobclickAgent.onPause(activity);
    }

    public static void a(Throwable th) {
        MobclickAgent.reportError(f4921b, th);
    }
}
