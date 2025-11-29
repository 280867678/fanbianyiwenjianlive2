package com.google.android.gms.gcm;

import android.os.Bundle;

public final class zzi {
    public static final zzi zzicz = new zzi(0, 30, 3600);
    private static zzi zzida = new zzi(1, 30, 3600);
    private final int zzidb;
    private final int zzidc = 30;
    private final int zzidd = 3600;

    private zzi(int i, int i2, int i3) {
        this.zzidb = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zzi = (zzi) obj;
        return zzi.zzidb == this.zzidb && zzi.zzidc == this.zzidc && zzi.zzidd == this.zzidd;
    }

    public final int hashCode() {
        return (((((this.zzidb + 1) ^ 1000003) * 1000003) ^ this.zzidc) * 1000003) ^ this.zzidd;
    }

    public final String toString() {
        int i = this.zzidb;
        int i2 = this.zzidc;
        int i3 = this.zzidd;
        StringBuilder sb = new StringBuilder(74);
        sb.append("policy=");
        sb.append(i);
        sb.append(" initial_backoff=");
        sb.append(i2);
        sb.append(" maximum_backoff=");
        sb.append(i3);
        return sb.toString();
    }

    public final int zzaux() {
        return this.zzidb;
    }

    public final int zzauy() {
        return this.zzidc;
    }

    public final int zzauz() {
        return this.zzidd;
    }

    public final Bundle zzu(Bundle bundle) {
        bundle.putInt("retry_policy", this.zzidb);
        bundle.putInt("initial_backoff_seconds", this.zzidc);
        bundle.putInt("maximum_backoff_seconds", this.zzidd);
        return bundle;
    }
}
