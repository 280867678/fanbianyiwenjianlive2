package com.google.common.eventbus;

import com.google.common.annotations.Beta;
import com.google.common.base.MoreObjects;

@Beta
/* loaded from: classes2.dex */
public class DeadEvent {

    /* renamed from: a */
    public final Object f25701a;

    /* renamed from: b */
    public final Object f25702b;

    public String toString() {
        return MoreObjects.m19062a(this).m19055a("source", this.f25701a).m19055a("event", this.f25702b).toString();
    }
}
