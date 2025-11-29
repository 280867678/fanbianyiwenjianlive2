package cd;

import android.app.Activity;
import android.widget.Toast;
import java.io.File;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22437 extends AbstractC22380<File> {
    final /* synthetic */ Activity val$activity;

    /* renamed from: ̖̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22394 f68080;

    /* renamed from: ̙̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22431 f68081;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22437(C22431 r1, Activity activity, C22394 r3) {
        this.f68081 = r1;
        this.val$activity = activity;
        this.f68080 = r3;
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        Toast.makeText(this.val$activity, CryptoBox.decrypt("362CA7AFA951E9691148C1468D3B61E912D35B379BC8B42C"), 0).show();
        this.f68081.m72746();
    }

    /* renamed from: ̗ */
    public void onNext(File file) {
        File file2;
        File file3;
        file2 = this.f68081.f68070;
        if (file2.exists()) {
            file3 = this.f68081.f68070;
            if (file3.length() > 0) {
                this.f68081.m69441(this.f68080);
                return;
            }
        }
        Toast.makeText(this.val$activity, CryptoBox.decrypt("362CA7AFA951E9691148C1468D3B61E912D35B379BC8B42C"), 0).show();
        this.f68081.m72746();
    }
}
