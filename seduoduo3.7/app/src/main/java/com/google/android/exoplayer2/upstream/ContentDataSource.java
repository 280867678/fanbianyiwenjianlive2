package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class ContentDataSource extends BaseDataSource {

    /* renamed from: e */
    public final ContentResolver f19095e;
    @Nullable

    /* renamed from: f */
    public Uri f19096f;
    @Nullable

    /* renamed from: g */
    public AssetFileDescriptor f19097g;
    @Nullable

    /* renamed from: h */
    public FileInputStream f19098h;

    /* renamed from: i */
    public long f19099i;

    /* renamed from: j */
    public boolean f19100j;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f19095e = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            Uri uri = dataSpec.f19106a;
            this.f19096f = uri;
            m26017b(dataSpec);
            AssetFileDescriptor openAssetFileDescriptor = this.f19095e.openAssetFileDescriptor(uri, "r");
            this.f19097g = openAssetFileDescriptor;
            if (openAssetFileDescriptor != null) {
                long length = openAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                this.f19098h = fileInputStream;
                int i = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
                if (i != 0 && dataSpec.f19112g > length) {
                    throw new DataSourceException(0);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = fileInputStream.skip(dataSpec.f19112g + startOffset) - startOffset;
                if (skip == dataSpec.f19112g) {
                    if (i == 0) {
                        FileChannel channel = fileInputStream.getChannel();
                        long size = channel.size();
                        if (size == 0) {
                            this.f19099i = -1L;
                        } else {
                            this.f19099i = size - channel.position();
                            if (this.f19099i < 0) {
                                throw new DataSourceException(0);
                            }
                        }
                    } else {
                        this.f19099i = length - skip;
                        if (this.f19099i < 0) {
                            throw new DataSourceException(0);
                        }
                    }
                    long j = dataSpec.f19113h;
                    if (j != -1) {
                        long j2 = this.f19099i;
                        if (j2 != -1) {
                            j = Math.min(j2, j);
                        }
                        this.f19099i = j;
                    }
                    this.f19100j = true;
                    m26016c(dataSpec);
                    long j3 = dataSpec.f19113h;
                    return j3 != -1 ? j3 : this.f19099i;
                }
                throw new DataSourceException(0);
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
            sb.append("Could not open file descriptor for: ");
            sb.append(valueOf);
            throw new FileNotFoundException(sb.toString());
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws ContentDataSourceException {
        this.f19096f = null;
        try {
            try {
                if (this.f19098h != null) {
                    this.f19098h.close();
                }
                this.f19098h = null;
                try {
                    try {
                        if (this.f19097g != null) {
                            this.f19097g.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.f19097g = null;
                    if (this.f19100j) {
                        this.f19100j = false;
                        m26015e();
                    }
                }
            } catch (IOException e2) {
                throw new ContentDataSourceException(e2);
            }
        } catch (Throwable th) {
            this.f19098h = null;
            try {
                try {
                    if (this.f19097g != null) {
                        this.f19097g.close();
                    }
                    this.f19097g = null;
                    if (this.f19100j) {
                        this.f19100j = false;
                        m26015e();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new ContentDataSourceException(e3);
                }
            } finally {
                this.f19097g = null;
                if (this.f19100j) {
                    this.f19100j = false;
                    m26015e();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19096f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f19099i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new ContentDataSourceException(e);
            }
        }
        FileInputStream fileInputStream = this.f19098h;
        Util.m25335a(fileInputStream);
        int read = fileInputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.f19099i;
        if (j2 != -1) {
            this.f19099i = j2 - read;
        }
        m26018a(read);
        return read;
    }
}
