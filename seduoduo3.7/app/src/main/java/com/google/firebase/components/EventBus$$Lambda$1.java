package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EventBus$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final Map.Entry f26801a;

    /* renamed from: b */
    public final Event f26802b;

    public EventBus$$Lambda$1(Map.Entry entry, Event event) {
        this.f26801a = entry;
        this.f26802b = event;
    }

    /* renamed from: a */
    public static Runnable m16569a(Map.Entry entry, Event event) {
        return new EventBus$$Lambda$1(entry, event);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((EventHandler) this.f26801a.getKey()).mo15613a(this.f26802b);
    }
}
