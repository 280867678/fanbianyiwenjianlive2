package com.umeng.cconfig.p390d;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import com.umeng.cconfig.p387a.C6969b;
import com.umeng.cconfig.p388b.C6975d;

/* renamed from: com.umeng.cconfig.d.a */
/* loaded from: classes2.dex */
public final class RunnableC6981a implements Runnable {

    /* renamed from: a */
    private Context f28397a;

    public RunnableC6981a(Context context) {
        this.f28397a = context;
    }

    /* renamed from: a */
    private boolean m3547a() {
        boolean m3561a;
        try {
            C6975d m3556e = C6969b.m3562a(this.f28397a).m3556e();
            if (!"0".equals(m3556e.f28388c)) {
                return false;
            }
            String str = m3556e.f28386a;
            if (TextUtils.isEmpty(str) || !(m3561a = C6969b.m3562a(this.f28397a).m3561a(str))) {
                return false;
            }
            C6969b.m3562a(this.f28397a).m3559b(str);
            return m3561a;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            UMRemoteConfig.getInstance().handlerMessage(3, Boolean.valueOf(m3547a()), null);
        } catch (Exception unused) {
        }
    }
}
