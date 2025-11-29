package cd;

import android.graphics.Typeface;
import android.support.p019v4.content.res.ResourcesCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̖̖̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22694 extends ResourcesCompat.FontCallback {

    /* renamed from: ̗̗̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22687 f68703;

    /* renamed from: ̗̗̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ WeakReference f68704;

    @Override // android.support.p019v4.content.res.ResourcesCompat.FontCallback
    public void onFontRetrievalFailed(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22694(C22687 r1, WeakReference weakReference) {
        this.f68703 = r1;
        this.f68704 = weakReference;
    }

    @Override // android.support.p019v4.content.res.ResourcesCompat.FontCallback
    public void onFontRetrieved(@AbstractC22905 Typeface typeface) {
        this.f68703.m69204(this.f68704, typeface);
    }
}
