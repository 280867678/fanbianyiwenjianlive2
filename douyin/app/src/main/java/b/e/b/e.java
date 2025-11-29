package b.e.b;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* compiled from: TreeDocumentFile.java */
@RequiresApi(21)
/* loaded from: classes.dex */
class e extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f2496c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f2497d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@Nullable a aVar, Context context, Uri uri) {
        super(aVar);
        this.f2496c = context;
        this.f2497d = uri;
    }

    @Override // b.e.b.a
    @Nullable
    public a a(String str, String str2) {
        Uri a2 = a(this.f2496c, this.f2497d, str, str2);
        if (a2 != null) {
            return new e(this, this.f2496c, a2);
        }
        return null;
    }

    @Override // b.e.b.a
    public boolean b() {
        return b.b(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f2496c.getContentResolver(), this.f2497d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // b.e.b.a
    public boolean d() {
        return b.c(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    @Nullable
    public String e() {
        return b.e(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    @Nullable
    public String g() {
        return b.g(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public Uri h() {
        return this.f2497d;
    }

    @Override // b.e.b.a
    public boolean i() {
        return b.h(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public boolean j() {
        return b.i(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public boolean k() {
        return b.j(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public long l() {
        return b.k(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public long m() {
        return b.l(this.f2496c, this.f2497d);
    }

    @Override // b.e.b.a
    public a[] n() {
        ContentResolver contentResolver = this.f2496c.getContentResolver();
        Uri uri = this.f2497d;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f2497d, cursor.getString(0)));
                }
            } catch (Exception e) {
                Log.w("DocumentFile", "Failed query: " + e);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i = 0; i < uriArr.length; i++) {
                aVarArr[i] = new e(this, this.f2496c, uriArr[i]);
            }
            return aVarArr;
        } finally {
            a(cursor);
        }
    }

    @Override // b.e.b.a
    public boolean c(String str) {
        try {
            Uri renameDocument = DocumentsContract.renameDocument(this.f2496c.getContentResolver(), this.f2497d, str);
            if (renameDocument != null) {
                this.f2497d = renameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Nullable
    private static Uri a(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // b.e.b.a
    @Nullable
    public a a(String str) {
        Uri a2 = a(this.f2496c, this.f2497d, "vnd.android.document/directory", str);
        if (a2 != null) {
            return new e(this, this.f2496c, a2);
        }
        return null;
    }

    @Override // b.e.b.a
    public boolean a() {
        return b.a(this.f2496c, this.f2497d);
    }

    private static void a(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
