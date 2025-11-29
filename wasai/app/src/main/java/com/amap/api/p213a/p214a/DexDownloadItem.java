package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.hm */
/* loaded from: classes.dex */
public class DexDownloadItem {

    /* renamed from: a */
    String f10069a;

    /* renamed from: b */
    String f10070b;

    /* renamed from: c */
    String f10071c;

    /* renamed from: d */
    String f10072d;

    /* renamed from: e */
    int f10073e;

    /* renamed from: f */
    int f10074f;

    /* renamed from: g */
    private String f10075g;

    /* renamed from: h */
    private String f10076h;

    /* renamed from: i */
    private boolean f10077i;

    /* renamed from: j */
    private boolean f10078j;

    public DexDownloadItem(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public DexDownloadItem(String str, String str2, String str3, boolean z) {
        this.f10077i = false;
        this.f10078j = false;
        this.f10075g = str;
        this.f10076h = str2;
        this.f10077i = z;
        try {
            String[] split = str.split("/");
            int length = split.length;
            if (length > 1) {
                this.f10069a = split[length - 1];
                String[] split2 = this.f10069a.split("_");
                this.f10070b = split2[0];
                this.f10071c = split2[2];
                this.f10072d = split2[1];
                this.f10073e = Integer.parseInt(split2[3]);
                this.f10074f = Integer.parseInt(split2[4].split("\\.")[0]);
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "DexDownloadItem", "DexDownloadItem");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m14710a() {
        return this.f10075g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m14708b() {
        return this.f10076h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m14707c() {
        return this.f10071c;
    }

    /* renamed from: d */
    public boolean m14706d() {
        return this.f10077i;
    }

    /* renamed from: e */
    public boolean m14705e() {
        return this.f10078j;
    }

    /* renamed from: a */
    public void m14709a(boolean z) {
        this.f10078j = z;
    }
}
