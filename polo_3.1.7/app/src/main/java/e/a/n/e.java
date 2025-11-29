package e.a.n;

import e.a.j.c;
import e.a.j.d;

/* compiled from: StaticCredentialsProvider.java */
/* loaded from: classes.dex */
public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final c f7631a;

    public e(c cVar) {
        this.f7631a = cVar;
    }

    @Override // e.a.j.d
    public c getCredentials() {
        return this.f7631a;
    }
}
