package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.C3324k;
import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.AbstractC4041hd;
import com.google.android.gms.measurement.internal.C3985fb;
import com.google.android.gms.measurement.internal.C4125kf;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4193n;
import com.google.firebase.iid.FirebaseInstanceId;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes2.dex */
public final class FirebaseAnalytics {

    /* renamed from: a */
    private static volatile FirebaseAnalytics f24874a;

    /* renamed from: b */
    private final C3985fb f24875b;

    /* renamed from: c */
    private final C3781mi f24876c;

    /* renamed from: d */
    private final boolean f24877d;

    /* renamed from: e */
    private String f24878e;

    /* renamed from: f */
    private long f24879f;

    /* renamed from: g */
    private final Object f24880g;

    /* renamed from: h */
    private ExecutorService f24881h;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$a */
    /* loaded from: classes2.dex */
    public static class C4374a {

        /* renamed from: A */
        public static final String f24882A = "view_search_results";

        /* renamed from: B */
        public static final String f24883B = "earn_virtual_currency";

        /* renamed from: C */
        public static final String f24884C = "remove_from_cart";

        /* renamed from: D */
        public static final String f24885D = "checkout_progress";

        /* renamed from: E */
        public static final String f24886E = "set_checkout_option";

        /* renamed from: a */
        public static final String f24887a = "add_payment_info";

        /* renamed from: b */
        public static final String f24888b = "add_to_cart";

        /* renamed from: c */
        public static final String f24889c = "add_to_wishlist";

        /* renamed from: d */
        public static final String f24890d = "app_open";

        /* renamed from: e */
        public static final String f24891e = "begin_checkout";

        /* renamed from: f */
        public static final String f24892f = "campaign_details";

        /* renamed from: g */
        public static final String f24893g = "ecommerce_purchase";

        /* renamed from: h */
        public static final String f24894h = "generate_lead";

        /* renamed from: i */
        public static final String f24895i = "join_group";

        /* renamed from: j */
        public static final String f24896j = "level_end";

        /* renamed from: k */
        public static final String f24897k = "level_start";

        /* renamed from: l */
        public static final String f24898l = "level_up";

        /* renamed from: m */
        public static final String f24899m = "login";

        /* renamed from: n */
        public static final String f24900n = "post_score";

        /* renamed from: o */
        public static final String f24901o = "present_offer";

        /* renamed from: p */
        public static final String f24902p = "purchase_refund";

        /* renamed from: q */
        public static final String f24903q = "search";

        /* renamed from: r */
        public static final String f24904r = "select_content";

        /* renamed from: s */
        public static final String f24905s = "share";

        /* renamed from: t */
        public static final String f24906t = "sign_up";

        /* renamed from: u */
        public static final String f24907u = "spend_virtual_currency";

        /* renamed from: v */
        public static final String f24908v = "tutorial_begin";

        /* renamed from: w */
        public static final String f24909w = "tutorial_complete";

        /* renamed from: x */
        public static final String f24910x = "unlock_achievement";

        /* renamed from: y */
        public static final String f24911y = "view_item";

        /* renamed from: z */
        public static final String f24912z = "view_item_list";

        protected C4374a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$b */
    /* loaded from: classes2.dex */
    public static class C4375b {

        /* renamed from: A */
        public static final String f24913A = "quantity";

        /* renamed from: B */
        public static final String f24914B = "score";

        /* renamed from: C */
        public static final String f24915C = "shipping";

        /* renamed from: D */
        public static final String f24916D = "transaction_id";

        /* renamed from: E */
        public static final String f24917E = "search_term";

        /* renamed from: F */
        public static final String f24918F = "success";

        /* renamed from: G */
        public static final String f24919G = "tax";

        /* renamed from: H */
        public static final String f24920H = "value";

        /* renamed from: I */
        public static final String f24921I = "virtual_currency_name";

        /* renamed from: J */
        public static final String f24922J = "campaign";

        /* renamed from: K */
        public static final String f24923K = "source";

