package com.google.android.material.timepicker;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.C0464b;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p120j.p121a.p168b.C2581j;

/* renamed from: com.google.android.material.timepicker.e */
/* loaded from: classes.dex */
class C5134e implements ClockHandView.AbstractC5116d, TimePickerView.AbstractC5127g, TimePickerView.AbstractC5126f, ClockHandView.AbstractC5115c, AbstractC5135f {

    /* renamed from: a */
    private static final String[] f19772a = {"12", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* renamed from: b */
    private static final String[] f19773b = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};

    /* renamed from: c */
    private static final String[] f19774c = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* renamed from: d */
    private TimePickerView f19775d;

    /* renamed from: e */
    private C5132d f19776e;

    /* renamed from: f */
    private float f19777f;

    /* renamed from: g */
    private float f19778g;

    /* renamed from: h */
    private boolean f19779h = false;

    public C5134e(TimePickerView timePickerView, C5132d c5132d) {
        this.f19775d = timePickerView;
        this.f19776e = c5132d;
        m9451h();
    }

    /* renamed from: f */
    private int m9453f() {
        return this.f19776e.f19767c == 1 ? 15 : 30;
    }

    /* renamed from: g */
    private String[] m9452g() {
        return this.f19776e.f19767c == 1 ? f19773b : f19772a;
    }

    /* renamed from: i */
    private void m9450i(int i, int i2) {
        C5132d c5132d = this.f19776e;
        if (c5132d.f19769e == i2 && c5132d.f19768d == i) {
            return;
        }
        this.f19775d.performHapticFeedback(Build.VERSION.SDK_INT >= 21 ? 4 : 1);
    }

    /* renamed from: k */
    private void m9448k() {
        TimePickerView timePickerView = this.f19775d;
        C5132d c5132d = this.f19776e;
        timePickerView.m9477R(c5132d.f19771g, c5132d.m9466D(), this.f19776e.f19769e);
    }

    /* renamed from: l */
    private void m9447l() {
        m9446m(f19772a, "%d");
        m9446m(f19773b, "%d");
        m9446m(f19774c, "%02d");
    }

    /* renamed from: m */
    private void m9446m(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = C5132d.m9467C(this.f19775d.getResources(), strArr[i], str);
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5116d
    /* renamed from: a */
    public void mo9456a(float f, boolean z) {
        if (this.f19779h) {
            return;
        }
        C5132d c5132d = this.f19776e;
        int i = c5132d.f19768d;
        int i2 = c5132d.f19769e;
        int round = Math.round(f);
        C5132d c5132d2 = this.f19776e;
        if (c5132d2.f19770f == 12) {
            c5132d2.m9461I((round + 3) / 6);
            this.f19777f = (float) Math.floor(this.f19776e.f19769e * 6);
        } else {
            this.f19776e.m9462H((round + (m9453f() / 2)) / m9453f());
            this.f19778g = this.f19776e.m9466D() * m9453f();
        }
        if (z) {
            return;
        }
        m9448k();
        m9450i(i, i2);
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    /* renamed from: b */
    public void mo9440b() {
        this.f19778g = this.f19776e.m9466D() * m9453f();
        C5132d c5132d = this.f19776e;
        this.f19777f = c5132d.f19769e * 6;
        m9449j(c5132d.f19770f, false);
        m9448k();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5115c
    /* renamed from: c */
    public void mo9455c(float f, boolean z) {
        this.f19779h = true;
        C5132d c5132d = this.f19776e;
        int i = c5132d.f19769e;
        int i2 = c5132d.f19768d;
        if (c5132d.f19770f == 10) {
            this.f19775d.m9488G(this.f19778g, false);
            if (!((AccessibilityManager) C0464b.m25677g(this.f19775d.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                m9449j(12, true);
            }
        } else {
            int round = Math.round(f);
            if (!z) {
                this.f19776e.m9461I(((round + 15) / 30) * 5);
                this.f19777f = this.f19776e.f19769e * 6;
            }
            this.f19775d.m9488G(this.f19777f, z);
        }
        this.f19779h = false;
        m9448k();
        m9450i(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5126f
    /* renamed from: d */
    public void mo9454d(int i) {
        this.f19776e.m9460J(i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5127g
    /* renamed from: e */
    public void mo9437e(int i) {
        m9449j(i, true);
    }

    /* renamed from: h */
    public void m9451h() {
        if (this.f19776e.f19767c == 0) {
            this.f19775d.m9478Q();
        }
        this.f19775d.m9491D(this);
        this.f19775d.m9482M(this);
        this.f19775d.m9483L(this);
        this.f19775d.m9485J(this);
        m9447l();
        mo9440b();
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    public void hide() {
        this.f19775d.setVisibility(8);
    }

    /* renamed from: j */
    void m9449j(int i, boolean z) {
        boolean z2 = i == 12;
        this.f19775d.m9489F(z2);
        this.f19776e.f19770f = i;
        this.f19775d.m9480O(z2 ? f19774c : m9452g(), z2 ? C2581j.f11154l : C2581j.f11152j);
        this.f19775d.m9488G(z2 ? this.f19777f : this.f19778g, z);
        this.f19775d.m9490E(i);
        this.f19775d.m9486I(new C5128a(this.f19775d.getContext(), C2581j.f11151i));
        this.f19775d.m9487H(new C5128a(this.f19775d.getContext(), C2581j.f11153k));
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    public void show() {
        this.f19775d.setVisibility(0);
    }
}
