package com.google.ads.mediation;

import android.location.Location;
import androidx.annotation.RecentlyNonNull;
import com.google.ads.AdRequest;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

@Deprecated
/* loaded from: classes6.dex */
public class MediationAdRequest {
    public final Date zza;
    public final AdRequest.Gender zzb;
    public final Set<String> zzc;
    public final boolean zzd;
    public final Location zze;

    public MediationAdRequest(@RecentlyNonNull Date date, @RecentlyNonNull AdRequest.Gender gender, @RecentlyNonNull Set<String> set, boolean z, @RecentlyNonNull Location location) {
        this.zza = date;
        this.zzb = gender;
        this.zzc = set;
        this.zzd = z;
        this.zze = location;
    }

    @RecentlyNonNull
    public Integer getAgeInYears() {
        if (this.zza == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(this.zza);
        Integer valueOf = Integer.valueOf(calendar2.get(1) - calendar.get(1));
        return (calendar2.get(2) < calendar.get(2) || (calendar2.get(2) == calendar.get(2) && calendar2.get(5) < calendar.get(5))) ? Integer.valueOf(valueOf.intValue() - 1) : valueOf;
    }

    @RecentlyNonNull
    public Date getBirthday() {
        return this.zza;
    }

    @RecentlyNonNull
    public AdRequest.Gender getGender() {
        return this.zzb;
    }

    @RecentlyNonNull
    public Set<String> getKeywords() {
        return this.zzc;
    }

    @RecentlyNonNull
    public Location getLocation() {
        return this.zze;
    }

    public boolean isTesting() {
        return this.zzd;
    }
}
