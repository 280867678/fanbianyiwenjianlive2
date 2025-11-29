package d.l.c;

/* loaded from: classes.dex */
class c5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f10123a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ z4 f10124b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c5(z4 z4Var, String str) {
        this.f10124b = z4Var;
        this.f10123a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x1.a().a(this.f10123a, true);
    }
}
