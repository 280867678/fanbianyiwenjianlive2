package com.crashlytics.android.answers;

import android.content.Context;
import android.os.Looper;
import io.fabric.sdk.android.services.common.C17641t;
import io.fabric.sdk.android.services.p462b.C17596l;
import io.fabric.sdk.android.services.p463c.AbstractC17599a;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.answers.g */
/* loaded from: classes2.dex */
public class C4155g {

    /* renamed from: a */
    static final String f12147a = "session_analytics_to_send";

    /* renamed from: b */
    static final String f12148b = "session_analytics.tap";

    /* renamed from: c */
    final Context f12149c;

    /* renamed from: d */
    final AbstractC17599a f12150d;

    public C4155g(Context context, AbstractC17599a aVar) {
        this.f12149c = context;
        this.f12150d = aVar;
    }

    /* renamed from: a */
    public C4134aj m56773a() throws IOException {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return new C4134aj(this.f12149c, new C4139ao(), new C17641t(), new C17596l(this.f12149c, this.f12150d.mo17933c(), f12148b, f12147a));
        }
        throw new IllegalStateException("AnswersFilesManagerProvider cannot be called on the main thread");
    }
}
