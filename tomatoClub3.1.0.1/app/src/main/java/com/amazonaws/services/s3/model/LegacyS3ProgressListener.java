package com.amazonaws.services.s3.model;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;

/* loaded from: classes.dex */
public class LegacyS3ProgressListener implements ProgressListener {
    private final ProgressListener a;

    public LegacyS3ProgressListener(ProgressListener progressListener) {
        this.a = progressListener;
    }

    private ProgressEvent b(ProgressEvent progressEvent) {
        return new ProgressEvent(progressEvent.b(), progressEvent.a());
    }

    public ProgressListener a() {
        return this.a;
    }

    @Override // com.amazonaws.event.ProgressListener
    public void a(ProgressEvent progressEvent) {
        ProgressListener progressListener = this.a;
        if (progressListener != null) {
            progressListener.a(b(progressEvent));
        }
    }
}
