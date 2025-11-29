package p006b.p053n.p055b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.C0463a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p006b.p028g.p034h.C1046a;
import p006b.p028g.p034h.C1049c;
import p006b.p053n.p055b.C1246c;

/* renamed from: b.n.b.b */
/* loaded from: classes.dex */
public class C1245b extends AbstractC1243a<Cursor> {

    /* renamed from: p */
    final C1246c<Cursor>.C1247a f6045p = new C1246c.C1247a();

    /* renamed from: q */
    Uri f6046q;

    /* renamed from: r */
    String[] f6047r;

    /* renamed from: s */
    String f6048s;

    /* renamed from: t */
    String[] f6049t;

    /* renamed from: u */
    String f6050u;

    /* renamed from: v */
    Cursor f6051v;

    /* renamed from: w */
    C1046a f6052w;

    public C1245b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f6046q = uri;
        this.f6047r = strArr;
        this.f6048s = str;
        this.f6049t = strArr2;
        this.f6050u = str2;
    }

    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: H */
    public void mo22231f(Cursor cursor) {
        if (m22226k()) {
            if (cursor == null) {
                return;
            }
            cursor.close();
            return;
        }
        Cursor cursor2 = this.f6051v;
        this.f6051v = cursor;
        if (m22225l()) {
            super.mo22231f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1243a
    /* renamed from: I */
    public Cursor mo22242E() {
        synchronized (this) {
            if (m22245D()) {
                throw new C1049c();
            }
            this.f6052w = new C1046a();
        }
        try {
            Cursor m25684a = C0463a.m25684a(m22228i().getContentResolver(), this.f6046q, this.f6047r, this.f6048s, this.f6049t, this.f6050u, this.f6052w);
            if (m25684a != null) {
                try {
                    m25684a.getCount();
                    m25684a.registerContentObserver(this.f6045p);
                } catch (RuntimeException e) {
                    m25684a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f6052w = null;
            }
            return m25684a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f6052w = null;
                throw th;
            }
        }
    }

    @Override // p006b.p053n.p055b.AbstractC1243a
    /* renamed from: J */
    public void mo22241F(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1243a, p006b.p053n.p055b.C1246c
    @Deprecated
    /* renamed from: g */
    public void mo22230g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo22230g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f6046q);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f6047r));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f6048s);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f6049t));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f6050u);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f6051v);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f6060h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: q */
    public void mo22220q() {
        super.mo22220q();
        mo22218s();
        Cursor cursor = this.f6051v;
        if (cursor != null && !cursor.isClosed()) {
            this.f6051v.close();
        }
        this.f6051v = null;
    }

    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: r */
    protected void mo22219r() {
        Cursor cursor = this.f6051v;
        if (cursor != null) {
            mo22231f(cursor);
        }
        if (m22213x() || this.f6051v == null) {
            m22229h();
        }
    }

    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: s */
    protected void mo22218s() {
        m22235b();
    }

    @Override // p006b.p053n.p055b.AbstractC1243a
    /* renamed from: z */
    public void mo22237z() {
        super.mo22237z();
        synchronized (this) {
            C1046a c1046a = this.f6052w;
            if (c1046a != null) {
                c1046a.m22989a();
            }
        }
    }
}
