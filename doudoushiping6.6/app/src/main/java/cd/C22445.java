package cd;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.cloudinject.feature.App;
import java.io.File;
import rxc.Observable;
import rxc.Subscriber;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22445 implements Observable.OnSubscribe<Drawable> {

    /* renamed from: ̖̖̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f68092;

    /* renamed from: ̖̙̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22446 f68093;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22445(C22446 r1, String str) {
        this.f68093 = r1;
        this.f68092 = str;
    }

    public void call(Subscriber<? super Drawable> subscriber) {
        Drawable drawable;
        try {
            File file = new File(App.getContext().getCacheDir(), C22357.m72639(this.f68092));
            if (!file.exists() || file.length() <= 0 || System.currentTimeMillis() - file.lastModified() >= 259200000) {
                Log.d(CryptoBox.decrypt("E85F941F852633C41413CBA935905FDF"), CryptoBox.decrypt("2ADFAB91DFF1C8C9195C18FD780C8C510D85BB8FFE8957C3"));
                C22372.m69598(file);
                C22439.m69428(this.f68092, file.getAbsolutePath(), 0, new C22444(this, subscriber, file));
            } else {
                Log.d(CryptoBox.decrypt("E85F941F852633C41413CBA935905FDF"), CryptoBox.decrypt("2ADFAB91DFF1C8C9195C18FD780C8C510ABFF01592C65094"));
                drawable = this.f68093.m69418(file);
                subscriber.onNext(drawable);
            }
        } catch (Exception unused) {
            subscriber.onError(new Exception(CryptoBox.decrypt("2ADFAB91DFF1C8C9CD0F943DC54D0DB7C1120881046F3755")));
        }
    }
}
