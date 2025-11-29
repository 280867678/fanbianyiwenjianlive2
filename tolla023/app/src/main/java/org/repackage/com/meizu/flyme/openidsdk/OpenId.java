package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class OpenId {

    /* renamed from: a */
    long f31734a;

    /* renamed from: b */
    String f31735b;

    /* renamed from: c */
    String f31736c;

    /* renamed from: d */
    int f31737d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpenId(String str) {
        this.f31736c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m93a(int i) {
        this.f31737d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m92a(long j) {
        this.f31734a = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m91a(String str) {
        this.f31735b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m94a() {
        return this.f31734a > System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m90b() {
        this.f31734a = 0L;
    }
}
