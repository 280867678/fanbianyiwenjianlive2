package com;

import android.content.Context;
import android.util.Log;
import arm.he;
import com.alipay.sdk.util.C2794j;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۖۢۢۖۖۖۖۢۢۢۖۖۖۢۖۖۖۢۖۖۢۖۖۢۢۖۖۖۖۢ */
/* renamed from: com.fK */
/* loaded from: classes6.dex */
public class C4669fK extends ComponentCallbacksC4668fJ {

    /* renamed from: Y */
    public final C8578oL f13619Y;

    /* renamed from: Z */
    public final AbstractC3948cO f13620Z = new C4666fH(this);

    /* renamed from: a0 */
    public final Set<he> f13621a0 = new HashSet();

    /* renamed from: b0 */
    public C4669fK f13622b0;

    /* renamed from: c0 */
    public ComponentCallbacks2C11272po f13623c0;

    /* renamed from: d0 */
    public ComponentCallbacksC4668fJ f13624d0;

    public C4669fK() {
        C8578oL oLVar = new C8578oL();
        this.f13619Y = oLVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.fJ] */
    @Override // com.ComponentCallbacksC4668fJ
    /* renamed from: a */
    public void mo55137a(Context context) {
        super.mo55137a(context);
        C4669fK fKVar = this;
        while (true) {
            ?? r0 = fKVar.f13615w;
            if (r0 == 0) {
                break;
            }
            fKVar = r0;
        }
        LayoutInflater$Factory2C15815tp tpVar = fKVar.f13610r;
        if (tpVar == null) {
            Log.isLoggable("SupportRMFragment", 5);
            return;
        }
        try {
            m55136a(m55148g(), tpVar);
        } catch (IllegalStateException unused) {
            Log.isLoggable("SupportRMFragment", 5);
        }
    }

    @Override // com.ComponentCallbacksC4668fJ
    /* renamed from: r */
    public void mo55135r() {
        super.mo55135r();
        this.f13619Y.m42110a();
        m55130w();
    }

    @Override // com.ComponentCallbacksC4668fJ
    /* renamed from: s */
    public void mo55134s() {
        this.f13577G = true;
        this.f13624d0 = null;
        m55130w();
    }

    @Override // com.ComponentCallbacksC4668fJ
    /* renamed from: t */
    public void mo55133t() {
        this.f13577G = true;
        this.f13619Y.m42109b();
    }

    @Override // com.ComponentCallbacksC4668fJ
    public String toString() {
        return super.toString() + "{parent=" + m55131v() + C2794j.f5766d;
    }

    @Override // com.ComponentCallbacksC4668fJ
    /* renamed from: u */
    public void mo55132u() {
        this.f13577G = true;
        this.f13619Y.m42108c();
    }

    /* renamed from: v */
    public final ComponentCallbacksC4668fJ m55131v() {
        ComponentCallbacksC4668fJ fJVar = this.f13615w;
        return fJVar != null ? fJVar : this.f13624d0;
    }

    /* renamed from: w */
    public final void m55130w() {
        C4669fK fKVar = this.f13622b0;
        if (fKVar != null) {
            fKVar.f13621a0.remove(this);
            this.f13622b0 = null;
        }
    }

    /* renamed from: a */
    public final void m55136a(Context context, AbstractC11483sJ sJVar) {
        m55130w();
        C4369dI dIVar = ComponentCallbacks2C7966jp.m43692a(context).f26031f;
        if (dIVar != null) {
            C4669fK a = dIVar.m55998a(sJVar, (ComponentCallbacksC4668fJ) null, C4369dI.m55995d(context));
            this.f13622b0 = a;
            if (!equals(a)) {
                this.f13622b0.f13621a0.add(this);
                return;
            }
            return;
        }
        throw null;
    }
}
