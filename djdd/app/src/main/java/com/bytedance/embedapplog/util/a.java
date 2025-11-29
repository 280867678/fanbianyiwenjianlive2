package com.bytedance.embedapplog.util;

import com.bytedance.embedapplog.IDataObserver;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a implements IDataObserver {

    /* renamed from: a  reason: collision with root package name */
    private static ArrayList<WeakReference<IDataObserver>> f1481a = new ArrayList<>(4);

    /* renamed from: ًًٌٍٍََََُُِِِّْْْْٕٕٟٜٟٟٔ٘ٔ٘ٛٞٚٚٙٚٞٓٝٓٓ  reason: not valid java name and contains not printable characters */
    private static String m697(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29714));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14333));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10774));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍَُُِْْْْْْٕٖٜٟٖٜٖٟٖٖٝ٘ٛٛٞٓٚٞٓٚٔٚٝٛٚٝ  reason: not valid java name and contains not printable characters */
    private static int m698(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2042033136);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public synchronized void a(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            f1481a.add(new WeakReference<>(iDataObserver));
        }
    }

    public synchronized void b(IDataObserver iDataObserver) {
        Iterator<WeakReference<IDataObserver>> it = f1481a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver2 = it.next().get();
            if (iDataObserver2 == null) {
                it.remove();
            } else if (iDataObserver2.equals(iDataObserver)) {
                it.remove();
            }
        }
    }

    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onIdLoaded(String str, String str2, String str3) {
        Iterator<WeakReference<IDataObserver>> it = f1481a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onIdLoaded(str, str2, str3);
            }
        }
    }

    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<WeakReference<IDataObserver>> it = f1481a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteAbConfigGet(z, jSONObject);
            }
        }
    }

    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<WeakReference<IDataObserver>> it = f1481a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteConfigGet(z, jSONObject);
            }
        }
    }

    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<WeakReference<IDataObserver>> it = f1481a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
            }
        }
    }
}
