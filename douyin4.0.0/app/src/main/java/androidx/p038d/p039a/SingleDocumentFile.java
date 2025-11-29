package androidx.p038d.p039a;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
/* renamed from: androidx.d.a.d */
/* loaded from: classes.dex */
class SingleDocumentFile extends DocumentFile {

    /* renamed from: b */
    private Context f5790b;

    /* renamed from: c */
    private Uri f5791c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleDocumentFile(@Nullable DocumentFile aVar, Context context, Uri uri) {
        super(aVar);
        this.f5790b = context;
        this.f5791c = uri;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: a */
    public DocumentFile mo38005a(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: a */
    public DocumentFile mo38006a(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: a */
    public Uri mo38009a() {
        return this.f5791c;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: b */
    public String mo38004b() {
        return DocumentsContractApi19.m38022b(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo38003c() {
        return DocumentsContractApi19.m38021c(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: e */
    public boolean mo38001e() {
        return DocumentsContractApi19.m38019e(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: f */
    public boolean mo38000f() {
        return DocumentsContractApi19.m38018f(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: g */
    public boolean mo37999g() {
        return DocumentsContractApi19.m38027a(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: h */
    public long mo37998h() {
        return DocumentsContractApi19.m38017g(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: i */
    public long mo37997i() {
        return DocumentsContractApi19.m38016h(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: j */
    public boolean mo37996j() {
        return DocumentsContractApi19.m38015i(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: k */
    public boolean mo37995k() {
        return DocumentsContractApi19.m38014j(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: l */
    public boolean mo37994l() {
        try {
            return DocumentsContract.deleteDocument(this.f5790b.getContentResolver(), this.f5791c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: m */
    public boolean mo37993m() {
        return DocumentsContractApi19.m38013k(this.f5790b, this.f5791c);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo37992n() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: c */
    public boolean mo38002c(String str) {
        throw new UnsupportedOperationException();
    }
}
