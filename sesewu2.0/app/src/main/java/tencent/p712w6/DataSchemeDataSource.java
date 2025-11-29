package tencent.p712w6;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import tencent.p060b9.C1048c;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.i */
/* loaded from: classes.dex */
public final class DataSchemeDataSource extends BaseDataSource {

    /* renamed from: e */
    public DataSpec f23470e;

    /* renamed from: f */
    public byte[] f23471f;

    /* renamed from: g */
    public int f23472g;

    /* renamed from: h */
    public int f23473h;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        m1886w(mVar);
        this.f23470e = mVar;
        Uri uri = mVar.f23474a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String valueOf = String.valueOf(scheme);
            throw new ParserException(valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        }
        String[] R = C6958m0.m635R(uri.getSchemeSpecificPart(), ",");
        if (R.length == 2) {
            String str = R[1];
            if (R[0].contains(";base64")) {
                try {
                    this.f23471f = Base64.decode(str, 0);
                } catch (IllegalArgumentException e) {
                    String valueOf2 = String.valueOf(str);
                    throw new ParserException(valueOf2.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf2) : new String("Error while parsing Base64 encoded string: "), e);
                }
            } else {
                this.f23471f = C6958m0.m649D(URLDecoder.decode(str, C1048c.f5974a.name()));
            }
            long j = mVar.f23479f;
            byte[] bArr = this.f23471f;
            if (j <= bArr.length) {
                int i = (int) j;
                this.f23472g = i;
                int length = bArr.length - i;
                this.f23473h = length;
                long j2 = mVar.f23480g;
                if (j2 != -1) {
                    this.f23473h = (int) Math.min(length, j2);
                }
                m1885x(mVar);
                long j3 = mVar.f23480g;
                return j3 != -1 ? j3 : this.f23473h;
            }
            this.f23471f = null;
            throw new DataSourceException(0);
        }
        String valueOf3 = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(valueOf3.length() + 23);
        sb.append("Unexpected URI format: ");
        sb.append(valueOf3);
        throw new ParserException(sb.toString());
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f23473h;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.f23471f;
        int i4 = C6958m0.f26345a;
        System.arraycopy(bArr2, this.f23472g, bArr, i, min);
        this.f23472g += min;
        this.f23473h -= min;
        m1888u(min);
        return min;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        if (this.f23471f != null) {
            this.f23471f = null;
            m1887v();
        }
        this.f23470e = null;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        DataSpec mVar = this.f23470e;
        if (mVar != null) {
            return mVar.f23474a;
        }
        return null;
    }
}
