package com.amazonaws.services.p092s3.model;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;

/* renamed from: com.amazonaws.services.s3.model.LegacyS3ProgressListener */
/* loaded from: classes2.dex */
public class LegacyS3ProgressListener implements ProgressListener {

    /* renamed from: a */
    private final ProgressListener f8644a;

    public LegacyS3ProgressListener(ProgressListener progressListener) {
        this.f8644a = progressListener;
    }

    /* renamed from: a */
    public ProgressListener m62871a() {
        return this.f8644a;
    }

    @Override // com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent) {
        ProgressListener progressListener = this.f8644a;
        if (progressListener != null) {
            progressListener.m62640a(m62870a(progressEvent));
        }
    }

    /* renamed from: a */
    private ProgressEvent m62870a(ProgressEvent progressEvent) {
        return new ProgressEvent(progressEvent.m66036b(), progressEvent.m66039a());
    }
}
