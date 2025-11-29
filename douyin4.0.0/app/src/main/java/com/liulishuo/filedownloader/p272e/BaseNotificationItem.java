package com.liulishuo.filedownloader.p272e;

import android.app.NotificationManager;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;

/* renamed from: com.liulishuo.filedownloader.e.a */
/* loaded from: classes2.dex */
public abstract class BaseNotificationItem {

    /* renamed from: a */
    private int f27389a;

    /* renamed from: b */
    private int f27390b;

    /* renamed from: c */
    private int f27391c;

    /* renamed from: d */
    private String f27392d;

    /* renamed from: e */
    private String f27393e;

    /* renamed from: f */
    private int f27394f = 0;

    /* renamed from: g */
    private int f27395g = 0;

    /* renamed from: h */
    private NotificationManager f27396h;

    /* renamed from: a */
    public abstract void m13827a(boolean z, int i, boolean z2);

    public BaseNotificationItem(int i, String str, String str2) {
        this.f27389a = i;
        this.f27392d = str;
        this.f27393e = str2;
    }

    /* renamed from: a */
    public void m13828a(boolean z) {
        m13827a(m13809j(), m13811h(), z);
    }

    /* renamed from: a */
    public void m13830a(int i, int i2) {
        this.f27390b = i;
        this.f27391c = i2;
        m13828a(true);
    }

    /* renamed from: a */
    public void m13831a(int i) {
        this.f27394f = i;
    }

    /* renamed from: a */
    public void m13832a() {
        m13823b().cancel(this.f27389a);
    }

    /* renamed from: b */
    protected NotificationManager m13823b() {
        if (this.f27396h == null) {
            this.f27396h = (NotificationManager) FileDownloadHelper.m13752a().getSystemService("notification");
        }
        return this.f27396h;
    }

    /* renamed from: c */
    public int m13820c() {
        return this.f27389a;
    }

    /* renamed from: b */
    public void m13822b(int i) {
        this.f27389a = i;
    }

    /* renamed from: d */
    public int m13818d() {
        return this.f27390b;
    }

    /* renamed from: c */
    public void m13819c(int i) {
        this.f27390b = i;
    }

    /* renamed from: e */
    public int m13815e() {
        return this.f27391c;
    }

    /* renamed from: d */
    public void m13817d(int i) {
        this.f27391c = i;
    }

    /* renamed from: f */
    public String m13813f() {
        return this.f27392d;
    }

    /* renamed from: a */
    public void m13829a(String str) {
        this.f27392d = str;
    }

    /* renamed from: g */
    public String m13812g() {
        return this.f27393e;
    }

    /* renamed from: b */
    public void m13821b(String str) {
        this.f27393e = str;
    }

    /* renamed from: h */
    public int m13811h() {
        int i = this.f27394f;
        this.f27395g = i;
        return i;
    }

    /* renamed from: e */
    public void m13814e(int i) {
        this.f27394f = i;
    }

    /* renamed from: i */
    public int m13810i() {
        return this.f27395g;
    }

    /* renamed from: j */
    public boolean m13809j() {
        return this.f27395g != this.f27394f;
    }
}
