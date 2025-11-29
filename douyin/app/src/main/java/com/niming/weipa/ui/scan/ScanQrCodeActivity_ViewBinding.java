package com.niming.weipa.ui.scan;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ScanQrCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private ScanQrCodeActivity f9110b;

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity) {
        this(scanQrCodeActivity, scanQrCodeActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ScanQrCodeActivity scanQrCodeActivity = this.f9110b;
        if (scanQrCodeActivity != null) {
            this.f9110b = null;
            scanQrCodeActivity.titleView = null;
            scanQrCodeActivity.zxingview = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity, View view) {
        this.f9110b = scanQrCodeActivity;
        scanQrCodeActivity.titleView = (TitleView) e.c(view, R.id.title_view, "field 'titleView'", TitleView.class);
        scanQrCodeActivity.zxingview = (CustomZXingView) e.c(view, R.id.zxingview, "field 'zxingview'", CustomZXingView.class);
    }
}
