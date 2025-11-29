package cn.jiguang.p090aw;

import android.content.Context;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0982a;
import cn.jiguang.p136z.C1290a;
import cn.jiguang.p136z.C1295c;
import cn.jiguang.p136z.C1298f;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aw.b */
/* loaded from: classes.dex */
public class C0987b {

    /* renamed from: a */
    public static String f5437a = "";

    /* renamed from: b */
    private static final String f5438b = C1290a.m18826b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 106, 124, 100, 67, 69, 107, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 86, 43, 39, 119, 97, 64, 65, 110, 105, 125, 116, 31, 83, 109, 105, 98, 100, 67});

    /* renamed from: a */
    private static long m20635a(long j) {
        Date date = new Date();
        Date date2 = new Date(j);
        date.setHours(date2.getHours());
        date.setMinutes(date2.getMinutes());
        date.setSeconds(date2.getSeconds());
        return (date.getTime() / 1000) * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3 A[Catch: JSONException -> 0x0346, TryCatch #0 {JSONException -> 0x0346, blocks: (B:5:0x000c, B:8:0x0016, B:10:0x0024, B:12:0x0032, B:13:0x003b, B:15:0x0045, B:16:0x0048, B:18:0x0052, B:19:0x0055, B:21:0x005f, B:22:0x0067, B:24:0x0071, B:25:0x0074, B:27:0x007e, B:28:0x0081, B:30:0x008b, B:33:0x0093, B:37:0x009b, B:38:0x009e, B:39:0x00ba, B:41:0x00c2, B:43:0x00c7, B:46:0x00cd, B:50:0x00d8, B:52:0x00f3, B:53:0x00fc, B:55:0x0102, B:65:0x0130, B:69:0x0156, B:70:0x015a, B:71:0x015d, B:73:0x0168, B:74:0x016b, B:75:0x01d4, B:76:0x01e0, B:78:0x01e6, B:79:0x01e9, B:81:0x021c, B:82:0x022c, B:84:0x0232, B:86:0x025d, B:88:0x027a, B:89:0x027c, B:91:0x028a, B:92:0x029c, B:93:0x029f, B:94:0x02a2, B:95:0x02aa, B:97:0x02b0, B:98:0x02c3, B:100:0x02c9, B:101:0x02d5, B:102:0x02d7, B:106:0x02ea, B:110:0x02ff, B:113:0x0311, B:117:0x0330, B:120:0x033b), top: B:124:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168 A[Catch: JSONException -> 0x0346, TryCatch #0 {JSONException -> 0x0346, blocks: (B:5:0x000c, B:8:0x0016, B:10:0x0024, B:12:0x0032, B:13:0x003b, B:15:0x0045, B:16:0x0048, B:18:0x0052, B:19:0x0055, B:21:0x005f, B:22:0x0067, B:24:0x0071, B:25:0x0074, B:27:0x007e, B:28:0x0081, B:30:0x008b, B:33:0x0093, B:37:0x009b, B:38:0x009e, B:39:0x00ba, B:41:0x00c2, B:43:0x00c7, B:46:0x00cd, B:50:0x00d8, B:52:0x00f3, B:53:0x00fc, B:55:0x0102, B:65:0x0130, B:69:0x0156, B:70:0x015a, B:71:0x015d, B:73:0x0168, B:74:0x016b, B:75:0x01d4, B:76:0x01e0, B:78:0x01e6, B:79:0x01e9, B:81:0x021c, B:82:0x022c, B:84:0x0232, B:86:0x025d, B:88:0x027a, B:89:0x027c, B:91:0x028a, B:92:0x029c, B:93:0x029f, B:94:0x02a2, B:95:0x02aa, B:97:0x02b0, B:98:0x02c3, B:100:0x02c9, B:101:0x02d5, B:102:0x02d7, B:106:0x02ea, B:110:0x02ff, B:113:0x0311, B:117:0x0330, B:120:0x033b), top: B:124:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021c A[Catch: JSONException -> 0x0346, TryCatch #0 {JSONException -> 0x0346, blocks: (B:5:0x000c, B:8:0x0016, B:10:0x0024, B:12:0x0032, B:13:0x003b, B:15:0x0045, B:16:0x0048, B:18:0x0052, B:19:0x0055, B:21:0x005f, B:22:0x0067, B:24:0x0071, B:25:0x0074, B:27:0x007e, B:28:0x0081, B:30:0x008b, B:33:0x0093, B:37:0x009b, B:38:0x009e, B:39:0x00ba, B:41:0x00c2, B:43:0x00c7, B:46:0x00cd, B:50:0x00d8, B:52:0x00f3, B:53:0x00fc, B:55:0x0102, B:65:0x0130, B:69:0x0156, B:70:0x015a, B:71:0x015d, B:73:0x0168, B:74:0x016b, B:75:0x01d4, B:76:0x01e0, B:78:0x01e6, B:79:0x01e9, B:81:0x021c, B:82:0x022c, B:84:0x0232, B:86:0x025d, B:88:0x027a, B:89:0x027c, B:91:0x028a, B:92:0x029c, B:93:0x029f, B:94:0x02a2, B:95:0x02aa, B:97:0x02b0, B:98:0x02c3, B:100:0x02c9, B:101:0x02d5, B:102:0x02d7, B:106:0x02ea, B:110:0x02ff, B:113:0x0311, B:117:0x0330, B:120:0x033b), top: B:124:0x000c }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static cn.jiguang.p089av.C0982a m20632a(android.content.Context r21, org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p090aw.C0987b.m20632a(android.content.Context, org.json.JSONObject):cn.jiguang.av.a");
    }

    /* renamed from: a */
    private static String m20630a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                int i = b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Throwable th) {
            C0972a.m20675e("JWakeConfigHelper", "get md5 throwable:" + th.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    private static List<String> m20631a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            arrayList.add(optJSONArray.get(i).toString());
        }
        return arrayList;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:45:0x00d4
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static org.json.JSONObject m20634a(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 1404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p090aw.C0987b.m20634a(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    public static void m20633a(Context context, String str) {
        if (str != null) {
            C0972a.m20678b("JWakeConfigHelper", "write wakeConfigJson:" + str);
            C1295c.m18814a(context, "bwc.catch", str);
        }
    }

    /* renamed from: b */
    public static C0982a m20629b(Context context) {
        C0982a aVar = null;
        try {
            String c = C1295c.m18807c(context, "bwc.catch");
            if (c != null) {
                aVar = m20632a(context, new JSONObject(C1298f.m18797b(c)));
            }
        } catch (Throwable th) {
            C0972a.m20675e("JWakeConfigHelper", "read config json from cache failed !! error:" + th);
        }
        return aVar == null ? new C0982a() : aVar;
    }
}
