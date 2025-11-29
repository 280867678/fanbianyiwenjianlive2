package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6801b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.analytics.pro.y */
/* loaded from: classes.dex */
public class C6601y {

    /* renamed from: c */
    private static volatile C6601y f26828c;

    /* renamed from: a */
    private AbstractC6599w f26829a = new C6600x();

    /* renamed from: b */
    private String f26830b;

    /* renamed from: d */
    private List<AbstractC6602a> f26831d;

    /* renamed from: e */
    private String f26832e;

    /* renamed from: com.umeng.analytics.pro.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC6602a {
        /* renamed from: a */
        void mo3469a(String str, long j, long j2, long j3);

        /* renamed from: a */
        void mo3468a(String str, String str2, long j, long j2, long j3);
    }

    private C6601y() {
    }

    /* renamed from: a */
    private long m3482a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    /* renamed from: a */
    public static C6601y m3487a() {
        if (f26828c == null) {
            synchronized (C6601y.class) {
                if (f26828c == null) {
                    f26828c = new C6601y();
                }
            }
        }
        return f26828c;
    }

    /* renamed from: a */
    private void m3485a(long j, long j2, long j3, String str, boolean z) {
        List<AbstractC6602a> list = this.f26831d;
        if (list != null) {
            for (AbstractC6602a abstractC6602a : list) {
                if (z) {
                    try {
                        abstractC6602a.mo3468a(str, this.f26830b, j, j2, j3);
                    } catch (Exception unused) {
                    }
                } else {
                    abstractC6602a.mo3469a(this.f26830b, j, j2, j3);
                }
            }
        }
    }

    /* renamed from: f */
    private String m3474f(Context context) {
        String str;
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(C6595u.f26810d, m3476d(context));
            edit.commit();
        } catch (Exception unused) {
        }
        long m3472h = m3472h(context);
        long m3471i = m3471i(context);
        String str2 = this.f26830b;
        long m3515a = C6595u.m3515a(context);
        long j = m3515a * 5000;
        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + m3515a);
        if (!FieldManager.allow(C6801b.f28193E)) {
            str = "--->>>*** foreground count druation云控参数关闭。";
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
            m3485a(m3471i, m3472h, j, str2, false);
            this.f26830b = this.f26829a.mo3489a(context);
            m3485a(m3471i, m3472h, j, str2, true);
            this.f26829a.mo3488a(context, this.f26830b);
            return this.f26830b;
        } else {
            str = "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。";
        }
        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, str);
        m3485a(m3471i, m3472h, j, str2, false);
        this.f26830b = this.f26829a.mo3489a(context);
        m3485a(m3471i, m3472h, j, str2, true);
        this.f26829a.mo3488a(context, this.f26830b);
        return this.f26830b;
    }

    /* renamed from: g */
    private boolean m3473g(Context context) {
        return !TextUtils.isEmpty(this.f26830b) && C6568i.m3673a(context).m3672a(this.f26830b) > 0;
    }

    /* renamed from: h */
    private long m3472h(Context context) {
        return m3482a(context, C6595u.f26812f);
    }

    /* renamed from: i */
    private long m3471i(Context context) {
        return m3482a(context, C6595u.f26807a);
    }

    /* renamed from: j */
    private boolean m3470j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j = sharedPreferences.getLong(C6595u.f26811e, 0L);
            long j2 = sharedPreferences.getLong(C6595u.f26812f, 0L);
            if (FieldManager.allow(C6801b.f28193E) && j > 0 && j2 == 0) {
                long m3515a = C6595u.m3515a(appContext);
                if (m3515a > 0) {
                    UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j2 = j + (m3515a * 5000);
                }
            }
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f26829a.mo3490a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public String m3484a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String str = "";
        try {
            synchronized (C6601y.class) {
                str = PreferenceWrapper.getDefault(appContext).getString(C6595u.f26810d, "");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: a */
    public String m3483a(Context context, long j) {
        if (TextUtils.isEmpty(this.f26832e)) {
            String str = "SUB" + j;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f26832e = sb.toString();
        }
        return this.f26832e;
    }

    /* renamed from: a */
    public void m3486a(long j) {
        this.f26829a.mo3491a(j);
    }

    /* renamed from: a */
    public void m3481a(AbstractC6602a abstractC6602a) {
        if (abstractC6602a == null) {
            return;
        }
        if (this.f26831d == null) {
            this.f26831d = new ArrayList();
        }
        if (this.f26831d.contains(abstractC6602a)) {
            return;
        }
        this.f26831d.add(abstractC6602a);
    }

    /* renamed from: b */
    public long m3480b() {
        return this.f26829a.mo3492a();
    }

    /* renamed from: b */
    public synchronized String m3479b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f26830b = m3476d(appContext);
        if (m3475e(appContext)) {
            try {
                this.f26830b = m3474f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f26830b;
    }

    /* renamed from: b */
    public void m3478b(AbstractC6602a abstractC6602a) {
        List<AbstractC6602a> list;
        if (abstractC6602a == null || (list = this.f26831d) == null || list.size() == 0) {
            return;
        }
        this.f26831d.remove(abstractC6602a);
    }

    /* renamed from: c */
    public String m3477c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f26830b = m3474f(appContext);
        } catch (Exception unused) {
        }
        return this.f26830b;
    }

    /* renamed from: d */
    public String m3476d(Context context) {
        if (TextUtils.isEmpty(this.f26830b)) {
            try {
                this.f26830b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f26830b;
    }

    /* renamed from: e */
    public boolean m3475e(Context context) {
        if (TextUtils.isEmpty(this.f26830b)) {
            this.f26830b = m3476d(context);
        }
        return TextUtils.isEmpty(this.f26830b) || m3470j(context) || m3473g(context);
    }
}
