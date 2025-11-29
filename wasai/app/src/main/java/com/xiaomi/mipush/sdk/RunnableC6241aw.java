package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.aw */
/* loaded from: classes2.dex */
public final class RunnableC6241aw implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f23877a;

    /* renamed from: b */
    final /* synthetic */ Context f23878b;

    /* renamed from: c */
    final /* synthetic */ EnumC6236ar f23879c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6241aw(String str, Context context, EnumC6236ar arVar) {
        this.f23877a = str;
        this.f23878b = context;
        this.f23879c = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!TextUtils.isEmpty(this.f23877a)) {
            String str = "";
            String[] split = this.f23877a.split("~");
            int length = split.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = split[i];
                if (!TextUtils.isEmpty(str2) && str2.startsWith("token:")) {
                    str = str2.substring(str2.indexOf(":") + 1);
                    break;
                }
                i++;
            }
            if (!TextUtils.isEmpty(str)) {
                AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive correct token");
                C6240av.m2909c(this.f23878b, this.f23879c, str);
                C6240av.m2918a(this.f23878b);
                return;
            }
            AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive incorrect token");
        }
    }
}
