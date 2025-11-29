package com.tencent.liteav.p372c;

import com.tencent.liteav.basic.log.TXCLog;

/* renamed from: com.tencent.liteav.c.c */
/* loaded from: classes5.dex */
public class C12567c {

    /* renamed from: b */
    private static C12567c f43327b;

    /* renamed from: a */
    private final String f43328a = "CutTimeConfig";

    /* renamed from: c */
    private long f43329c = -1;

    /* renamed from: d */
    private long f43330d = -1;

    /* renamed from: e */
    private long f43331e = -1;

    /* renamed from: f */
    private long f43332f = -1;

    /* renamed from: a */
    public static C12567c m29503a() {
        if (f43327b == null) {
            synchronized (C12567c.class) {
                if (f43327b == null) {
                    f43327b = new C12567c();
                }
            }
        }
        return f43327b;
    }

    /* renamed from: a */
    public void m29502a(long j, long j2) {
        if (j < 0 || j2 < 0) {
            TXCLog.m29916e("CutTimeConfig", "setCutTimeUs, startTimeUs or endTimeUs < 0");
        } else if (j >= j2) {
            TXCLog.m29916e("CutTimeConfig", "setCutTimeUs, start time >= end time, ignore");
        } else {
            this.f43329c = j;
            this.f43330d = j2;
        }
    }

    /* renamed from: b */
    public void m29500b(long j, long j2) {
        if (j < 0 || j2 < 0) {
            TXCLog.m29916e("CutTimeConfig", "setPlayTimeUs, startTimeUs or endTimeUs < 0");
        } else if (j >= j2) {
            TXCLog.m29916e("CutTimeConfig", "setPlayTimeUs, start time >= end time, ignore");
        } else {
            this.f43331e = j;
            this.f43332f = j2;
        }
    }

    /* renamed from: b */
    public long m29501b() {
        return this.f43329c;
    }

    /* renamed from: c */
    public long m29499c() {
        return this.f43330d;
    }

    /* renamed from: d */
    public long m29498d() {
        return this.f43331e;
    }

    /* renamed from: e */
    public long m29497e() {
        return this.f43332f;
    }

    /* renamed from: f */
    public long m29496f() {
        if (this.f43329c < 0) {
            this.f43329c = 0L;
        }
        return this.f43329c;
    }

    /* renamed from: g */
    public long m29495g() {
        if (this.f43330d < 0) {
            this.f43330d = 0L;
        }
        return this.f43330d;
    }

    /* renamed from: h */
    public void m29494h() {
        this.f43329c = -1L;
        this.f43330d = -1L;
        this.f43331e = -1L;
        this.f43332f = -1L;
    }
}
