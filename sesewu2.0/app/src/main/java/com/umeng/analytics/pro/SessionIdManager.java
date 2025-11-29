package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;

/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: classes.dex */
public class SessionIdManager {

    /* renamed from: c */
    private static volatile SessionIdManager f3844c;

    /* renamed from: a */
    private SessionIdGenerateService f3845a = new SessionIdGenerateServiceImpl();

    /* renamed from: b */
    private String f3846b;

    /* renamed from: d */
    private List<AbstractC0645a> f3847d;

    /* renamed from: e */
    private String f3848e;

    /* compiled from: SessionIdManager.java */
    /* renamed from: com.umeng.analytics.pro.u$a */
    /* loaded from: classes.dex */
    public interface AbstractC0645a {
        /* renamed from: a */
        void mo11050a(String str, long j, long j2);

        /* renamed from: a */
        void mo11049a(String str, String str2, long j, long j2);
    }

    private SessionIdManager() {
    }

    /* renamed from: a */
    public static SessionIdManager m11068a() {
        if (f3844c == null) {
            synchronized (SessionIdManager.class) {
                if (f3844c == null) {
                    f3844c = new SessionIdManager();
                }
            }
        }
        return f3844c;
    }

    /* renamed from: f */
    private String m11055f(Context context) {
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(SessionTracker.f3831d, m11057d(context));
            edit.commit();
        } catch (Exception unused) {
        }
        long h = m11053h(context);
        long i = m11052i(context);
        String str = this.f3846b;
        m11066a(i, h, str, false);
        this.f3846b = this.f3845a.mo11070a(context);
        m11066a(i, h, str, true);
        this.f3845a.mo11069a(context, this.f3846b);
        return this.f3846b;
    }

    /* renamed from: g */
    private boolean m11054g(Context context) {
        return !TextUtils.isEmpty(this.f3846b) && UMStoreManager.m11220a(context).m11219a(this.f3846b) > 0;
    }

    /* renamed from: h */
    private long m11053h(Context context) {
        return m11063a(context, SessionTracker.f3833f);
    }

    /* renamed from: i */
    private long m11052i(Context context) {
        return m11063a(context, SessionTracker.f3828a);
    }

    /* renamed from: j */
    private boolean m11051j(Context context) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext(context));
            long j = sharedPreferences.getLong(SessionTracker.f3832e, 0L);
            long j2 = sharedPreferences.getLong(SessionTracker.f3833f, 0L);
            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f3845a.mo11071a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public long m11061b() {
        return this.f3845a.mo11073a();
    }

    /* renamed from: c */
    public String m11058c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f3846b = m11055f(appContext);
        } catch (Exception unused) {
        }
        return this.f3846b;
    }

    /* renamed from: d */
    public String m11057d(Context context) {
        if (TextUtils.isEmpty(this.f3846b)) {
            try {
                this.f3846b = PreferenceWrapper.getDefault(context).getString(SessionTracker.f3830c, null);
            } catch (Exception unused) {
            }
        }
        return this.f3846b;
    }

    /* renamed from: e */
    public boolean m11056e(Context context) {
        if (TextUtils.isEmpty(this.f3846b)) {
            this.f3846b = m11057d(context);
        }
        return TextUtils.isEmpty(this.f3846b) || m11051j(context) || m11054g(context);
    }

    /* renamed from: b */
    public synchronized String m11060b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f3846b = m11057d(appContext);
        if (m11056e(appContext)) {
            try {
                this.f3846b = m11055f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f3846b;
    }

    /* renamed from: a */
    public void m11067a(long j) {
        this.f3845a.mo11072a(j);
    }

    /* renamed from: a */
    public String m11065a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String str = "";
        try {
            synchronized (SessionIdManager.class) {
                str = PreferenceWrapper.getDefault(appContext).getString(SessionTracker.f3831d, "");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: b */
    public void m11059b(AbstractC0645a aVar) {
        List<AbstractC0645a> list;
        if (aVar != null && (list = this.f3847d) != null && list.size() != 0) {
            this.f3847d.remove(aVar);
        }
    }

    /* renamed from: a */
    public String m11064a(Context context, long j) {
        if (TextUtils.isEmpty(this.f3848e)) {
            String A = outline.m3665A("SUB", j);
            StringBuilder T = outline.m3646T(A);
            StringBuilder T2 = outline.m3646T("%0");
            T2.append(32 - A.length());
            T2.append(UMCommonContent.f4350am);
            T.append(String.format(T2.toString(), 0));
            this.f3848e = T.toString();
        }
        return this.f3848e;
    }

    /* renamed from: a */
    private long m11063a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    /* renamed from: a */
    private void m11066a(long j, long j2, String str, boolean z) {
        List<AbstractC0645a> list = this.f3847d;
        if (list != null) {
            for (AbstractC0645a aVar : list) {
                if (z) {
                    try {
                        aVar.mo11049a(str, this.f3846b, j, j2);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.mo11050a(this.f3846b, j, j2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m11062a(AbstractC0645a aVar) {
        if (aVar != null) {
            if (this.f3847d == null) {
                this.f3847d = new ArrayList();
            }
            if (!this.f3847d.contains(aVar)) {
                this.f3847d.add(aVar);
            }
        }
    }
}
