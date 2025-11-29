package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C7143b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.analytics.pro.y */
/* loaded from: classes2.dex */
public class C6943y {

    /* renamed from: c */
    private static volatile C6943y f27586c;

    /* renamed from: a */
    private AbstractC6941w f27587a = new C6942x();

    /* renamed from: b */
    private String f27588b;

    /* renamed from: d */
    private List<AbstractC6944a> f27589d;

    /* renamed from: e */
    private String f27590e;

    /* renamed from: com.umeng.analytics.pro.y$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6944a {
        /* renamed from: a */
        void mo3598a(String str, long j, long j2, long j3);

        /* renamed from: a */
        void mo3597a(String str, String str2, long j, long j2, long j3);
    }

    private C6943y() {
    }

    /* renamed from: a */
    private long m3611a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    /* renamed from: a */
    public static C6943y m3616a() {
        if (f27586c == null) {
            synchronized (C6943y.class) {
                if (f27586c == null) {
                    f27586c = new C6943y();
                }
            }
        }
        return f27586c;
    }

    /* renamed from: a */
    private void m3614a(long j, long j2, long j3, String str, boolean z) {
        List<AbstractC6944a> list = this.f27589d;
        if (list != null) {
            for (AbstractC6944a abstractC6944a : list) {
                if (z) {
                    try {
                        abstractC6944a.mo3597a(str, this.f27588b, j, j2, j3);
                    } catch (Exception unused) {
                    }
                } else {
                    abstractC6944a.mo3598a(this.f27588b, j, j2, j3);
                }
            }
        }
    }

    /* renamed from: f */
    private String m3603f(Context context) {
        String str;
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(C6937u.f27568d, m3605d(context));
            edit.commit();
        } catch (Exception unused) {
        }
        long m3601h = m3601h(context);
        long m3600i = m3600i(context);
        String str2 = this.f27588b;
        long m3644a = C6937u.m3644a(context);
        long j = m3644a * 5000;
        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + m3644a);
        if (!FieldManager.allow(C7143b.f28951E)) {
            str = "--->>>*** foreground count druation云控参数关闭。";
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
            m3614a(m3600i, m3601h, j, str2, false);
            this.f27588b = this.f27587a.mo3618a(context);
            m3614a(m3600i, m3601h, j, str2, true);
            this.f27587a.mo3617a(context, this.f27588b);
            return this.f27588b;
        } else {
            str = "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。";
        }
        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, str);
        m3614a(m3600i, m3601h, j, str2, false);
        this.f27588b = this.f27587a.mo3618a(context);
        m3614a(m3600i, m3601h, j, str2, true);
        this.f27587a.mo3617a(context, this.f27588b);
        return this.f27588b;
    }

    /* renamed from: g */
    private boolean m3602g(Context context) {
        return !TextUtils.isEmpty(this.f27588b) && C6910i.m3802a(context).m3801a(this.f27588b) > 0;
    }

    /* renamed from: h */
    private long m3601h(Context context) {
        return m3611a(context, C6937u.f27570f);
    }

    /* renamed from: i */
    private long m3600i(Context context) {
        return m3611a(context, C6937u.f27565a);
    }

    /* renamed from: j */
    private boolean m3599j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j = sharedPreferences.getLong(C6937u.f27569e, 0L);
            long j2 = sharedPreferences.getLong(C6937u.f27570f, 0L);
            if (FieldManager.allow(C7143b.f28951E) && j > 0 && j2 == 0) {
                long m3644a = C6937u.m3644a(appContext);
                if (m3644a > 0) {
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j2 = j + (m3644a * 5000);
                }
            }
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f27587a.mo3619a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public String m3613a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String str = "";
        try {
            synchronized (C6943y.class) {
                str = PreferenceWrapper.getDefault(appContext).getString(C6937u.f27568d, "");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: a */
    public String m3612a(Context context, long j) {
        if (TextUtils.isEmpty(this.f27590e)) {
            String str = "SUB" + j;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f27590e = sb.toString();
        }
        return this.f27590e;
    }

    /* renamed from: a */
    public void m3615a(long j) {
        this.f27587a.mo3620a(j);
    }

    /* renamed from: a */
    public void m3610a(AbstractC6944a abstractC6944a) {
        if (abstractC6944a == null) {
            return;
        }
        if (this.f27589d == null) {
            this.f27589d = new ArrayList();
        }
        if (this.f27589d.contains(abstractC6944a)) {
            return;
        }
        this.f27589d.add(abstractC6944a);
    }

    /* renamed from: b */
    public long m3609b() {
        return this.f27587a.mo3621a();
    }

    /* renamed from: b */
    public synchronized String m3608b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f27588b = m3605d(appContext);
        if (m3604e(appContext)) {
            try {
                this.f27588b = m3603f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f27588b;
    }

    /* renamed from: b */
    public void m3607b(AbstractC6944a abstractC6944a) {
        List<AbstractC6944a> list;
        if (abstractC6944a == null || (list = this.f27589d) == null || list.size() == 0) {
            return;
        }
        this.f27589d.remove(abstractC6944a);
    }

    /* renamed from: c */
    public String m3606c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f27588b = m3603f(appContext);
        } catch (Exception unused) {
        }
        return this.f27588b;
    }

    /* renamed from: d */
    public String m3605d(Context context) {
        if (TextUtils.isEmpty(this.f27588b)) {
            try {
                this.f27588b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f27588b;
    }

    /* renamed from: e */
    public boolean m3604e(Context context) {
        if (TextUtils.isEmpty(this.f27588b)) {
            this.f27588b = m3605d(context);
        }
        return TextUtils.isEmpty(this.f27588b) || m3599j(context) || m3602g(context);
    }
}
