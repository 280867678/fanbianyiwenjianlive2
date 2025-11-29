package androidx.p035d.p036a;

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
    private Context f4385b;

    /* renamed from: c */
    private Uri f4386c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleDocumentFile(@Nullable DocumentFile aVar, Context context, Uri uri) {
        super(aVar);
        this.f4385b = context;
        this.f4386c = uri;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: a */
    public DocumentFile mo34301a(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: a */
    public DocumentFile mo34302a(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: a */
    public Uri mo34305a() {
        return this.f4386c;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: b */
    public String mo34300b() {
        return DocumentsContractApi19.m34318b(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo34299c() {
        return DocumentsContractApi19.m34317c(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: e */
    public boolean mo34297e() {
        return DocumentsContractApi19.m34315e(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: f */
    public boolean mo34296f() {
        return DocumentsContractApi19.m34314f(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: g */
    public boolean mo34295g() {
        return DocumentsContractApi19.m34323a(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: h */
    public long mo34294h() {
        return DocumentsContractApi19.m34313g(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: i */
    public long mo34293i() {
        return DocumentsContractApi19.m34312h(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: j */
    public boolean mo34292j() {
        return DocumentsContractApi19.m34311i(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: k */
    public boolean mo34291k() {
        return DocumentsContractApi19.m34310j(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: l */
    public boolean mo34290l() {
        try {
            return DocumentsContract.deleteDocument(this.f4385b.getContentResolver(), this.f4386c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: m */
    public boolean mo34289m() {
        return DocumentsContractApi19.m34309k(this.f4385b, this.f4386c);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo34288n() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: c */
    public boolean mo34298c(String str) {
        throw new UnsupportedOperationException();
    }
}
