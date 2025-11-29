package com.google.android.gms.internal;

import android.text.TextUtils;
import com.facebook.common.util.UriUtil;
import com.google.android.gms.analytics.zzh;
import com.slzhibo.library.utils.LogConstants;
import java.util.HashMap;

public final class zzape extends zzh<zzape> {
    private String mName;
    private String zzbsw;
    private String zzbuz;
    private String zzdrc;
    private String zzdrd;
    private String zzdre;
    private String zzdrf;
    private String zzdrg;
    private String zzdrh;
    private String zzdri;

    public final String getContent() {
        return this.zzbsw;
    }

    public final String getId() {
        return this.zzbuz;
    }

    public final String getName() {
        return this.mName;
    }

    public final String getSource() {
        return this.zzdrc;
    }

    public final void setName(String str) {
        this.mName = str;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("name", this.mName);
        hashMap.put(LogConstants.ENTER_SOURCE, this.zzdrc);
        hashMap.put("medium", this.zzdrd);
        hashMap.put("keyword", this.zzdre);
        hashMap.put(UriUtil.LOCAL_CONTENT_SCHEME, this.zzbsw);
        hashMap.put("id", this.zzbuz);
        hashMap.put("adNetworkId", this.zzdrf);
        hashMap.put("gclid", this.zzdrg);
        hashMap.put("dclid", this.zzdrh);
        hashMap.put("aclid", this.zzdri);
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzape zzape) {
        zzape zzape2 = zzape;
        if (!TextUtils.isEmpty(this.mName)) {
            zzape2.mName = this.mName;
        }
        if (!TextUtils.isEmpty(this.zzdrc)) {
            zzape2.zzdrc = this.zzdrc;
        }
        if (!TextUtils.isEmpty(this.zzdrd)) {
            zzape2.zzdrd = this.zzdrd;
        }
        if (!TextUtils.isEmpty(this.zzdre)) {
            zzape2.zzdre = this.zzdre;
        }
        if (!TextUtils.isEmpty(this.zzbsw)) {
            zzape2.zzbsw = this.zzbsw;
        }
        if (!TextUtils.isEmpty(this.zzbuz)) {
            zzape2.zzbuz = this.zzbuz;
        }
        if (!TextUtils.isEmpty(this.zzdrf)) {
            zzape2.zzdrf = this.zzdrf;
        }
        if (!TextUtils.isEmpty(this.zzdrg)) {
            zzape2.zzdrg = this.zzdrg;
        }
        if (!TextUtils.isEmpty(this.zzdrh)) {
            zzape2.zzdrh = this.zzdrh;
        }
        if (!TextUtils.isEmpty(this.zzdri)) {
            zzape2.zzdri = this.zzdri;
        }
    }

    public final void zzdg(String str) {
        this.zzdrc = str;
    }

    public final void zzdh(String str) {
        this.zzdrd = str;
    }

    public final void zzdi(String str) {
        this.zzdre = str;
    }

    public final void zzdj(String str) {
        this.zzbsw = str;
    }

    public final void zzdk(String str) {
        this.zzbuz = str;
    }

    public final void zzdl(String str) {
        this.zzdrf = str;
    }

    public final void zzdm(String str) {
        this.zzdrg = str;
    }

    public final void zzdn(String str) {
        this.zzdrh = str;
    }

    public final void zzdo(String str) {
        this.zzdri = str;
    }

    public final String zzvl() {
        return this.zzdrd;
    }

    public final String zzvm() {
        return this.zzdre;
    }

    public final String zzvn() {
        return this.zzdrf;
    }

    public final String zzvo() {
        return this.zzdrg;
    }

    public final String zzvp() {
        return this.zzdrh;
    }

    public final String zzvq() {
        return this.zzdri;
    }
}
