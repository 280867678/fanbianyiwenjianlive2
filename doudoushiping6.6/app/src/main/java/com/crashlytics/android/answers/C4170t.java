package com.crashlytics.android.answers;

import android.content.Context;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.answers.t */
/* loaded from: classes2.dex */
public class C4170t {

    /* renamed from: a */
    private final Context f12206a;

    /* renamed from: b */
    private final C4172v f12207b;

    /* renamed from: c */
    private AbstractC4169s f12208c;

    public C4170t(Context context) {
        this(context, new C4172v());
    }

    public C4170t(Context context, C4172v vVar) {
        this.f12206a = context;
        this.f12207b = vVar;
    }

    /* renamed from: a */
    public AbstractC4169s m56746a() {
        if (this.f12208c == null) {
            this.f12208c = C4159k.m56768a(this.f12206a);
        }
        return this.f12208c;
    }

    /* renamed from: a */
    public void m56745a(SessionEvent sessionEvent) {
        AbstractC4169s a = m56746a();
        if (a == null) {
            C17558d.m18063i().mo18001a(C4144b.f12116a, "Firebase analytics logging was enabled, but not available...");
            return;
        }
        C4171u a2 = this.f12207b.m56737a(sessionEvent);
        if (a2 == null) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo18001a(C4144b.f12116a, "Fabric event was not mappable to Firebase event: " + sessionEvent);
            return;
        }
        a.mo56748a(a2.m56744a(), a2.m56743b());
        if ("levelEnd".equals(sessionEvent.f12013k)) {
            a.mo56748a("post_score", a2.m56743b());
        }
    }
}
