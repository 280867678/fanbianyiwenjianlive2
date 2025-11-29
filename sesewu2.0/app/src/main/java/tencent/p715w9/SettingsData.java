package tencent.p715w9;

/* renamed from: tencent.w9.e */
/* loaded from: classes.dex */
public class SettingsData implements AbstractC6184d {

    /* renamed from: a */
    public final AppSettingsData f23666a;

    /* renamed from: b */
    public final SessionSettingsData f23667b;

    /* renamed from: c */
    public final FeaturesSettingsData f23668c;

    /* renamed from: d */
    public final long f23669d;

    public SettingsData(long j, AppSettingsData aVar, SessionSettingsData cVar, FeaturesSettingsData bVar, int i, int i2) {
        this.f23669d = j;
        this.f23666a = aVar;
        this.f23667b = cVar;
        this.f23668c = bVar;
    }

    @Override // tencent.p715w9.AbstractC6184d
    /* renamed from: a */
    public SessionSettingsData mo1800a() {
        return this.f23667b;
    }

    @Override // tencent.p715w9.AbstractC6184d
    /* renamed from: b */
    public FeaturesSettingsData mo1799b() {
        return this.f23668c;
    }
}
