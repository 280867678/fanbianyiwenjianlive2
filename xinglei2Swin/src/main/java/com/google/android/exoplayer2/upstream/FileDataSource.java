package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

public final class FileDataSource implements DataSource {
    private long bytesRemaining;
    private RandomAccessFile file;
    private final TransferListener<? super FileDataSource> listener;
    private boolean opened;
    private Uri uri;

    public FileDataSource() {
        this(null);
    }

    public FileDataSource(TransferListener<? super FileDataSource> transferListener) {
        this.listener = transferListener;
    }

    public long open(DataSpec dataSpec) throws FileDataSource$FileDataSourceException {
        try {
            this.uri = dataSpec.uri;
            this.file = new RandomAccessFile(dataSpec.uri.getPath(), "r");
            this.file.seek(dataSpec.position);
            this.bytesRemaining = dataSpec.length == -1 ? this.file.length() - dataSpec.position : dataSpec.length;
            if (this.bytesRemaining >= 0) {
                this.opened = true;
                TransferListener transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferStart(this, dataSpec);
                }
                return this.bytesRemaining;
            }
            throw new EOFException();
        } catch (DataSpec dataSpec2) {
            throw new FileDataSource$FileDataSourceException(dataSpec2);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws FileDataSource$FileDataSourceException {
        if (i2 == 0) {
            return null;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        try {
            bArr = this.file.read(bArr, i, (int) Math.min(j, (long) i2));
            if (bArr > null) {
                this.bytesRemaining -= (long) bArr;
                i = this.listener;
                if (i != 0) {
                    i.onBytesTransferred(this, bArr);
                }
            }
            return bArr;
        } catch (byte[] bArr2) {
            throw new FileDataSource$FileDataSourceException(bArr2);
        }
    }

    public Uri getUri() {
        return this.uri;
    }

    public void close() throws FileDataSource$FileDataSourceException {
        this.uri = null;
        TransferListener transferListener;
        try {
            if (this.file != null) {
                this.file.close();
            }
            this.file = null;
            if (this.opened) {
                this.opened = false;
                transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        } catch (IOException e) {
            throw new FileDataSource$FileDataSourceException(e);
        } catch (Throwable th) {
            this.file = null;
            if (this.opened) {
                this.opened = false;
                transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        }
    }
}
