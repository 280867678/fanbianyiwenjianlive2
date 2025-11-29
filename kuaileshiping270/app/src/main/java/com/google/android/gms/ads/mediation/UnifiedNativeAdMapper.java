package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class UnifiedNativeAdMapper {
    public String zza;
    public List<NativeAd.Image> zzb;
    public String zzc;
    public NativeAd.Image zzd;
    public String zze;
    public String zzf;
    public Double zzg;
    public String zzh;
    public String zzi;
    public VideoController zzj;
    public boolean zzk;
    public View zzl;
    public View zzm;
    public Object zzn;
    public Bundle zzo = new Bundle();
    public boolean zzp;
    public boolean zzq;
    public float zzr;

    @RecentlyNonNull
    public View getAdChoicesContent() {
        return this.zzl;
    }

    @RecentlyNonNull
    public final String getAdvertiser() {
        return this.zzf;
    }

    @RecentlyNonNull
    public final String getBody() {
        return this.zzc;
    }

    @RecentlyNonNull
    public final String getCallToAction() {
        return this.zze;
    }

    public float getCurrentTime() {
        return 0.0f;
    }

    public float getDuration() {
        return 0.0f;
    }

    @RecentlyNonNull
    public final Bundle getExtras() {
        return this.zzo;
    }

    @RecentlyNonNull
    public final String getHeadline() {
        return this.zza;
    }

    @RecentlyNonNull
    public final NativeAd.Image getIcon() {
        return this.zzd;
    }

    @RecentlyNonNull
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    public float getMediaContentAspectRatio() {
        return this.zzr;
    }

    public final boolean getOverrideClickHandling() {
        return this.zzq;
    }

    public final boolean getOverrideImpressionRecording() {
        return this.zzp;
    }

    @RecentlyNonNull
    public final String getPrice() {
        return this.zzi;
    }

    @RecentlyNonNull
    public final Double getStarRating() {
        return this.zzg;
    }

    @RecentlyNonNull
    public final String getStore() {
        return this.zzh;
    }

    public void handleClick(@RecentlyNonNull View view) {
    }

    public boolean hasVideoContent() {
        return this.zzk;
    }

    public void recordImpression() {
    }

    public void setAdChoicesContent(@RecentlyNonNull View view) {
        this.zzl = view;
    }

    public final void setAdvertiser(@RecentlyNonNull String str) {
        this.zzf = str;
    }

    public final void setBody(@RecentlyNonNull String str) {
        this.zzc = str;
    }

    public final void setCallToAction(@RecentlyNonNull String str) {
        this.zze = str;
    }

    public final void setExtras(@RecentlyNonNull Bundle bundle) {
        this.zzo = bundle;
    }

    public void setHasVideoContent(boolean z) {
        this.zzk = z;
    }

    public final void setHeadline(@RecentlyNonNull String str) {
        this.zza = str;
    }

    public final void setIcon(@RecentlyNonNull NativeAd.Image image) {
        this.zzd = image;
    }

    public final void setImages(@RecentlyNonNull List<NativeAd.Image> list) {
        this.zzb = list;
    }

    public void setMediaContentAspectRatio(float f) {
        this.zzr = f;
    }

    public void setMediaView(@RecentlyNonNull View view) {
        this.zzm = view;
    }

    public final void setOverrideClickHandling(boolean z) {
        this.zzq = z;
    }

    public final void setOverrideImpressionRecording(boolean z) {
        this.zzp = z;
    }

    public final void setPrice(@RecentlyNonNull String str) {
        this.zzi = str;
    }

    public final void setStarRating(@RecentlyNonNull Double d) {
        this.zzg = d;
    }

    public final void setStore(@RecentlyNonNull String str) {
        this.zzh = str;
    }

    public void trackViews(@RecentlyNonNull View view, @RecentlyNonNull Map<String, View> map, @RecentlyNonNull Map<String, View> map2) {
    }

    public void untrackView(@RecentlyNonNull View view) {
    }

    @RecentlyNonNull
    public final View zza() {
        return this.zzm;
    }

    @RecentlyNonNull
    public final VideoController zzb() {
        return this.zzj;
    }

    @RecentlyNonNull
    public final Object zzc() {
        return this.zzn;
    }

    public final void zzd(@RecentlyNonNull Object obj) {
        this.zzn = obj;
    }

    public final void zze(@RecentlyNonNull VideoController videoController) {
        this.zzj = videoController;
    }
}
