package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amazonaws.regions.ServiceAbbreviations;
import com.google.android.gms.analytics.zzj;

public final class zzarz extends zzaqa {
    private SharedPreferences zzdyn;
    private long zzdyo;
    private long zzdyp = -1;
    private final zzasb zzdyq = new zzasb(this, ServiceAbbreviations.CloudWatch, zzarl.zzdxl.get().longValue());

    protected zzarz(zzaqc zzaqc) {
        super(zzaqc);
    }

    public final String zzaaa() {
        zzj.zzve();
        zzxf();
        String string = this.zzdyn.getString("installation_campaign", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    public final zzasb zzaab() {
        return this.zzdyq;
    }

    public final void zzef(String str) {
        zzj.zzve();
        zzxf();
        SharedPreferences.Editor edit = this.zzdyn.edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove("installation_campaign");
        } else {
            edit.putString("installation_campaign", str);
        }
        if (!edit.commit()) {
            zzdx("Failed to commit campaign data");
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        this.zzdyn = getContext().getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
    }

    public final long zzzw() {
        zzj.zzve();
        zzxf();
        if (this.zzdyo == 0) {
            long j = this.zzdyn.getLong("first_run", 0);
            if (j != 0) {
                this.zzdyo = j;
            } else {
                long currentTimeMillis = zzws().currentTimeMillis();
                SharedPreferences.Editor edit = this.zzdyn.edit();
                edit.putLong("first_run", currentTimeMillis);
                if (!edit.commit()) {
                    zzdx("Failed to commit first run time");
                }
                this.zzdyo = currentTimeMillis;
            }
        }
        return this.zzdyo;
    }

    public final zzash zzzx() {
        return new zzash(zzws(), zzzw());
    }

    public final long zzzy() {
        zzj.zzve();
        zzxf();
        if (this.zzdyp == -1) {
            this.zzdyp = this.zzdyn.getLong("last_dispatch", 0);
        }
        return this.zzdyp;
    }

    public final void zzzz() {
        zzj.zzve();
        zzxf();
        long currentTimeMillis = zzws().currentTimeMillis();
        SharedPreferences.Editor edit = this.zzdyn.edit();
        edit.putLong("last_dispatch", currentTimeMillis);
        edit.apply();
        this.zzdyp = currentTimeMillis;
    }
}
