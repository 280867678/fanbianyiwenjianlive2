package com.aliyun.player.source;

/* loaded from: classes3.dex */
public class BitStreamSource extends SourceBase {
    public static final int EINVAL = 22;
    public static final int EIO = 5;
    public static final int SEEK_CUR = 1;
    public static final int SEEK_END = 2;
    public static final int SEEK_SET = 0;
    public static final int SEEK_SIZE = 65536;
    public ReadCallback mReadCallback = null;
    public SeekCallback mSeekCallback = null;

    /* loaded from: classes3.dex */
    public interface ReadCallback {
        int read(byte[] bArr);
    }

    /* loaded from: classes3.dex */
    public interface SeekCallback {
        long seek(long j, int i);
    }

    public BitStreamSource() {
        this.mQuality = "AUTO";
        this.mForceQuality = true;
    }

    public ReadCallback getReadCallback() {
        return this.mReadCallback;
    }

    public SeekCallback getSeekCallback() {
        return this.mSeekCallback;
    }

    public void setReadCallback(ReadCallback readCallback) {
        this.mReadCallback = readCallback;
    }

    public void setSeekCallback(SeekCallback seekCallback) {
        this.mSeekCallback = seekCallback;
    }
}
