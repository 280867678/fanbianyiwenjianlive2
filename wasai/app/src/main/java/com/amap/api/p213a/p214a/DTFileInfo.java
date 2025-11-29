package com.amap.api.p213a.p214a;

@EntityClass(m14729a = "update_item_file")
/* renamed from: com.amap.api.a.a.at */
/* loaded from: classes.dex */
class DTFileInfo {
    @EntityField(m14727a = "mAdcode", m14726b = 6)

    /* renamed from: a */
    private String f8685a;
    @EntityField(m14727a = "file", m14726b = 6)

    /* renamed from: b */
    private String f8686b;

    public DTFileInfo() {
        this.f8685a = "";
        this.f8686b = "";
    }

    public DTFileInfo(String str, String str2) {
        this.f8685a = "";
        this.f8686b = "";
        this.f8685a = str;
        this.f8686b = str2;
    }

    /* renamed from: a */
    public String m16057a() {
        return this.f8686b;
    }

    /* renamed from: a */
    public static String m16056a(String str) {
        return "mAdcode='" + str + "'";
    }
}
