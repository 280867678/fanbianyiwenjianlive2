package com.google.firebase.components;

import com.google.firebase.p231a.AbstractC4371b;
import com.google.firebase.p231a.C4370a;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.q */
/* loaded from: classes2.dex */
public final /* synthetic */ class RunnableC4428q implements Runnable {

    /* renamed from: a */
    private final Map.Entry f25067a;

    /* renamed from: b */
    private final C4370a f25068b;

    private RunnableC4428q(Map.Entry entry, C4370a aVar) {
        this.f25067a = entry;
        this.f25068b = aVar;
    }

    /* renamed from: a */
    public static Runnable m16705a(Map.Entry entry, C4370a aVar) {
        return new RunnableC4428q(entry, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractC4371b) this.f25067a.getKey()).mo16582a(this.f25068b);
    }
}
