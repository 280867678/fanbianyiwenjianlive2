package com.tencent.wxop.stat;

/* loaded from: classes5.dex */
public class StatSpecifyReportedInfo {

    /* renamed from: a */
    private String f46742a = null;

    /* renamed from: b */
    private String f46743b = null;

    /* renamed from: c */
    private String f46744c = null;

    /* renamed from: d */
    private boolean f46745d = false;

    /* renamed from: e */
    private boolean f46746e = false;

    public String getAppKey() {
        return this.f46742a;
    }

    public String getInstallChannel() {
        return this.f46743b;
    }

    public String getVersion() {
        return this.f46744c;
    }

    public boolean isImportant() {
        return this.f46746e;
    }

    public boolean isSendImmediately() {
        return this.f46745d;
    }

    public void setAppKey(String str) {
        this.f46742a = str;
    }

    public void setImportant(boolean z) {
        this.f46746e = z;
    }

    public void setInstallChannel(String str) {
        this.f46743b = str;
    }

    public void setSendImmediately(boolean z) {
        this.f46745d = z;
    }

    public void setVersion(String str) {
        this.f46744c = str;
    }

    public String toString() {
        return "StatSpecifyReportedInfo [appKey=" + this.f46742a + ", installChannel=" + this.f46743b + ", version=" + this.f46744c + ", sendImmediately=" + this.f46745d + ", isImportant=" + this.f46746e + "]";
    }
}
