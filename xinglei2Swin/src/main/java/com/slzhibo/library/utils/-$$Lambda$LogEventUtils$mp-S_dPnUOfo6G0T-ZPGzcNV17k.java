package com.slzhibo.library.utils;

import android.location.Address;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.analytics.PropertyBuilder;
import com.slzhibo.library.analytics.SensorsDataDynamicSuperProperties;
import org.json.JSONObject;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LogEventUtils$mp-S_dPnUOfo6G0T-ZPGzcNV17k implements SensorsDataDynamicSuperProperties {
    private final /* synthetic */ Address f$0;

    public /* synthetic */ -$$Lambda$LogEventUtils$mp-S_dPnUOfo6G0T-ZPGzcNV17k(Address address) {
        this.f$0 = address;
    }

    public final JSONObject getDynamicSuperProperties() {
        return PropertyBuilder.newInstance().append(AopConstants.COUNTRY, this.f$0.getCountryName()).append(AopConstants.PROVINCE, this.f$0.getAdminArea()).append(AopConstants.CITY, this.f$0.getLocality()).toJSONObject();
    }
}
