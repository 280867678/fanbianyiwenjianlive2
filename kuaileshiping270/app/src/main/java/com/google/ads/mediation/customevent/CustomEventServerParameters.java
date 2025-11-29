package com.google.ads.mediation.customevent;

import androidx.annotation.RecentlyNonNull;
import androidx.core.app.NotificationCompatJellybean;
import com.google.ads.mediation.MediationServerParameters;

/* loaded from: classes6.dex */
public final class CustomEventServerParameters extends MediationServerParameters {
    @RecentlyNonNull
    @MediationServerParameters.Parameter(name = "class_name", required = true)
    public String className;
    @RecentlyNonNull
    @MediationServerParameters.Parameter(name = NotificationCompatJellybean.KEY_LABEL, required = true)
    public String label;
    @RecentlyNonNull
    @MediationServerParameters.Parameter(name = "parameter", required = false)
    public String parameter = null;
}
