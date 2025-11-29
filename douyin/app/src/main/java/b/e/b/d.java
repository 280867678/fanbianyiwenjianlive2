package b.e.b;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: SingleDocumentFile.java */
@RequiresApi(19)
/* loaded from: classes.dex */
class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f2494c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f2495d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(@Nullable a aVar, Context context, Uri uri) {
        super(aVar);
        this.f2494c = context;
        this.f2495d = uri;
    }

    @Override // b.e.b.a
    public a a(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // b.e.b.a
    public boolean b() {
        return b.b(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f2494c.getContentResolver(), this.f2495d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // b.e.b.a
    public boolean d() {
        return b.c(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    @Nullable
    public String e() {
        return b.e(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    @Nullable
    public String g() {
        return b.g(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public Uri h() {
        return this.f2495d;
    }

    @Override // b.e.b.a
    public boolean i() {
        return b.h(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public boolean j() {
        return b.i(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public boolean k() {
        return b.j(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public long l() {
        return b.k(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public long m() {
        return b.l(this.f2494c, this.f2495d);
    }

    @Override // b.e.b.a
    public a[] n() {
        throw new UnsupportedOperationException();
    }

    @Override // b.e.b.a
    public a a(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // b.e.b.a
    public boolean c(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // b.e.b.a
    public boolean a() {
        return b.a(this.f2494c, this.f2495d);
    }
}
