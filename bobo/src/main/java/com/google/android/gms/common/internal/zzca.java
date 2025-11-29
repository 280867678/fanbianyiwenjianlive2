package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.R;
import com.microsoft.appcenter.ingestion.models.properties.StringTypedProperty;

public final class zzca {
    private final Resources zzgbt;
    private final String zzgbu = this.zzgbt.getResourcePackageName(R.string.common_google_play_services_unknown_issue);

    public zzca(Context context) {
        zzbq.checkNotNull(context);
        this.zzgbt = context.getResources();
    }

    public final String getString(String str) {
        int identifier = this.zzgbt.getIdentifier(str, StringTypedProperty.TYPE, this.zzgbu);
        if (identifier == 0) {
            return null;
        }
        return this.zzgbt.getString(identifier);
    }
}
