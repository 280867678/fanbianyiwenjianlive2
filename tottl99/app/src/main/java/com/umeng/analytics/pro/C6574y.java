package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6774b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.analytics.pro.y */
/* loaded from: classes.dex */
public class C6574y {

    /* renamed from: c */
    private static volatile C6574y f24667c;

    /* renamed from: a */
    private AbstractC6572w f24668a = new C6573x();

    /* renamed from: b */
    private String f24669b;

    /* renamed from: d */
    private List<AbstractC6575a> f24670d;

    /* renamed from: e */
    private String f24671e;

    /* renamed from: com.umeng.analytics.pro.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC6575a {
        /* renamed from: a */
        void mo23844a(String str, long j, long j2, long j3);

        /* renamed from: a */
        void mo23845a(String str, String str2, long j, long j2, long j3);
    }

    private C6574y() {
    }

    /* renamed from: a */
    private long m28777a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    /* renamed from: a */
    public static C6574y m28778a() {
        if (f24667c == null) {
            synchronized (C6574y.class) {
                if (f24667c == null) {
                    f24667c = new C6574y();
                }
            }
        }
        return f24667c;
    }

    /* renamed from: a */
    private void m28779a(long j, long j2, long j3, String str, boolean z) {
        List<AbstractC6575a> list = this.f24670d;
        if (list != null) {
            for (AbstractC6575a abstractC6575a : list) {
                if (z) {
                    try {
                        abstractC6575a.mo23845a(str, this.f24669b, j, j2, j3);
                    } catch (Exception unused) {
                    }
                } else {
                    abstractC6575a.mo23844a(this.f24669b, j, j2, j3);
                }
            }
        }
    }

    /* renamed from: f */
    private String m28780f(Context context) {
        String str;
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(C6568u.f24649d, mo23869d(context));
            edit.commit();
        } catch (Exception unused) {
        }
        long m28782h = m28782h(context);
        long m28783i = m28783i(context);
        String str2 = this.f24669b;
        long m28741a = C6568u.m28741a(context);
        long j = m28741a * 5000;
        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + m28741a);
        if (!FieldManager.allow(C6774b.f25344E)) {
            str = "--->>>*** foreground count druation云控参数关闭。";
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
            m28779a(m28783i, m28782h, j, str2, false);
            this.f24669b = this.f24668a.mo23857a(context);
            m28779a(m28783i, m28782h, j, str2, true);
            this.f24668a.mo23859a(context, this.f24669b);
            return this.f24669b;
        } else {
            str = "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。";
        }
        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, str);
        m28779a(m28783i, m28782h, j, str2, false);
        this.f24669b = this.f24668a.mo23857a(context);
        m28779a(m28783i, m28782h, j, str2, true);
        this.f24668a.mo23859a(context, this.f24669b);
        return this.f24669b;
    }

    /* renamed from: g */
    private boolean m28781g(Context context) {
        return !TextUtils.isEmpty(this.f24669b) && C6541i.m28583a(context).mo23762a(this.f24669b) > 0;
    }

    /* renamed from: h */
    private long m28782h(Context context) {
        return m28777a(context, C6568u.f24651f);
    }

    /* renamed from: i */
    private long m28783i(Context context) {
        return m28777a(context, C6568u.f24646a);
    }

    /* renamed from: j */
    private boolean m28784j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j = sharedPreferences.getLong(C6568u.f24650e, 0L);
            long j2 = sharedPreferences.getLong(C6568u.f24651f, 0L);
            if (FieldManager.allow(C6774b.f25344E) && j > 0 && j2 == 0) {
                long m28741a = C6568u.m28741a(appContext);
                if (m28741a > 0) {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j2 = j + (m28741a * 5000);
                }
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f24668a.mo23860a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public String mo23861a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String str = "";
        try {
            synchronized (C6574y.class) {
                str = PreferenceWrapper.getDefault(appContext).getString(C6568u.f24649d, "");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: a */
    public String mo23862a(Context context, long j) {
        if (TextUtils.isEmpty(this.f24671e)) {
            String str = "SUB" + j;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f24671e = sb.toString();
        }
        return this.f24671e;
    }

    /* renamed from: a */
    public void mo23863a(long j) {
        this.f24668a.mo23858a(j);
    }

    /* renamed from: a */
    public void mo23864a(AbstractC6575a abstractC6575a) {
        if (abstractC6575a == null) {
            return;
        }
        if (this.f24670d == null) {
            this.f24670d = new ArrayList();
        }
        if (this.f24670d.contains(abstractC6575a)) {
            return;
        }
        this.f24670d.add(abstractC6575a);
    }

    /* renamed from: b */
    public long mo23865b() {
        return this.f24668a.mo23856a();
    }

    /* renamed from: b */
    public synchronized String mo23866b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f24669b = mo23869d(appContext);
        if (mo23870e(appContext)) {
            try {
                this.f24669b = m28780f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f24669b;
    }

    /* renamed from: b */
    public void mo23867b(AbstractC6575a abstractC6575a) {
        List<AbstractC6575a> list;
        if (abstractC6575a == null || (list = this.f24670d) == null || list.size() == 0) {
            return;
        }
        this.f24670d.remove(abstractC6575a);
    }

    /* renamed from: c */
    public String mo23868c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f24669b = m28780f(appContext);
        } catch (Exception unused) {
        }
        return this.f24669b;
    }

    /* renamed from: d */
    public String mo23869d(Context context) {
        if (TextUtils.isEmpty(this.f24669b)) {
            try {
                this.f24669b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f24669b;
    }

    /* renamed from: e */
    public boolean mo23870e(Context context) {
        if (TextUtils.isEmpty(this.f24669b)) {
            this.f24669b = mo23869d(context);
        }
        return TextUtils.isEmpty(this.f24669b) || m28784j(context) || m28781g(context);
    }
}
