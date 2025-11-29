package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RewardAdVideoListenerManagerImpl.java */
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, RemoteCallbackList<IRewardAdInteractionListener>> f3383a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    private static volatile f f3384b;

    public static f a() {
        if (f3384b == null) {
            synchronized (f.class) {
                if (f3384b == null) {
                    f3384b = new f();
                }
            }
        }
        return f3384b;
    }

    /* renamed from: ًًًًًٌٍُُُُِّّّّْْٕٜٟٖٗٛٞٙٙٚٔٓٗٞ٘ٝ٘ٚٓٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m2315(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30300));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3849));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23384));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍُُُُُِِِّّْٟٜٜٜٜٖٝٛٚٛٔٙٝٛٝٗٓٗٗٞٙ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m2316(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2066940149;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeRewardVideoCallback(String str, String str2, boolean z, int i2, String str3) throws RemoteException {
        a(str, str2, z, i2, str3);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iRewardAdInteractionListener);
        f3383a.put(str, remoteCallbackList);
    }

    private synchronized void a(String str, String str2, boolean z, int i2, String str3) {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList;
        try {
            if (f3383a != null) {
                if (m2315("瘮ཬ嬻ﾆ瘿ཥ嬽ﾭ瘹ེ").intern().equals(str2)) {
                    remoteCallbackList = f3383a.remove(str);
                } else {
                    remoteCallbackList = f3383a.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i3 = 0; i3 < beginBroadcast; i3++) {
                        IRewardAdInteractionListener broadcastItem = remoteCallbackList.getBroadcastItem(i3);
                        if (broadcastItem != null) {
                            if (m2315("瘳ཧ嬙ﾛ瘏ཡ嬷ﾈ").intern().equals(str2)) {
                                broadcastItem.onAdShow();
                            } else if (m2315("瘳ཧ嬙ﾛ瘟ཥ嬷ﾌ瘹").intern().equals(str2)) {
                                broadcastItem.onAdClose();
                            } else if (m2315("瘳ཧ嬎ﾖ瘸ཬ嬷ﾼ瘳ཤ嬨ﾓ瘹ཽ嬽").intern().equals(str2)) {
                                broadcastItem.onVideoComplete();
                            } else if (m2315("瘳ཧ嬎ﾖ瘸ཬ嬷ﾺ瘮ཻ嬷ﾍ").intern().equals(str2)) {
                                broadcastItem.onVideoError();
                            } else if (m2315("瘳ཧ嬙ﾛ瘊འ嬼ﾚ瘳ཋ嬹ﾍ瘟ཥ嬱ﾜ瘷").intern().equals(str2)) {
                                broadcastItem.onAdVideoBarClick();
                            } else if (m2315("瘳ཧ嬊ﾚ瘫ཨ嬪ﾛ瘊ཬ嬪ﾖ瘺\u0f70").intern().equals(str2)) {
                                broadcastItem.onRewardVerify(z, i2, str3);
                            } else if (m2315("瘳ཧ嬋ﾔ瘵ཹ嬨ﾚ瘸ཟ嬱ﾛ瘹ས").intern().equals(str2)) {
                                broadcastItem.onSkippedVideo();
                            } else if (m2315("瘮ཬ嬻ﾆ瘿ཥ嬽ﾭ瘹ེ").intern().equals(str2)) {
                                broadcastItem.onDestroy();
                            }
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if (m2315("瘮ཬ嬻ﾆ瘿ཥ嬽ﾭ瘹ེ").intern().equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th) {
            String intern = m2315("瘑ོ嬴ﾋ瘵ཙ嬪ﾐ瘿ཬ嬫ﾌ").intern();
            s.c(intern, m2315("瘮ཬ嬯ﾞ瘮\u0f6d孪\uffdf登").intern() + str2 + m2315("登༩學ﾋ瘴ཻ嬷ﾈ瘯༩嬝ﾇ瘿ཬ嬨ﾋ瘵ས嬶\uffdf癦").intern(), th);
        }
    }
}
