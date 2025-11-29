package com.kwad.components.core.widget;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.utils.bc;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public final class a extends KSFrameLayout implements bc.a {

    /* renamed from: a  reason: collision with root package name */
    private AbstractC0298a f2990a;

    /* renamed from: b  reason: collision with root package name */
    private final View f2991b;
    private boolean c;
    private boolean d;
    private final bc e = new bc(this);
    private int f = 5;
    private boolean g;
    private long h;
    private final float i;
    private final int j;

    /* renamed from: com.kwad.components.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0298a {
        void a();
    }

    public a(Context context, View view) {
        super(context, view);
        this.f2991b = view;
        setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        float W = com.kwad.sdk.core.config.d.W();
        this.i = W;
        setVisiblePercent(W);
        float X = com.kwad.sdk.core.config.d.X();
        this.j = (int) ((X < 0.0f ? 1.0f : X) * 1000.0f);
    }

    private void d() {
        Message obtainMessage = this.e.obtainMessage();
        obtainMessage.what = 2;
        this.e.sendMessageDelayed(obtainMessage, this.j);
    }

    private void e() {
        this.e.removeCallbacksAndMessages(null);
        this.d = false;
    }

    private void f() {
        if (!this.d) {
            this.d = true;
            this.e.sendEmptyMessage(1);
        }
    }

    @Override // com.kwad.sdk.utils.bc.a
    public final void a(Message message) {
        if (this.c) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (!com.kwad.sdk.b.kwai.a.a(this.f2991b, (int) (this.i * 100.0f), false)) {
                this.f = 5;
                this.e.sendEmptyMessage(1);
                return;
            }
            AbstractC0298a abstractC0298a = this.f2990a;
            if (abstractC0298a == null) {
                return;
            }
            abstractC0298a.a();
            return;
        }
        com.kwad.sdk.core.d.b.a("AdExposureView", "handleMsg MSG_CHECKING");
        if (!com.kwad.sdk.b.kwai.a.a(this.f2991b, (int) (this.i * 100.0f), false)) {
            bc bcVar = this.e;
            int i2 = this.f;
            this.f = i2 - 1;
            bcVar.sendEmptyMessageDelayed(1, i2 > 0 ? 100L : 500L);
            return;
        }
        e();
        if (this.j != 0 && !this.g) {
            this.g = true;
            this.h = System.currentTimeMillis();
            d();
            return;
        }
        AbstractC0298a abstractC0298a2 = this.f2990a;
        if (abstractC0298a2 == null) {
            return;
        }
        abstractC0298a2.a();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.i
    public final void a(View view) {
        AbstractC0298a abstractC0298a;
        AbstractC0298a abstractC0298a2;
        super.a(view);
        if (this.j == 0 && (abstractC0298a2 = this.f2990a) != null) {
            abstractC0298a2.a();
        } else if (!this.g) {
            this.g = true;
            this.h = System.currentTimeMillis();
            e();
            d();
        } else if (System.currentTimeMillis() - this.h <= this.j || (abstractC0298a = this.f2990a) == null) {
        } else {
            abstractC0298a.a();
            e();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void a_() {
        super.a_();
        e();
        this.f = 0;
        this.h = 0L;
        this.c = true;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void b_() {
        super.b_();
        this.f = 5;
        this.c = false;
        this.g = false;
        f();
    }

    public final void c() {
        f();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.kwad.sdk.core.d.b.a("AdExposureView", "onWindowFocusChanged hasWindowFocus:" + z);
    }

    public final void setViewCallback(AbstractC0298a abstractC0298a) {
        this.f2990a = abstractC0298a;
    }
}