        /* renamed from: L */
        public static final String f24924L = "medium";

        /* renamed from: M */
        public static final String f24925M = "term";

        /* renamed from: N */
        public static final String f24926N = "content";

        /* renamed from: O */
        public static final String f24927O = "aclid";

        /* renamed from: P */
        public static final String f24928P = "cp1";

        /* renamed from: Q */
        public static final String f24929Q = "item_brand";

        /* renamed from: R */
        public static final String f24930R = "item_variant";

        /* renamed from: S */
        public static final String f24931S = "item_list";

        /* renamed from: T */
        public static final String f24932T = "checkout_step";

        /* renamed from: U */
        public static final String f24933U = "checkout_option";

        /* renamed from: V */
        public static final String f24934V = "creative_name";

        /* renamed from: W */
        public static final String f24935W = "creative_slot";

        /* renamed from: X */
        public static final String f24936X = "affiliation";

        /* renamed from: Y */
        public static final String f24937Y = "index";

        /* renamed from: a */
        public static final String f24938a = "achievement_id";

        /* renamed from: b */
        public static final String f24939b = "character";

        /* renamed from: c */
        public static final String f24940c = "travel_class";

        /* renamed from: d */
        public static final String f24941d = "content_type";

        /* renamed from: e */
        public static final String f24942e = "currency";

        /* renamed from: f */
        public static final String f24943f = "coupon";

        /* renamed from: g */
        public static final String f24944g = "start_date";

        /* renamed from: h */
        public static final String f24945h = "end_date";

        /* renamed from: i */
        public static final String f24946i = "extend_session";

        /* renamed from: j */
        public static final String f24947j = "flight_number";

        /* renamed from: k */
        public static final String f24948k = "group_id";

        /* renamed from: l */
        public static final String f24949l = "item_category";

        /* renamed from: m */
        public static final String f24950m = "item_id";

        /* renamed from: n */
        public static final String f24951n = "item_location_id";

        /* renamed from: o */
        public static final String f24952o = "item_name";

        /* renamed from: p */
        public static final String f24953p = "location";

        /* renamed from: q */
        public static final String f24954q = "level";

        /* renamed from: r */
        public static final String f24955r = "level_name";
        @Deprecated

        /* renamed from: s */
        public static final String f24956s = "sign_up_method";

        /* renamed from: t */
        public static final String f24957t = "method";

        /* renamed from: u */
        public static final String f24958u = "number_of_nights";

        /* renamed from: v */
        public static final String f24959v = "number_of_passengers";

        /* renamed from: w */
        public static final String f24960w = "number_of_rooms";

        /* renamed from: x */
        public static final String f24961x = "destination";

        /* renamed from: y */
        public static final String f24962y = "origin";

        /* renamed from: z */
        public static final String f24963z = "price";

        protected C4375b() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$c */
    /* loaded from: classes2.dex */
    public static class C4376c {

        /* renamed from: a */
        public static final String f24964a = "sign_up_method";

        /* renamed from: b */
        public static final String f24965b = "allow_personalized_ads";

