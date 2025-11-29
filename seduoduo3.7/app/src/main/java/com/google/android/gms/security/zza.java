package com.google.android.gms.security;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.ProviderInstaller;

/* loaded from: classes.dex */
public final class zza extends AsyncTask<Void, Void, Integer> {

    /* renamed from: a */
    public final /* synthetic */ Context f22041a;

    /* renamed from: b */
    public final /* synthetic */ ProviderInstaller.ProviderInstallListener f22042b;

    /* renamed from: a */
    public final Integer doInBackground(Void... voidArr) {
        try {
            ProviderInstaller.m21897a(this.f22041a);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e) {
            return Integer.valueOf(e.f19883a);
        } catch (GooglePlayServicesRepairableException e2) {
            return Integer.valueOf(e2.m24978b());
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Integer num) {
        GoogleApiAvailabilityLight googleApiAvailabilityLight;
        Integer num2 = num;
        if (num2.intValue() == 0) {
            this.f22042b.m21894a();
            return;
        }
        googleApiAvailabilityLight = ProviderInstaller.f22038a;
        this.f22042b.m21893a(num2.intValue(), googleApiAvailabilityLight.m24982a(this.f22041a, num2.intValue(), "pi"));
    }
}
