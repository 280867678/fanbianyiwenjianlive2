package d.l.c;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Context f10616a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f10617b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ int f10618c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ String f10619d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m3(Context context, String str, int i2, String str2) {
        this.f10616a = context;
        this.f10617b = str;
        this.f10618c = i2;
        this.f10619d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l3.c(this.f10616a, this.f10617b, this.f10618c, this.f10619d);
    }
}
