package androidx.p038d.p039a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

@RequiresApi(21)
/* renamed from: androidx.d.a.e */
/* loaded from: classes.dex */
class TreeDocumentFile extends DocumentFile {

    /* renamed from: b */
    private Context f5792b;

    /* renamed from: c */
    private Uri f5793c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TreeDocumentFile(@Nullable DocumentFile aVar, Context context, Uri uri) {
        super(aVar);
        this.f5792b = context;
        this.f5793c = uri;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo38005a(String str, String str2) {
        Uri a = m38008a(this.f5792b, this.f5793c, str, str2);
        if (a != null) {
            return new TreeDocumentFile(this, this.f5792b, a);
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    private static Uri m38008a(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo38006a(String str) {
        Uri a = m38008a(this.f5792b, this.f5793c, "vnd.android.document/directory", str);
        if (a != null) {
            return new TreeDocumentFile(this, this.f5792b, a);
        }
        return null;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: a */
    public Uri mo38009a() {
        return this.f5793c;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: b */
    public String mo38004b() {
        return DocumentsContractApi19.m38022b(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo38003c() {
        return DocumentsContractApi19.m38021c(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: e */
    public boolean mo38001e() {
        return DocumentsContractApi19.m38019e(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: f */
    public boolean mo38000f() {
        return DocumentsContractApi19.m38018f(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: g */
    public boolean mo37999g() {
        return DocumentsContractApi19.m38027a(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: h */
    public long mo37998h() {
        return DocumentsContractApi19.m38017g(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: i */
    public long mo37997i() {
        return DocumentsContractApi19.m38016h(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: j */
    public boolean mo37996j() {
        return DocumentsContractApi19.m38015i(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: k */
    public boolean mo37995k() {
        return DocumentsContractApi19.m38014j(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: l */
    public boolean mo37994l() {
        try {
            return DocumentsContract.deleteDocument(this.f5792b.getContentResolver(), this.f5793c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: m */
    public boolean mo37993m() {
        return DocumentsContractApi19.m38013k(this.f5792b, this.f5793c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo37992n() {
        ContentResolver contentResolver = this.f5792b.getContentResolver();
        Uri uri = this.f5793c;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f5793c, cursor.getString(0)));
                }
            } catch (Exception e) {
                Log.w("DocumentFile", "Failed query: " + e);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            DocumentFile[] aVarArr = new DocumentFile[uriArr.length];
            for (int i = 0; i < uriArr.length; i++) {
                aVarArr[i] = new TreeDocumentFile(this, this.f5792b, uriArr[i]);
            }
            return aVarArr;
        } finally {
            m38007a(cursor);
        }
    }

    /* renamed from: a */
    private static void m38007a(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: c */
    public boolean mo38002c(String str) {
        try {
            Uri renameDocument = DocumentsContract.renameDocument(this.f5792b.getContentResolver(), this.f5793c, str);
            if (renameDocument == null) {
                return false;
            }
            this.f5793c = renameDocument;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
