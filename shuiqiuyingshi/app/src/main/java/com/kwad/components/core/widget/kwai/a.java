package com.kwad.components.core.widget.kwai;

import android.os.Message;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.utils.ad;
import com.kwad.sdk.utils.bc;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public abstract class a implements com.kwad.sdk.core.g.a, bc.a {
    private Set<com.kwad.sdk.core.g.b> c;
    private final View d;
    private final int e;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f3016b = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    protected final bc f3015a = new bc(this);

    public a(View view, int i) {
        this.d = view;
        this.e = i;
    }

    private void a(boolean z) {
        Set<com.kwad.sdk.core.g.b> set = this.c;
        if (set == null) {
            return;
        }
        for (com.kwad.sdk.core.g.b bVar : set) {
            if (bVar != null) {
                if (z) {
                    bVar.m_();
                } else {
                    bVar.b();
                }
            }
        }
    }

    private void g() {
        if (!this.f3016b.getAndSet(true)) {
            a(true);
        }
    }

    private void h() {
        if (this.f3016b.getAndSet(false)) {
            a(false);
        }
    }

    @Override // com.kwad.sdk.utils.bc.a
    public final void a(Message message) {
        if (message.what == 666) {
            if (a()) {
                g();
            } else {
                h();
            }
            this.f3015a.sendEmptyMessageDelayed(TTAdConstant.STYLE_SIZE_RADIO_2_3, 500L);
        }
    }

    @Override // com.kwad.sdk.core.g.a
    public final void a(com.kwad.sdk.core.g.b bVar) {
        ad.a();
        if (bVar == null) {
            return;
        }
        if (a()) {
            bVar.m_();
        } else {
            bVar.b();
        }
        if (this.c == null) {
            this.c = new HashSet();
        }
        this.c.add(bVar);
    }

    public abstract boolean a();

    public final void b() {
        this.f3015a.removeMessages(TTAdConstant.STYLE_SIZE_RADIO_2_3);
        this.f3015a.sendEmptyMessage(TTAdConstant.STYLE_SIZE_RADIO_2_3);
    }

    @Override // com.kwad.sdk.core.g.a
    public final void b(com.kwad.sdk.core.g.b bVar) {
        Set<com.kwad.sdk.core.g.b> set;
        ad.a();
        if (bVar == null || (set = this.c) == null) {
            return;
        }
        set.remove(bVar);
    }

    public final void c() {
        this.f3015a.removeCallbacksAndMessages(null);
    }

    public final boolean d() {
        return com.kwad.sdk.b.kwai.a.a(this.d, this.e, false);
    }

    @Override // com.kwad.sdk.core.g.a
    public final boolean e() {
        return this.f3016b.get();
    }

    public final void f() {
        c();
        Set<com.kwad.sdk.core.g.b> set = this.c;
        if (set != null) {
            set.clear();
        }
    }
}
