package com.limit.cache.p343f;

import android.app.Activity;
import android.text.TextUtils;
import com.limit.cache.p345g.C5638k;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.f.h */
/* loaded from: classes.dex */
public class C5592h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.f.h$a */
    /* loaded from: classes.dex */
    public static class C5593a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ C5638k.AbstractC5639a f23418d;

        /* renamed from: e */
        final /* synthetic */ String f23419e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5593a(Activity activity, boolean z, C5638k.AbstractC5639a abstractC5639a, String str) {
            super(activity, z);
            this.f23418d = abstractC5639a;
            this.f23419e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            this.f23418d.mo7699a(this.f23419e, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            this.f23418d.mo7699a(this.f23419e, true);
        }
    }

    /* renamed from: a */
    public static String m7842a(String str) {
        return "C".equalsIgnoreCase(str) ? "0" : "D".equalsIgnoreCase(str) ? SdkVersion.MINI_VERSION : "E".equalsIgnoreCase(str) ? "2" : "F".equalsIgnoreCase(str) ? "3" : "G".equalsIgnoreCase(str) ? "4" : "H".equalsIgnoreCase(str) ? "5" : "I".equalsIgnoreCase(str) ? "6" : "J".equalsIgnoreCase(str) ? "7" : "K".equalsIgnoreCase(str) ? "8" : "L".equalsIgnoreCase(str) ? "9" : "Z".equalsIgnoreCase(str) ? "-" : "Y".equalsIgnoreCase(str) ? "." : "O".equalsIgnoreCase(str) ? "A" : "P".equalsIgnoreCase(str) ? "B" : "Q".equalsIgnoreCase(str) ? "C" : "R".equalsIgnoreCase(str) ? "D" : "S".equalsIgnoreCase(str) ? "E" : "X".equalsIgnoreCase(str) ? "F" : "A".equalsIgnoreCase(str) ? "G" : "B".equalsIgnoreCase(str) ? "H" : "0".equalsIgnoreCase(str) ? "I" : SdkVersion.MINI_VERSION.equalsIgnoreCase(str) ? "J" : "2".equalsIgnoreCase(str) ? "K" : "3".equalsIgnoreCase(str) ? "L" : "4".equalsIgnoreCase(str) ? "M" : "5".equalsIgnoreCase(str) ? "N" : "6".equalsIgnoreCase(str) ? "O" : "7".equalsIgnoreCase(str) ? "P" : "8".equalsIgnoreCase(str) ? "Q" : "9".equalsIgnoreCase(str) ? "R" : ".".equalsIgnoreCase(str) ? "S" : "-".equalsIgnoreCase(str) ? "T" : "M".equalsIgnoreCase(str) ? "U" : "N".equalsIgnoreCase(str) ? "V" : "T".equalsIgnoreCase(str) ? "W" : "U".equalsIgnoreCase(str) ? "X" : "V".equalsIgnoreCase(str) ? "Y" : "W".equalsIgnoreCase(str) ? "Z" : "";
    }

    /* renamed from: b */
    public static void m7841b(String str, Activity activity, C5638k.AbstractC5639a abstractC5639a) {
        if (TextUtils.isEmpty(str)) {
            abstractC5639a.mo7699a(str, false);
            return;
        }
        C1474g.m21708a("ping===" + str);
        C5594i.m7838c(str).m7876p0().m2583k(C1493w.m21635e((RxAppCompatActivity) activity)).mo2505d(new C5593a(activity, false, abstractC5639a, str));
    }
}
