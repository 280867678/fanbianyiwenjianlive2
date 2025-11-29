package com.huawei.hms.p329g;

import com.tencent.imsdk.BaseConstants;
import java.util.Calendar;
import java.util.UUID;

/* renamed from: com.huawei.hms.g.p */
/* loaded from: classes.dex */
public class C3395p {

    /* renamed from: a */
    private long f15961a = 1800000;

    /* renamed from: b */
    private long f15962b = BaseConstants.DEFAULT_MSG_TIMEOUT;

    /* renamed from: c */
    private volatile boolean f15963c = false;

    /* renamed from: d */
    private volatile long f15964d = 0;

    /* renamed from: e */
    private C3396a f15965e = null;

    /* renamed from: com.huawei.hms.g.p$a */
    /* loaded from: classes.dex */
    private class C3396a {

        /* renamed from: a */
        String f15966a = UUID.randomUUID().toString().replace("-", "");

        /* renamed from: b */
        boolean f15967b = true;

        /* renamed from: d */
        private long f15969d;

        C3396a(long j) {
            this.f15966a += "_" + j;
            this.f15969d = j;
            C3395p.this.f15963c = false;
        }

        /* renamed from: a */
        private boolean m8369a(long j, long j2) {
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(j);
            Calendar instance2 = Calendar.getInstance();
            instance2.setTimeInMillis(j2);
            return (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6)) ? false : true;
        }

        /* renamed from: b */
        private void m8368b(long j) {
            C3385g.m8415b("SessionWrapper", "getNewSession() session is flush!");
            this.f15966a = UUID.randomUUID().toString();
            this.f15966a = this.f15966a.replace("-", "");
            this.f15966a += "_" + j;
            this.f15969d = j;
            this.f15967b = true;
        }

        /* renamed from: b */
        private boolean m8367b(long j, long j2) {
            return j2 - j >= C3395p.this.f15961a;
        }

        /* renamed from: a */
        void m8370a(long j) {
            if (C3395p.this.f15963c) {
                C3395p.this.f15963c = false;
                m8368b(j);
            } else if (m8367b(this.f15969d, j) || m8369a(this.f15969d, j)) {
                m8368b(j);
            } else {
                this.f15969d = j;
                this.f15967b = false;
            }
        }
    }

    /* renamed from: a */
    public String m8376a() {
        C3396a aVar = this.f15965e;
        if (aVar != null) {
            return aVar.f15966a;
        }
        C3385g.m8413c("SessionWrapper", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8375a(long j) {
        C3396a aVar = this.f15965e;
        if (aVar == null) {
            C3385g.m8415b("SessionWrapper", "Session is first flush");
            this.f15965e = new C3396a(j);
            return;
        }
        aVar.m8370a(j);
    }

    /* renamed from: b */
    public boolean m8372b() {
        C3396a aVar = this.f15965e;
        if (aVar != null) {
            return aVar.f15967b;
        }
        C3385g.m8413c("SessionWrapper", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
