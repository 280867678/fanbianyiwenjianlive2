package p006b.p053n.p055b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.C0452a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p034h.C1023c;
import p006b.p053n.p055b.C1220c;

/* renamed from: b.n.b.b */
/* loaded from: classes.dex */
public class C1219b extends AbstractC1217a<Cursor> {

    /* renamed from: p */
    final C1220c<Cursor>.C1221a f6054p = new C1220c.C1221a();

    /* renamed from: q */
    Uri f6055q;

    /* renamed from: r */
    String[] f6056r;

    /* renamed from: s */
    String f6057s;

    /* renamed from: t */
    String[] f6058t;

    /* renamed from: u */
    String f6059u;

    /* renamed from: v */
    Cursor f6060v;

    /* renamed from: w */
    C1020a f6061w;

    public C1219b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f6055q = uri;
        this.f6056r = strArr;
        this.f6057s = str;
        this.f6058t = strArr2;
        this.f6059u = str2;
    }

    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: H */
    public void mo6323f(Cursor cursor) {
        if (mo6335k()) {
            if (cursor == null) {
                return;
            }
            cursor.close();
            return;
        }
        Cursor cursor2 = this.f6060v;
        this.f6060v = cursor;
        if (mo6336l()) {
            super.mo6323f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1217a
    /* renamed from: I */
    public Cursor mo6308E() {
        synchronized (this) {
            if (mo6307D()) {
                throw new C1023c();
            }
            this.f6061w = new C1020a();
        }
        try {
            Cursor m2464a = C0452a.m2464a(mo6333i().getContentResolver(), this.f6055q, this.f6056r, this.f6057s, this.f6058t, this.f6059u, this.f6061w);
            if (m2464a != null) {
                try {
                    m2464a.getCount();
                    m2464a.registerContentObserver(this.f6054p);
                } catch (RuntimeException e) {
                    m2464a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f6061w = null;
            }
            return m2464a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f6061w = null;
                throw th;
            }
        }
    }

    @Override // p006b.p053n.p055b.AbstractC1217a
    /* renamed from: J */
    public void mo6309F(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p006b.p053n.p055b.AbstractC1217a, p006b.p053n.p055b.C1220c
    @Deprecated
    /* renamed from: g */
    public void mo6311g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo6311g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f6055q);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f6056r));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f6057s);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f6058t));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f6059u);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f6060v);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f6069h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: q */
    public void mo6324q() {
        super.mo6324q();
        mo6326s();
        Cursor cursor = this.f6060v;
        if (cursor != null && !cursor.isClosed()) {
            this.f6060v.close();
        }
        this.f6060v = null;
    }

    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: r */
    protected void mo6325r() {
        Cursor cursor = this.f6060v;
        if (cursor != null) {
            mo6323f(cursor);
        }
        if (mo6344x() || this.f6060v == null) {
            mo6332h();
        }
    }

    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: s */
    protected void mo6326s() {
        mo6328b();
    }

    @Override // p006b.p053n.p055b.AbstractC1217a
    /* renamed from: z */
    public void mo6314z() {
        super.mo6314z();
        synchronized (this) {
            C1020a c1020a = this.f6061w;
            if (c1020a != null) {
                c1020a.mo5836a();
            }
        }
    }
}
