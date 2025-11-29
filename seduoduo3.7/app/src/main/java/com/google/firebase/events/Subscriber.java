package com.google.firebase.events;

import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public interface Subscriber {
    /* renamed from: a */
    <T> void mo15612a(Class<T> cls, Executor executor, EventHandler<? super T> eventHandler);
}
