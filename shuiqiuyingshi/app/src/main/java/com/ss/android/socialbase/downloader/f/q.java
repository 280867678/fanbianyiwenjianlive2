package com.ss.android.socialbase.downloader.f;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UrlRecord.java */
/* loaded from: classes6.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    final String f4685a;

    /* renamed from: b  reason: collision with root package name */
    final String f4686b;
    final String c;
    final boolean d;
    private final List<m> e;
    private int f;
    private boolean g;
    private int h;
    private String i;
    private final AtomicLong j;

    public q(String str, boolean z) {
        this.e = new ArrayList();
        this.j = new AtomicLong();
        this.f4685a = str;
        this.d = z;
        this.f4686b = null;
        this.c = null;
    }

    public q(String str, String str2) {
        this.e = new ArrayList();
        this.j = new AtomicLong();
        this.f4685a = str;
        this.d = false;
        this.f4686b = str2;
        this.c = a(str2);
    }

    private String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                int lastIndexOf = str.lastIndexOf(Consts.DOT);
                if (lastIndexOf > 0 && lastIndexOf < str.length()) {
                    return str.substring(0, lastIndexOf);
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public synchronized void a(m mVar) {
        this.e.add(mVar);
    }

    public synchronized void b(m mVar) {
        try {
            this.e.remove(mVar);
        } catch (Throwable unused) {
        }
    }

    public synchronized int a() {
        return this.e.size();
    }

    public synchronized void b() {
        this.f++;
        this.g = true;
    }

    public synchronized void c() {
        this.g = false;
    }

    public synchronized boolean d() {
        return this.g;
    }

    public void a(long j) {
        this.j.addAndGet(j);
    }

    public int hashCode() {
        if (this.h == 0) {
            this.h = e().hashCode();
        }
        return this.h;
    }

    private String e() {
        if (this.i == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f4685a);
            sb.append("_");
            String str = this.f4686b;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("_");
            sb.append(this.d);
            this.i = sb.toString();
        }
        return this.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return e().equals(((q) obj).e());
        }
        return false;
    }

    public String toString() {
        return "UrlRecord{url='" + this.f4685a + "', ip='" + this.f4686b + "', ipFamily='" + this.c + "', isMainUrl=" + this.d + ", failedTimes=" + this.f + ", isCurrentFailed=" + this.g + '}';
    }
}
