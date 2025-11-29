package com.niming.weipa.p298ui.scan;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.scan.ScanQrCodeActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ScanQrCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private ScanQrCodeActivity f31914b;

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity) {
        this(scanQrCodeActivity, scanQrCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public ScanQrCodeActivity_ViewBinding(ScanQrCodeActivity scanQrCodeActivity, View view) {
        this.f31914b = scanQrCodeActivity;
        scanQrCodeActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        scanQrCodeActivity.zxingview = (CustomZXingView) Utils.m34300b(view, R.id.zxingview, "field 'zxingview'", CustomZXingView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ScanQrCodeActivity scanQrCodeActivity = this.f31914b;
        if (scanQrCodeActivity != null) {
            this.f31914b = null;
            scanQrCodeActivity.titleView = null;
            scanQrCodeActivity.zxingview = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
