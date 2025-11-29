package com.limit.cache.p338f;

import android.app.Activity;
import android.text.TextUtils;
import com.limit.cache.p339g.C5511i;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.f.h */
/* loaded from: classes.dex */
public class C5480h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.f.h$a */
    /* loaded from: classes.dex */
    public static class C5481a extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ C5511i.AbstractC5512a f23114d;

        /* renamed from: e */
        final /* synthetic */ String f23115e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5481a(Activity activity, boolean z, C5511i.AbstractC5512a abstractC5512a, String str) {
            super(activity, z);
            this.f23114d = abstractC5512a;
            this.f23115e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            this.f23114d.mo7006a(this.f23115e, false, str);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            this.f23114d.mo7006a(this.f23115e, true, "成功");
        }
    }

    /* renamed from: a */
    public static String m7104a(String str) {
        return "C".equalsIgnoreCase(str) ? "0" : "D".equalsIgnoreCase(str) ? SdkVersion.MINI_VERSION : "E".equalsIgnoreCase(str) ? "2" : "F".equalsIgnoreCase(str) ? "3" : "G".equalsIgnoreCase(str) ? "4" : "H".equalsIgnoreCase(str) ? "5" : "I".equalsIgnoreCase(str) ? "6" : "J".equalsIgnoreCase(str) ? "7" : "K".equalsIgnoreCase(str) ? "8" : "L".equalsIgnoreCase(str) ? "9" : "Z".equalsIgnoreCase(str) ? "-" : "Y".equalsIgnoreCase(str) ? "." : "O".equalsIgnoreCase(str) ? "A" : "P".equalsIgnoreCase(str) ? "B" : "Q".equalsIgnoreCase(str) ? "C" : "R".equalsIgnoreCase(str) ? "D" : "S".equalsIgnoreCase(str) ? "E" : "X".equalsIgnoreCase(str) ? "F" : "A".equalsIgnoreCase(str) ? "G" : "B".equalsIgnoreCase(str) ? "H" : "0".equalsIgnoreCase(str) ? "I" : SdkVersion.MINI_VERSION.equalsIgnoreCase(str) ? "J" : "2".equalsIgnoreCase(str) ? "K" : "3".equalsIgnoreCase(str) ? "L" : "4".equalsIgnoreCase(str) ? "M" : "5".equalsIgnoreCase(str) ? "N" : "6".equalsIgnoreCase(str) ? "O" : "7".equalsIgnoreCase(str) ? "P" : "8".equalsIgnoreCase(str) ? "Q" : "9".equalsIgnoreCase(str) ? "R" : ".".equalsIgnoreCase(str) ? "S" : "-".equalsIgnoreCase(str) ? "T" : "M".equalsIgnoreCase(str) ? "U" : "N".equalsIgnoreCase(str) ? "V" : "T".equalsIgnoreCase(str) ? "W" : "U".equalsIgnoreCase(str) ? "X" : "V".equalsIgnoreCase(str) ? "Y" : "W".equalsIgnoreCase(str) ? "Z" : "";
    }

    /* renamed from: b */
    public static void m7103b(String str, Activity activity, C5511i.AbstractC5512a abstractC5512a) {
        if (TextUtils.isEmpty(str)) {
            abstractC5512a.mo7006a(str, false, "host是空的");
            return;
        }
        C1459g.m20687a("ping===" + str);
        C5482i.m7100c(str).m7168Z().m2454k(C1477v.m20622e((RxAppCompatActivity) activity)).mo2376d(new C5481a(activity, false, abstractC5512a, str));
    }
}
