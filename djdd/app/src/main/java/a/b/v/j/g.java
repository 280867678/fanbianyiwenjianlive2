package a.b.v.j;

import a.b.a.h0;
import a.b.a.l0;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* compiled from: SingleDocumentFile.java */
@l0(19)
/* loaded from: classes.dex */
class g extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f498c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f499d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(@h0 a aVar, Context context, Uri uri) {
        super(aVar);
        this.f498c = context;
        this.f499d = uri;
    }

    @Override // a.b.v.j.a
    public a a(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // a.b.v.j.a
    public boolean b() {
        return b.b(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f498c.getContentResolver(), this.f499d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // a.b.v.j.a
    public boolean d() {
        return b.c(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    @h0
    public String e() {
        return b.e(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    @h0
    public String g() {
        return b.g(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public Uri h() {
        return this.f499d;
    }

    @Override // a.b.v.j.a
    public boolean i() {
        return b.h(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public boolean j() {
        return b.i(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public boolean k() {
        return b.j(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public long l() {
        return b.k(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public long m() {
        return b.l(this.f498c, this.f499d);
    }

    @Override // a.b.v.j.a
    public a[] n() {
        throw new UnsupportedOperationException();
    }

    @Override // a.b.v.j.a
    public a a(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // a.b.v.j.a
    public boolean c(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // a.b.v.j.a
    public boolean a() {
        return b.a(this.f498c, this.f499d);
    }
}
