package com.flurry.sdk;

import java.util.Collections;

/* loaded from: classes.dex */
public final class ht implements o<aw> {

    /* renamed from: a  reason: collision with root package name */
    public String f2207a;

    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(aw awVar) {
        aw awVar2 = awVar;
        String str = awVar2.f1559a;
        boolean z = awVar2.f1560b;
        if (str != null && !str.equals(this.f2207a) && z) {
            be.a();
            be.b("Log Notification Frame", Collections.emptyMap());
            this.f2207a = str;
            fb.a().a(new iw(new ix(str, z)));
        }
    }
}
