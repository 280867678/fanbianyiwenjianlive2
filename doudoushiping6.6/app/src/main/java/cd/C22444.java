package cd;

import android.graphics.drawable.Drawable;
import java.io.File;
import rxc.Subscriber;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̖̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22444 extends AbstractC22380<File> {
    final /* synthetic */ Subscriber val$subscriber;

    /* renamed from: ̖̖̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ File f68090;

    /* renamed from: ̙̙̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22445 f68091;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22444(C22445 r1, Subscriber subscriber, File file) {
        this.f68091 = r1;
        this.val$subscriber = subscriber;
        this.f68090 = file;
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.val$subscriber.onError(new Exception(CryptoBox.decrypt("22C8AA5FCE134FA8E4F944A493B48D8DFDB59523D7E62A0E")));
    }

    /* renamed from: ̗ */
    public void onNext(File file) {
        Drawable drawable;
        if (!this.f68090.exists() || this.f68090.length() <= 0) {
            this.val$subscriber.onError(new Exception(CryptoBox.decrypt("2ADFAB91DFF1C8C9CD0F943DC54D0DB7C1120881046F3755")));
            return;
        }
        Subscriber subscriber = this.val$subscriber;
        drawable = this.f68091.f68093.m69418(this.f68090);
        subscriber.onNext(drawable);
    }
}
