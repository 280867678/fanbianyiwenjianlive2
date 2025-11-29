package cn.jiguang.p084aq;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p136z.C1290a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.p416ut.device.AidConstants;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aq.d */
/* loaded from: classes.dex */
public class C0962d {

    /* renamed from: a */
    public static String f5350a = "";

    /* renamed from: b */
    private static C0962d f5351b;

    /* renamed from: d */
    private static final String f5352d = C1290a.m18826b(new byte[]{113, 124, 98, 97, 67, 26, 54, 39, 112, 114, 81, 80, 112, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 76, 123, 123, 57, 103, 1, 15, 120, 120, 102, 118, 71, 67, 54, 123, 98, 112, 68, 85, 106});

    /* renamed from: c */
    private Context f5353c;

    /* renamed from: a */
    public static C0962d m20715a() {
        if (f5351b == null) {
            synchronized (C0962d.class) {
                if (f5351b == null) {
                    f5351b = new C0962d();
                }
            }
        }
        return f5351b;
    }

    /* renamed from: a */
    public static void m20713a(Context context, String str) {
        try {
            C0972a.m20678b("JLocationHelper", "parseConfig:" + str);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) == 0) {
                C0961c.f5344j = jSONObject.optString("pkgList", "");
                C0961c.f5345k = jSONObject.optString("servList", "");
                String optString = jSONObject.optString("enable", "0,0,0");
                if (!TextUtils.isEmpty(optString)) {
                    String[] split = optString.split(",");
                    if (split.length >= 3) {
                        C0961c.f5336b = split[0].equals("1");
                        C0961c.f5335a = split[1].equals("1");
                        C0961c.f5337c = split[2].equals("1");
                    }
                }
                C0961c.f5346l = jSONObject.optInt("r_interval", 3600);
                C1229b.m19180c(context, "JLocationv2", C0961c.f5346l * AidConstants.EVENT_REQUEST_STARTED);
                String optString2 = jSONObject.optString("b_interval", "800,800,800");
                if (!TextUtils.isEmpty(optString2)) {
                    String[] split2 = optString2.split(",");
                    if (split2.length >= 3) {
                        C0961c.f5339e = Integer.parseInt(split2[0]);
                        C0961c.f5338d = Integer.parseInt(split2[1]);
                        C0961c.f5340f = Integer.parseInt(split2[2]);
                        C1229b.m19187b(context, "JLocationv2_g", C0961c.f5339e * AidConstants.EVENT_REQUEST_STARTED);
                        C1229b.m19187b(context, "JLocationv2_w", C0961c.f5338d * AidConstants.EVENT_REQUEST_STARTED);
                        C1229b.m19187b(context, "JLocationv2_c", C0961c.f5340f * AidConstants.EVENT_REQUEST_STARTED);
                    }
                }
                C0961c.f5342h = jSONObject.optInt("wi_level", -90);
                C0961c.f5341g = jSONObject.optInt("wi_count", 20);
                C0961c.f5343i = jSONObject.optInt("wi_percent", 30);
                C0961c.f5347m = jSONObject.optInt("g_interval", GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN);
                C0961c.f5348n = jSONObject.optInt("g_distance", GLMapStaticValue.ANIMATION_MOVE_TIME);
                return;
            }
            C1229b.m19187b(context, "JLocationv2_g", C0961c.f5339e * AidConstants.EVENT_REQUEST_STARTED);
            C1229b.m19187b(context, "JLocationv2_w", C0961c.f5338d * AidConstants.EVENT_REQUEST_STARTED);
            C1229b.m19187b(context, "JLocationv2_c", C0961c.f5340f * AidConstants.EVENT_REQUEST_STARTED);
            C1229b.m19180c(context, "JLocationHelper", C0961c.f5346l * AidConstants.EVENT_REQUEST_STARTED);
        } catch (Throwable th) {
            C0972a.m20675e("JLocationHelper", "parseConfig error:" + th);
            C1229b.m19187b(context, "JLocationv2_g", (long) (C0961c.f5339e * AidConstants.EVENT_REQUEST_STARTED));
            C1229b.m19187b(context, "JLocationv2_w", (long) (C0961c.f5338d * AidConstants.EVENT_REQUEST_STARTED));
            C1229b.m19187b(context, "JLocationv2_c", (long) (C0961c.f5340f * AidConstants.EVENT_REQUEST_STARTED));
            C1229b.m19180c(context, "JLocationHelper", C0961c.f5346l * AidConstants.EVENT_REQUEST_STARTED);
        }
    }

    /* renamed from: a */
    public void m20714a(Context context) {
        this.f5353c = JCoreManager.getAppContext(context);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:61:0x025b
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public java.lang.String m20711b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p084aq.C0962d.m20711b(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    public boolean m20712b() {
        String[] split;
        try {
            for (String str : C0961c.f5344j.split(",")) {
                if (C1180a.m19477h(this.f5353c, str)) {
                    C0972a.m20678b("JLocationHelper", "checkSafeStatus pkgName = " + str);
                    return false;
                }
            }
            if (!C1199a.m19304a().m19303a(1100)) {
                return true;
            }
            String[] split2 = C0961c.f5345k.split(",");
            for (PackageInfo packageInfo : this.f5353c.getPackageManager().getInstalledPackages(4)) {
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                if (serviceInfoArr != null && serviceInfoArr.length > 0) {
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        for (String str2 : split2) {
                            if (str2.equals(serviceInfo.name)) {
                                return false;
                            }
                        }
                    }
                    continue;
                }
            }
            return true;
        } catch (Throwable th) {
            C0972a.m20675e("JLocationHelper", "checkSafeStatus error:" + th);
            return false;
        }
    }
}
