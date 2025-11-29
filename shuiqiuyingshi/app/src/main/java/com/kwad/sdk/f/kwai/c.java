package com.kwad.sdk.f.kwai;

/* loaded from: classes6.dex */
public final class c implements Comparable<c> {

    /* renamed from: a  reason: collision with root package name */
    private String f3620a;
    private boolean f;
    private int g;
    private float e = -1.0f;
    private int c = 20;

    /* renamed from: b  reason: collision with root package name */
    private int f3621b = 3;
    private StringBuffer d = new StringBuffer();

    public c(String str) {
        this.f3620a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(c cVar) {
        return (int) (this.e - cVar.e);
    }

    public final int a() {
        return this.f3621b;
    }

    public final void a(float f) {
        this.e = f;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(boolean z) {
        this.f = z;
    }

    public final String b() {
        return this.f3620a;
    }

    public final boolean c() {
        return this.f;
    }

    public final float d() {
        return this.e;
    }

    public final int e() {
        return this.g;
    }

    public final String toString() {
        return "PingNetEntity{ip='" + this.f3620a + "', pingCount=" + this.f3621b + ", pingWaitTime=" + this.c + ", pingTime='" + this.e + " ms', success=" + this.f + '}';
    }
}
