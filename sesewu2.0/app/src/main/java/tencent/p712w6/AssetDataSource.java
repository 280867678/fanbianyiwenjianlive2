package tencent.p712w6;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.d */
/* loaded from: classes.dex */
public final class AssetDataSource extends BaseDataSource {

    /* renamed from: e */
    public final AssetManager f23441e;

    /* renamed from: f */
    public Uri f23442f;

    /* renamed from: g */
    public InputStream f23443g;

    /* renamed from: h */
    public long f23444h;

    /* renamed from: i */
    public boolean f23445i;

    /* compiled from: AssetDataSource.java */
    /* renamed from: tencent.w6.d$a */
    /* loaded from: classes.dex */
    public static final class C6121a extends IOException {
        public C6121a(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f23441e = context.getAssets();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        try {
            Uri uri = mVar.f23474a;
            this.f23442f = uri;
            String path = uri.getPath();
            Objects.requireNonNull(path);
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m1886w(mVar);
            InputStream open = this.f23441e.open(path, 1);
            this.f23443g = open;
            if (open.skip(mVar.f23479f) >= mVar.f23479f) {
                long j = mVar.f23480g;
                if (j != -1) {
                    this.f23444h = j;
                } else {
                    long available = this.f23443g.available();
                    this.f23444h = available;
                    if (available == 2147483647L) {
                        this.f23444h = -1L;
                    }
                }
                this.f23445i = true;
                m1885x(mVar);
                return this.f23444h;
            }
            throw new DataSourceException(0);
        } catch (IOException e) {
            throw new C6121a(e);
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23444h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C6121a(e);
            }
        }
        InputStream inputStream = this.f23443g;
        int i3 = C6958m0.f26345a;
        int read = inputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.f23444h;
        if (j2 != -1) {
            this.f23444h = j2 - read;
        }
        m1888u(read);
        return read;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23442f = null;
        try {
            try {
                InputStream inputStream = this.f23443g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new C6121a(e);
            }
        } finally {
            this.f23443g = null;
            if (this.f23445i) {
                this.f23445i = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23442f;
    }
}
