package d.k.a.d.a.c;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import d.k.a.d.a.i.f;

/* compiled from: TableStatements.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f9833a;

    /* renamed from: b  reason: collision with root package name */
    private final String f9834b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f9835c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f9836d;

    /* renamed from: e  reason: collision with root package name */
    private SQLiteStatement f9837e;

    /* renamed from: f  reason: collision with root package name */
    private SQLiteStatement f9838f;

    /* renamed from: g  reason: collision with root package name */
    private SQLiteStatement f9839g;

    public d(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        this.f9833a = sQLiteDatabase;
        this.f9834b = str;
        this.f9835c = strArr;
        this.f9836d = strArr2;
    }

    public SQLiteStatement a() {
        if (this.f9837e == null) {
            SQLiteStatement compileStatement = this.f9833a.compileStatement(f.a("INSERT INTO ", this.f9834b, this.f9835c));
            synchronized (this) {
                if (this.f9837e == null) {
                    this.f9837e = compileStatement;
                }
            }
            if (this.f9837e != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f9837e;
    }

    public SQLiteStatement b() {
        if (this.f9839g == null) {
            SQLiteStatement compileStatement = this.f9833a.compileStatement(f.a(this.f9834b, this.f9836d));
            synchronized (this) {
                if (this.f9839g == null) {
                    this.f9839g = compileStatement;
                }
            }
            if (this.f9839g != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f9839g;
    }

    public SQLiteStatement c() {
        if (this.f9838f == null) {
            SQLiteStatement compileStatement = this.f9833a.compileStatement(f.a(this.f9834b, this.f9835c, this.f9836d));
            synchronized (this) {
                if (this.f9838f == null) {
                    this.f9838f = compileStatement;
                }
            }
            if (this.f9838f != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f9838f;
    }
}
