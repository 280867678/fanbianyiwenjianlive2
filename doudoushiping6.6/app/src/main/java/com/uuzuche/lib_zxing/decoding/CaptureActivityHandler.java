package com.uuzuche.lib_zxing.decoding;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.uuzuche.lib_zxing.C16551R;
import com.uuzuche.lib_zxing.activity.CaptureFragment;
import com.uuzuche.lib_zxing.p434a.C16560d;
import com.uuzuche.lib_zxing.view.C16586a;
import com.uuzuche.lib_zxing.view.ViewfinderView;
import java.util.Vector;

/* loaded from: classes5.dex */
public final class CaptureActivityHandler extends Handler {

    /* renamed from: a */
    private static final String f52061a = "CaptureActivityHandler";

    /* renamed from: b */
    private final CaptureFragment f52062b;

    /* renamed from: c */
    private final C16575c f52063c;

    /* renamed from: d */
    private State f52064d = State.SUCCESS;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum State {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public CaptureActivityHandler(CaptureFragment captureFragment, Vector<BarcodeFormat> vector, String str, ViewfinderView viewfinderView) {
        this.f52062b = captureFragment;
        this.f52063c = new C16575c(captureFragment, vector, str, new C16586a(viewfinderView));
        this.f52063c.start();
        C16560d.m22383a().m22375c();
        m22328b();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == C16551R.C16554id.auto_focus) {
            if (this.f52064d == State.PREVIEW) {
                C16560d.m22383a().m22376b(this, C16551R.C16554id.auto_focus);
            }
        } else if (message.what == C16551R.C16554id.restart_preview) {
            Log.d(f52061a, "Got restart preview message");
            m22328b();
        } else if (message.what == C16551R.C16554id.decode_succeeded) {
            Log.d(f52061a, "Got decode succeeded message");
            this.f52064d = State.SUCCESS;
            Bundle data = message.getData();
            this.f52062b.m22348a((C7107k) message.obj, data == null ? null : (Bitmap) data.getParcelable(C16575c.f52074a));
        } else if (message.what == C16551R.C16554id.decode_failed) {
            this.f52064d = State.PREVIEW;
            C16560d.m22383a().m22381a(this.f52063c.m22323a(), C16551R.C16554id.decode);
        } else if (message.what == C16551R.C16554id.return_scan_result) {
            Log.d(f52061a, "Got return scan result message");
            this.f52062b.getActivity().setResult(-1, (Intent) message.obj);
            this.f52062b.getActivity().finish();
        } else if (message.what == C16551R.C16554id.launch_product_query) {
            Log.d(f52061a, "Got product query message");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String) message.obj));
            intent.addFlags(524288);
            this.f52062b.getActivity().startActivity(intent);
        }
    }

    /* renamed from: a */
    public void m22329a() {
        this.f52064d = State.DONE;
        C16560d.m22383a().m22374d();
        Message.obtain(this.f52063c.m22323a(), C16551R.C16554id.quit).sendToTarget();
        try {
            this.f52063c.join();
        } catch (InterruptedException unused) {
        }
        removeMessages(C16551R.C16554id.decode_succeeded);
        removeMessages(C16551R.C16554id.decode_failed);
    }

    /* renamed from: b */
    private void m22328b() {
        if (this.f52064d == State.SUCCESS) {
            this.f52064d = State.PREVIEW;
            C16560d.m22383a().m22381a(this.f52063c.m22323a(), C16551R.C16554id.decode);
            C16560d.m22383a().m22376b(this, C16551R.C16554id.auto_focus);
            this.f52062b.m22345b();
        }
    }
}
