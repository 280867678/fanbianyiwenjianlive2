package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bb */
/* loaded from: classes3.dex */
public final class RunnableC16721bb implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f52550a;

    /* renamed from: b */
    final /* synthetic */ Context f52551b;

    /* renamed from: c */
    final /* synthetic */ EnumC16739e f52552c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16721bb(String str, Context context, EnumC16739e eVar) {
        this.f52550a = str;
        this.f52551b = context;
        this.f52552c = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (!TextUtils.isEmpty(this.f52550a)) {
            String[] split = this.f52550a.split(C16737c.f52580J);
            int length = split.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = "";
                    break;
                }
                String str2 = split[i];
                if (!TextUtils.isEmpty(str2) && str2.startsWith("token:")) {
                    str = str2.substring(str2.indexOf(C16737c.f52579I) + 1);
                    break;
                }
                i++;
            }
            if (!TextUtils.isEmpty(str)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive correct token");
                C16720ba.m21705d(this.f52551b, this.f52552c, str);
                C16720ba.m21722a(this.f52551b);
                return;
            }
            AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive incorrect token");
        }
    }
}
