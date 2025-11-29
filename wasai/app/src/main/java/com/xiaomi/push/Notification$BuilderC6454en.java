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
/* renamed from: com.xiaomi.push.en */
/* loaded from: classes2.dex */
public class Notification$BuilderC6454en extends Notification.Builder {

    /* renamed from: a */
    private Context f24439a;

    public Notification$BuilderC6454en(Context context) {
        super(context);
        this.f24439a = context;
    }

    /* renamed from: a */
    public int m2025a(Resources resources, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            return resources.getIdentifier(str, str2, str3);
        }
        return 0;
    }

    /* renamed from: a */
    protected Context mo26333a() {
        return this.f24439a;
    }

    /* renamed from: a */
    public Notification$BuilderC6454en addExtras(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 20) {
            super.addExtras(bundle);
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC6454en setCustomContentView(RemoteViews remoteViews) {
        if (Build.VERSION.SDK_INT >= 24) {
            super.setCustomContentView(remoteViews);
        } else {
            super.setContent(remoteViews);
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC6454en mo2006a(Map<String, String> map) {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m2026a() {
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        m2026a();
        return super.build();
    }
}
