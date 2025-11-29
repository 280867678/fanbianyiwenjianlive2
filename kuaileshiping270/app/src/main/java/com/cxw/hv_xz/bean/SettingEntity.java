package com.cxw.hv_xz.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class SettingEntity {
    public final String api_host;
    public final List<String> cdn_hosts;
    public final List<String> image_cdn_hosts;

    public SettingEntity(List<String> list, String str, List<String> list2) {
        C1907tw.OooO0o0(list, "image_cdn_hosts");
        C1907tw.OooO0o0(str, "api_host");
        C1907tw.OooO0o0(list2, "cdn_hosts");
        this.image_cdn_hosts = list;
        this.api_host = str;
        this.cdn_hosts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SettingEntity copy$default(SettingEntity settingEntity, List list, String str, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = settingEntity.image_cdn_hosts;
        }
        if ((i & 2) != 0) {
            str = settingEntity.api_host;
        }
        if ((i & 4) != 0) {
            list2 = settingEntity.cdn_hosts;
        }
        return settingEntity.copy(list, str, list2);
    }

    public final List<String> component1() {
        return this.image_cdn_hosts;
    }

    public final String component2() {
        return this.api_host;
    }

    public final List<String> component3() {
        return this.cdn_hosts;
    }

    public final SettingEntity copy(List<String> list, String str, List<String> list2) {
        C1907tw.OooO0o0(list, "image_cdn_hosts");
        C1907tw.OooO0o0(str, "api_host");
        C1907tw.OooO0o0(list2, "cdn_hosts");
        return new SettingEntity(list, str, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SettingEntity)) {
            return false;
        }
        SettingEntity settingEntity = (SettingEntity) obj;
        return C1907tw.OooO00o(this.image_cdn_hosts, settingEntity.image_cdn_hosts) && C1907tw.OooO00o(this.api_host, settingEntity.api_host) && C1907tw.OooO00o(this.cdn_hosts, settingEntity.cdn_hosts);
    }

    public final String getApi_host() {
        return this.api_host;
    }

    public final List<String> getCdn_hosts() {
        return this.cdn_hosts;
    }

    public final List<String> getImage_cdn_hosts() {
        return this.image_cdn_hosts;
    }

    public int hashCode() {
        List<String> list = this.image_cdn_hosts;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.api_host;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list2 = this.cdn_hosts;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "SettingEntity(image_cdn_hosts=" + this.image_cdn_hosts + ", api_host=" + this.api_host + ", cdn_hosts=" + this.cdn_hosts + ")";
    }
}
