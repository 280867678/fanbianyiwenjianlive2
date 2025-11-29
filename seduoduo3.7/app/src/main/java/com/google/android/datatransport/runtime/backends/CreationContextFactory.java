package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import javax.inject.Inject;

/* loaded from: classes.dex */
public class CreationContextFactory {

    /* renamed from: a */
    public final Context f13521a;

    /* renamed from: b */
    public final Clock f13522b;

    /* renamed from: c */
    public final Clock f13523c;

    @Inject
    public CreationContextFactory(Context context, @WallTime Clock clock, @Monotonic Clock clock2) {
        this.f13521a = context;
        this.f13522b = clock;
        this.f13523c = clock2;
    }

    /* renamed from: a */
    public CreationContext m31009a(String str) {
        return CreationContext.m31013a(this.f13521a, this.f13522b, this.f13523c, str);
    }
}
