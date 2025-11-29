package com.ali.auth.third.ut;

import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.service.UserTrackerService;
import com.pgl.sys.ces.out.ISdkLite;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import java.util.HashMap;
import java.util.Map;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    	at jadx.core.utils.BlockUtils.isAllBlocksEmpty(BlockUtils.java:931)
    	at jadx.core.dex.visitors.ExtractFieldInit.getConstructorsList(ExtractFieldInit.java:367)
    	at jadx.core.dex.visitors.ExtractFieldInit.moveCommonFieldsInit(ExtractFieldInit.java:119)
    	at jadx.core.dex.visitors.ExtractFieldInit.visit(ExtractFieldInit.java:49)
    */
/* loaded from: classes.dex */
public class UserTrackerImpl implements UserTrackerService {
    private void a() {
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(m503("虡\ue41a暇ￏ虨").intern());
        HashMap hashMap = new HashMap();
        hashMap.put(m503("蘴\ue445曓ﾚ蘵").intern(), m503("蘸\ue45f曃ﾗ").intern());
        hashMap.put(m503("蘯\ue44f曅ﾌ蘰\ue445曙").intern(), ConfigManager.SDK_VERSION.toString());
        uTCustomHitBuilder.setProperties(hashMap);
        UTAnalytics.getInstance().getTracker(m503("虫\ue41f").intern()).send(uTCustomHitBuilder.build());
    }

    private static Map<String, String> b() {
        return new HashMap();
    }

    /* renamed from: ًًًًًٌٌٌٌٍّّْٜٜٜٟٖٖٕٟٟ٘ٙٞٚٗٗٝٔٛٛ٘ٔٚٛٚٝٝٝ  reason: not valid java name and contains not printable characters */
    private static int m502(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1751911079;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌَُُِّّّّّّّْٜٟٟٜٕٞٝٙ٘ٞٞٞٞٙٗٓٓٚٛ٘  reason: not valid java name and contains not printable characters */
    private static String m503(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34393));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58410));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26295));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.core.service.UserTrackerService
    public void send(String str, Map<String, String> map) {
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        Map<String, String> b2 = b();
        if (map != null) {
            b2.putAll(map);
        }
        uTCustomHitBuilder.setProperties(b2);
        UTAnalytics.getInstance().getTracker(m503("蘶\ue444曒ﾌ蘽\ue441").intern()).send(uTCustomHitBuilder.build());
    }
}
