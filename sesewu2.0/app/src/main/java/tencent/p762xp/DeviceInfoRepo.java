package tencent.p762xp;

import android.os.Build;
import android.util.Log;
import com.umeng.commonsdk.UMLHelper;
import tencent.p678v3.DeviceUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.xp.e */
/* loaded from: classes.dex */
public final class DeviceInfoRepo {

    /* renamed from: a */
    public static final DeviceInfoRepo f25587a = new DeviceInfoRepo();

    /* renamed from: b */
    public static final String f25588b;

    /* renamed from: c */
    public static final String f25589c;

    /* renamed from: d */
    public static final String f25590d;

    static {
        Log.d("DeviceInfoRepo", "DeviceInfoRepo init");
        String devId = UMLHelper.getDevId();
        C5964j.m2154d(devId, "getDevId()");
        f25588b = devId;
        String b = DeviceUtil.m2851b();
        C5964j.m2154d(b, "getOnlyId()");
        f25589c = b;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) Build.VERSION.RELEASE);
        sb.append('|');
        sb.append((Object) Build.BRAND);
        sb.append('|');
        sb.append((Object) Build.MODEL);
        f25590d = sb.toString();
    }
}
