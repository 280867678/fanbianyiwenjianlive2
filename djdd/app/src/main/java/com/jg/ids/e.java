package com.jg.ids;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ String f5448a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f5449b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, String str) {
        this.f5449b = aVar;
        this.f5448a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5449b.a(this.f5448a);
    }
}
