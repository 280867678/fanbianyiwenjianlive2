package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import java.io.IOException;

/* loaded from: classes.dex */
public interface LoadErrorHandlingPolicy {

    /* loaded from: classes.dex */
    public static final class LoadErrorInfo {

        /* renamed from: a */
        public final LoadEventInfo f19225a;

        /* renamed from: b */
        public final MediaLoadData f19226b;

        /* renamed from: c */
        public final IOException f19227c;

        /* renamed from: d */
        public final int f19228d;

        public LoadErrorInfo(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, int i) {
            this.f19225a = loadEventInfo;
            this.f19226b = mediaLoadData;
            this.f19227c = iOException;
            this.f19228d = i;
        }
    }

    /* renamed from: a */
    int mo25944a(int i);

    /* renamed from: a */
    long mo25942a(LoadErrorInfo loadErrorInfo);

    /* renamed from: a */
    void mo25943a(long j);

    /* renamed from: b */
    long mo25941b(LoadErrorInfo loadErrorInfo);
}
