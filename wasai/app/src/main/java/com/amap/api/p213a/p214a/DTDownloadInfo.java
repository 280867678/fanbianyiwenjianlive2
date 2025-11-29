package com.amap.api.p213a.p214a;

@EntityClass(m14729a = "update_item_download_info")
/* renamed from: com.amap.api.a.a.as */
/* loaded from: classes.dex */
class DTDownloadInfo {
    @EntityField(m14727a = "mAdcode", m14726b = 6)

    /* renamed from: a */
    private String f8680a;
    @EntityField(m14727a = "fileLength", m14726b = 5)

    /* renamed from: b */
    private long f8681b;
    @EntityField(m14727a = "splitter", m14726b = 2)

    /* renamed from: c */
    private int f8682c;
    @EntityField(m14727a = "startPos", m14726b = 5)

    /* renamed from: d */
    private long f8683d;
    @EntityField(m14727a = "endPos", m14726b = 5)

    /* renamed from: e */
    private long f8684e;

    public DTDownloadInfo() {
        this.f8680a = "";
        this.f8681b = 0L;
        this.f8682c = 0;
        this.f8683d = 0L;
        this.f8684e = 0L;
    }

    public DTDownloadInfo(String str, long j, int i, long j2, long j3) {
        this.f8680a = "";
        this.f8681b = 0L;
        this.f8682c = 0;
        this.f8683d = 0L;
        this.f8684e = 0L;
        this.f8680a = str;
        this.f8681b = j;
        this.f8682c = i;
        this.f8683d = j2;
        this.f8684e = j3;
    }

    /* renamed from: a */
    public static String m16058a(String str) {
        return "mAdcode='" + str + "'";
    }
}
