package com.huawei.hms.p329g;

import android.content.Context;

/* renamed from: com.huawei.hms.g.av */
/* loaded from: classes.dex */
public class C3350av {

    /* renamed from: com.huawei.hms.g.av$a */
    /* loaded from: classes.dex */
    public static class C3351a {

        /* renamed from: a */
        C3370bk f15834a;

        /* renamed from: b */
        C3370bk f15835b;

        /* renamed from: c */
        Context f15836c;

        /* renamed from: d */
        String f15837d;

        public C3351a(Context context) {
            if (context != null) {
                this.f15836c = context.getApplicationContext();
            }
            this.f15834a = new C3370bk();
            this.f15835b = new C3370bk();
        }

        /* renamed from: a */
        public C3351a m8635a(int i, String str) {
            C3370bk bkVar;
            C3385g.m8415b("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i);
            if (!C3331ae.m8710a(str)) {
                str = "";
            }
            switch (i) {
                case 0:
                    bkVar = this.f15834a;
                    bkVar.m8542b(str);
                    break;
                case 1:
                    bkVar = this.f15835b;
                    bkVar.m8542b(str);
                    break;
                default:
                    C3385g.m8413c("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
                    break;
            }
            return this;
        }

        /* renamed from: a */
        public C3351a m8634a(String str) {
            C3385g.m8415b("hmsSdk", "Builder.setAppID is execute");
            this.f15837d = str;
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C3351a m8633a(boolean z) {
            C3385g.m8415b("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
            this.f15834a.m8544b().m8556c(z);
            this.f15835b.m8544b().m8556c(z);
            return this;
        }

        /* renamed from: a */
        public void m8636a() {
            if (this.f15836c == null) {
                C3385g.m8411d("hmsSdk", "analyticsConf create(): context is null,create failed!");
                return;
            }
            C3385g.m8415b("hmsSdk", "Builder.create() is execute.");
            C3347as asVar = new C3347as("_hms_config_tag");
            asVar.m8643b(new C3370bk(this.f15834a));
            asVar.m8645a(new C3370bk(this.f15835b));
            C3345aq.m8659a().m8658a(this.f15836c);
            C3346ar.m8655a().m8654a(this.f15836c);
            C3352aw.m8630a().m8629a(asVar);
            C3345aq.m8659a().m8657a(this.f15837d);
        }

        @Deprecated
        /* renamed from: b */
        public C3351a m8632b(boolean z) {
            C3385g.m8415b("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
            this.f15834a.m8544b().m8558b(z);
            this.f15835b.m8544b().m8558b(z);
            return this;
        }

        @Deprecated
        /* renamed from: c */
        public C3351a m8631c(boolean z) {
            C3385g.m8415b("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
            this.f15834a.m8544b().m8560a(z);
            this.f15835b.m8544b().m8560a(z);
            return this;
        }
    }
}
