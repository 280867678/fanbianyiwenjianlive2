package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource extends BaseDataSource {
    @Nullable

    /* renamed from: e */
    public RandomAccessFile f19206e;
    @Nullable

    /* renamed from: f */
    public Uri f19207f;

    /* renamed from: g */
    public long f19208g;

    /* renamed from: h */
    public boolean f19209h;

    /* loaded from: classes.dex */
    public static final class Factory implements DataSource.Factory {
        @Nullable

        /* renamed from: a */
        public TransferListener f19210a;

        /* renamed from: a */
        public Factory m25951a(@Nullable TransferListener transferListener) {
            this.f19210a = transferListener;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            TransferListener transferListener = this.f19210a;
            if (transferListener != null) {
                fileDataSource.mo25724a(transferListener);
            }
            return fileDataSource;
        }
    }

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }

        public FileDataSourceException(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public FileDataSource() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws FileDataSourceException {
        try {
            Uri uri = dataSpec.f19106a;
            this.f19207f = uri;
            m26017b(dataSpec);
            this.f19206e = m25952a(uri);
            this.f19206e.seek(dataSpec.f19112g);
            this.f19208g = dataSpec.f19113h == -1 ? this.f19206e.length() - dataSpec.f19112g : dataSpec.f19113h;
            if (this.f19208g >= 0) {
                this.f19209h = true;
                m26016c(dataSpec);
                return this.f19208g;
            }
            throw new DataSourceException(0);
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws FileDataSourceException {
        this.f19207f = null;
        try {
            try {
                if (this.f19206e != null) {
                    this.f19206e.close();
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f19206e = null;
            if (this.f19209h) {
                this.f19209h = false;
                m26015e();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19207f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f19208g == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f19206e;
            Util.m25335a(randomAccessFile);
            int read = randomAccessFile.read(bArr, i, (int) Math.min(this.f19208g, i2));
            if (read > 0) {
                this.f19208g -= read;
                m26018a(read);
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    /* renamed from: a */
    public static RandomAccessFile m25952a(Uri uri) throws FileDataSourceException {
        try {
            String path = uri.getPath();
            Assertions.m25717a(path);
            return new RandomAccessFile(path, "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
            }
            throw new FileDataSourceException(e);
        }
    }
}
