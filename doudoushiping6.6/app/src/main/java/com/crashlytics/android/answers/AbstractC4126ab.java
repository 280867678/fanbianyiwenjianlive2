package com.crashlytics.android.answers;

import com.alipay.sdk.util.C2794j;
import com.crashlytics.android.answers.AbstractC4126ab;
import java.util.Map;
import kotlin.text.C19749ac;

/* renamed from: com.crashlytics.android.answers.ab */
/* loaded from: classes2.dex */
public abstract class AbstractC4126ab<T extends AbstractC4126ab> extends AbstractC4146d<T> {

    /* renamed from: l */
    final C4145c f12034l = new C4145c(this.f12124j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract String mo56724a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Map<String, Object> m56860c() {
        return this.f12034l.f12121b;
    }

    public String toString() {
        return "{type:\"" + mo56724a() + C19749ac.f60351a + ", predefinedAttributes:" + this.f12034l + ", customAttributes:" + this.f12125k + C2794j.f5766d;
    }
}
