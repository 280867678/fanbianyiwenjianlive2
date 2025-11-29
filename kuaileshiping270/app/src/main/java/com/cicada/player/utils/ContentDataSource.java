package com.cicada.player.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@NativeUsed
/* loaded from: classes3.dex */
public class ContentDataSource {
    public static final int EINVAL = 22;
    public static final int EIO = 5;
    public static final int ENOENT = 2;
    public static final int SEEK_CUR = 1;
    public static final int SEEK_END = 2;
    public static final int SEEK_SET = 0;
    public static final int SEEK_SIZE = 65536;
    public static final String TAG = "ContentDataSource";
    public static Context sContext;
    public String mUri = null;
    public InputStream mStream = null;
    public int mStreamSize = -1;
    public long mOffset = 0;

    public static void setContext(Context context) {
        if (context != null && sContext == null) {
            sContext = context.getApplicationContext();
        }
    }

    private long skip(long j) throws IOException {
        try {
            return this.mStream.skip(j);
        } catch (IOException unused) {
            close();
            open(0);
            return this.mStream.skip((int) (this.mOffset + j));
        }
    }

    public void close() {
        InputStream inputStream = this.mStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public int open(int i) {
        Context context;
        if (TextUtils.isEmpty(this.mUri) || (context = sContext) == null) {
            return -22;
        }
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(Uri.parse(this.mUri));
            this.mStream = openInputStream;
            if (openInputStream == null) {
                return -22;
            }
            try {
                this.mOffset = 0L;
                this.mStreamSize = openInputStream.available();
                return 0;
            } catch (IOException unused) {
                return -5;
            }
        } catch (FileNotFoundException unused2) {
            return -2;
        }
    }

    public int read(byte[] bArr) {
        InputStream inputStream = this.mStream;
        if (inputStream == null) {
            return -22;
        }
        try {
            int read = inputStream.read(bArr);
            this.mOffset += read;
            return read;
        } catch (IOException unused) {
            return -5;
        }
    }

    public long seek(long j, int i) {
        InputStream inputStream = this.mStream;
        if (inputStream == null) {
            return -22L;
        }
        if (i == 65536) {
            int i2 = this.mStreamSize;
            if (i2 <= 0) {
                return -22L;
            }
            return i2;
        }
        if (i == 2) {
            try {
                j = inputStream.available();
            } catch (IOException unused) {
                return -5L;
            }
        } else if (i == 0) {
            j -= this.mOffset;
        } else if (i != 1) {
            return -22L;
        }
        try {
            long skip = this.mOffset + skip(j);
            this.mOffset = skip;
            return skip;
        } catch (IOException unused2) {
            return -5L;
        }
    }

    public void setUri(String str) {
        this.mUri = str;
    }
}
