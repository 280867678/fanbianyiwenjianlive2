package tencent.p712w6;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.g */
/* loaded from: classes.dex */
public final class ContentDataSource extends BaseDataSource {

    /* renamed from: e */
    public final ContentResolver f23464e;

    /* renamed from: f */
    public Uri f23465f;

    /* renamed from: g */
    public AssetFileDescriptor f23466g;

    /* renamed from: h */
    public FileInputStream f23467h;

    /* renamed from: i */
    public long f23468i;

    /* renamed from: j */
    public boolean f23469j;

    /* compiled from: ContentDataSource.java */
    /* renamed from: tencent.w6.g$a */
    /* loaded from: classes.dex */
    public static class C6126a extends IOException {
        public C6126a(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f23464e = context.getContentResolver();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        try {
            Uri uri = mVar.f23474a;
            this.f23465f = uri;
            m1886w(mVar);
            AssetFileDescriptor openAssetFileDescriptor = this.f23464e.openAssetFileDescriptor(uri, "r");
            this.f23466g = openAssetFileDescriptor;
            if (openAssetFileDescriptor != null) {
                long length = openAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                this.f23467h = fileInputStream;
                int i = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
                if (i != 0 && mVar.f23479f > length) {
                    throw new DataSourceException(0);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = fileInputStream.skip(mVar.f23479f + startOffset) - startOffset;
                if (skip == mVar.f23479f) {
                    if (i == 0) {
                        FileChannel channel = fileInputStream.getChannel();
                        long size = channel.size();
                        if (size == 0) {
                            this.f23468i = -1L;
                        } else {
                            long position = size - channel.position();
                            this.f23468i = position;
                            if (position < 0) {
                                throw new DataSourceException(0);
                            }
                        }
                    } else {
                        long j = length - skip;
                        this.f23468i = j;
                        if (j < 0) {
                            throw new DataSourceException(0);
                        }
                    }
                    long j2 = mVar.f23480g;
                    if (j2 != -1) {
                        long j3 = this.f23468i;
                        if (j3 != -1) {
                            j2 = Math.min(j3, j2);
                        }
                        this.f23468i = j2;
                    }
                    this.f23469j = true;
                    m1885x(mVar);
                    long j4 = mVar.f23480g;
                    return j4 != -1 ? j4 : this.f23468i;
                }
                throw new DataSourceException(0);
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf.length() + 36);
            sb.append("Could not open file descriptor for: ");
            sb.append(valueOf);
            throw new FileNotFoundException(sb.toString());
        } catch (IOException e) {
            throw new C6126a(e);
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23468i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C6126a(e);
            }
        }
        FileInputStream fileInputStream = this.f23467h;
        int i3 = C6958m0.f26345a;
        int read = fileInputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.f23468i;
        if (j2 != -1) {
            this.f23468i = j2 - read;
        }
        m1888u(read);
        return read;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23465f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f23467h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f23467h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23466g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f23466g = null;
                        if (this.f23469j) {
                            this.f23469j = false;
                            m1887v();
                        }
                    }
                } catch (IOException e) {
                    throw new C6126a(e);
                }
            } catch (IOException e2) {
                throw new C6126a(e2);
            }
        } catch (Throwable th) {
            this.f23467h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23466g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23466g = null;
                    if (this.f23469j) {
                        this.f23469j = false;
                        m1887v();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C6126a(e3);
                }
            } finally {
                this.f23466g = null;
                if (this.f23469j) {
                    this.f23469j = false;
                    m1887v();
                }
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23465f;
    }
}
