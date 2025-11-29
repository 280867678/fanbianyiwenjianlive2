package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.model.a */
/* loaded from: classes2.dex */
public class ConnectionModel {

    /* renamed from: a */
    public static final String f25384a = "id";

    /* renamed from: b */
    public static final String f25385b = "connectionIndex";

    /* renamed from: c */
    public static final String f25386c = "startOffset";

    /* renamed from: d */
    public static final String f25387d = "currentOffset";

    /* renamed from: e */
    public static final String f25388e = "endOffset";

    /* renamed from: f */
    private int f25389f;

    /* renamed from: g */
    private int f25390g;

    /* renamed from: h */
    private long f25391h;

    /* renamed from: i */
    private long f25392i;

    /* renamed from: j */
    private long f25393j;

    /* renamed from: a */
    public int m11145a() {
        return this.f25389f;
    }

    /* renamed from: a */
    public void m11144a(int i) {
        this.f25389f = i;
    }

    /* renamed from: b */
    public int m11141b() {
        return this.f25390g;
    }

    /* renamed from: b */
    public void m11140b(int i) {
        this.f25390g = i;
    }

    /* renamed from: c */
    public long m11138c() {
        return this.f25391h;
    }

    /* renamed from: a */
    public void m11143a(long j) {
        this.f25391h = j;
    }

    /* renamed from: d */
    public long m11136d() {
        return this.f25392i;
    }

    /* renamed from: b */
    public void m11139b(long j) {
        this.f25392i = j;
    }

    /* renamed from: e */
    public long m11135e() {
        return this.f25393j;
    }

    /* renamed from: c */
    public void m11137c(long j) {
        this.f25393j = j;
    }

    /* renamed from: f */
    public ContentValues m11134f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.f25389f));
        contentValues.put(f25385b, Integer.valueOf(this.f25390g));
        contentValues.put(f25386c, Long.valueOf(this.f25391h));
        contentValues.put(f25387d, Long.valueOf(this.f25392i));
        contentValues.put(f25388e, Long.valueOf(this.f25393j));
        return contentValues;
    }

    /* renamed from: a */
    public static long m11142a(List<ConnectionModel> list) {
        long j = 0;
        for (ConnectionModel aVar : list) {
            j += aVar.m11136d() - aVar.m11138c();
        }
        return j;
    }

    public String toString() {
        return FileDownloadUtils.m11304a("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.f25389f), Integer.valueOf(this.f25390g), Long.valueOf(this.f25391h), Long.valueOf(this.f25393j), Long.valueOf(this.f25392i));
    }
}
