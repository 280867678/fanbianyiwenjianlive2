package com.gg.ssp.net.a;

import android.support.v4.app.NotificationCompat;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gg.ssp.net.x.n.db.annotation.Column;
import com.gg.ssp.net.x.n.db.annotation.Table;

@Table(name = "download", onCreated = "CREATE UNIQUE INDEX index_name ON download(label,fileSavePath)")
/* compiled from: DownloadInfo */
public class c {
    @Column(isId = true, name = "id")
    private long a;
    @Column(name = TransferTable.COLUMN_STATE)
    private e b = e.STOPPED;
    @Column(name = "url")
    private String c;
    @Column(name = "label")
    private String d;
    @Column(name = "fileSavePath")
    private String e;
    @Column(name = NotificationCompat.CATEGORY_PROGRESS)
    private int f;
    @Column(name = "fileLength")
    private long g;
    @Column(name = "autoResume")
    private boolean h;
    @Column(name = "autoRename")
    private boolean i;

    public e a() {
        return this.b;
    }

    public void a(e eVar) {
        this.b = eVar;
    }

    public String b() {
        return this.c;
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }

    public int d() {
        return this.f;
    }

    public void a(int i2) {
        this.f = i2;
    }

    public void a(long j) {
        this.g = j;
    }

    public boolean e() {
        return this.h;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public boolean f() {
        return this.i;
    }

    public void b(boolean z) {
        this.i = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }
}
