package com.crashlytics.android.answers;

import com.crashlytics.android.answers.AbstractC4146d;
import io.fabric.sdk.android.C17558d;
import java.util.Map;

/* renamed from: com.crashlytics.android.answers.d */
/* loaded from: classes2.dex */
public abstract class AbstractC4146d<T extends AbstractC4146d> {

    /* renamed from: h */
    public static final int f12122h = 100;

    /* renamed from: i */
    public static final int f12123i = 20;

    /* renamed from: j */
    final C4147e f12124j = new C4147e(20, 100, C17558d.m18062j());

    /* renamed from: k */
    final C4145c f12125k = new C4145c(this.f12124j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Map<String, Object> m56794b() {
        return this.f12125k.f12121b;
    }

    /* renamed from: a */
    public T m56795a(String str, String str2) {
        this.f12125k.m56797a(str, str2);
        return this;
    }

    /* renamed from: a */
    public T m56796a(String str, Number number) {
        this.f12125k.m56799a(str, number);
        return this;
    }
}
