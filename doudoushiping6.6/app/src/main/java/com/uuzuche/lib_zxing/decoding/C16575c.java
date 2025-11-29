package com.uuzuche.lib_zxing.decoding;

import android.os.Handler;
import android.os.Looper;
import com.google.zxing.AbstractC7109m;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.uuzuche.lib_zxing.activity.CaptureFragment;
import java.util.Hashtable;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.uuzuche.lib_zxing.decoding.c */
/* loaded from: classes5.dex */
public final class C16575c extends Thread {

    /* renamed from: a */
    public static final String f52074a = "barcode_bitmap";

    /* renamed from: b */
    private final CaptureFragment f52075b;

    /* renamed from: d */
    private Handler f52077d;

    /* renamed from: e */
    private final CountDownLatch f52078e = new CountDownLatch(1);

    /* renamed from: c */
    private final Hashtable<DecodeHintType, Object> f52076c = new Hashtable<>(3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16575c(CaptureFragment captureFragment, Vector<BarcodeFormat> vector, String str, AbstractC7109m mVar) {
        this.f52075b = captureFragment;
        if (vector == null || vector.isEmpty()) {
            vector = new Vector<>();
            vector.addAll(C16573a.f52067b);
            vector.addAll(C16573a.f52068c);
            vector.addAll(C16573a.f52069d);
        }
        this.f52076c.put(DecodeHintType.POSSIBLE_FORMATS, vector);
        if (str != null) {
            this.f52076c.put(DecodeHintType.CHARACTER_SET, str);
        }
        this.f52076c.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Handler m22323a() {
        try {
            this.f52078e.await();
        } catch (InterruptedException unused) {
        }
        return this.f52077d;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f52077d = new HandlerC16574b(this.f52075b, this.f52076c);
        this.f52078e.countDown();
        Looper.loop();
    }
}
