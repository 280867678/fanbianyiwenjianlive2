package tencent.p740x3;

import android.os.Bundle;

/* renamed from: tencent.x3.p */
/* loaded from: classes.dex */
public final class C6535p {

    /* renamed from: a */
    public final EnumC6536a f24500a;

    /* renamed from: b */
    public final Bundle f24501b;

    /* renamed from: tencent.x3.p$a */
    /* loaded from: classes.dex */
    public enum EnumC6536a {
        CREATED,
        STARTED,
        RESUMED,
        PAUSED,
        STOPPED,
        DESTROYED,
        SAVE_STATE,
        APP_ORIENTATION_CHANGE,
        APP_BACKGROUND,
        TRIM_MEMORY
    }

    public C6535p(EnumC6536a aVar, Bundle bundle) {
        this.f24500a = aVar;
        this.f24501b = bundle;
    }
}
