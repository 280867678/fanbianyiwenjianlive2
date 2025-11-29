package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig;
import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes.dex */
public abstract class EventStoreConfig {

    /* renamed from: a */
    public static final EventStoreConfig f13634a = m30931a().mo30921b(10485760L).mo30922b(200).mo30924a(XCallback.PRIORITY_HIGHEST).mo30923a(604800000L).mo30920c(81920).mo30925a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class Builder {
        /* renamed from: a */
        public abstract Builder mo30924a(int i);

        /* renamed from: a */
        public abstract Builder mo30923a(long j);

        /* renamed from: a */
        public abstract EventStoreConfig mo30925a();

        /* renamed from: b */
        public abstract Builder mo30922b(int i);

        /* renamed from: b */
        public abstract Builder mo30921b(long j);

        /* renamed from: c */
        public abstract Builder mo30920c(int i);
    }

    /* renamed from: a */
    public static Builder m30931a() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    /* renamed from: b */
    public abstract int mo30930b();

    /* renamed from: c */
    public abstract long mo30929c();

    /* renamed from: d */
    public abstract int mo30928d();

    /* renamed from: e */
    public abstract int mo30927e();

    /* renamed from: f */
    public abstract long mo30926f();
}
