package com.google.android.material.timepicker;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.C0464b;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p118i.p119a.p166b.C2557j;

/* renamed from: com.google.android.material.timepicker.e */
/* loaded from: classes.dex */
class C5061e implements ClockHandView.AbstractC5043d, TimePickerView.AbstractC5054g, TimePickerView.AbstractC5053f, ClockHandView.AbstractC5042c, AbstractC5062f {

    /* renamed from: a */
    private static final String[] f19599a = {"12", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* renamed from: b */
    private static final String[] f19600b = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};

    /* renamed from: c */
    private static final String[] f19601c = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* renamed from: d */
    private TimePickerView f19602d;

    /* renamed from: e */
    private C5059d f19603e;

    /* renamed from: f */
    private float f19604f;

    /* renamed from: g */
    private float f19605g;

    /* renamed from: h */
    private boolean f19606h = false;

    public C5061e(TimePickerView timePickerView, C5059d c5059d) {
        this.f19602d = timePickerView;
        this.f19603e = c5059d;
        m8541h();
    }

    /* renamed from: f */
    private int m8543f() {
        return this.f19603e.f19594c == 1 ? 15 : 30;
    }

    /* renamed from: g */
    private String[] m8542g() {
        return this.f19603e.f19594c == 1 ? f19600b : f19599a;
    }

    /* renamed from: i */
    private void m8540i(int i, int i2) {
        C5059d c5059d = this.f19603e;
        if (c5059d.f19596e == i2 && c5059d.f19595d == i) {
            return;
        }
        this.f19602d.performHapticFeedback(Build.VERSION.SDK_INT >= 21 ? 4 : 1);
    }

    /* renamed from: k */
    private void m8538k() {
        TimePickerView timePickerView = this.f19602d;
        C5059d c5059d = this.f19603e;
        timePickerView.m8567R(c5059d.f19598g, c5059d.m8556D(), this.f19603e.f19596e);
    }

    /* renamed from: l */
    private void m8537l() {
        m8536m(f19599a, "%d");
        m8536m(f19600b, "%d");
        m8536m(f19601c, "%02d");
    }

    /* renamed from: m */
    private void m8536m(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = C5059d.m8557C(this.f19602d.getResources(), strArr[i], str);
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5043d
    /* renamed from: a */
    public void mo8546a(float f, boolean z) {
        if (this.f19606h) {
            return;
        }
        C5059d c5059d = this.f19603e;
        int i = c5059d.f19595d;
        int i2 = c5059d.f19596e;
        int round = Math.round(f);
        C5059d c5059d2 = this.f19603e;
        if (c5059d2.f19597f == 12) {
            c5059d2.m8551I((round + 3) / 6);
            this.f19604f = (float) Math.floor(this.f19603e.f19596e * 6);
        } else {
            this.f19603e.m8552H((round + (m8543f() / 2)) / m8543f());
            this.f19605g = this.f19603e.m8556D() * m8543f();
        }
        if (z) {
            return;
        }
        m8538k();
        m8540i(i, i2);
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    /* renamed from: b */
    public void mo8530b() {
        this.f19605g = this.f19603e.m8556D() * m8543f();
        C5059d c5059d = this.f19603e;
        this.f19604f = c5059d.f19596e * 6;
        m8539j(c5059d.f19597f, false);
        m8538k();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5042c
    /* renamed from: c */
    public void mo8545c(float f, boolean z) {
        this.f19606h = true;
        C5059d c5059d = this.f19603e;
        int i = c5059d.f19596e;
        int i2 = c5059d.f19595d;
        if (c5059d.f19597f == 10) {
            this.f19602d.m8578G(this.f19605g, false);
            if (!((AccessibilityManager) C0464b.m24642g(this.f19602d.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                m8539j(12, true);
            }
        } else {
            int round = Math.round(f);
            if (!z) {
                this.f19603e.m8551I(((round + 15) / 30) * 5);
                this.f19604f = this.f19603e.f19596e * 6;
            }
            this.f19602d.m8578G(this.f19604f, z);
        }
        this.f19606h = false;
        m8538k();
        m8540i(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5053f
    /* renamed from: d */
    public void mo8544d(int i) {
        this.f19603e.m8550J(i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5054g
    /* renamed from: e */
    public void mo8527e(int i) {
        m8539j(i, true);
    }

    /* renamed from: h */
    public void m8541h() {
        if (this.f19603e.f19594c == 0) {
            this.f19602d.m8568Q();
        }
        this.f19602d.m8581D(this);
        this.f19602d.m8572M(this);
        this.f19602d.m8573L(this);
        this.f19602d.m8575J(this);
        m8537l();
        mo8530b();
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    public void hide() {
        this.f19602d.setVisibility(8);
    }

    /* renamed from: j */
    void m8539j(int i, boolean z) {
        boolean z2 = i == 12;
        this.f19602d.m8579F(z2);
        this.f19603e.f19597f = i;
        this.f19602d.m8570O(z2 ? f19601c : m8542g(), z2 ? C2557j.f11126l : C2557j.f11124j);
        this.f19602d.m8578G(z2 ? this.f19604f : this.f19605g, z);
        this.f19602d.m8580E(i);
        this.f19602d.m8576I(new C5055a(this.f19602d.getContext(), C2557j.f11123i));
        this.f19602d.m8577H(new C5055a(this.f19602d.getContext(), C2557j.f11125k));
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    public void show() {
        this.f19602d.setVisibility(0);
    }
}
