package com.kuaishou.weapon.p0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.C0074;
import com.kuaishou.weapon.p0.C0129;
import com.kuaishou.weapon.p0.C0131;
import com.kuaishou.weapon.p0.C0133;
import com.kuaishou.weapon.p0.C0135;
import com.kuaishou.weapon.p0.C0137;
import com.kuaishou.weapon.p0.C0139;
import com.kuaishou.weapon.p0.C0141;
import com.kuaishou.weapon.p0.C0143;

/* loaded from: classes6.dex */
public class WeaponRECE extends BroadcastReceiver {

    /* renamed from: com.kuaishou.weapon.p0.receiver.WeaponRECE$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0061 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ Intent f2;

        /* renamed from: ʼ  reason: contains not printable characters */
        public final /* synthetic */ Context f3;

        public RunnableC0061(Intent intent, Context context) {
            this.f2 = intent;
            this.f3 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            String action = this.f2.getAction();
            if (!TextUtils.isEmpty(action) && action.equals(C0074.f35)) {
                C0137.m1692(this.f3).m1693(0, 0);
                C0141.m1698(this.f3).m1699(0);
                C0133.m1686(this.f3).m1687(0);
                C0135.m1689(this.f3).m1690();
                C0143.m1701(this.f3).m1702();
                C0131.m1683(this.f3).m1684(0);
                C0139.m1695(this.f3).m1696(0);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            C0129.m1680().m1681(new RunnableC0061(intent, context));
        } catch (Throwable unused) {
        }
    }
}
