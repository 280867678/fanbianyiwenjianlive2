package com;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;

/* compiled from: ۢۢۢۢۖۖۢۢۢۢۢۖۖۖۢۖۢۖۢۢۢۢۢۢۖۢۖۖۢۖ */
/* renamed from: com.fY */
/* loaded from: classes6.dex */
public final class C4683fY extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final AbstractC5904gl f13642b;

    /* renamed from: c */
    public final /* synthetic */ C5196ga f13643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4683fY(C5196ga gaVar, AbstractC5904gl glVar) {
        super("OkHttp %s", gaVar.m52363c());
        this.f13643c = gaVar;
        this.f13642b = glVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        boolean z;
        IOException e;
        C7952jb b;
        try {
            try {
                b = this.f13643c.m52364b();
            } catch (Throwable th) {
                C11479sF sFVar = this.f13643c.f15451a.f13222a;
                sFVar.m33465a(sFVar.f39288e, this, true);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            z = false;
        }
        if (this.f13643c.f15452b != null) {
            try {
                ((C5905gm) this.f13642b).m51310a(this.f13643c, b);
            } catch (IOException e3) {
                e = e3;
                z = true;
                if (z) {
                    C7631hx hxVar = C7631hx.f25459a;
                    hxVar.mo44268a(4, "Callback failure for " + this.f13643c.m52362d(), e);
                } else {
                    C5905gm gmVar = (C5905gm) this.f13642b;
                    if (gmVar != null) {
                        Handler handler = new Handler(Looper.getMainLooper());
                        AbstractC11423rC rCVar = gmVar.f16962a;
                        rCVar.getClass();
                        handler.post(new RunnableC4591ei(rCVar));
                    } else {
                        throw null;
                    }
                }
                C11479sF sFVar2 = this.f13643c.f15451a.f13222a;
                sFVar2.m33465a(sFVar2.f39288e, this, true);
                return;
            }
            C11479sF sFVar22 = this.f13643c.f15451a.f13222a;
            sFVar22.m33465a(sFVar22.f39288e, this, true);
            return;
        }
        throw null;
    }
}
