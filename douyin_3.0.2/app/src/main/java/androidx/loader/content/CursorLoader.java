package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContentResolverCompat;
import androidx.core.p030os.CancellationSignal;
import androidx.core.p030os.OperationCanceledException;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* renamed from: androidx.loader.content.b */
/* loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {

    /* renamed from: h */
    final Loader<Cursor>.C0719a f5636h = new Loader.C0719a();

    /* renamed from: i */
    Uri f5637i;

    /* renamed from: j */
    String[] f5638j;

    /* renamed from: k */
    String f5639k;

    /* renamed from: l */
    String[] f5640l;

    /* renamed from: m */
    String f5641m;

    /* renamed from: n */
    Cursor f5642n;

    /* renamed from: o */
    CancellationSignal f5643o;

    /* renamed from: i */
    public Cursor mo33332d() {
        synchronized (this) {
            if (!m33347g()) {
                this.f5643o = new CancellationSignal();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor a = ContentResolverCompat.m35943a(m33303s().getContentResolver(), this.f5637i, this.f5638j, this.f5639k, this.f5640l, this.f5641m, this.f5643o);
            if (a != null) {
                try {
                    a.getCount();
                    a.registerContentObserver(this.f5636h);
                } catch (RuntimeException e) {
                    a.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f5643o = null;
            }
            return a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f5643o = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: f */
    public void mo33331f() {
        super.mo33331f();
        synchronized (this) {
            if (this.f5643o != null) {
                this.f5643o.m35529c();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo33309b(Cursor cursor) {
        if (!m33299w()) {
            Cursor cursor2 = this.f5642n;
            this.f5642n = cursor;
            if (m33301u()) {
                super.mo33309b((CursorLoader) cursor);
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
        this.f5637i = uri;
        this.f5638j = strArr;
        this.f5639k = str;
        this.f5640l = strArr2;
        this.f5641m = str2;
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: j */
    protected void mo33307j() {
        Cursor cursor = this.f5642n;
        if (cursor != null) {
            mo33309b(cursor);
        }
        if (m33320E() || this.f5642n == null) {
            m33296z();
        }
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: k */
    protected void mo33306k() {
        m33297y();
    }

    /* renamed from: b */
    public void mo33338a(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    /* renamed from: l */
    public void mo33305l() {
        super.mo33305l();
        mo33306k();
        Cursor cursor = this.f5642n;
        if (cursor != null && !cursor.isClosed()) {
            this.f5642n.close();
        }
        this.f5642n = null;
    }

    @NonNull
    /* renamed from: m */
    public Uri m33329m() {
        return this.f5637i;
    }

    /* renamed from: a */
    public void m33339a(@NonNull Uri uri) {
        this.f5637i = uri;
    }

    @Nullable
    /* renamed from: n */
    public String[] m33328n() {
        return this.f5638j;
    }

    /* renamed from: a */
    public void m33336a(@Nullable String[] strArr) {
        this.f5638j = strArr;
    }

    @Nullable
    /* renamed from: o */
    public String m33327o() {
        return this.f5639k;
    }

    /* renamed from: a */
    public void m33337a(@Nullable String str) {
        this.f5639k = str;
    }

    @Nullable
    /* renamed from: p */
    public String[] m33326p() {
        return this.f5640l;
    }

    /* renamed from: b */
    public void m33333b(@Nullable String[] strArr) {
        this.f5640l = strArr;
    }

    @Nullable
    /* renamed from: q */
    public String m33325q() {
        return this.f5641m;
    }

    /* renamed from: b */
    public void m33334b(@Nullable String str) {
        this.f5641m = str;
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo33312a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo33312a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f5637i);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f5638j));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f5639k);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f5640l));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f5641m);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f5642n);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f5651w);
    }
}
