package com.gg.ssp.a;

import android.content.Context;
import android.content.ContextWrapper;
import android.support.annotation.NonNull;
import android.view.WindowManager;
import com.gg.ssp.net.x.a;

/* compiled from: SspToastUtils */
final class j extends ContextWrapper {
    public Context getApplicationContext() {
        return this;
    }

    j() {
        super(a.b());
    }

    @Override // android.content.Context, android.content.ContextWrapper
    public Object getSystemService(@NonNull String str) {
        if ("window".equals(str)) {
            return new k((WindowManager) getBaseContext().getSystemService(str), null);
        }
        return super.getSystemService(str);
    }
}
