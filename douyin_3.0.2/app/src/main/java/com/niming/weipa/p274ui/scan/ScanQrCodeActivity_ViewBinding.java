package com.niming.weipa.p274ui.scan;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.scan.ScanQrCodeActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ScanQrCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private ScanQrCodeActivity f28504b;

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity) {
        this(scanQrCodeActivity, scanQrCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity, View view) {
        this.f28504b = scanQrCodeActivity;
        scanQrCodeActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        scanQrCodeActivity.zxingview = (CustomZXingView) Utils.m30443b(view, R.id.zxingview, "field 'zxingview'", CustomZXingView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ScanQrCodeActivity scanQrCodeActivity = this.f28504b;
        if (scanQrCodeActivity != null) {
            this.f28504b = null;
            scanQrCodeActivity.titleView = null;
            scanQrCodeActivity.zxingview = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
