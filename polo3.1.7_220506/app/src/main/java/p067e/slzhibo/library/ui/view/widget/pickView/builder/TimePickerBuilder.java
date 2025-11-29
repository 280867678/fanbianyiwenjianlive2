package p067e.slzhibo.library.ui.view.widget.pickView.builder;

import android.content.Context;
import java.util.Calendar;
import p067e.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import p067e.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;

/* renamed from: e.t.a.h.f.k.x.b.b */
/* loaded from: classes2.dex */
public class TimePickerBuilder {

    /* renamed from: a */
    public PickerOptions f19749a = new PickerOptions(2);

    public TimePickerBuilder(Context context, OnTimeSelectListener hVar) {
        PickerOptions aVar = this.f19749a;
        aVar.f19766Q = context;
        aVar.f19778b = hVar;
    }

    /* renamed from: a */
    public TimePickerBuilder m1953a(boolean[] zArr) {
        this.f19749a.f19809t = zArr;
        return this;
    }

    /* renamed from: b */
    public TimePickerBuilder m1951b(String str) {
        this.f19749a.f19767R = str;
        return this;
    }

    /* renamed from: c */
    public TimePickerBuilder m1948c(String str) {
        this.f19749a.f19769T = str;
        return this;
    }

    /* renamed from: d */
    public TimePickerBuilder m1946d(int i) {
        this.f19749a.f19770U = i;
        return this;
    }

    /* renamed from: e */
    public TimePickerBuilder m1945e(int i) {
        this.f19749a.f19774Y = i;
        return this;
    }

    /* renamed from: f */
    public TimePickerBuilder m1944f(int i) {
        this.f19749a.f19772W = i;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1958a(String str) {
        this.f19749a.f19768S = str;
        return this;
    }

    /* renamed from: b */
    public TimePickerBuilder m1950b(boolean z) {
        this.f19749a.f19791h0 = z;
        return this;
    }

    /* renamed from: c */
    public TimePickerBuilder m1949c(int i) {
        this.f19749a.f19779b0 = i;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1959a(int i) {
        this.f19749a.f19773X = i;
        return this;
    }

    /* renamed from: b */
    public TimePickerBuilder m1952b(int i) {
        this.f19749a.f19771V = i;
        return this;
    }

    /* renamed from: c */
    public TimePickerBuilder m1947c(boolean z) {
        this.f19749a.f19793i0 = z;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1956a(Calendar calendar) {
        this.f19749a.f19810u = calendar;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1955a(Calendar calendar, Calendar calendar2) {
        PickerOptions aVar = this.f19749a;
        aVar.f19811v = calendar;
        aVar.f19812w = calendar2;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1954a(boolean z) {
        this.f19749a.f19815z = z;
        return this;
    }

    /* renamed from: a */
    public TimePickerBuilder m1957a(String str, String str2, String str3, String str4, String str5, String str6) {
        PickerOptions aVar = this.f19749a;
        aVar.f19751B = str;
        aVar.f19752C = str2;
        aVar.f19753D = str3;
        aVar.f19754E = str4;
        aVar.f19755F = str5;
        aVar.f19756G = str6;
        return this;
    }

    /* renamed from: a */
    public TimePickerView m1960a() {
        return new TimePickerView(this.f19749a);
    }
}
