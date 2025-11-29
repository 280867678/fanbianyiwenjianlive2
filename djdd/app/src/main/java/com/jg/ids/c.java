package com.jg.ids;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ String f5436a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f5437b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, String str) {
        this.f5437b = aVar;
        this.f5436a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5437b.c(this.f5436a);
    }
}
