package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.Map;

@SuppressLint({"NewApi"})
/* renamed from: com.xiaomi.push.dt */
/* loaded from: classes2.dex */
public class Notification$BuilderC16907dt extends Notification.Builder {

    /* renamed from: a */
    private Context f53094a;

    public Notification$BuilderC16907dt(Context context) {
        super(context);
        this.f53094a = context;
    }

    /* renamed from: a */
    public int m20785a(Resources resources, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            return resources.getIdentifier(str, str2, str3);
        }
        return 0;
    }

    /* renamed from: a */
    public Notification$BuilderC16907dt addExtras(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 20) {
            super.addExtras(bundle);
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC16907dt setCustomContentView(RemoteViews remoteViews) {
        if (Build.VERSION.SDK_INT >= 24) {
            super.setCustomContentView(remoteViews);
        } else {
            super.setContent(remoteViews);
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC16907dt mo20767a(Map<String, String> map) {
        return this;
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo20761d();
        return super.build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo20761d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public Context m20782e() {
        return this.f53094a;
    }
}
