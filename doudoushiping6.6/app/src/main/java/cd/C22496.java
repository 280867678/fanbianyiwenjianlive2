package cd;

import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22496 extends AbstractC22380<File> {

    /* renamed from: ̖̙̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f68299;

    /* renamed from: ̙̙̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22498 f68300;

    @Override // rxc.Observer
    public void onError(Throwable th) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22496(C22498 r1, String str) {
        this.f68300 = r1;
        this.f68299 = str;
    }

    /* renamed from: ̗ */
    public void onNext(File file) {
        C22489.m72881(this.f68299);
        this.f68300.m72892(file.getAbsolutePath());
    }
}
