package com.amazonaws.event;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class ProgressListenerChain implements ProgressListener {

    /* renamed from: c */
    private static final Log f6227c = LogFactory.m65837a(ProgressListenerChain.class);

    /* renamed from: a */
    private final List<ProgressListener> f6228a;

    /* renamed from: b */
    private final ProgressEventFilter f6229b;

    /* loaded from: classes2.dex */
    public interface ProgressEventFilter {
        /* renamed from: a */
        ProgressEvent mo64930a(ProgressEvent progressEvent);
    }

    public ProgressListenerChain(ProgressListener... progressListenerArr) {
        this(null, progressListenerArr);
    }

    public ProgressListenerChain(ProgressEventFilter progressEventFilter, ProgressListener... progressListenerArr) {
        this.f6228a = new CopyOnWriteArrayList();
        if (progressListenerArr != null) {
            for (ProgressListener progressListener : progressListenerArr) {
                m66027a(progressListener);
            }
            this.f6229b = progressEventFilter;
            return;
        }
        throw new IllegalArgumentException("Progress Listeners cannot be null.");
    }

    /* renamed from: a */
    public synchronized void m66027a(ProgressListener progressListener) {
        if (progressListener != null) {
            this.f6228a.add(progressListener);
        }
    }

    /* renamed from: b */
    public synchronized void m66026b(ProgressListener progressListener) {
        if (progressListener != null) {
            this.f6228a.remove(progressListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<ProgressListener> m66028a() {
        return this.f6228a;
    }

    @Override // com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent) {
        ProgressEventFilter progressEventFilter = this.f6229b;
        if (progressEventFilter == null || (progressEvent = progressEventFilter.mo64930a(progressEvent)) != null) {
            for (ProgressListener progressListener : this.f6228a) {
                try {
                    progressListener.progressChanged(progressEvent);
                } catch (RuntimeException e) {
                    f6227c.mo65843d("Couldn't update progress listener", e);
                }
            }
        }
    }
}
