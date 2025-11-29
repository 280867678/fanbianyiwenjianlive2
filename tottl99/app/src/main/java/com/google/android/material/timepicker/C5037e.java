package com.google.android.material.timepicker;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.C0453b;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p118i.p119a.p166b.C2539j;

/* renamed from: com.google.android.material.timepicker.e */
/* loaded from: classes.dex */
class C5037e implements ClockHandView.AbstractC5019d, TimePickerView.AbstractC5030g, TimePickerView.AbstractC5029f, ClockHandView.AbstractC5018c, AbstractC5038f {

    /* renamed from: a */
    private static final String[] f19586a = {"12", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* renamed from: b */
    private static final String[] f19587b = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};

    /* renamed from: c */
    private static final String[] f19588c = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* renamed from: d */
    private TimePickerView f19589d;

    /* renamed from: e */
    private C5035d f19590e;

    /* renamed from: f */
    private float f19591f;

    /* renamed from: g */
    private float f19592g;

    /* renamed from: h */
    private boolean f19593h = false;

    public C5037e(TimePickerView timePickerView, C5035d c5035d) {
        this.f19589d = timePickerView;
        this.f19590e = c5035d;
        mo18375h();
    }

    /* renamed from: f */
    private int m22549f() {
        return this.f19590e.f19581c == 1 ? 15 : 30;
    }

    /* renamed from: g */
    private String[] m22550g() {
        return this.f19590e.f19581c == 1 ? f19587b : f19586a;
    }

    /* renamed from: i */
    private void m22551i(int i, int i2) {
        C5035d c5035d = this.f19590e;
        if (c5035d.f19583e == i2 && c5035d.f19582d == i) {
            return;
        }
        this.f19589d.performHapticFeedback(Build.VERSION.SDK_INT >= 21 ? 4 : 1);
    }

    /* renamed from: k */
    private void m22552k() {
        TimePickerView timePickerView = this.f19589d;
        C5035d c5035d = this.f19590e;
        timePickerView.mo18346R(c5035d.f19585g, c5035d.mo18360D(), this.f19590e.f19583e);
    }

    /* renamed from: l */
    private void m22553l() {
        m22554m(f19586a, "%d");
        m22554m(f19587b, "%d");
        m22554m(f19588c, "%02d");
    }

    /* renamed from: m */
    private void m22554m(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = C5035d.m22538C(this.f19589d.getResources(), strArr[i], str);
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5019d
    /* renamed from: a */
    public void mo18312a(float f, boolean z) {
        if (this.f19593h) {
            return;
        }
        C5035d c5035d = this.f19590e;
        int i = c5035d.f19582d;
        int i2 = c5035d.f19583e;
        int round = Math.round(f);
        C5035d c5035d2 = this.f19590e;
        if (c5035d2.f19584f == 12) {
            c5035d2.mo18364I((round + 3) / 6);
            this.f19591f = (float) Math.floor(this.f19590e.f19583e * 6);
        } else {
            this.f19590e.mo18363H((round + (m22549f() / 2)) / m22549f());
            this.f19592g = this.f19590e.mo18360D() * m22549f();
        }
        if (z) {
            return;
        }
        m22552k();
        m22551i(i, i2);
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    /* renamed from: b */
    public void mo18374b() {
        this.f19592g = this.f19590e.mo18360D() * m22549f();
        C5035d c5035d = this.f19590e;
        this.f19591f = c5035d.f19583e * 6;
        mo18377j(c5035d.f19584f, false);
        m22552k();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5018c
    /* renamed from: c */
    public void mo18329c(float f, boolean z) {
        this.f19593h = true;
        C5035d c5035d = this.f19590e;
        int i = c5035d.f19583e;
        int i2 = c5035d.f19582d;
        if (c5035d.f19584f == 10) {
            this.f19589d.mo18337G(this.f19592g, false);
            if (!((AccessibilityManager) C0453b.m2471g(this.f19589d.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                mo18377j(12, true);
            }
        } else {
            int round = Math.round(f);
            if (!z) {
                this.f19590e.mo18364I(((round + 15) / 30) * 5);
                this.f19591f = this.f19590e.f19583e * 6;
            }
            this.f19589d.mo18337G(this.f19591f, z);
        }
        this.f19593h = false;
        m22552k();
        m22551i(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5029f
    /* renamed from: d */
    public void mo18352d(int i) {
        this.f19590e.mo18365J(i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5030g
    /* renamed from: e */
    public void mo18353e(int i) {
        mo18377j(i, true);
    }

    /* renamed from: h */
    public void mo18375h() {
        if (this.f19590e.f19581c == 0) {
            this.f19589d.mo18345Q();
        }
        this.f19589d.mo18334D(this);
        this.f19589d.mo18343M(this);
        this.f19589d.mo18342L(this);
        this.f19589d.mo18340J(this);
        m22553l();
        mo18374b();
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    public void hide() {
        this.f19589d.setVisibility(8);
    }

    /* renamed from: j */
    void mo18377j(int i, boolean z) {
        boolean z2 = i == 12;
        this.f19589d.mo18336F(z2);
        this.f19590e.f19584f = i;
        this.f19589d.mo18344O(z2 ? f19588c : m22550g(), z2 ? C2539j.f11120l : C2539j.f11118j);
        this.f19589d.mo18337G(z2 ? this.f19591f : this.f19592g, z);
        this.f19589d.mo18335E(i);
        this.f19589d.mo18339I(new C5031a(this.f19589d.getContext(), C2539j.f11117i));
        this.f19589d.mo18338H(new C5031a(this.f19589d.getContext(), C2539j.f11119k));
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    public void show() {
        this.f19589d.setVisibility(0);
    }
}
