package com.p232b;

/* compiled from: DexDownloadItem.java */
/* renamed from: com.b.w */
/* loaded from: classes.dex */
public final class C2683w {

    /* renamed from: a */
    String f13342a;

    /* renamed from: b */
    String f13343b;

    /* renamed from: c */
    String f13344c;

    /* renamed from: d */
    String f13345d;

    /* renamed from: e */
    int f13346e;

    /* renamed from: f */
    int f13347f;

    /* renamed from: g */
    private String f13348g;

    /* renamed from: h */
    private String f13349h;

    /* renamed from: i */
    private boolean f13350i;

    /* renamed from: j */
    private boolean f13351j;

    public C2683w(String str, String str2) {
        this(str, str2, (byte) 0);
    }

    private C2683w(String str, String str2, byte b) {
        this.f13350i = false;
        this.f13351j = false;
        this.f13348g = str;
        this.f13349h = str2;
        this.f13350i = false;
        try {
            String[] split = str.split("/");
            int length = split.length;
            if (length > 1) {
                this.f13342a = split[length - 1];
                String[] split2 = this.f13342a.split("_");
                this.f13343b = split2[0];
                this.f13344c = split2[2];
                this.f13345d = split2[1];
                this.f13346e = Integer.parseInt(split2[3]);
                this.f13347f = Integer.parseInt(split2[4].split("\\.")[0]);
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "DexDownloadItem", "DexDownloadItem");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m11599a() {
        return this.f13348g;
    }

    /* renamed from: a */
    public final void m11598a(boolean z) {
        this.f13351j = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final String m11597b() {
        return this.f13349h;
    }

    /* renamed from: c */
    public final boolean m11596c() {
        return this.f13350i;
    }

    /* renamed from: d */
    public final boolean m11595d() {
        return this.f13351j;
    }
}
