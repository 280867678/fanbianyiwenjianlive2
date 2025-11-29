package com.mixpanel.android.mpmetrics;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.mixpanel.android.util.C8435f;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.h */
/* loaded from: classes3.dex */
public class C8365h implements InstallReferrerStateListener {

    /* renamed from: b */
    private static String f26981b = "MixpanelAPI.InstallReferrerPlay";

    /* renamed from: c */
    private static final int f26982c = 5;

    /* renamed from: d */
    private static final int f26983d = 2500;

    /* renamed from: j */
    private Context f26989j;

    /* renamed from: k */
    private AbstractC8367a f26990k;

    /* renamed from: l */
    private InstallReferrerClient f26991l;

    /* renamed from: a */
    protected static final Pattern f26980a = Pattern.compile("(^|&)utm_source=([^&#=]*)([#&]|$)");

    /* renamed from: i */
    private static boolean f26984i = false;

    /* renamed from: e */
    private final Pattern f26985e = Pattern.compile("(^|&)utm_medium=([^&#=]*)([#&]|$)");

    /* renamed from: f */
    private final Pattern f26986f = Pattern.compile("(^|&)utm_campaign=([^&#=]*)([#&]|$)");

    /* renamed from: g */
    private final Pattern f26987g = Pattern.compile("(^|&)utm_content=([^&#=]*)([#&]|$)");

    /* renamed from: h */
    private final Pattern f26988h = Pattern.compile("(^|&)utm_term=([^&#=]*)([#&]|$)");

    /* renamed from: m */
    private int f26992m = 0;

    /* renamed from: n */
    private Timer f26993n = new Timer();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.h$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8367a {
        /* renamed from: a */
        void mo42663a();
    }

    public C8365h(Context context, AbstractC8367a aVar) {
        this.f26989j = context;
        this.f26990k = aVar;
    }

    /* renamed from: a */
    public void m42805a(int i) {
        boolean z = true;
        if (i != -1) {
            if (i == 0) {
                try {
                    m42804a(this.f26991l.getInstallReferrer().getInstallReferrer());
                } catch (Exception e) {
                    C8435f.m42390b(f26981b, "There was an error fetching your referrer details.", e);
                }
            } else if (i == 1) {
                C8435f.m42391b(f26981b, "Service is currently unavailable.");
            } else if (i == 2) {
                C8435f.m42391b(f26981b, "API not available on the current Play Store app.");
            } else if (i == 3) {
                C8435f.m42391b(f26981b, "Unexpected error.");
            }
            z = false;
        } else {
            C8435f.m42391b(f26981b, "Service was disconnected unexpectedly.");
        }
        if (z) {
            m42799e();
        } else {
            m42801c();
        }
    }

    /* renamed from: a */
    public void m42806a() {
        C8435f.m42391b(f26981b, "Install Referrer Service Disconnected.");
        m42799e();
    }

    /* renamed from: b */
    public void m42802b() {
        try {
            this.f26991l = InstallReferrerClient.newBuilder(this.f26989j).build();
            this.f26991l.startConnection(this);
            f26984i = true;
        } catch (SecurityException e) {
            C8435f.m42384e(f26981b, "Install referrer client could not start connection", e);
        }
    }

    /* renamed from: e */
    private void m42799e() {
        if (this.f26992m > 5) {
            C8435f.m42391b(f26981b, "Already retried 5 times. Disconnecting...");
            m42801c();
            return;
        }
        this.f26993n.schedule(new TimerTask() { // from class: com.mixpanel.android.mpmetrics.h.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C8365h.this.m42802b();
            }
        }, 2500L);
        this.f26992m++;
    }

    /* renamed from: c */
    public void m42801c() {
        InstallReferrerClient installReferrerClient = this.f26991l;
        if (installReferrerClient != null && installReferrerClient.isReady()) {
            try {
                this.f26991l.endConnection();
            } catch (Exception e) {
                C8435f.m42384e(f26981b, "Error closing referrer connection", e);
            }
        }
    }

    /* renamed from: d */
    public static boolean m42800d() {
        return f26984i;
    }

    /* renamed from: a */
    void m42804a(String str) {
        if (str != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(AopConstants.REFERRER, str);
            String a = m42803a(f26980a.matcher(str));
            if (a != null) {
                hashMap.put("utm_source", a);
            }
            String a2 = m42803a(this.f26985e.matcher(str));
            if (a2 != null) {
                hashMap.put("utm_medium", a2);
            }
            String a3 = m42803a(this.f26986f.matcher(str));
            if (a3 != null) {
                hashMap.put("utm_campaign", a3);
            }
            String a4 = m42803a(this.f26987g.matcher(str));
            if (a4 != null) {
                hashMap.put("utm_content", a4);
            }
            String a5 = m42803a(this.f26988h.matcher(str));
            if (a5 != null) {
                hashMap.put("utm_term", a5);
            }
            C8395p.m42555a(this.f26989j, "com.mixpanel.android.mpmetrics.ReferralInfo", hashMap);
            AbstractC8367a aVar = this.f26990k;
            if (aVar != null) {
                aVar.mo42663a();
            }
        }
    }

    /* renamed from: a */
    private String m42803a(Matcher matcher) {
        String group;
        if (!matcher.find() || (group = matcher.group(2)) == null) {
            return null;
        }
        try {
            return URLDecoder.decode(group, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C8435f.m42385e(f26981b, "Could not decode a parameter into UTF-8");
            return null;
        }
    }
}
