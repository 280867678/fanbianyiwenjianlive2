package com.huawei.hms.p313c;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p351d.HMSPublishStateHolder;
import com.huawei.hms.update.p351d.UpdateManager;
import com.huawei.hms.update.p352e.UpdateBean;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huawei.hms.c.m */
/* loaded from: classes.dex */
public final class HuaweiApiAvailabilityImpl extends HuaweiApiAvailability {

    /* renamed from: b */
    private static final HuaweiApiAvailabilityImpl f15459b = new HuaweiApiAvailabilityImpl();

    private HuaweiApiAvailabilityImpl() {
    }

    /* renamed from: d */
    public static HuaweiApiAvailabilityImpl m9196d() {
        return f15459b;
    }

    /* renamed from: a */
    private static Intent m9200a(Activity activity, String str) {
        return BridgeActivity.m9290a(activity, str);
    }

    @Override // com.huawei.hms.p313c.HuaweiApiAvailability
    /* renamed from: a */
    public int mo9198a(Context context, int i) {
        Checker.m8318a(context, "context must not be null.");
        return HuaweiMobileServicesUtil.m9210a(context, i);
    }

    @Override // com.huawei.hms.p313c.HuaweiApiAvailability
    /* renamed from: a */
    public int mo9199a(Context context) {
        Checker.m8318a(context, "context must not be null.");
        if (PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(new PackageManagerHelper(context).m8248a(HMSPackageManager.m8279a(context).m8277b()))) {
            return 1;
        }
        return HMSPackageManager.m8279a(context).m8276b(20600000) ? 2 : 0;
    }

    @Override // com.huawei.hms.p313c.HuaweiApiAvailability
    /* renamed from: a */
    public PendingIntent mo9201a(Activity activity, int i) {
        HMSLog.m7977b("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + i);
        Intent b = m9197b(activity, i);
        if (b != null) {
            return PendingIntent.getActivity(activity, 0, b, 134217728);
        }
        return null;
    }

    /* renamed from: b */
    public Intent m9197b(Activity activity, int i) {
        HMSLog.m7977b("HuaweiApiAvailabilityImpl", "Enter getResolveErrorIntent, errorCode: " + i);
        if (!C3419n.m8215e(activity.getApplicationContext())) {
            return null;
        }
        if (i == 6) {
            return m9200a(activity, BindingFailedResolution.class.getName());
        }
        switch (i) {
            case 1:
            case 2:
                UpdateBean aVar = new UpdateBean();
                aVar.m7899a(true);
                if (HMSPublishStateHolder.m7923a() == 0) {
                    aVar.m7901a(HMSPackageManager.m8279a(activity.getApplicationContext()).m8277b());
                } else if (HMSPublishStateHolder.m7923a() == 1) {
                    aVar.m7901a("com.huawei.hms");
                } else {
                    aVar.m7901a("com.huawei.hwid");
                }
                aVar.m7903a(HuaweiApiAvailability.m9251c());
                aVar.m7897b("C10132067");
                if (ResourceLoaderUtil.m8242a() == null) {
                    ResourceLoaderUtil.m8241a(activity.getApplicationContext());
                }
                aVar.m7894c(ResourceLoaderUtil.m8236d("hms_update_title"));
                return UpdateManager.m7920a(activity, aVar);
            default:
                return null;
        }
    }
}
