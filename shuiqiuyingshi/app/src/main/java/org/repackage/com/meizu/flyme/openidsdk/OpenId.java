package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes5.dex */
class OpenId {

    /* renamed from: a  reason: collision with root package name */
    long f5331a;

    /* renamed from: b  reason: collision with root package name */
    String f5332b;
    String c;
    int d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpenId(String str) {
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        this.d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.f5331a = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.f5332b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f5331a > System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f5331a = 0L;
    }
}
