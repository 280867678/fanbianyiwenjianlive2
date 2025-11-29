package com.google.firebase.components;

import com.google.firebase.p211a.AbstractC4008b;
import com.google.firebase.p211a.C4007a;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.q */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4065q implements Runnable {

    /* renamed from: a */
    private final Map.Entry f23041a;

    /* renamed from: b */
    private final C4007a f23042b;

    private RunnableC4065q(Map.Entry entry, C4007a aVar) {
        this.f23041a = entry;
        this.f23042b = aVar;
    }

    /* renamed from: a */
    public static Runnable m14120a(Map.Entry entry, C4007a aVar) {
        return new RunnableC4065q(entry, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractC4008b) this.f23041a.getKey()).mo13997a(this.f23042b);
    }
}
