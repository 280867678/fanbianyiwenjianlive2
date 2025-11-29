package tencent.p195fg;

import android.util.Base64;
import android.util.Log;
import com.apk.secury.EncryUtils;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import java.util.Map;
import java.util.TreeMap;
import tencent.p127dc.C1541m;
import tencent.p468oa.C4098j;
import tencent.p583s1.outline;
import tencent.p704vt.ByteString;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.fg.c */
/* loaded from: classes.dex */
public class KHUtil {

    /* renamed from: a */
    public static final String f9281a = "c";

    /* renamed from: b */
    public static C4098j f9282b = new C4098j();

    /* renamed from: a */
    public static KHCommonRequest m8565a(Map<String, Object> map) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("client", "1");
        treeMap.put("matchId", C1541m.f7648h);
        if (map != null) {
            treeMap.putAll(map);
        }
        try {
            String h = f9282b.m5363h(treeMap);
            Log.d(f9281a, h);
            return new KHCommonRequest(Base64.encodeToString(KHApiDecrypt.m8568b(h.getBytes("UTF-8"), "sAXG875KLDdx2Adx".getBytes("UTF-8"), 1), 2), Base64.encodeToString(EncryUtils.getMediaStatus((byte[]) ByteString.m2109f("6538616330663831333162306136666330663466663438386661316334373731").data.clone()), 0));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static Map<String, String> m8564b() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("appVersion", C1541m.f7647g);
        treeMap.put("client", "1");
        treeMap.put("tenant", "01");
        treeMap.put("matchid", C1541m.f7648h);
        treeMap.put("user-agent", "Mozilla/5.0 (Linux; U; Android 8.1.0; zh-cn; Pixel XL Build/OPM4.171019.021.P1) AppleWebKit/534.30 (KHTML, like Gecko) Version/4.0 Mobile Safari/534.30");
        return treeMap;
    }

    /* renamed from: c */
    public static Map<String, String> m8563c() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("Authorization", C1541m.f7649i);
        treeMap.put("token", "Bearer_" + C1541m.f7649i);
        treeMap.putAll(m8564b());
        return treeMap;
    }

    /* renamed from: d */
    public static String m8562d(String str) {
        String str2;
        try {
            int parseInt = Integer.parseInt(str) / IjkMediaCodecInfo.RANK_MAX;
            str2 = "" + (parseInt / 10.0d);
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "小于 1 ";
        }
        return outline.m3662D(str2, "万人观看");
    }
}
