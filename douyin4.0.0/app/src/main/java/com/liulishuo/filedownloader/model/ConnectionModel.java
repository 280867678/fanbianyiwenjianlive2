package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.model.a */
/* loaded from: classes2.dex */
public class ConnectionModel {

    /* renamed from: a */
    public static final String f27568a = "id";

    /* renamed from: b */
    public static final String f27569b = "connectionIndex";

    /* renamed from: c */
    public static final String f27570c = "startOffset";

    /* renamed from: d */
    public static final String f27571d = "currentOffset";

    /* renamed from: e */
    public static final String f27572e = "endOffset";

    /* renamed from: f */
    private int f27573f;

    /* renamed from: g */
    private int f27574g;

    /* renamed from: h */
    private long f27575h;

    /* renamed from: i */
    private long f27576i;

    /* renamed from: j */
    private long f27577j;

    /* renamed from: a */
    public int m13547a() {
        return this.f27573f;
    }

    /* renamed from: a */
    public void m13546a(int i) {
        this.f27573f = i;
    }

    /* renamed from: b */
    public int m13543b() {
        return this.f27574g;
    }

    /* renamed from: b */
    public void m13542b(int i) {
        this.f27574g = i;
    }

    /* renamed from: c */
    public long m13540c() {
        return this.f27575h;
    }

    /* renamed from: a */
    public void m13545a(long j) {
        this.f27575h = j;
    }

    /* renamed from: d */
    public long m13538d() {
        return this.f27576i;
    }

    /* renamed from: b */
    public void m13541b(long j) {
        this.f27576i = j;
    }

    /* renamed from: e */
    public long m13537e() {
        return this.f27577j;
    }

    /* renamed from: c */
    public void m13539c(long j) {
        this.f27577j = j;
    }

    /* renamed from: f */
    public ContentValues m13536f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.f27573f));
        contentValues.put(f27569b, Integer.valueOf(this.f27574g));
        contentValues.put(f27570c, Long.valueOf(this.f27575h));
        contentValues.put(f27571d, Long.valueOf(this.f27576i));
        contentValues.put(f27572e, Long.valueOf(this.f27577j));
        return contentValues;
    }

    /* renamed from: a */
    public static long m13544a(List<ConnectionModel> list) {
        long j = 0;
        for (ConnectionModel aVar : list) {
            j += aVar.m13538d() - aVar.m13540c();
        }
        return j;
    }

    public String toString() {
        return FileDownloadUtils.m13706a("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.f27573f), Integer.valueOf(this.f27574g), Long.valueOf(this.f27575h), Long.valueOf(this.f27577j), Long.valueOf(this.f27576i));
    }
}
