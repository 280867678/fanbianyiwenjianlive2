package com.tencent.wxop.stat;

/* loaded from: classes5.dex */
public class StatAppMonitor implements Cloneable {
    public static final int FAILURE_RESULT_TYPE = 1;
    public static final int LOGIC_FAILURE_RESULT_TYPE = 2;
    public static final int SUCCESS_RESULT_TYPE = 0;

    /* renamed from: a */
    private String f46665a;

    /* renamed from: b */
    private long f46666b;

    /* renamed from: c */
    private long f46667c;

    /* renamed from: d */
    private int f46668d;

    /* renamed from: e */
    private long f46669e;

    /* renamed from: f */
    private int f46670f;

    /* renamed from: g */
    private int f46671g;

    public StatAppMonitor(String str) {
        this.f46665a = null;
        this.f46666b = 0L;
        this.f46667c = 0L;
        this.f46668d = 0;
        this.f46669e = 0L;
        this.f46670f = 0;
        this.f46671g = 1;
        this.f46665a = str;
    }

    public StatAppMonitor(String str, int i, int i2, long j, long j2, long j3, int i3) {
        this.f46665a = null;
        this.f46666b = 0L;
        this.f46667c = 0L;
        this.f46668d = 0;
        this.f46669e = 0L;
        this.f46670f = 0;
        this.f46671g = 1;
        this.f46665a = str;
        this.f46666b = j;
        this.f46667c = j2;
        this.f46668d = i;
        this.f46669e = j3;
        this.f46670f = i2;
        this.f46671g = i3;
    }

    public StatAppMonitor clone() {
        try {
            return (StatAppMonitor) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String getInterfaceName() {
        return this.f46665a;
    }

    public long getMillisecondsConsume() {
        return this.f46669e;
    }

    public long getReqSize() {
        return this.f46666b;
    }

    public long getRespSize() {
        return this.f46667c;
    }

    public int getResultType() {
        return this.f46668d;
    }

    public int getReturnCode() {
        return this.f46670f;
    }

    public int getSampling() {
        return this.f46671g;
    }

    public void setInterfaceName(String str) {
        this.f46665a = str;
    }

    public void setMillisecondsConsume(long j) {
        this.f46669e = j;
    }

    public void setReqSize(long j) {
        this.f46666b = j;
    }

    public void setRespSize(long j) {
        this.f46667c = j;
    }

    public void setResultType(int i) {
        this.f46668d = i;
    }

    public void setReturnCode(int i) {
        this.f46670f = i;
    }

    public void setSampling(int i) {
        if (i <= 0) {
            i = 1;
        }
        this.f46671g = i;
    }
}
