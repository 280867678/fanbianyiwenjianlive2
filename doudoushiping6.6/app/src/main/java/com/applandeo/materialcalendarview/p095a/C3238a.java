package com.applandeo.materialcalendarview.p095a;

import android.content.Context;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import com.applandeo.materialcalendarview.C3271k;
import com.applandeo.materialcalendarview.p096b.AbstractC3252h;
import com.applandeo.materialcalendarview.p096b.AbstractC3254j;
import com.applandeo.materialcalendarview.p097c.C3258b;
import java.util.Calendar;
import java.util.List;

/* renamed from: com.applandeo.materialcalendarview.a.a */
/* loaded from: classes2.dex */
public class C3238a {

    /* renamed from: a */
    private Context f9704a;

    /* renamed from: b */
    private C3258b f9705b;

    public C3238a(Context context, AbstractC3254j jVar) {
        this.f9704a = context;
        this.f9705b = new C3258b(context);
        this.f9705b.m61196a(1);
        this.f9705b.setOnSelectDateListener(jVar);
    }

    /* renamed from: a */
    public C3271k m61279a() {
        return m61274b().m61125a();
    }

    /* renamed from: b */
    public C3271k m61274b() {
        return new C3271k(this.f9704a, this.f9705b);
    }

    /* renamed from: a */
    public C3238a m61278a(int i) {
        this.f9705b.m61196a(i);
        return this;
    }

    /* renamed from: a */
    public C3238a m61276a(Calendar calendar) {
        this.f9705b.m61194a(calendar);
        return this;
    }

    /* renamed from: b */
    public C3238a m61273b(@AbstractC0239m int i) {
        this.f9705b.m61191b(i);
        return this;
    }

    /* renamed from: c */
    public C3238a m61270c(@AbstractC0239m int i) {
        this.f9705b.m61186c(i);
        return this;
    }

    /* renamed from: d */
    public C3238a m61268d(@AbstractC0242p int i) {
        this.f9705b.m61195a(ContextCompat.getDrawable(this.f9704a, i));
        return this;
    }

    /* renamed from: e */
    public C3238a m61267e(@AbstractC0242p int i) {
        this.f9705b.m61190b(ContextCompat.getDrawable(this.f9704a, i));
        return this;
    }

    /* renamed from: f */
    public C3238a m61266f(@AbstractC0239m int i) {
        this.f9705b.m61183d(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: g */
    public C3238a m61265g(@AbstractC0239m int i) {
        this.f9705b.m61180e(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: h */
    public C3238a m61264h(@AbstractC0239m int i) {
        this.f9705b.m61178f(i);
        return this;
    }

    /* renamed from: b */
    public C3238a m61271b(Calendar calendar) {
        this.f9705b.m61189b(calendar);
        return this;
    }

    /* renamed from: c */
    public C3238a m61269c(Calendar calendar) {
        this.f9705b.m61185c(calendar);
        return this;
    }

    /* renamed from: a */
    public C3238a m61275a(List<Calendar> list) {
        this.f9705b.m61188b(list);
        return this;
    }

    /* renamed from: a */
    public C3238a m61277a(AbstractC3252h hVar) {
        this.f9705b.setOnPreviousPageChangeListener(hVar);
        return this;
    }

    /* renamed from: b */
    public C3238a m61272b(AbstractC3252h hVar) {
        this.f9705b.setOnForwardPageChangeListener(hVar);
        return this;
    }

    /* renamed from: i */
    public C3238a m61263i(@AbstractC0239m int i) {
        this.f9705b.m61174h(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: j */
    public C3238a m61262j(@AbstractC0239m int i) {
        this.f9705b.m61170j(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: k */
    public C3238a m61261k(@AbstractC0239m int i) {
        this.f9705b.m61172i(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: l */
    public C3238a m61260l(@AbstractC0239m int i) {
        this.f9705b.m61168k(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: m */
    public C3238a m61259m(int i) {
        this.f9705b.m61166l(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: n */
    public C3238a m61258n(int i) {
        this.f9705b.m61164m(ContextCompat.getColor(this.f9704a, i));
        return this;
    }

    /* renamed from: o */
    public C3238a m61257o(int i) {
        this.f9705b.m61162n(ContextCompat.getColor(this.f9704a, i));
        return this;
    }
}
