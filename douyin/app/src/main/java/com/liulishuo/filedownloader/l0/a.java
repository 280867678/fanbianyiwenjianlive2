package com.liulishuo.filedownloader.l0;

import android.app.NotificationManager;
import com.liulishuo.filedownloader.n0.d;

/* compiled from: BaseNotificationItem.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private int f7932a;

    /* renamed from: b  reason: collision with root package name */
    private int f7933b;

    /* renamed from: c  reason: collision with root package name */
    private int f7934c;

    /* renamed from: d  reason: collision with root package name */
    private String f7935d;
    private String e;
    private int f = 0;
    private int g = 0;
    private NotificationManager h;

    public a(int i, String str, String str2) {
        this.f7932a = i;
        this.f7935d = str;
        this.e = str2;
    }

    public void a(boolean z) {
        a(j(), g(), z);
    }

    public abstract void a(boolean z, int i, boolean z2);

    public void b(int i) {
        this.f7933b = i;
    }

    public int c() {
        return this.f7932a;
    }

    public void d(int i) {
        this.f7934c = i;
    }

    public void e(int i) {
        this.f = i;
    }

    public int f() {
        return this.f7933b;
    }

    public int g() {
        int i = this.f;
        this.g = i;
        return i;
    }

    public String h() {
        return this.f7935d;
    }

    public int i() {
        return this.f7934c;
    }

    public boolean j() {
        return this.g != this.f;
    }

    public void a(int i, int i2) {
        this.f7933b = i;
        this.f7934c = i2;
        a(true);
    }

    public void b(String str) {
        this.f7935d = str;
    }

    public void c(int i) {
        this.f = i;
    }

    public int d() {
        return this.g;
    }

    protected NotificationManager e() {
        if (this.h == null) {
            this.h = (NotificationManager) d.a().getSystemService("notification");
        }
        return this.h;
    }

    public String b() {
        return this.e;
    }

    public void a() {
        e().cancel(this.f7932a);
    }

    public void a(int i) {
        this.f7932a = i;
    }

    public void a(String str) {
        this.e = str;
    }
}
