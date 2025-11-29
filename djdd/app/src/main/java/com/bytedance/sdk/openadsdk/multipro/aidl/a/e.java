package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FullScreenVideoListenerManagerImpl.java */
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> f3381a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    private static volatile e f3382b;

    public static e a() {
        if (f3382b == null) {
            synchronized (e.class) {
                if (f3382b == null) {
                    f3382b = new e();
                }
            }
        }
        return f3382b;
    }

    /* renamed from: ًًٌٌٍٍََََُُّّّْْْْٖٜٟٟٟٕٜٜٚٚٙٚ٘ٙٔ٘ٗٚ٘ٗ٘  reason: not valid java name and contains not printable characters */
    private static int m2313(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1142422888;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍٍََُُُُّْْْٕٟٖٟٜٜٖ٘ٝٔٝٚٙٓٙٞ٘ٚٓٛ٘ٛٗٙٓٞ  reason: not valid java name and contains not printable characters */
    private static String m2314(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20045));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60614));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1146));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeFullVideoCallback(String str, String str2) throws RemoteException {
        a(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerFullVideoListener(String str, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iFullScreenVideoAdInteractionListener);
        f3381a.put(str, remoteCallbackList);
    }

    private synchronized void a(String str, String str2) {
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> remoteCallbackList;
        try {
            if (f3381a != null) {
                if (m2314("丿\ueca3Йﾆ丮\uecaaПﾭ丨\uecb5").intern().equals(str2)) {
                    remoteCallbackList = f3381a.remove(str);
                } else {
                    remoteCallbackList = f3381a.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i2 = 0; i2 < beginBroadcast; i2++) {
                        IFullScreenVideoAdInteractionListener broadcastItem = remoteCallbackList.getBroadcastItem(i2);
                        if (broadcastItem != null) {
                            if (m2314("丢\ueca8лﾛ丞\uecaeЕﾈ").intern().equals(str2)) {
                                broadcastItem.onAdShow();
                            } else if (m2314("丢\ueca8лﾛ与\uecaaЕﾌ丨").intern().equals(str2)) {
                                broadcastItem.onAdClose();
                            } else if (m2314("丢\ueca8Ьﾖ丩\ueca3Еﾼ丢\uecabЊﾓ丨\uecb2П").intern().equals(str2)) {
                                broadcastItem.onVideoComplete();
                            } else if (m2314("丢\ueca8Щﾔ两\uecb6Њﾚ丩\uec90Гﾛ丨\ueca9").intern().equals(str2)) {
                                broadcastItem.onSkippedVideo();
                            } else if (m2314("丢\ueca8лﾛ丛\uecafОﾚ丢\uec84Лﾍ与\uecaaГﾜ並").intern().equals(str2)) {
                                broadcastItem.onAdVideoBarClick();
                            } else if (m2314("丿\ueca3Йﾆ丮\uecaaПﾭ丨\uecb5").intern().equals(str2)) {
                                broadcastItem.onDestroy();
                            }
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if (m2314("丿\ueca3Йﾆ丮\uecaaПﾭ丨\uecb5").intern().equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th) {
            String intern = m2314("一\uecb3Жﾋ两\uec96Јﾐ丮\ueca3Љﾌ").intern();
            s.c(intern, m2314("丫\uecb3Жﾓ丞\ueca5Јﾚ丨\ueca8ы\uffdf丠\ueca3Ўﾗ丢\ueca2њ").intern() + str2 + m2314("乭\uecb2Вﾍ丢\uecb1Љ\uffdf丈\uecbeЙﾚ丽\uecb2Гﾐ丣\uece6р").intern(), th);
        }
    }
}