        protected C4376c() {
        }
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f24874a == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f24874a == null) {
                    if (C3781mi.m19860b(context)) {
                        f24874a = new FirebaseAnalytics(C3781mi.m19888a(context));
                    } else {
                        f24874a = new FirebaseAnalytics(C3985fb.m18923a(context, (zzv) null));
                    }
                }
            }
        }
        return f24874a;
    }

    /* renamed from: a */
    public final void m16885a(@NonNull @Size(max = 40, min = 1) String str, @Nullable Bundle bundle) {
        if (this.f24877d) {
            this.f24876c.m19871a(str, bundle);
        } else {
            this.f24875b.m18906h().m18762a("app", str, bundle, true);
        }
    }

    /* renamed from: a */
    public final void m16884a(@NonNull @Size(max = 24, min = 1) String str, @Nullable @Size(max = 36) String str2) {
        if (this.f24877d) {
            this.f24876c.m19870a(str, str2);
        } else {
            this.f24875b.m18906h().m18759a("app", str, (Object) str2, false);
        }
    }

    @Keep
    @MainThread
    public final void setCurrentScreen(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f24877d) {
            this.f24876c.m19889a(activity, str, str2);
        } else if (!C4125kf.m18422a()) {
            this.f24875b.mo18276C_().m19021e().m19014a("setCurrentScreen must be called from the main thread");
        } else {
            this.f24875b.m18897v().m18711a(activity, str, str2);
        }
    }

    /* renamed from: a */
    public final void m16883a(boolean z) {
        if (this.f24877d) {
            this.f24876c.m19863a(z);
        } else {
            this.f24875b.m18906h().m18753a(z);
        }
    }

    /* renamed from: a */
    public final void m16886a(@Nullable String str) {
        if (this.f24877d) {
            this.f24876c.m19872a(str);
        } else {
            this.f24875b.m18906h().m18759a("app", FileDownloadModel.f27541c, (Object) str, true);
        }
    }

    @Deprecated
    /* renamed from: a */
    public final void m16889a(long j) {
        if (this.f24877d) {
            this.f24876c.m19890a(j);
        } else {
            this.f24875b.m18906h().m18776a(j);
        }
    }

    /* renamed from: b */
    public final void m16881b(long j) {
        if (this.f24877d) {
            this.f24876c.m19861b(j);
        } else {
            this.f24875b.m18906h().m18752b(j);
        }
    }

    /* renamed from: c */
    private final ExecutorService m16878c() {
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            if (this.f24881h == null) {
                this.f24881h = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
            }
            executorService = this.f24881h;
        }
        return executorService;
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<String> m16890a() {
        try {
            String d = m16876d();
            if (d != null) {
                return C4193n.m18141a(d);
            }
            return C4193n.m18138a(m16878c(), new CallableC4378b(this));
        } catch (Exception e) {
            if (this.f24877d) {
                this.f24876c.m19891a(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            } else {
                this.f24875b.mo18276C_().m19021e().m19014a("Failed to schedule task for getAppInstanceId");
            }
            return C4193n.m18142a(e);
        }
    }

    private FirebaseAnalytics(C3985fb fbVar) {
        C3156aa.m21635a(fbVar);
        this.f24875b = fbVar;
        this.f24876c = null;
        this.f24877d = false;
        this.f24880g = new Object();
    }

    private FirebaseAnalytics(C3781mi miVar) {
        C3156aa.m21635a(miVar);
        this.f24875b = null;
        this.f24876c = miVar;
        this.f24877d = true;
        this.f24880g = new Object();
    }

    /* renamed from: b */
    public final void m16882b() {
        m16879b((String) null);
        if (this.f24877d) {
            this.f24876c.m19862b();
        } else {
            this.f24875b.m18906h().m18737d(this.f24875b.mo18249l().mo21031a());
        }
    }

    @Keep
    public final String getFirebaseInstanceId() {
        return FirebaseInstanceId.m16654a().m16637c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m16879b(String str) {
        synchronized (this.f24880g) {
            this.f24878e = str;
            if (this.f24877d) {
                this.f24879f = C3324k.m21027e().mo21030b();
            } else {
                this.f24879f = this.f24875b.mo18249l().mo21030b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final String m16876d() {
        long j;
        synchronized (this.f24880g) {
            if (this.f24877d) {
                j = C3324k.m21027e().mo21030b();
            } else {
                j = this.f24875b.mo18249l().mo21030b();
            }
            if (Math.abs(j - this.f24879f) >= 1000) {
                return null;
            }
            return this.f24878e;
        }
    }

    @Keep
    public static AbstractC4041hd getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C3781mi a;
        if (C3781mi.m19860b(context) && (a = C3781mi.m19886a(context, (String) null, (String) null, (String) null, bundle)) != null) {
            return new C4377a(a);
        }
        return null;
    }
}
