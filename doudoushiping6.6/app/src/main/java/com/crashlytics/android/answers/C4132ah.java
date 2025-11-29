package com.crashlytics.android.answers;

import com.crashlytics.android.answers.SessionEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.crashlytics.android.answers.ah */
/* loaded from: classes2.dex */
class C4132ah implements AbstractC4168r {

    /* renamed from: b */
    static final Set<SessionEvent.Type> f12054b = new HashSet<SessionEvent.Type>() { // from class: com.crashlytics.android.answers.SamplingEventFilter$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add(SessionEvent.Type.START);
            add(SessionEvent.Type.RESUME);
            add(SessionEvent.Type.PAUSE);
            add(SessionEvent.Type.STOP);
        }
    };

    /* renamed from: a */
    final int f12055a;

    public C4132ah(int i) {
        this.f12055a = i;
    }

    @Override // com.crashlytics.android.answers.AbstractC4168r
    /* renamed from: a */
    public boolean mo56728a(SessionEvent sessionEvent) {
        return (f12054b.contains(sessionEvent.f12009g) && sessionEvent.f12007e.f12075e == null) && (Math.abs(sessionEvent.f12007e.f12073c.hashCode() % this.f12055a) != 0);
    }
}
