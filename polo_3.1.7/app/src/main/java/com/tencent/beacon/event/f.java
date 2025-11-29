package com.tencent.beacon.event;

import android.support.annotation.NonNull;
import com.tencent.beacon.event.open.EventResult;

/* compiled from: IEventManager.java */
/* loaded from: classes2.dex */
public interface f {
    EventResult a(String str, @NonNull EventBean eventBean);

    void a();

    boolean a(Runnable runnable);

    void b();

    void c();
}
