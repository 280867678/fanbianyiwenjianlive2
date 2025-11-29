package com.gg.ssp.ui.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.view.View;
import com.gg.ssp.R;
import com.gg.ssp.a.h;
import com.gg.ssp.a.l;
import com.gg.ssp.ui.widget.xpopup.core.CenterPopupView;
import java.io.File;

public class SspInstallPermissionsPopup extends CenterPopupView implements View.OnClickListener {
    private File h;
    private String i;

    public SspInstallPermissionsPopup(@NonNull Context context, File file, String str) {
        super(context);
        this.h = file;
        this.i = str;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getImplLayoutId() {
        return R.layout.ssp_install_permissions_layout;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void a() {
        super.a();
        h.a(R.string.ssp_intall_apply_for_right_txt);
        a(getContext());
        findViewById(R.id.tv_confirm).setOnClickListener(this);
    }

    public void onClick(View view) {
        l();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (Build.VERSION.SDK_INT >= 26 && getContext().getPackageManager().canRequestPackageInstalls()) {
                l.a(getContext(), this.h, this.i);
            }
            l();
        }
    }

    private static void a(Context context) {
        try {
            context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + l.a())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
