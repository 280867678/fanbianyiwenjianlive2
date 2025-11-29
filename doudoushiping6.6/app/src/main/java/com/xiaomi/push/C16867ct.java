package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.service.C17219s;

/* renamed from: com.xiaomi.push.ct */
/* loaded from: classes3.dex */
public class C16867ct {

    /* renamed from: a */
    private static volatile C16867ct f52932a;

    /* renamed from: b */
    private Context f52933b;

    private C16867ct(Context context) {
        this.f52933b = context;
    }

    /* renamed from: a */
    private int m21096a(int i) {
        return Math.max(60, i);
    }

    /* renamed from: a */
    public static C16867ct m21095a(Context context) {
        if (f52932a == null) {
            synchronized (C16867ct.class) {
                if (f52932a == null) {
                    f52932a = new C16867ct(context);
                }
            }
        }
        return f52932a;
    }

    /* renamed from: a */
    private void m21093a(C17219s sVar, C17088m mVar, boolean z) {
        if (sVar.m19099a(EnumC17027hk.UploadSwitch.m20262a(), true)) {
            C16872cy cyVar = new C16872cy(this.f52933b);
            if (z) {
                mVar.m19611a((C17088m.AbstractRunnableC17089a) cyVar, m21096a(sVar.m19101a(EnumC17027hk.UploadFrequency.m20262a(), 86400)));
            } else {
                mVar.m19612a((C17088m.AbstractRunnableC17089a) cyVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21092b() {
        C17088m a = C17088m.m19613a(this.f52933b);
        C17219s a2 = C17219s.m19098a(this.f52933b);
        SharedPreferences sharedPreferences = this.f52933b.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", currentTimeMillis);
        if (j == currentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", currentTimeMillis).commit();
        }
        if (Math.abs(currentTimeMillis - j) >= 172800000) {
            m21093a(a2, a, false);
            if (a2.m19099a(EnumC17027hk.StorageCollectionSwitch.m20262a(), true)) {
                int a3 = m21096a(a2.m19101a(EnumC17027hk.StorageCollectionFrequency.m20262a(), 86400));
                a.m19610a(new C16871cx(this.f52933b, a3), a3, 0);
            }
            boolean a4 = a2.m19099a(EnumC17027hk.AppIsInstalledCollectionSwitch.m20262a(), false);
            String a5 = a2.m19100a(EnumC17027hk.AppIsInstalledList.m20262a(), (String) null);
            if (a4 && !TextUtils.isEmpty(a5)) {
                int a6 = m21096a(a2.m19101a(EnumC17027hk.AppIsInstalledCollectionFrequency.m20262a(), 86400));
                a.m19610a(new C16869cv(this.f52933b, a6, a5), a6, 0);
            }
            if (a2.m19099a(EnumC17027hk.ActivityTSSwitch.m20262a(), false)) {
                m21091c();
            }
            m21093a(a2, a, true);
        }
    }

    /* renamed from: c */
    private boolean m21091c() {
        if (Build.VERSION.SDK_INT >= 14) {
            try {
                ((Application) (this.f52933b instanceof Application ? this.f52933b : this.f52933b.getApplicationContext())).registerActivityLifecycleCallbacks(new C16861cn(this.f52933b, String.valueOf(System.currentTimeMillis() / 1000)));
                return true;
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m21097a() {
        C17088m.m19613a(this.f52933b).m19607a(new RunnableC16868cu(this));
    }
}
