package mtopsdk.network.domain;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: RequestBody.java */
/* loaded from: classes.dex */
final class e extends f {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f12955a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ byte[] f12956b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, byte[] bArr) {
        this.f12955a = str;
        this.f12956b = bArr;
    }

    @Override // mtopsdk.network.domain.f
    public final long a() {
        return this.f12956b.length;
    }

    @Override // mtopsdk.network.domain.f
    public final String b() {
        return this.f12955a;
    }

    @Override // mtopsdk.network.domain.f
    public final void a(OutputStream outputStream) throws IOException {
        outputStream.write(this.f12956b);
    }
}
