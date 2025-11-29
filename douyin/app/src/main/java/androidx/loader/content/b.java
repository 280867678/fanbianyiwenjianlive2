package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.OperationCanceledException;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* compiled from: CursorLoader.java */
/* loaded from: classes.dex */
public class b extends a<Cursor> {
    final c<Cursor>.a r = new c.a();
    Uri s;
    String[] t;
    String u;
    String[] v;
    String w;
    Cursor x;
    androidx.core.os.b y;

    public b(@NonNull Context context) {
        super(context);
    }

    @Nullable
    public String[] C() {
        return this.t;
    }

    @Nullable
    public String D() {
        return this.u;
    }

    @Nullable
    public String[] E() {
        return this.v;
    }

    @Nullable
    public String F() {
        return this.w;
    }

    @NonNull
    public Uri G() {
        return this.s;
    }

    /* renamed from: a */
    public void b(Cursor cursor) {
        if (!i()) {
            Cursor cursor2 = this.x;
            this.x = cursor;
            if (j()) {
                super.b((b) cursor);
            }
            if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
                cursor2.close();
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.c
    public void o() {
        super.o();
        q();
        Cursor cursor = this.x;
        if (cursor != null && !cursor.isClosed()) {
            this.x.close();
        }
        this.x = null;
    }

    @Override // androidx.loader.content.c
    protected void p() {
        Cursor cursor = this.x;
        if (cursor != null) {
            b(cursor);
        }
        if (v() || this.x == null) {
            e();
        }
    }

    @Override // androidx.loader.content.c
    protected void q() {
        b();
    }

    @Override // androidx.loader.content.a
    public void w() {
        super.w();
        synchronized (this) {
            if (this.y != null) {
                this.y.a();
            }
        }
    }

    /* renamed from: b */
    public void c(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.a
    public Cursor z() {
        synchronized (this) {
            if (!y()) {
                this.y = new androidx.core.os.b();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor a2 = androidx.core.content.b.a(f().getContentResolver(), this.s, this.t, this.u, this.v, this.w, this.y);
            if (a2 != null) {
                try {
                    a2.getCount();
                    a2.registerContentObserver(this.r);
                } catch (RuntimeException e) {
                    a2.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.y = null;
            }
            return a2;
        } catch (Throwable th) {
            synchronized (this) {
                this.y = null;
                throw th;
            }
        }
    }

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        super(context);
        this.s = uri;
        this.t = strArr;
        this.u = str;
        this.v = strArr2;
        this.w = str2;
    }

    public void b(@Nullable String[] strArr) {
        this.v = strArr;
    }

    public void b(@Nullable String str) {
        this.w = str;
    }

    public void a(@NonNull Uri uri) {
        this.s = uri;
    }

    public void a(@Nullable String[] strArr) {
        this.t = strArr;
    }

    public void a(@Nullable String str) {
        this.u = str;
    }

    @Override // androidx.loader.content.a, androidx.loader.content.c
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.s);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.t));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.u);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.v));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.h);
    }
}
