package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.e;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AppDownloadListenerManagerImpl.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, RemoteCallbackList<ITTAppDownloadListener>> f3375a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f3376b;

    public static b a() {
        if (f3376b == null) {
            synchronized (b.class) {
                if (f3376b == null) {
                    f3376b = new b();
                }
            }
        }
        return f3376b;
    }

    /* renamed from: ًًٌٌٌٌٍٍََُُِِّّْٟٜٜٕٕٞ٘ٚٛ٘ٞٚٔٗٚٗٙٞٚ٘ٞ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m2307(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1213607861;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُِّّْْْْْٖٕٜٖٜٖٟٟٕٜ٘ٗٙٓٚٞٚٛٔ٘ٝٝٓ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m2308(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33833));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39234));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46621));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppDownloadCallback(String str, String str2, long j2, long j3, String str3, String str4) throws RemoteException {
        a(str, str2, j2, j3, str3, str4);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
        RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iTTAppDownloadListener);
        f3375a.put(str, remoteCallbackList);
        String intern = m2308("葭餏뙑ﾖ葋餏뙼ﾑ葈餥뙸ﾍ").intern();
        s.e(intern, m2308("葈餫뙹ﾓ萉餰뙸ﾘ葀餱뙩ﾚ葛餖뙉ﾾ葙餲뙙ﾐ葞餬뙱ﾐ葈餦뙑ﾖ葚餶뙸ﾑ葌餰똱\uffdf葄餣뙩ﾚ葛餫뙼ﾓ葤餦똨ￅ").intern() + str);
        s.e(intern, m2308("葈餫뙹ﾓ萉餰뙸ﾘ葀餱뙩ﾚ葛餖뙉ﾾ葙餲뙙ﾐ葞餬뙱ﾐ葈餦뙑ﾖ葚餶뙸ﾑ葌餰똱\uffdf葄餎뙴ﾌ葝餧뙳ﾚ葛餏뙼ﾏ萉餱뙴ﾅ葌饸").intern() + f3375a.size());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
        Map<String, RemoteCallbackList<ITTAppDownloadListener>> map = f3375a;
        String intern = m2308("葭餏뙑ﾖ葋餏뙼ﾑ葈餥뙸ﾍ").intern();
        if (map == null) {
            s.e(intern, m2308("葈餫뙹ﾓ萉餷뙳ﾍ葌餥뙴ﾌ葝餧뙯ﾫ葽餃뙭ﾏ葭餭뙪ﾑ葅餭뙼ﾛ葥餫뙮ﾋ葌餬뙸ﾍ萉餯뙑ﾖ葚餶뙸ﾑ葌餰뙐ﾞ葙饢똠\uffdf葇餷뙱ﾓ萅饢뙰ﾞ葝餧뙯ﾖ葈餮뙐ﾛ萜饸").intern() + str);
            return;
        }
        RemoteCallbackList<ITTAppDownloadListener> remove = map.remove(str);
        if (remove == null) {
            s.e(intern, m2308("葈餫뙹ﾓ萉餷뙳ﾍ葌餥뙴ﾌ葝餧뙯ﾫ葽餃뙭ﾏ葭餭뙪ﾑ葅餭뙼ﾛ葥餫뙮ﾋ葌餬뙸ﾍ萉餡뙿ﾌ萉饿똽ﾑ葜餮뙱ￓ萉餯뙼ﾋ葌餰뙴ﾞ葅餏뙹ￊ萓").intern() + str);
            return;
        }
        a(remove);
        s.e(intern, m2308("葈餫뙹ﾓ萉餷뙳ﾍ葌餥뙴ﾌ葝餧뙯ﾫ葽餃뙭ﾏ葭餭뙪ﾑ葅餭뙼ﾛ葥餫뙮ﾋ葌餬뙸ﾍ萅饢뙰ﾞ葝餧뙯ﾖ葈餮뙐ﾛ萜饸").intern() + str);
        s.e(intern, m2308("葈餫뙹ﾓ萉餷뙳ﾍ葌餥뙴ﾌ葝餧뙯ﾫ葽餃뙭ﾏ葭餭뙪ﾑ葅餭뙼ﾛ葥餫뙮ﾋ葌餬뙸ﾍ萅饢뙰ﾳ葀餱뙩ﾚ葇餧뙯ﾲ葈餲똽ﾌ葀餸뙸ￅ").intern() + f3375a.size());
    }

    private synchronized void a(String str, String str2, long j2, long j3, String str3, String str4) {
        Throwable th;
        ITTAppDownloadListener broadcastItem;
        try {
        } catch (Throwable th2) {
            String intern = m2308("葤餷뙱ﾋ葀餒뙯ﾐ葊餧뙮ﾌ").intern();
            s.c(intern, m2308("葨餲뙭ﾻ葆餵뙳ﾓ葆餣뙹ﾳ葀餱뙩ﾚ葇餧뙯ﾲ葈餬뙼ﾘ葌餰뙔ﾒ葙餮똽ﾲ葜餮뙩ﾖ葹餰뙲ﾜ葌餱뙮ￍ萓饢").intern() + str2 + m2308("萉餶뙵ﾍ葆餵뙮\uffdf葬餺뙾ﾚ葙餶뙴ﾐ葇饢똧").intern(), th2);
        }
        if (f3375a != null) {
            if (m2308("葛餧뙾ﾆ葊餮뙸ﾭ葌餱").intern().equals(str2)) {
                a(f3375a.remove(str));
                String intern2 = m2308("葭餏뙑ﾖ葋餏뙼ﾑ葈餥뙸ﾍ").intern();
                s.e(intern2, m2308("葈餫뙹ﾓ萉餧뙥ﾚ葊餷뙩ﾚ葤餷뙱ﾋ葀餒뙯ﾐ葊餧뙮ﾌ葨餲뙭ﾻ葆餵뙳ﾓ葆餣뙹ﾼ葈餮뙱ﾽ葈餡뙶\uffdf葛餧뙾ﾆ葊餮뙸\uffdf葛餧뙮ￓ萉餯뙼ﾋ葌餰뙴ﾞ葅餏뙹ￊ萓").intern() + str);
                String intern3 = m2308("葭餏뙑ﾖ葋餏뙼ﾑ葈餥뙸ﾍ").intern();
                s.e(intern3, m2308("葈餫뙹ﾓ萉餧뙥ﾚ葊餷뙩ﾚ葤餷뙱ﾋ葀餒뙯ﾐ葊餧뙮ﾌ葨餲뙭ﾻ葆餵뙳ﾓ葆餣뙹ﾼ葈餮뙱ﾽ葈餡뙶\uffdf葛餧뙾ﾆ葊餮뙸\uffdf葛餧뙮ￓ萉餯뙑ﾖ葚餶뙸ﾑ葌餰뙐ﾞ葙饢뙮ﾖ葓餧뙸ￅ").intern() + f3375a.size());
                return;
            }
            RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList = f3375a.get(str);
            if (remoteCallbackList != null) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    try {
                        broadcastItem = remoteCallbackList.getBroadcastItem(i2);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (broadcastItem != null) {
                        if (m2308("葆餬뙔ﾛ葅餧").intern().equals(str2)) {
                            broadcastItem.onIdle();
                        } else if (m2308("葆餬뙙ﾐ葞餬뙱ﾐ葈餦뙜ﾜ葝餫뙫ﾚ").intern().equals(str2)) {
                            broadcastItem.onDownloadActive(j2, j3, str3, str4);
                        } else if (m2308("葆餬뙙ﾐ葞餬뙱ﾐ葈餦뙍ﾞ葜餱뙸ﾛ").intern().equals(str2)) {
                            broadcastItem.onDownloadPaused(j2, j3, str3, str4);
                        } else if (m2308("葆餬뙙ﾐ葞餬뙱ﾐ葈餦뙛ﾞ葀餮뙸ﾛ").intern().equals(str2)) {
                            broadcastItem.onDownloadFailed(j2, j3, str3, str4);
                        } else {
                            if (m2308("葆餬뙙ﾐ葞餬뙱ﾐ葈餦뙛ﾖ葇餫뙮ﾗ葌餦").intern().equals(str2)) {
                                try {
                                    broadcastItem.onDownloadFinished(j2, str3, str4);
                                } catch (Throwable th4) {
                                    th = th4;
                                    String intern4 = m2308("葤餷뙱ﾋ葀餒뙯ﾐ葊餧뙮ﾌ").intern();
                                    s.c(intern4, m2308("葨餲뙭ﾻ葆餵뙳ﾓ葆餣뙹ﾳ葀餱뙩ﾚ葇餧뙯ﾲ葈餬뙼ﾘ葌餰뙔ﾒ葙餮똽ﾲ葜餮뙩ﾖ葹餰뙲ﾜ葌餱뙮ￎ萓饢").intern() + str2 + m2308("萉餶뙵ﾍ葆餵뙮\uffdf葬餺뙾ﾚ葙餶뙴ﾐ葇饢똧").intern(), th);
                                }
                            } else if (m2308("葆餬뙔ﾑ葚餶뙼ﾓ葅餧뙹").intern().equals(str2)) {
                                broadcastItem.onInstalled(str3, str4);
                            }
                        }
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        }
    }

    private void a(RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList) {
        String intern = m2308("葤餷뙱ﾋ葀餒뙯ﾐ葊餧뙮ﾌ").intern();
        if (remoteCallbackList != null) {
            try {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    ITTAppDownloadListener broadcastItem = remoteCallbackList.getBroadcastItem(i2);
                    if (broadcastItem != null) {
                        ((e) broadcastItem).a();
                    }
                }
                remoteCallbackList.finishBroadcast();
                remoteCallbackList.kill();
            } catch (Throwable th) {
                s.c(intern, m2308("葛餧뙾ﾆ葊餮뙸ﾭ葌餱똯\uffdf葝餪뙯ﾐ葞饢뙘ﾇ葊餧뙭ﾋ葀餭뙳\uffdf萓饢").intern(), th);
            }
        }
    }
}
