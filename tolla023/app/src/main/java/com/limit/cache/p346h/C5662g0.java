package com.limit.cache.p346h;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.limit.cache.p341d.C5479l;
import com.limit.shortvideo.p352dc.UpLoadConfig;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.limit.shortvideo.p352dc.UploadData;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6889d;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p120j.p189c.C2807f;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p429c0.C7448d;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.g0 */
/* loaded from: classes.dex */
public final class C5662g0 {

    /* renamed from: a */
    public static final C5662g0 f23513a = new C5662g0();

    /* renamed from: com.limit.cache.h.g0$a */
    /* loaded from: classes.dex */
    public static final class C5663a extends AbstractC3183d<UploadData> {

        /* renamed from: d */
        final /* synthetic */ Context f23514d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5663a(Context context) {
            super((Activity) context, false);
            this.f23514d = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UploadData uploadData) {
            C7603l.m1980e(uploadData, C6817am.f26898aH);
            byte[] decode = Base64.decode(uploadData.getVideo_upload(), 0);
            C7603l.m1981d(decode, "decode(t.video_upload, Base64.DEFAULT)");
            C5479l.f23177a.m8266L(new String(decode, C7448d.f29862a));
        }
    }

    private C5662g0() {
    }

    /* renamed from: a */
    public final UpLoadLimit m7672a() {
        String str = (String) C1495y.f6883a.m21627a(C1452a.f6832d, "");
        return !TextUtils.isEmpty(str) ? (UpLoadLimit) new C2807f().m17050i(str, UpLoadLimit.class) : new UpLoadLimit(1, 0, 1, 1, new UpLoadConfig(null, 1000.0d, 1.0d, 20, 1, 6000, 10, null, 1, null, 641, null));
    }

    /* renamed from: b */
    public final void m7671b(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        C3182c.m15947d().m15930i().m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5663a(context));
    }
}
