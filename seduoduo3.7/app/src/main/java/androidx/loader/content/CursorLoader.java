package androidx.loader.content;

import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.ContentResolverCompat;
import androidx.core.p007os.CancellationSignal;
import androidx.core.p007os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {

    /* renamed from: p */
    public final Loader<Cursor>.ForceLoadContentObserver f4709p;

    /* renamed from: q */
    public Uri f4710q;

    /* renamed from: r */
    public String[] f4711r;

    /* renamed from: s */
    public String f4712s;

    /* renamed from: t */
    public String[] f4713t;

    /* renamed from: u */
    public String f4714u;

    /* renamed from: v */
    public Cursor f4715v;

    /* renamed from: w */
    public CancellationSignal f4716w;

    /* renamed from: a */
    public void mo38134b(Cursor cursor) {
        if (!m38128h()) {
            Cursor cursor2 = this.f4715v;
            this.f4715v = cursor;
            if (m38127i()) {
                super.mo38134b((CursorLoader) cursor);
            }
            if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
                cursor2.close();
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: n */
    public void mo38122n() {
        super.mo38122n();
        mo38120p();
        Cursor cursor = this.f4715v;
        if (cursor != null && !cursor.isClosed()) {
            this.f4715v.close();
        }
        this.f4715v = null;
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: o */
    public void mo38121o() {
        Cursor cursor = this.f4715v;
        if (cursor != null) {
            mo38134b(cursor);
        }
        if (m38115u() || this.f4715v == null) {
            m38131e();
        }
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: p */
    public void mo38120p() {
        m38135b();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: v */
    public void mo38141v() {
        super.mo38141v();
        synchronized (this) {
            if (this.f4716w != null) {
                this.f4716w.m39898a();
            }
        }
    }

    /* renamed from: b */
    public void mo38142c(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: y */
    public Cursor mo38140y() {
        synchronized (this) {
            if (!m38147x()) {
                this.f4716w = new CancellationSignal();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor a = ContentResolverCompat.m40151a(m38130f().getContentResolver(), this.f4710q, this.f4711r, this.f4712s, this.f4713t, this.f4714u, this.f4716w);
            if (a != null) {
                try {
                    a.getCount();
                    a.registerContentObserver(this.f4709p);
                } catch (RuntimeException e) {
                    a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f4716w = null;
            }
            return a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f4716w = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo38136a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo38136a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f4710q);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f4711r));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f4712s);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f4713t));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f4714u);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f4715v);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f4724h);
    }
}
