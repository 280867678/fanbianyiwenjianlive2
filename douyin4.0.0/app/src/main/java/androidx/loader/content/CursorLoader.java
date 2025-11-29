package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContentResolverCompat;
import androidx.core.p033os.CancellationSignal;
import androidx.core.p033os.OperationCanceledException;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* renamed from: androidx.loader.content.b */
/* loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {

    /* renamed from: h */
    final Loader<Cursor>.C0845a f7079h = new Loader.C0845a();

    /* renamed from: i */
    Uri f7080i;

    /* renamed from: j */
    String[] f7081j;

    /* renamed from: k */
    String f7082k;

    /* renamed from: l */
    String[] f7083l;

    /* renamed from: m */
    String f7084m;

    /* renamed from: n */
    Cursor f7085n;

    /* renamed from: o */
    CancellationSignal f7086o;

    /* renamed from: i */
    public Cursor mo37030d() {
        synchronized (this) {
            if (!m37045g()) {
                this.f7086o = new CancellationSignal();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor a = ContentResolverCompat.m39739a(m37001s().getContentResolver(), this.f7080i, this.f7081j, this.f7082k, this.f7083l, this.f7084m, this.f7086o);
            if (a != null) {
                try {
                    a.getCount();
                    a.registerContentObserver(this.f7079h);
                } catch (RuntimeException e) {
                    a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f7086o = null;
            }
            return a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f7086o = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: f */
    public void mo37029f() {
        super.mo37029f();
        synchronized (this) {
            if (this.f7086o != null) {
                this.f7086o.m39301c();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo37007b(Cursor cursor) {
        if (!m36997w()) {
            Cursor cursor2 = this.f7085n;
            this.f7085n = cursor;
            if (m36999u()) {
                super.mo37007b((CursorLoader) cursor);
            }
            if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
                cursor2.close();
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    public CursorLoader(@NonNull Context context) {
        super(context);
    }

    public CursorLoader(@NonNull Context context, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        super(context);
        this.f7080i = uri;
        this.f7081j = strArr;
        this.f7082k = str;
        this.f7083l = strArr2;
        this.f7084m = str2;
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: j */
    protected void mo37005j() {
        Cursor cursor = this.f7085n;
        if (cursor != null) {
            mo37007b(cursor);
        }
        if (m37018E() || this.f7085n == null) {
            m36994z();
        }
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: k */
    protected void mo37004k() {
        m36995y();
    }

    /* renamed from: b */
    public void mo37036a(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    /* renamed from: l */
    public void mo37003l() {
        super.mo37003l();
        mo37004k();
        Cursor cursor = this.f7085n;
        if (cursor != null && !cursor.isClosed()) {
            this.f7085n.close();
        }
        this.f7085n = null;
    }

    @NonNull
    /* renamed from: m */
    public Uri m37027m() {
        return this.f7080i;
    }

    /* renamed from: a */
    public void m37037a(@NonNull Uri uri) {
        this.f7080i = uri;
    }

    @Nullable
    /* renamed from: n */
    public String[] m37026n() {
        return this.f7081j;
    }

    /* renamed from: a */
    public void m37034a(@Nullable String[] strArr) {
        this.f7081j = strArr;
    }

    @Nullable
    /* renamed from: o */
    public String m37025o() {
        return this.f7082k;
    }

    /* renamed from: a */
    public void m37035a(@Nullable String str) {
        this.f7082k = str;
    }

    @Nullable
    /* renamed from: p */
    public String[] m37024p() {
        return this.f7083l;
    }

    /* renamed from: b */
    public void m37031b(@Nullable String[] strArr) {
        this.f7083l = strArr;
    }

    @Nullable
    /* renamed from: q */
    public String m37023q() {
        return this.f7084m;
    }

    /* renamed from: b */
    public void m37032b(@Nullable String str) {
        this.f7084m = str;
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo37010a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo37010a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f7080i);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f7081j));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f7082k);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f7083l));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f7084m);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f7085n);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f7094w);
    }
}
