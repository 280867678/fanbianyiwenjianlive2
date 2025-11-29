package com.liulishuo.filedownloader.p248e;

import android.app.NotificationManager;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;

/* renamed from: com.liulishuo.filedownloader.e.a */
/* loaded from: classes2.dex */
public abstract class BaseNotificationItem {

    /* renamed from: a */
    private int f25205a;

    /* renamed from: b */
    private int f25206b;

    /* renamed from: c */
    private int f25207c;

    /* renamed from: d */
    private String f25208d;

    /* renamed from: e */
    private String f25209e;

    /* renamed from: f */
    private int f25210f = 0;

    /* renamed from: g */
    private int f25211g = 0;

    /* renamed from: h */
    private NotificationManager f25212h;

    /* renamed from: a */
    public abstract void m11425a(boolean z, int i, boolean z2);

    public BaseNotificationItem(int i, String str, String str2) {
        this.f25205a = i;
        this.f25208d = str;
        this.f25209e = str2;
    }

    /* renamed from: a */
    public void m11426a(boolean z) {
        m11425a(m11407j(), m11409h(), z);
    }

    /* renamed from: a */
    public void m11428a(int i, int i2) {
        this.f25206b = i;
        this.f25207c = i2;
        m11426a(true);
    }

    /* renamed from: a */
    public void m11429a(int i) {
        this.f25210f = i;
    }

    /* renamed from: a */
    public void m11430a() {
        m11421b().cancel(this.f25205a);
    }

    /* renamed from: b */
    protected NotificationManager m11421b() {
        if (this.f25212h == null) {
            this.f25212h = (NotificationManager) FileDownloadHelper.m11350a().getSystemService("notification");
        }
        return this.f25212h;
    }

    /* renamed from: c */
    public int m11418c() {
        return this.f25205a;
    }

    /* renamed from: b */
    public void m11420b(int i) {
        this.f25205a = i;
    }

    /* renamed from: d */
    public int m11416d() {
        return this.f25206b;
    }

    /* renamed from: c */
    public void m11417c(int i) {
        this.f25206b = i;
    }

    /* renamed from: e */
    public int m11413e() {
        return this.f25207c;
    }

    /* renamed from: d */
    public void m11415d(int i) {
        this.f25207c = i;
    }

    /* renamed from: f */
    public String m11411f() {
        return this.f25208d;
    }

    /* renamed from: a */
    public void m11427a(String str) {
        this.f25208d = str;
    }

    /* renamed from: g */
    public String m11410g() {
        return this.f25209e;
    }

    /* renamed from: b */
    public void m11419b(String str) {
        this.f25209e = str;
    }

    /* renamed from: h */
    public int m11409h() {
        int i = this.f25210f;
        this.f25211g = i;
        return i;
    }

    /* renamed from: e */
    public void m11412e(int i) {
        this.f25210f = i;
    }

    /* renamed from: i */
    public int m11408i() {
        return this.f25211g;
    }

    /* renamed from: j */
    public boolean m11407j() {
        return this.f25211g != this.f25210f;
    }
}
