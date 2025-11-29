package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class OpenId {

    /* renamed from: a */
    long f30836a;

    /* renamed from: b */
    String f30837b;

    /* renamed from: c */
    String f30838c;

    /* renamed from: d */
    int f30839d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpenId(String str) {
        this.f30838c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m93a(int i) {
        this.f30839d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m92a(long j) {
        this.f30836a = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m91a(String str) {
        this.f30837b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m94a() {
        return this.f30836a > System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m90b() {
        this.f30836a = 0L;
    }
}
