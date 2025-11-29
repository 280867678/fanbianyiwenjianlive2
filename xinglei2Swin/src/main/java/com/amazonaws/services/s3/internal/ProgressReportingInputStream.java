package com.amazonaws.services.s3.internal;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.s3.model.ProgressListener;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
public class ProgressReportingInputStream extends SdkFilterInputStream {
    private static final int NOTIFICATION_THRESHOLD = 8192;
    private boolean fireCompletedEvent;
    private final ProgressListener listener;
    private int unnotifiedByteCount;

    public ProgressReportingInputStream(InputStream inputStream, ProgressListener progressListener) {
        super(inputStream);
        this.listener = progressListener;
    }

    public void setFireCompletedEvent(boolean z) {
        this.fireCompletedEvent = z;
    }

    public boolean getFireCompletedEvent() {
        return this.fireCompletedEvent;
    }

    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            notifyCompleted();
        }
        if (read != -1) {
            notify(1);
        }
        return read;
    }

    public void reset() throws IOException {
        super.reset();
        ProgressEvent progressEvent = new com.amazonaws.services.s3.model.ProgressEvent(this.unnotifiedByteCount);
        progressEvent.setEventCode(32);
        this.listener.progressChanged(progressEvent);
        this.unnotifiedByteCount = 0;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        bArr = super.read(bArr, i, i2);
        if (bArr == -1) {
            notifyCompleted();
        }
        if (bArr != -1) {
            notify(bArr);
        }
        return bArr;
    }

    public void close() throws IOException {
        int i = this.unnotifiedByteCount;
        if (i > 0) {
            this.listener.progressChanged(new com.amazonaws.services.s3.model.ProgressEvent(i));
            this.unnotifiedByteCount = 0;
        }
        super.close();
    }

    private void notifyCompleted() {
        if (this.fireCompletedEvent) {
            ProgressEvent progressEvent = new com.amazonaws.services.s3.model.ProgressEvent(this.unnotifiedByteCount);
            progressEvent.setEventCode(4);
            this.unnotifiedByteCount = 0;
            this.listener.progressChanged(progressEvent);
        }
    }

    private void notify(int i) {
        this.unnotifiedByteCount += i;
        i = this.unnotifiedByteCount;
        if (i >= 8192) {
            this.listener.progressChanged(new com.amazonaws.services.s3.model.ProgressEvent(i));
            this.unnotifiedByteCount = 0;
        }
    }
}
