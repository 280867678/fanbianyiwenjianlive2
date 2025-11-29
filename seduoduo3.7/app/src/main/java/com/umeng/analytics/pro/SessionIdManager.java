package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: classes2.dex */
public class SessionIdManager {

    /* renamed from: a */
    public static volatile SessionIdManager f34251a;

    /* renamed from: b */
    public SessionIdGenerateService f34252b = new SessionIdGenerateServiceImpl();

    /* renamed from: c */
    public String f34253c;

    /* renamed from: d */
    public List<AbstractC4980a> f34254d;

    /* compiled from: SessionIdManager.java */
    /* renamed from: com.umeng.analytics.pro.u$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4980a {
        /* renamed from: a */
        void mo7189a(String str, long j, long j2);

        /* renamed from: a */
        void mo7188a(String str, String str2, long j, long j2);
    }

    /* renamed from: a */
    public static SessionIdManager m7204a() {
        if (f34251a == null) {
            synchronized (SessionIdManager.class) {
                if (f34251a == null) {
                    f34251a = new SessionIdManager();
                }
            }
        }
        return f34251a;
    }

    /* renamed from: b */
    public long m7199b() {
        return this.f34252b.mo7208a();
    }

    /* renamed from: c */
    public String m7197c(Context context) {
        Context a = UMGlobalContext.m6796a(context);
        if (a == null) {
            return "";
        }
        try {
            this.f34253c = m7194f(a);
        } catch (Exception unused) {
        }
        return this.f34253c;
    }

    /* renamed from: d */
    public String m7196d(Context context) {
        if (TextUtils.isEmpty(this.f34253c)) {
            try {
                this.f34253c = PreferenceWrapper.m6519a(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f34253c;
    }

    /* renamed from: e */
    public boolean m7195e(Context context) {
        if (TextUtils.isEmpty(this.f34253c)) {
            this.f34253c = m7196d(context);
        }
        return TextUtils.isEmpty(this.f34253c) || m7190j(context) || m7193g(context);
    }

    /* renamed from: f */
    public final String m7194f(Context context) {
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.m6519a(context).edit();
            edit.putString("pre_session_id", m7196d(context));
            edit.commit();
        } catch (Exception unused) {
        }
        long h = m7192h(context);
        long i = m7191i(context);
        String str = this.f34253c;
        m7203a(i, h, str, false);
        this.f34253c = this.f34252b.mo7206a(context);
        m7203a(i, h, str, true);
        this.f34252b.mo7205a(context, this.f34253c);
        return this.f34253c;
    }

    /* renamed from: g */
    public final boolean m7193g(Context context) {
        return !TextUtils.isEmpty(this.f34253c) && UMStoreManager.m7337a(context).m7336a(this.f34253c) > 0;
    }

    /* renamed from: h */
    public final long m7192h(Context context) {
        return m7201a(context, "a_end_time");
    }

    /* renamed from: i */
    public final long m7191i(Context context) {
        return m7201a(context, "session_start_time");
    }

    /* renamed from: j */
    public final boolean m7190j(Context context) {
        try {
            SharedPreferences a = PreferenceWrapper.m6519a(UMGlobalContext.m6796a(context));
            long j = a.getLong("a_start_time", 0L);
            long j2 = a.getLong("a_end_time", 0L);
            UMRTLog.m7104c("MobclickRT", "--->>> interval of last session is: " + (j2 - j));
            return this.f34252b.mo7207a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public synchronized String m7198b(Context context) {
        Context a = UMGlobalContext.m6796a(context);
        if (a == null) {
            return "";
        }
        this.f34253c = m7196d(a);
        if (m7195e(a)) {
            try {
                this.f34253c = m7194f(a);
            } catch (Exception unused) {
            }
        }
        return this.f34253c;
    }

    /* renamed from: a */
    public String m7202a(Context context) {
        Context a = UMGlobalContext.m6796a(context);
        if (a == null) {
            return "";
        }
        String str = "";
        try {
            synchronized (SessionIdManager.class) {
                str = PreferenceWrapper.m6519a(a).getString("pre_session_id", "");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: a */
    public final long m7201a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.m6519a(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    /* renamed from: a */
    public final void m7203a(long j, long j2, String str, boolean z) {
        List<AbstractC4980a> list = this.f34254d;
        if (list != null) {
            for (AbstractC4980a aVar : list) {
                if (z) {
                    try {
                        aVar.mo7188a(str, this.f34253c, j, j2);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.mo7189a(this.f34253c, j, j2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m7200a(AbstractC4980a aVar) {
        if (aVar != null) {
            if (this.f34254d == null) {
                this.f34254d = new ArrayList();
            }
            if (!this.f34254d.contains(aVar)) {
                this.f34254d.add(aVar);
            }
        }
    }
}
