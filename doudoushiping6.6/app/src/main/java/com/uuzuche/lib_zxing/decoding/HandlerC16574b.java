package com.uuzuche.lib_zxing.decoding;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.zxing.C7019b;
import com.google.zxing.C7101f;
import com.google.zxing.C7107k;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ReaderException;
import com.google.zxing.common.C7068i;
import com.uuzuche.lib_zxing.C16551R;
import com.uuzuche.lib_zxing.activity.CaptureFragment;
import com.uuzuche.lib_zxing.p434a.C16560d;
import com.uuzuche.lib_zxing.p434a.C16562f;
import java.util.Hashtable;

/* renamed from: com.uuzuche.lib_zxing.decoding.b */
/* loaded from: classes5.dex */
final class HandlerC16574b extends Handler {

    /* renamed from: a */
    private static final String f52071a = "b";

    /* renamed from: b */
    private final CaptureFragment f52072b;

    /* renamed from: c */
    private final C7101f f52073c = new C7101f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerC16574b(CaptureFragment captureFragment, Hashtable<DecodeHintType, Object> hashtable) {
        this.f52073c.m46563a(hashtable);
        this.f52072b = captureFragment;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == C16551R.C16554id.decode) {
            m22324a((byte[]) message.obj, message.arg1, message.arg2);
        } else if (message.what == C16551R.C16554id.quit) {
            Looper.myLooper().quit();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m22324a(byte[] bArr, int i, int i2) {
        C7107k kVar;
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        C16562f a = C16560d.m22383a().m22378a(bArr2, i2, i);
        try {
            kVar = this.f52073c.m46562b(new C7019b(new C7068i(a)));
            this.f52073c.mo46150a();
        } catch (ReaderException unused) {
            this.f52073c.mo46150a();
            kVar = null;
        } catch (Throwable th) {
            this.f52073c.mo46150a();
            throw th;
        }
        if (kVar != null) {
            long currentTimeMillis2 = System.currentTimeMillis();
            String str = f52071a;
            Log.d(str, "Found barcode (" + (currentTimeMillis2 - currentTimeMillis) + " ms):\n" + kVar.toString());
            Message obtain = Message.obtain(this.f52072b.m22350a(), C16551R.C16554id.decode_succeeded, kVar);
            Bundle bundle = new Bundle();
            bundle.putParcelable(C16575c.f52074a, a.m22352k());
            obtain.setData(bundle);
            obtain.sendToTarget();
            return;
        }
        Message.obtain(this.f52072b.m22350a(), C16551R.C16554id.decode_failed).sendToTarget();
    }
}
