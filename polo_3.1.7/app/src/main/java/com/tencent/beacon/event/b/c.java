package com.tencent.beacon.event.b;

import android.support.annotation.Nullable;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.c.a;
import com.tencent.beacon.event.open.BeaconEvent;

/* compiled from: EventHandler.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public c f6145a;

    public abstract BeaconEvent a(BeaconEvent beaconEvent);

    public void a(c cVar) {
        this.f6145a = cVar;
    }

    @Nullable
    public final EventBean b(BeaconEvent beaconEvent) {
        BeaconEvent a2 = a(beaconEvent);
        c cVar = this.f6145a;
        if (cVar != null) {
            return cVar.b(a2);
        }
        return a.a(a2);
    }
}
