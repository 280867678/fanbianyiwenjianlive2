package com.google.android.exoplayer2.analytics;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.analytics.AnalyticsListener;

/* loaded from: classes.dex */
public interface PlaybackSessionManager {

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo29938a(AnalyticsListener.EventTime eventTime, String str, String str2);

        /* renamed from: a */
        void mo29937a(AnalyticsListener.EventTime eventTime, String str, boolean z);

        /* renamed from: c */
        void mo29933c(AnalyticsListener.EventTime eventTime, String str);

        /* renamed from: d */
        void mo29932d(AnalyticsListener.EventTime eventTime, String str);
    }

    @Nullable
    /* renamed from: a */
    String mo29945a();

    /* renamed from: a */
    void mo29944a(AnalyticsListener.EventTime eventTime);

    /* renamed from: a */
    void mo29943a(AnalyticsListener.EventTime eventTime, int i);

    /* renamed from: a */
    boolean mo29942a(AnalyticsListener.EventTime eventTime, String str);

    /* renamed from: b */
    void mo29941b(AnalyticsListener.EventTime eventTime);

    /* renamed from: c */
    void mo29940c(AnalyticsListener.EventTime eventTime);
}
