package com.tencent.open.p413a;

import com.tencent.open.p413a.C4189d;
import com.zhihu.matisse.filter.Filter;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.b */
/* loaded from: classes.dex */
public class C4187b {

    /* renamed from: a */
    private static SimpleDateFormat f18869a = C4189d.C4193d.m5600a("yy.MM.dd.HH");

    /* renamed from: g */
    private File f18875g;

    /* renamed from: b */
    private String f18870b = "Tracer.File";

    /* renamed from: c */
    private int f18871c = Filter.MAX;

    /* renamed from: d */
    private int f18872d = Filter.MAX;

    /* renamed from: e */
    private int f18873e = 4096;

    /* renamed from: f */
    private long f18874f = 10000;

    /* renamed from: h */
    private int f18876h = 10;

    /* renamed from: i */
    private String f18877i = ".log";

    /* renamed from: j */
    private long f18878j = Long.MAX_VALUE;

    public C4187b(File file, int i, int i2, int i3, String str, long j, int i4, String str2, long j2) {
        m5625a(file);
        m5622b(i);
        m5627a(i2);
        m5618c(i3);
        m5624a(str);
        m5626a(j);
        m5614d(i4);
        m5620b(str2);
        m5621b(j2);
    }

    /* renamed from: a */
    public File m5628a() {
        return m5617c(System.currentTimeMillis());
    }

    /* renamed from: c */
    private File m5617c(long j) {
        File b = m5623b();
        try {
            return new File(b, m5616c(m5613d(j)));
        } catch (Throwable th) {
            th.printStackTrace();
            return b;
        }
    }

    /* renamed from: d */
    private String m5613d(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return new SimpleDateFormat("yy.MM.dd.HH").format(instance.getTime());
    }

    /* renamed from: c */
    private String m5616c(String str) {
        return "com.tencent.mobileqq_connectSdk." + str + ".log";
    }

    /* renamed from: b */
    public File m5623b() {
        File e = m5612e();
        e.mkdirs();
        return e;
    }

    /* renamed from: c */
    public String m5619c() {
        return this.f18870b;
    }

    /* renamed from: a */
    public void m5624a(String str) {
        this.f18870b = str;
    }

    /* renamed from: a */
    public void m5627a(int i) {
        this.f18871c = i;
    }

    /* renamed from: b */
    public void m5622b(int i) {
        this.f18872d = i;
    }

    /* renamed from: d */
    public int m5615d() {
        return this.f18873e;
    }

    /* renamed from: c */
    public void m5618c(int i) {
        this.f18873e = i;
    }

    /* renamed from: a */
    public void m5626a(long j) {
        this.f18874f = j;
    }

    /* renamed from: e */
    public File m5612e() {
        return this.f18875g;
    }

    /* renamed from: a */
    public void m5625a(File file) {
        this.f18875g = file;
    }

    /* renamed from: f */
    public int m5611f() {
        return this.f18876h;
    }

    /* renamed from: d */
    public void m5614d(int i) {
        this.f18876h = i;
    }

    /* renamed from: b */
    public void m5620b(String str) {
        this.f18877i = str;
    }

    /* renamed from: b */
    public void m5621b(long j) {
        this.f18878j = j;
    }
}
