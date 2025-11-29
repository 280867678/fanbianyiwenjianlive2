package tencent.p712w6;

import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;
import tencent.p712w6.AbstractC6127k;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.t */
/* loaded from: classes.dex */
public final class FileDataSource extends BaseDataSource {

    /* renamed from: e */
    public RandomAccessFile f23542e;

    /* renamed from: f */
    public Uri f23543f;

    /* renamed from: g */
    public long f23544g;

    /* renamed from: h */
    public boolean f23545h;

    /* compiled from: FileDataSource.java */
    /* renamed from: tencent.w6.t$a */
    /* loaded from: classes.dex */
    public static final class C6133a implements AbstractC6127k.AbstractC6128a {
        @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
        public AbstractC6127k createDataSource() {
            return new FileDataSource();
        }
    }

    /* compiled from: FileDataSource.java */
    /* renamed from: tencent.w6.t$b */
    /* loaded from: classes.dex */
    public static class C6134b extends IOException {
        public C6134b(IOException iOException) {
            super(iOException);
        }

        public C6134b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public FileDataSource() {
        super(false);
    }

    /* renamed from: y */
    public static RandomAccessFile m1859y(Uri uri) {
        try {
            String path = uri.getPath();
            Objects.requireNonNull(path);
            return new RandomAccessFile(path, "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new C6134b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
            }
            throw new C6134b(e);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        try {
            Uri uri = mVar.f23474a;
            this.f23543f = uri;
            m1886w(mVar);
            RandomAccessFile y = m1859y(uri);
            this.f23542e = y;
            y.seek(mVar.f23479f);
            long j = mVar.f23480g;
            if (j == -1) {
                j = this.f23542e.length() - mVar.f23479f;
            }
            this.f23544g = j;
            if (j >= 0) {
                this.f23545h = true;
                m1885x(mVar);
                return this.f23544g;
            }
            throw new DataSourceException(0);
        } catch (IOException e) {
            throw new C6134b(e);
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23544g;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f23542e;
            int i3 = C6958m0.f26345a;
            int read = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.f23544g -= read;
                m1888u(read);
            }
            return read;
        } catch (IOException e) {
            throw new C6134b(e);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23543f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f23542e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C6134b(e);
            }
        } finally {
            this.f23542e = null;
            if (this.f23545h) {
                this.f23545h = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23543f;
    }
}
