package com.tencent.beacon.event.p036b;

import android.support.annotation.Nullable;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.p037c.EventBeanParser;

/* renamed from: com.tencent.beacon.event.b.c */
/* loaded from: classes2.dex */
public abstract class EventHandler {

    /* renamed from: a */
    public EventHandler f10076a;

    /* renamed from: a */
    public abstract BeaconEvent mo12679a(BeaconEvent beaconEvent);

    /* renamed from: a */
    public void m12680a(EventHandler cVar) {
        this.f10076a = cVar;
    }

    @Nullable
    /* renamed from: b */
    public final EventBean m12678b(BeaconEvent beaconEvent) {
        BeaconEvent a = mo12679a(beaconEvent);
        EventHandler cVar = this.f10076a;
        if (cVar != null) {
            return cVar.m12678b(a);
        }
        return EventBeanParser.m12677a(a);
    }
}
