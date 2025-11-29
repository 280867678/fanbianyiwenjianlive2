package p006b.p053n.p055b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.C0463a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p006b.p028g.p034h.C1038a;
import p006b.p028g.p034h.C1041c;
import p006b.p053n.p055b.C1238c;

/* renamed from: b.n.b.b */
/* loaded from: classes.dex */
public class C1237b extends AbstractC1235a<Cursor> {

    /* renamed from: p */
    final C1238c<Cursor>.C1239a f6060p = new C1238c.C1239a();

    /* renamed from: q */
    Uri f6061q;

    /* renamed from: r */
    String[] f6062r;

    /* renamed from: s */
    String f6063s;

    /* renamed from: t */
    String[] f6064t;

    /* renamed from: u */
    String f6065u;

    /* renamed from: v */
    Cursor f6066v;

    /* renamed from: w */
    C1038a f6067w;

    public C1237b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f6061q = uri;
        this.f6062r = strArr;
        this.f6063s = str;
        this.f6064t = strArr2;
        this.f6065u = str2;
    }

    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: H */
    public void mo21186f(Cursor cursor) {
        if (m21181k()) {
            if (cursor == null) {
                return;
            }
            cursor.close();
            return;
        }
        Cursor cursor2 = this.f6066v;
        this.f6066v = cursor;
        if (m21180l()) {
            super.mo21186f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1235a
    /* renamed from: I */
    public Cursor mo21197E() {
        synchronized (this) {
            if (m21200D()) {
                throw new C1041c();
            }
            this.f6067w = new C1038a();
        }
        try {
            Cursor m24649a = C0463a.m24649a(m21183i().getContentResolver(), this.f6061q, this.f6062r, this.f6063s, this.f6064t, this.f6065u, this.f6067w);
            if (m24649a != null) {
                try {
                    m24649a.getCount();
                    m24649a.registerContentObserver(this.f6060p);
                } catch (RuntimeException e) {
                    m24649a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f6067w = null;
            }
            return m24649a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f6067w = null;
                throw th;
            }
        }
    }

    @Override // p006b.p053n.p055b.AbstractC1235a
    /* renamed from: J */
    public void mo21196F(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1235a, p006b.p053n.p055b.C1238c
    @Deprecated
    /* renamed from: g */
    public void mo21185g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo21185g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f6061q);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f6062r));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f6063s);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f6064t));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f6065u);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f6066v);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f6075h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: q */
    public void mo21175q() {
        super.mo21175q();
        mo21173s();
        Cursor cursor = this.f6066v;
        if (cursor != null && !cursor.isClosed()) {
            this.f6066v.close();
        }
        this.f6066v = null;
    }

    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: r */
    protected void mo21174r() {
        Cursor cursor = this.f6066v;
        if (cursor != null) {
            mo21186f(cursor);
        }
        if (m21168x() || this.f6066v == null) {
            m21184h();
        }
    }

    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: s */
    protected void mo21173s() {
        m21190b();
    }

    @Override // p006b.p053n.p055b.AbstractC1235a
    /* renamed from: z */
    public void mo21192z() {
        super.mo21192z();
        synchronized (this) {
            C1038a c1038a = this.f6067w;
            if (c1038a != null) {
                c1038a.m21944a();
            }
        }
    }
}
