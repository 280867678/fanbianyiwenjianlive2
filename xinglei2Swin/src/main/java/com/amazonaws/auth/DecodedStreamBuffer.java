package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

class DecodedStreamBuffer {
    private static final Log log = LogFactory.getLog(DecodedStreamBuffer.class);
    private byte[] bufferArray;
    private boolean bufferSizeOverflow;
    private int byteBuffered;
    private int maxBufferSize;
    private int pos = -1;

    public DecodedStreamBuffer(int i) {
        this.bufferArray = new byte[i];
        this.maxBufferSize = i;
    }

    public void buffer(byte b) {
        this.pos = -1;
        int i = this.byteBuffered;
        if (i >= this.maxBufferSize) {
            if (log.isDebugEnabled() != (byte) 0) {
                b = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Buffer size ");
                stringBuilder.append(this.maxBufferSize);
                stringBuilder.append(" has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
                b.debug(stringBuilder.toString());
            }
            this.bufferSizeOverflow = true;
            return;
        }
        byte[] bArr = this.bufferArray;
        this.byteBuffered = i + 1;
        bArr[i] = b;
    }

    public void buffer(byte[] bArr, int i, int i2) {
        this.pos = -1;
        int i3 = this.byteBuffered;
        if (i3 + i2 > this.maxBufferSize) {
            if (log.isDebugEnabled() != null) {
                bArr = log;
                i = new StringBuilder();
                i.append("Buffer size ");
                i.append(this.maxBufferSize);
                i.append(" has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
                bArr.debug(i.toString());
            }
            this.bufferSizeOverflow = 1;
            return;
        }
        System.arraycopy(bArr, i, this.bufferArray, i3, i2);
        this.byteBuffered += i2;
    }

    public boolean hasNext() {
        int i = this.pos;
        return i != -1 && i < this.byteBuffered;
    }

    public byte next() {
        byte[] bArr = this.bufferArray;
        int i = this.pos;
        this.pos = i + 1;
        return bArr[i];
    }

    public void startReadBuffer() {
        if (this.bufferSizeOverflow) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The input stream is not repeatable since the buffer size ");
            stringBuilder.append(this.maxBufferSize);
            stringBuilder.append(" has been exceeded.");
            throw new AmazonClientException(stringBuilder.toString());
        }
        this.pos = 0;
    }
}
