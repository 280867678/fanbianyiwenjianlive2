package b.b.a.d;

import b.b.a.a.a;
import b.b.a.b.i;
import b.b.a.n;

/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f101b;

    public d(e eVar, i iVar, n nVar) {
        this.f100a = iVar;
        this.f101b = nVar;
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        if (exc != null) {
            this.f100a.a(exc);
            return;
        }
        try {
            this.f100a.a((i) this.f101b);
        } catch (Exception e) {
            this.f100a.a(e);
        }
    }
}
