package a.b.v.j;

import a.b.a.h0;
import a.b.a.l0;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: TreeDocumentFile.java */
@l0(21)
/* loaded from: classes.dex */
class h extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f500c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f501d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(@h0 a aVar, Context context, Uri uri) {
        super(aVar);
        this.f500c = context;
        this.f501d = uri;
    }

    @Override // a.b.v.j.a
    @h0
    public a a(String str, String str2) {
        Uri a2 = a(this.f500c, this.f501d, str, str2);
        if (a2 != null) {
            return new h(this, this.f500c, a2);
        }
        return null;
    }

    @Override // a.b.v.j.a
    public boolean b() {
        return b.b(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f500c.getContentResolver(), this.f501d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // a.b.v.j.a
    public boolean d() {
        return b.c(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    @h0
    public String e() {
        return b.e(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    @h0
    public String g() {
        return b.g(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public Uri h() {
        return this.f501d;
    }

    @Override // a.b.v.j.a
    public boolean i() {
        return b.h(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public boolean j() {
        return b.i(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public boolean k() {
        return b.j(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public long l() {
        return b.k(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public long m() {
        return b.l(this.f500c, this.f501d);
    }

    @Override // a.b.v.j.a
    public a[] n() {
        ContentResolver contentResolver = this.f500c.getContentResolver();
        Uri uri = this.f501d;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f501d, cursor.getString(0)));
                }
            } catch (Exception e2) {
                Log.w("DocumentFile", "Failed query: " + e2);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i2 = 0; i2 < uriArr.length; i2++) {
                aVarArr[i2] = new h(this, this.f500c, uriArr[i2]);
            }
            return aVarArr;
        } finally {
            a(cursor);
        }
    }

    @Override // a.b.v.j.a
    public boolean c(String str) {
        try {
            Uri renameDocument = DocumentsContract.renameDocument(this.f500c.getContentResolver(), this.f501d, str);
            if (renameDocument != null) {
                this.f501d = renameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @h0
    private static Uri a(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // a.b.v.j.a
    @h0
    public a a(String str) {
        Uri a2 = a(this.f500c, this.f501d, "vnd.android.document/directory", str);
        if (a2 != null) {
            return new h(this, this.f500c, a2);
        }
        return null;
    }

    @Override // a.b.v.j.a
    public boolean a() {
        return b.a(this.f500c, this.f501d);
    }

    private static void a(@h0 AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }
}
