package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* compiled from: CommonPermissionListenerManagerImpl.java */
/* loaded from: classes.dex */
public class d extends a {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, RemoteCallbackList<ICommonPermissionListener>> f3379a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static volatile d f3380b;

    public static d a() {
        if (f3380b == null) {
            synchronized (d.class) {
                if (f3380b == null) {
                    f3380b = new d();
                }
            }
        }
        return f3380b;
    }

    /* renamed from: ًٌٍٍٍََُُِّْٜٟٕٟٕٜٞٓٚ٘ٙٓٗٛٗٔٚٛٗٗٔٞٞٛٔٛٚٓ  reason: not valid java name and contains not printable characters */
    private static String m2311(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34856));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17760));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25446));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍَُُُُُِِِّّّْْْٕٕٟٜٕٜٜٞٙٝٙ٘ٓٝٞٝٚٓٓٗٞ  reason: not valid java name and contains not printable characters */
    private static int m2312(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2046774613;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        StringBuilder sb = new StringBuilder();
        sb.append(m2311("蠘䕐捖ￏ蠘䕀挥ﾐ衅䔍按ﾑ衸䔅挔ﾒ衁䔓挕ﾖ衇䔎挪ﾖ衛䔔挃ﾑ衍䔒挫ﾞ衆䔁持ﾚ衚䔩挋ﾏ衄䕀挄ﾍ衇䔁挂ﾜ衉䔓挒ﾻ衁䔁挊ﾐ衏䔬挏ﾌ衜䔅挈ﾚ衚䕚捆ￏ蠘䕐捖ￏ").intern());
        sb.append(String.valueOf(str));
        String intern = m2311("蠄䕀").intern();
        sb.append(intern);
        sb.append(str2);
        String sb2 = sb.toString();
        String intern2 = m2311("补䔕挊ﾋ衁䔰挔ﾐ衋䔅挕ﾌ").intern();
        s.b(intern2, sb2);
        RemoteCallbackList<ICommonPermissionListener> remove = f3379a.remove(str);
        if (remove != null) {
            int beginBroadcast = remove.beginBroadcast();
            for (int i2 = 0; i2 < beginBroadcast; i2++) {
                ICommonPermissionListener broadcastItem = remove.getBroadcastItem(i2);
                if (broadcastItem != null) {
                    s.b(intern2, m2311("衫䔏挋ﾒ衇䔎挶ﾚ衚䔍挏ﾌ衛䔉按ﾑ衤䔉挕ﾋ衍䔎挃ﾍ补䔁挈ﾞ衏䔅挔ﾶ衅䔐挊\uffdf衊䔒按ﾞ行䔃指ﾌ衜䔤挏ﾞ衄䔏持ﾳ衁䔓挒ﾚ衆䔅挔ￅ蠈").intern() + String.valueOf(str) + intern + str2);
                    if (str2 == null) {
                        broadcastItem.onGranted();
                    } else {
                        broadcastItem.onDenied(str2);
                    }
                }
            }
            remove.finishBroadcast();
            remove.kill();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener != null) {
            s.b(m2311("补䔕挊ﾋ衁䔰挔ﾐ衋䔅挕ﾌ").intern(), m2311("衫䔏挋ﾒ衇䔎挶ﾚ衚䔍挏ﾌ衛䔉按ﾑ衤䔉挕ﾋ衍䔎挃ﾍ补䔁挈ﾞ衏䔅挔ﾶ衅䔐挊\uffdf衚䔅持ﾖ衛䔔挃ﾍ衸䔅挔ﾒ衁䔓挕ﾖ衇䔎挪ﾖ衛䔔挃ﾑ衍䔒").intern());
            RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
            remoteCallbackList.register(iCommonPermissionListener);
            f3379a.put(str, remoteCallbackList);
        }
    }
}
