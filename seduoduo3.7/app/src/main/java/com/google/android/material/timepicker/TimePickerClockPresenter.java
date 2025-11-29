package com.google.android.material.timepicker;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import com.google.android.material.C3162R;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;

/* loaded from: classes.dex */
public class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {

    /* renamed from: a */
    public static final String[] f23954a = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* renamed from: b */
    public static final String[] f23955b = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};

    /* renamed from: c */
    public static final String[] f23956c = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* renamed from: d */
    public TimePickerView f23957d;

    /* renamed from: e */
    public TimeModel f23958e;

    /* renamed from: f */
    public float f23959f;

    /* renamed from: g */
    public float f23960g;

    /* renamed from: h */
    public boolean f23961h = false;

    public TimePickerClockPresenter(TimePickerView timePickerView, TimeModel timeModel) {
        this.f23957d = timePickerView;
        this.f23958e = timeModel;
        m19454c();
    }

    /* renamed from: a */
    public final int m19461a() {
        return this.f23958e.f23949c == 1 ? 15 : 30;
    }

    /* renamed from: b */
    public final String[] m19456b() {
        return this.f23958e.f23949c == 1 ? f23955b : f23954a;
    }

    /* renamed from: c */
    public void m19454c() {
        if (this.f23958e.f23949c == 0) {
            this.f23957d.m19420g();
        }
        this.f23957d.m19434a((ClockHandView.OnRotateListener) this);
        this.f23957d.m19431a((TimePickerView.OnSelectionChange) this);
        this.f23957d.m19432a((TimePickerView.OnPeriodChangeListener) this);
        this.f23957d.m19435a((ClockHandView.OnActionUpListener) this);
        m19452e();
        invalidate();
    }

    /* renamed from: d */
    public final void m19453d() {
        TimePickerView timePickerView = this.f23957d;
        TimeModel timeModel = this.f23958e;
        timePickerView.m19437a(timeModel.f23953g, timeModel.m19470a(), this.f23958e.f23951e);
    }

    /* renamed from: e */
    public final void m19452e() {
        m19457a(f23954a, "%d");
        m19457a(f23955b, "%d");
        m19457a(f23956c, "%02d");
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void hide() {
        this.f23957d.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        this.f23960g = this.f23958e.m19470a() * m19461a();
        TimeModel timeModel = this.f23958e;
        this.f23959f = timeModel.f23951e * 6;
        m19458a(timeModel.f23952f, false);
        m19453d();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.f23957d.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    /* renamed from: a */
    public void mo19460a(float f, boolean z) {
        if (!this.f23961h) {
            TimeModel timeModel = this.f23958e;
            int i = timeModel.f23950d;
            int i2 = timeModel.f23951e;
            int round = Math.round(f);
            TimeModel timeModel2 = this.f23958e;
            if (timeModel2.f23952f == 12) {
                timeModel2.m19464c((round + 3) / 6);
                this.f23959f = (float) Math.floor(this.f23958e.f23951e * 6);
            } else {
                this.f23958e.m19465b((round + (m19461a() / 2)) / m19461a());
                this.f23960g = this.f23958e.m19470a() * m19461a();
            }
            if (!z) {
                m19453d();
                m19459a(i, i2);
            }
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnPeriodChangeListener
    /* renamed from: b */
    public void mo19416b(int i) {
        this.f23958e.m19463d(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnActionUpListener
    /* renamed from: b */
    public void mo19455b(float f, boolean z) {
        this.f23961h = true;
        TimeModel timeModel = this.f23958e;
        int i = timeModel.f23951e;
        int i2 = timeModel.f23950d;
        if (timeModel.f23952f == 10) {
            this.f23957d.m19427b(this.f23960g, false);
            if (!((AccessibilityManager) ContextCompat.m40147a(this.f23957d.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                m19458a(12, true);
            }
        } else {
            int round = Math.round(f);
            if (!z) {
                this.f23958e.m19464c(((round + 15) / 30) * 5);
                this.f23959f = this.f23958e.f23951e * 6;
            }
            this.f23957d.m19427b(this.f23959f, z);
        }
        this.f23961h = false;
        m19453d();
        m19459a(i2, i);
    }

    /* renamed from: a */
    public final void m19459a(int i, int i2) {
        TimeModel timeModel = this.f23958e;
        if (timeModel.f23951e != i2 || timeModel.f23950d != i) {
            this.f23957d.performHapticFeedback(Build.VERSION.SDK_INT >= 21 ? 4 : 1);
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    /* renamed from: a */
    public void mo19415a(int i) {
        m19458a(i, true);
    }

    /* renamed from: a */
    public void m19458a(int i, boolean z) {
        boolean z2 = i == 12;
        this.f23957d.m19429a(z2);
        this.f23958e.f23952f = i;
        this.f23957d.m19428a(z2 ? f23956c : m19456b(), z2 ? C3162R.string.material_minute_suffix : C3162R.string.material_hour_suffix);
        this.f23957d.m19427b(z2 ? this.f23959f : this.f23960g, z);
        this.f23957d.m19423d(i);
        TimePickerView timePickerView = this.f23957d;
        timePickerView.m19426b(new ClickActionDelegate(timePickerView.getContext(), C3162R.string.material_hour_selection));
        TimePickerView timePickerView2 = this.f23957d;
        timePickerView2.m19436a(new ClickActionDelegate(timePickerView2.getContext(), C3162R.string.material_minute_selection));
    }

    /* renamed from: a */
    public final void m19457a(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = TimeModel.m19467a(this.f23957d.getResources(), strArr[i], str);
        }
    }
}
