package com.google.firebase.components;

import com.google.firebase.i.a;
import com.google.firebase.i.b;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {
    private final Map.Entry o0;
    private final a p0;

    private p(Map.Entry entry, a aVar) {
        this.o0 = entry;
        this.p0 = aVar;
    }

    public static Runnable a(Map.Entry entry, a aVar) {
        return new p(entry, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((b) this.o0.getKey()).a(this.p0);
    }
}
