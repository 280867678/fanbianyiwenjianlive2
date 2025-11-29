package com.limit.cache.p339f;

import android.app.Activity;
import android.text.TextUtils;
import com.limit.cache.p340g.C5485i;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.f.h */
/* loaded from: classes.dex */
public class C5454h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.f.h$a */
    /* loaded from: classes.dex */
    public static class C5455a extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ C5485i.AbstractC5486a f20962d;

        /* renamed from: e */
        final /* synthetic */ String f20963e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5455a(Activity activity, boolean z, C5485i.AbstractC5486a abstractC5486a, String str) {
            super(activity, z);
            this.f20962d = abstractC5486a;
            this.f20963e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            this.f20962d.mo21138a(this.f20963e, false, str);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            this.f20962d.mo21138a(this.f20963e, true, "成功");
        }
    }

    /* renamed from: a */
    public static String m24292a(String str) {
        return "C".equalsIgnoreCase(str) ? "0" : "D".equalsIgnoreCase(str) ? SdkVersion.MINI_VERSION : "E".equalsIgnoreCase(str) ? "2" : "F".equalsIgnoreCase(str) ? "3" : "G".equalsIgnoreCase(str) ? "4" : "H".equalsIgnoreCase(str) ? "5" : "I".equalsIgnoreCase(str) ? "6" : "J".equalsIgnoreCase(str) ? "7" : "K".equalsIgnoreCase(str) ? "8" : "L".equalsIgnoreCase(str) ? "9" : "Z".equalsIgnoreCase(str) ? "-" : "Y".equalsIgnoreCase(str) ? "." : "O".equalsIgnoreCase(str) ? "A" : "P".equalsIgnoreCase(str) ? "B" : "Q".equalsIgnoreCase(str) ? "C" : "R".equalsIgnoreCase(str) ? "D" : "S".equalsIgnoreCase(str) ? "E" : "X".equalsIgnoreCase(str) ? "F" : "A".equalsIgnoreCase(str) ? "G" : "B".equalsIgnoreCase(str) ? "H" : "0".equalsIgnoreCase(str) ? "I" : SdkVersion.MINI_VERSION.equalsIgnoreCase(str) ? "J" : "2".equalsIgnoreCase(str) ? "K" : "3".equalsIgnoreCase(str) ? "L" : "4".equalsIgnoreCase(str) ? "M" : "5".equalsIgnoreCase(str) ? "N" : "6".equalsIgnoreCase(str) ? "O" : "7".equalsIgnoreCase(str) ? "P" : "8".equalsIgnoreCase(str) ? "Q" : "9".equalsIgnoreCase(str) ? "R" : ".".equalsIgnoreCase(str) ? "S" : "-".equalsIgnoreCase(str) ? "T" : "M".equalsIgnoreCase(str) ? "U" : "N".equalsIgnoreCase(str) ? "V" : "T".equalsIgnoreCase(str) ? "W" : "U".equalsIgnoreCase(str) ? "X" : "V".equalsIgnoreCase(str) ? "Y" : "W".equalsIgnoreCase(str) ? "Z" : "";
    }

    /* renamed from: b */
    public static void m24293b(String str, Activity activity, C5485i.AbstractC5486a abstractC5486a) {
        if (TextUtils.isEmpty(str)) {
            abstractC5486a.mo21138a(str, false, "host是空的");
            return;
        }
        C1441g.m7353a("ping===" + str);
        C5456i.m24298c(str).mo21023Z().mo24599k(C1459v.m7423e((RxAppCompatActivity) activity)).mo24598d(new C5455a(activity, false, abstractC5486a, str));
    }
}
