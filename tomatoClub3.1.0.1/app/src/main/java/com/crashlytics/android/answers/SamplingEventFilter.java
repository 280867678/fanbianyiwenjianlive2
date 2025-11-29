package com.crashlytics.android.answers;

import com.crashlytics.android.answers.SessionEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
class SamplingEventFilter implements m {
    static final Set<SessionEvent.Type> b = new HashSet<SessionEvent.Type>() { // from class: com.crashlytics.android.answers.SamplingEventFilter.1
        {
            add(SessionEvent.Type.START);
            add(SessionEvent.Type.RESUME);
            add(SessionEvent.Type.PAUSE);
            add(SessionEvent.Type.STOP);
        }
    };
    final int a;

    public SamplingEventFilter(int i) {
        this.a = i;
    }

    @Override // com.crashlytics.android.answers.m
    public boolean a(SessionEvent sessionEvent) {
        return (b.contains(sessionEvent.c) && sessionEvent.a.e == null) && (Math.abs(sessionEvent.a.c.hashCode() % this.a) != 0);
    }
}
