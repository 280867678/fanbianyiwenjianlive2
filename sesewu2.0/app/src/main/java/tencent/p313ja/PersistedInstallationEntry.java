package tencent.p313ja;

import com.google.auto.value.AutoValue;
import tencent.p313ja.PersistedInstallation;
import tencent.p583s1.outline;

@AutoValue
/* renamed from: tencent.ja.d */
/* loaded from: classes.dex */
public abstract class PersistedInstallationEntry {

    /* renamed from: a */
    public static final /* synthetic */ int f11759a = 0;

    /* compiled from: PersistedInstallationEntry.java */
    @AutoValue.Builder
    /* renamed from: tencent.ja.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2639a {
        /* renamed from: a */
        public abstract PersistedInstallationEntry mo7725a();

        /* renamed from: b */
        public abstract AbstractC2639a mo7724b(PersistedInstallation.EnumC2638a aVar);
    }

    static {
        Long l = 0L;
        String str = l == null ? " expiresInSecs" : "";
        if (l == null) {
            str = outline.m3662D(str, " tokenCreationEpochInSecs");
        }
        if (str.isEmpty()) {
            l.longValue();
            l.longValue();
            return;
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
    }

    /* renamed from: a */
    public abstract String mo7735a();

    /* renamed from: b */
    public abstract long mo7734b();

    /* renamed from: c */
    public abstract String mo7733c();

    /* renamed from: d */
    public abstract String mo7732d();

    /* renamed from: e */
    public abstract String mo7731e();

    /* renamed from: f */
    public abstract PersistedInstallation.EnumC2638a mo7730f();

    /* renamed from: g */
    public abstract long mo7729g();

    /* renamed from: h */
    public boolean m7728h() {
        return mo7730f() == PersistedInstallation.EnumC2638a.REGISTER_ERROR;
    }

    /* renamed from: i */
    public boolean m7727i() {
        PersistedInstallation.EnumC2638a aVar = ((AutoValue_PersistedInstallationEntry) this).f11735c;
        return aVar == PersistedInstallation.EnumC2638a.NOT_GENERATED || aVar == PersistedInstallation.EnumC2638a.ATTEMPT_MIGRATION;
    }

    /* renamed from: j */
    public abstract AbstractC2639a mo7726j();
}
