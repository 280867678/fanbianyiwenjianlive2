package com.umeng.cconfig.p386d;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import com.umeng.cconfig.p383a.C6600b;
import com.umeng.cconfig.p384b.C6606d;

/* renamed from: com.umeng.cconfig.d.a */
/* loaded from: classes.dex */
public final class RunnableC6612a implements Runnable {

    /* renamed from: a */
    private Context f24793a;

    public RunnableC6612a(Context context) {
        this.f24793a = context;
    }

    /* renamed from: a */
    private boolean m28846a() {
        boolean mo23906a;
        try {
            C6606d mo23911e = C6600b.m28830a(this.f24793a).mo23911e();
            if (!"0".equals(mo23911e.f24784c)) {
                return false;
            }
            String str = mo23911e.f24782a;
            if (TextUtils.isEmpty(str) || !(mo23906a = C6600b.m28830a(this.f24793a).mo23906a(str))) {
                return false;
            }
            C6600b.m28830a(this.f24793a).mo23908b(str);
            return mo23906a;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            UMRemoteConfig.getInstance().handlerMessage(3, Boolean.valueOf(m28846a()), null);
        } catch (Exception unused) {
        }
    }
}
