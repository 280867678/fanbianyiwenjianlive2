package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class AssetDataSource implements DataSource {
    private final AssetManager assetManager;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener<? super AssetDataSource> listener;
    private boolean opened;
    private Uri uri;

    public AssetDataSource(Context context) {
        this(context, null);
    }

    public AssetDataSource(Context context, TransferListener<? super AssetDataSource> transferListener) {
        this.assetManager = context.getAssets();
        this.listener = transferListener;
    }

    public long open(DataSpec dataSpec) throws AssetDataSource$AssetDataSourceException {
        try {
            this.uri = dataSpec.uri;
            String path = this.uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.inputStream = this.assetManager.open(path, 1);
            if (this.inputStream.skip(dataSpec.position) >= dataSpec.position) {
                if (dataSpec.length != -1) {
                    this.bytesRemaining = dataSpec.length;
                } else {
                    this.bytesRemaining = (long) this.inputStream.available();
                    if (this.bytesRemaining == 2147483647L) {
                        this.bytesRemaining = -1;
                    }
                }
                this.opened = true;
                TransferListener transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferStart(this, dataSpec);
                }
                return this.bytesRemaining;
            }
            throw new EOFException();
        } catch (DataSpec dataSpec2) {
            throw new AssetDataSource$AssetDataSourceException(dataSpec2);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws AssetDataSource$AssetDataSourceException {
        if (i2 == 0) {
            return null;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, (long) i2);
            } catch (byte[] bArr2) {
                throw new AssetDataSource$AssetDataSourceException(bArr2);
            }
        }
        bArr2 = this.inputStream.read(bArr2, i, i2);
        if (bArr2 != -1) {
            i = this.bytesRemaining;
            if (i != -1) {
                this.bytesRemaining = i - ((long) bArr2);
            }
            i = this.listener;
            if (i != 0) {
                i.onBytesTransferred(this, bArr2);
            }
            return bArr2;
        } else if (this.bytesRemaining == -1) {
            return -1;
        } else {
            throw new AssetDataSource$AssetDataSourceException(new EOFException());
        }
    }

    public Uri getUri() {
        return this.uri;
    }

    public void close() throws AssetDataSource$AssetDataSourceException {
        this.uri = null;
        TransferListener transferListener;
        try {
            if (this.inputStream != null) {
                this.inputStream.close();
            }
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
                transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        } catch (IOException e) {
            throw new AssetDataSource$AssetDataSourceException(e);
        } catch (Throwable th) {
            this.inputStream = null;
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
