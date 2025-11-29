package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.provider.FontRequestWorker;
import androidx.core.provider.FontsContractCompat;

/* loaded from: classes.dex */
public class CallbackWithHandler {
    @NonNull

    /* renamed from: a */
    public final FontsContractCompat.FontRequestCallback f3392a;
    @NonNull

    /* renamed from: b */
    public final Handler f3393b;

    public CallbackWithHandler(@NonNull FontsContractCompat.FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        this.f3392a = fontRequestCallback;
        this.f3393b = handler;
    }

    /* renamed from: a */
    public final void m39883a(@NonNull final Typeface typeface) {
        final FontsContractCompat.FontRequestCallback fontRequestCallback = this.f3392a;
        this.f3393b.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.1
            @Override // java.lang.Runnable
            public void run() {
                fontRequestCallback.mo39847a(typeface);
            }
        });
    }

    /* renamed from: a */
    public final void m39884a(final int i) {
        final FontsContractCompat.FontRequestCallback fontRequestCallback = this.f3392a;
        this.f3393b.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.2
            @Override // java.lang.Runnable
            public void run() {
                fontRequestCallback.mo39848a(i);
            }
        });
    }

    /* renamed from: a */
    public void m39882a(@NonNull FontRequestWorker.TypefaceResult typefaceResult) {
        if (typefaceResult.m39859a()) {
            m39883a(typefaceResult.f3419a);
        } else {
            m39884a(typefaceResult.f3420b);
        }
    }
}
