package com.google.firebase.crashlytics.internal.settings.model;

/* loaded from: classes2.dex */
public class SettingsData implements Settings {

    /* renamed from: a */
    public final AppSettingsData f27452a;

    /* renamed from: b */
    public final SessionSettingsData f27453b;

    /* renamed from: c */
    public final FeaturesSettingsData f27454c;

    /* renamed from: d */
    public final long f27455d;

    /* renamed from: e */
    public final int f27456e;

    /* renamed from: f */
    public final int f27457f;

    public SettingsData(long j, AppSettingsData appSettingsData, SessionSettingsData sessionSettingsData, FeaturesSettingsData featuresSettingsData, int i, int i2) {
        this.f27455d = j;
        this.f27452a = appSettingsData;
        this.f27453b = sessionSettingsData;
        this.f27454c = featuresSettingsData;
        this.f27456e = i;
        this.f27457f = i2;
    }

    /* renamed from: a */
    public boolean m15669a(long j) {
        return this.f27455d < j;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    /* renamed from: b */
    public SessionSettingsData mo15668b() {
        return this.f27453b;
    }

    /* renamed from: c */
    public AppSettingsData m15667c() {
        return this.f27452a;
    }

    /* renamed from: d */
    public long m15666d() {
        return this.f27455d;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    /* renamed from: a */
    public FeaturesSettingsData mo15670a() {
        return this.f27454c;
    }
}
