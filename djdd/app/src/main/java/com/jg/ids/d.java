package com.jg.ids;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ String f5439a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f5440b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, String str) {
        this.f5440b = aVar;
        this.f5439a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5440b.b(this.f5439a);
    }
}
