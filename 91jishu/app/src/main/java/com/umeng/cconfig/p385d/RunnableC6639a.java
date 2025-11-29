package com.umeng.cconfig.p385d;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import com.umeng.cconfig.p382a.C6627b;
import com.umeng.cconfig.p383b.C6633d;

/* renamed from: com.umeng.cconfig.d.a */
/* loaded from: classes.dex */
public final class RunnableC6639a implements Runnable {

    /* renamed from: a */
    private Context f27639a;

    public RunnableC6639a(Context context) {
        this.f27639a = context;
    }

    /* renamed from: a */
    private boolean m3418a() {
        boolean m3432a;
        try {
            C6633d m3427e = C6627b.m3433a(this.f27639a).m3427e();
            if (!"0".equals(m3427e.f27630c)) {
                return false;
            }
            String str = m3427e.f27628a;
            if (TextUtils.isEmpty(str) || !(m3432a = C6627b.m3433a(this.f27639a).m3432a(str))) {
                return false;
            }
            C6627b.m3433a(this.f27639a).m3430b(str);
            return m3432a;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            UMRemoteConfig.getInstance().handlerMessage(3, Boolean.valueOf(m3418a()), null);
        } catch (Exception unused) {
        }
    }
}
