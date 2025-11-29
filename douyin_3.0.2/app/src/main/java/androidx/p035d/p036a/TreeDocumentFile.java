package androidx.p035d.p036a;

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
    private Context f4387b;

    /* renamed from: c */
    private Uri f4388c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TreeDocumentFile(@Nullable DocumentFile aVar, Context context, Uri uri) {
        super(aVar);
        this.f4387b = context;
        this.f4388c = uri;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo34301a(String str, String str2) {
        Uri a = m34304a(this.f4387b, this.f4388c, str, str2);
        if (a != null) {
            return new TreeDocumentFile(this, this.f4387b, a);
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    private static Uri m34304a(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo34302a(String str) {
        Uri a = m34304a(this.f4387b, this.f4388c, "vnd.android.document/directory", str);
        if (a != null) {
            return new TreeDocumentFile(this, this.f4387b, a);
        }
        return null;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: a */
    public Uri mo34305a() {
        return this.f4388c;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: b */
    public String mo34300b() {
        return DocumentsContractApi19.m34318b(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo34299c() {
        return DocumentsContractApi19.m34317c(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: e */
    public boolean mo34297e() {
        return DocumentsContractApi19.m34315e(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: f */
    public boolean mo34296f() {
        return DocumentsContractApi19.m34314f(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: g */
    public boolean mo34295g() {
        return DocumentsContractApi19.m34323a(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: h */
    public long mo34294h() {
        return DocumentsContractApi19.m34313g(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: i */
    public long mo34293i() {
        return DocumentsContractApi19.m34312h(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: j */
    public boolean mo34292j() {
        return DocumentsContractApi19.m34311i(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: k */
    public boolean mo34291k() {
        return DocumentsContractApi19.m34310j(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: l */
    public boolean mo34290l() {
        try {
            return DocumentsContract.deleteDocument(this.f4387b.getContentResolver(), this.f4388c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: m */
    public boolean mo34289m() {
        return DocumentsContractApi19.m34309k(this.f4387b, this.f4388c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo34288n() {
        ContentResolver contentResolver = this.f4387b.getContentResolver();
        Uri uri = this.f4388c;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f4388c, cursor.getString(0)));
                }
            } catch (Exception e) {
                Log.w("DocumentFile", "Failed query: " + e);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            DocumentFile[] aVarArr = new DocumentFile[uriArr.length];
            for (int i = 0; i < uriArr.length; i++) {
                aVarArr[i] = new TreeDocumentFile(this, this.f4387b, uriArr[i]);
            }
            return aVarArr;
        } finally {
            m34303a(cursor);
        }
    }

    /* renamed from: a */
    private static void m34303a(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: c */
    public boolean mo34298c(String str) {
        try {
            Uri renameDocument = DocumentsContract.renameDocument(this.f4387b.getContentResolver(), this.f4388c, str);
            if (renameDocument == null) {
                return false;
            }
            this.f4388c = renameDocument;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
