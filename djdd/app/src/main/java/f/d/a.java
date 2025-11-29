package f.d;

import com.taobao.tao.remotebusiness.b;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import mtopsdk.network.domain.i;

/* compiled from: AbstractCallImpl.java */
/* loaded from: classes.dex */
class a extends i {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Map f11660c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ byte[] f11661d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ b f11662e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, Map map, byte[] bArr) {
        this.f11662e = bVar;
        this.f11660c = map;
        this.f11661d = bArr;
    }

    @Override // mtopsdk.network.domain.i
    public InputStream a() {
        return null;
    }

    @Override // mtopsdk.network.domain.i
    public long b() throws IOException {
        byte[] bArr = this.f11661d;
        if (bArr != null) {
            return bArr.length;
        }
        return 0L;
    }

    @Override // mtopsdk.network.domain.i
    public String c() {
        return b.a(this.f11660c, "Content-Type");
    }

    @Override // mtopsdk.network.domain.i
    public byte[] d() throws IOException {
        return this.f11661d;
    }
}
