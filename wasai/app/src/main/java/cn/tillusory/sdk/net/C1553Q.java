package cn.tillusory.sdk.net;

import android.os.Build;
import androidx.annotation.Keep;
import cn.tillusory.sdk.TiSDK;
import cn.tillusory.sdk.common.C1550c;
import cn.tillusory.sdk.library.JniMethod;
import java.util.UUID;

@Keep
/* renamed from: cn.tillusory.sdk.net.Q */
/* loaded from: classes.dex */
public class C1553Q {
    private final String deviceId;
    private final String license;
    private final Integer version = Integer.valueOf(JniMethod.version());
    private final String platform = "android";
    private final String appName = TiSDK.getInstance().m17487b().getPackageManager().getApplicationLabel(TiSDK.getInstance().m17487b().getApplicationInfo()).toString();
    private final String appId = TiSDK.getInstance().m17487b().getPackageName();
    private final String deviceSys = Build.VERSION.RELEASE;
    private final String deviceModel = Build.MODEL;

    public C1553Q(String str) {
        this.license = str;
        C1550c cVar = new C1550c();
        String a = cVar.m17461a();
        if (a.isEmpty()) {
            a = UUID.randomUUID().toString();
            cVar.m17460a(a);
        }
        this.deviceId = a;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceSys() {
        return this.deviceSys;
    }

    public String getLicense() {
        return this.license;
    }

    public String getPlatform() {
        return this.platform;
    }

    public Integer getVersion() {
        return this.version;
    }
}
