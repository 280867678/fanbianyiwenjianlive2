package f.d.g;

import java.io.IOException;
import java.io.InputStream;
import mtopsdk.network.domain.i;

/* compiled from: DefaultCallImpl.java */
/* loaded from: classes.dex */
class b extends i {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ String f11673c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ int f11674d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ InputStream f11675e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ c f11676f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(c cVar, String str, int i2, InputStream inputStream) {
        this.f11676f = cVar;
        this.f11673c = str;
        this.f11674d = i2;
        this.f11675e = inputStream;
    }

    @Override // mtopsdk.network.domain.i
    public InputStream a() {
        return this.f11675e;
    }

    @Override // mtopsdk.network.domain.i
    public long b() throws IOException {
        return this.f11674d;
    }

    @Override // mtopsdk.network.domain.i
    public String c() {
        return this.f11673c;
    }
}
