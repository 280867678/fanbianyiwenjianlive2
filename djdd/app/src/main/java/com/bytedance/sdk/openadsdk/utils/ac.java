package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: SlotUtils.java */
/* loaded from: classes.dex */
public class ac {
    public static AdSlot a(String str) {
        try {
            return a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ًًٌََََُِّّْْٖٖٖٟٖٖٜٔٙٓٔٝٝٝٛٙٝٓٚٗٝٙٝٞٙٝٞ  reason: not valid java name and contains not printable characters */
    private static String m2411(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31034));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47069));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45184));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍَُُُِِّّّْٟٟٖٜٖٕٟٟٔٝٛٝٞٛٞ٘ٚٙٛٓٚٓٓٙٛٔٗ  reason: not valid java name and contains not printable characters */
    private static int m2412(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 238746801;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static AdSlot a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AdSlot.Builder builder = new AdSlot.Builder();
        try {
            int i2 = jSONObject.getInt(m2411("祍랴냤ﾋ祒").intern());
            int i3 = jSONObject.getInt(m2411("祒랸냩ﾘ祒랩").intern());
            builder.setAdCount(jSONObject.getInt(m2411("祛랹냃ﾐ祏랳냴").intern()));
            builder.setCodeId(jSONObject.getString(m2411("祙랲냤ﾚ祳랹").intern()));
            builder.setImageAcceptedSize(i2, i3);
            builder.setMediaExtra(jSONObject.getString(m2411("祟랥냴ﾍ祛").intern()));
            builder.setNativeAdType(jSONObject.getInt(m2411("祛랹냔ﾆ祊랸").intern()));
            builder.setOrientation(jSONObject.getInt(m2411("祕랯냩ﾚ祔랩냡ﾋ祓랲냮").intern()));
            builder.setRewardAmount(jSONObject.getInt(m2411("祈랸냷ﾞ祈랹냁ﾒ祕램냮ﾋ").intern()));
            builder.setRewardName(jSONObject.getString(m2411("祈랸냷ﾞ祈랹냎ﾞ祗랸").intern()));
            builder.setSupportDeepLink(jSONObject.getBoolean(m2411("祉램냰ﾏ祕랯냴ﾻ祟랸냰ﾳ祓랳냫").intern()));
            builder.setUserID(jSONObject.getString(m2411("祏랮냥ﾍ祳랹").intern()));
        } catch (Exception unused) {
        }
        return builder.build();
    }

    public static String a(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m2411("祛랹냃ﾐ祏랳냴").intern(), adSlot.getAdCount());
            jSONObject.put(m2411("祙랲냤ﾚ祳랹").intern(), adSlot.getCodeId());
            jSONObject.put(m2411("祍랴냤ﾋ祒").intern(), adSlot.getImgAcceptedWidth());
            jSONObject.put(m2411("祒랸냩ﾘ祒랩").intern(), adSlot.getImgAcceptedHeight());
            jSONObject.put(m2411("祟랥냴ﾍ祛").intern(), adSlot.getMediaExtra());
            jSONObject.put(m2411("祛랹냔ﾆ祊랸").intern(), adSlot.getNativeAdType());
            jSONObject.put(m2411("祕랯냩ﾚ祔랩냡ﾋ祓랲냮").intern(), adSlot.getOrientation());
            jSONObject.put(m2411("祈랸냷ﾞ祈랹냁ﾒ祕램냮ﾋ").intern(), adSlot.getRewardAmount());
            jSONObject.put(m2411("祈랸냷ﾞ祈랹냎ﾞ祗랸").intern(), adSlot.getRewardName());
            jSONObject.put(m2411("祉램냰ﾏ祕랯냴ﾻ祟랸냰ﾳ祓랳냫").intern(), adSlot.isSupportDeepLink());
            jSONObject.put(m2411("祏랮냥ﾍ祳랹").intern(), adSlot.getUserID());
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }
}
