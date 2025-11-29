package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class OpenId {

    /* renamed from: a */
    long f27987a;

    /* renamed from: b */
    String f27988b;

    /* renamed from: c */
    String f27989c;

    /* renamed from: d */
    int f27990d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpenId(String str) {
        this.f27989c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo26492a(int i) {
        this.f27990d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo26493a(long j) {
        this.f27987a = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo26494a(String str) {
        this.f27988b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo26495a() {
        return this.f27987a > System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo26496b() {
        this.f27987a = 0L;
    }
}
