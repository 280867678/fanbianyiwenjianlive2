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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.C2961k;
import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.AbstractC3678hd;
import com.google.android.gms.measurement.internal.C3622fb;
import com.google.android.gms.measurement.internal.C3762kf;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3830n;
import com.google.firebase.iid.FirebaseInstanceId;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: a */
    private static volatile FirebaseAnalytics f22848a;

    /* renamed from: b */
    private final C3622fb f22849b;

    /* renamed from: c */
    private final C3418mi f22850c;

    /* renamed from: d */
    private final boolean f22851d;

    /* renamed from: e */
    private String f22852e;

    /* renamed from: f */
    private long f22853f;

    /* renamed from: g */
    private final Object f22854g;

    /* renamed from: h */
    private ExecutorService f22855h;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$a */
    /* loaded from: classes.dex */
    public static class C4011a {

        /* renamed from: A */
        public static final String f22856A = "view_search_results";

        /* renamed from: B */
        public static final String f22857B = "earn_virtual_currency";

        /* renamed from: C */
        public static final String f22858C = "remove_from_cart";

        /* renamed from: D */
        public static final String f22859D = "checkout_progress";

        /* renamed from: E */
        public static final String f22860E = "set_checkout_option";

        /* renamed from: a */
        public static final String f22861a = "add_payment_info";

        /* renamed from: b */
        public static final String f22862b = "add_to_cart";

        /* renamed from: c */
        public static final String f22863c = "add_to_wishlist";

        /* renamed from: d */
        public static final String f22864d = "app_open";

        /* renamed from: e */
        public static final String f22865e = "begin_checkout";

        /* renamed from: f */
        public static final String f22866f = "campaign_details";

        /* renamed from: g */
        public static final String f22867g = "ecommerce_purchase";

        /* renamed from: h */
        public static final String f22868h = "generate_lead";

        /* renamed from: i */
        public static final String f22869i = "join_group";

        /* renamed from: j */
        public static final String f22870j = "level_end";

        /* renamed from: k */
        public static final String f22871k = "level_start";

        /* renamed from: l */
        public static final String f22872l = "level_up";

        /* renamed from: m */
        public static final String f22873m = "login";

        /* renamed from: n */
        public static final String f22874n = "post_score";

        /* renamed from: o */
        public static final String f22875o = "present_offer";

        /* renamed from: p */
        public static final String f22876p = "purchase_refund";

        /* renamed from: q */
        public static final String f22877q = "search";

        /* renamed from: r */
        public static final String f22878r = "select_content";

        /* renamed from: s */
        public static final String f22879s = "share";

        /* renamed from: t */
        public static final String f22880t = "sign_up";

        /* renamed from: u */
        public static final String f22881u = "spend_virtual_currency";

        /* renamed from: v */
        public static final String f22882v = "tutorial_begin";

        /* renamed from: w */
        public static final String f22883w = "tutorial_complete";

        /* renamed from: x */
        public static final String f22884x = "unlock_achievement";

        /* renamed from: y */
        public static final String f22885y = "view_item";

        /* renamed from: z */
        public static final String f22886z = "view_item_list";

        protected C4011a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$b */
    /* loaded from: classes.dex */
    public static class C4012b {

        /* renamed from: A */
        public static final String f22887A = "quantity";

        /* renamed from: B */
        public static final String f22888B = "score";

        /* renamed from: C */
        public static final String f22889C = "shipping";

        /* renamed from: D */
        public static final String f22890D = "transaction_id";

        /* renamed from: E */
        public static final String f22891E = "search_term";

        /* renamed from: F */
        public static final String f22892F = "success";

        /* renamed from: G */
        public static final String f22893G = "tax";

        /* renamed from: H */
        public static final String f22894H = "value";

        /* renamed from: I */
        public static final String f22895I = "virtual_currency_name";

        /* renamed from: J */
        public static final String f22896J = "campaign";

        /* renamed from: K */
        public static final String f22897K = "source";

        /* renamed from: L */
        public static final String f22898L = "medium";

        /* renamed from: M */
        public static final String f22899M = "term";

        /* renamed from: N */
        public static final String f22900N = "content";

        /* renamed from: O */
        public static final String f22901O = "aclid";

        /* renamed from: P */
        public static final String f22902P = "cp1";

        /* renamed from: Q */
        public static final String f22903Q = "item_brand";

        /* renamed from: R */
        public static final String f22904R = "item_variant";

        /* renamed from: S */
        public static final String f22905S = "item_list";

        /* renamed from: T */
        public static final String f22906T = "checkout_step";

        /* renamed from: U */
        public static final String f22907U = "checkout_option";

        /* renamed from: V */
        public static final String f22908V = "creative_name";

        /* renamed from: W */
        public static final String f22909W = "creative_slot";

        /* renamed from: X */
        public static final String f22910X = "affiliation";

        /* renamed from: Y */
        public static final String f22911Y = "index";

        /* renamed from: a */
        public static final String f22912a = "achievement_id";

        /* renamed from: b */
        public static final String f22913b = "character";

        /* renamed from: c */
        public static final String f22914c = "travel_class";

        /* renamed from: d */
        public static final String f22915d = "content_type";

        /* renamed from: e */
        public static final String f22916e = "currency";

        /* renamed from: f */
        public static final String f22917f = "coupon";

        /* renamed from: g */
        public static final String f22918g = "start_date";

        /* renamed from: h */
        public static final String f22919h = "end_date";

        /* renamed from: i */
        public static final String f22920i = "extend_session";

        /* renamed from: j */
        public static final String f22921j = "flight_number";

        /* renamed from: k */
        public static final String f22922k = "group_id";

        /* renamed from: l */
        public static final String f22923l = "item_category";

        /* renamed from: m */
        public static final String f22924m = "item_id";

        /* renamed from: n */
        public static final String f22925n = "item_location_id";

        /* renamed from: o */
        public static final String f22926o = "item_name";

        /* renamed from: p */
        public static final String f22927p = "location";

        /* renamed from: q */
        public static final String f22928q = "level";

        /* renamed from: r */
        public static final String f22929r = "level_name";
        @Deprecated

        /* renamed from: s */
        public static final String f22930s = "sign_up_method";

        /* renamed from: t */
        public static final String f22931t = "method";

        /* renamed from: u */
        public static final String f22932u = "number_of_nights";

        /* renamed from: v */
        public static final String f22933v = "number_of_passengers";

        /* renamed from: w */
        public static final String f22934w = "number_of_rooms";

        /* renamed from: x */
        public static final String f22935x = "destination";

        /* renamed from: y */
        public static final String f22936y = "origin";

        /* renamed from: z */
        public static final String f22937z = "price";

        protected C4012b() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$c */
    /* loaded from: classes.dex */
    public static class C4013c {

        /* renamed from: a */
        public static final String f22938a = "sign_up_method";

        /* renamed from: b */
        public static final String f22939b = "allow_personalized_ads";

        protected C4013c() {
        }
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f22848a == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f22848a == null) {
                    if (C3418mi.m17275b(context)) {
                        f22848a = new FirebaseAnalytics(C3418mi.m17303a(context));
                    } else {
                        f22848a = new FirebaseAnalytics(C3622fb.m16338a(context, (zzv) null));
                    }
                }
            }
        }
        return f22848a;
    }

    /* renamed from: a */
    public final void m14300a(@NonNull @Size(max = 40, min = 1) String str, @Nullable Bundle bundle) {
        if (this.f22851d) {
            this.f22850c.m17286a(str, bundle);
        } else {
            this.f22849b.m16321h().m16177a("app", str, bundle, true);
        }
    }

    /* renamed from: a */
    public final void m14299a(@NonNull @Size(max = 24, min = 1) String str, @Nullable @Size(max = 36) String str2) {
        if (this.f22851d) {
            this.f22850c.m17285a(str, str2);
        } else {
            this.f22849b.m16321h().m16174a("app", str, (Object) str2, false);
        }
    }

    @Keep
    @MainThread
    public final void setCurrentScreen(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f22851d) {
            this.f22850c.m17304a(activity, str, str2);
        } else if (!C3762kf.m15837a()) {
            this.f22849b.mo15690D_().m16436e().m16429a("setCurrentScreen must be called from the main thread");
        } else {
            this.f22849b.m16312v().m16126a(activity, str, str2);
        }
    }

    /* renamed from: a */
    public final void m14298a(boolean z) {
        if (this.f22851d) {
            this.f22850c.m17278a(z);
        } else {
            this.f22849b.m16321h().m16168a(z);
        }
    }

    /* renamed from: a */
    public final void m14301a(@Nullable String str) {
        if (this.f22851d) {
            this.f22850c.m17287a(str);
        } else {
            this.f22849b.m16321h().m16174a("app", FileDownloadModel.f25357c, (Object) str, true);
        }
    }

    @Deprecated
    /* renamed from: a */
    public final void m14304a(long j) {
        if (this.f22851d) {
            this.f22850c.m17305a(j);
        } else {
            this.f22849b.m16321h().m16191a(j);
        }
    }

    /* renamed from: b */
    public final void m14296b(long j) {
        if (this.f22851d) {
            this.f22850c.m17276b(j);
        } else {
            this.f22849b.m16321h().m16167b(j);
        }
    }

    /* renamed from: c */
    private final ExecutorService m14293c() {
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            if (this.f22855h == null) {
                this.f22855h = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
            }
            executorService = this.f22855h;
        }
        return executorService;
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<String> m14305a() {
        try {
            String d = m14291d();
            if (d != null) {
                return C3830n.m15556a(d);
            }
            return C3830n.m15553a(m14293c(), new CallableC4015b(this));
        } catch (Exception e) {
            if (this.f22851d) {
                this.f22850c.m17306a(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            } else {
                this.f22849b.mo15690D_().m16436e().m16429a("Failed to schedule task for getAppInstanceId");
            }
            return C3830n.m15557a(e);
        }
    }

    private FirebaseAnalytics(C3622fb fbVar) {
        C2793aa.m19050a(fbVar);
        this.f22849b = fbVar;
        this.f22850c = null;
        this.f22851d = false;
        this.f22854g = new Object();
    }

    private FirebaseAnalytics(C3418mi miVar) {
        C2793aa.m19050a(miVar);
        this.f22849b = null;
        this.f22850c = miVar;
        this.f22851d = true;
        this.f22854g = new Object();
    }

    /* renamed from: b */
    public final void m14297b() {
        m14294b((String) null);
        if (this.f22851d) {
            this.f22850c.m17277b();
        } else {
            this.f22849b.m16321h().m16152d(this.f22849b.mo15663l().mo18446a());
        }
    }

    @Keep
    public final String getFirebaseInstanceId() {
        return FirebaseInstanceId.m14069a().m14052c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m14294b(String str) {
        synchronized (this.f22854g) {
            this.f22852e = str;
            if (this.f22851d) {
                this.f22853f = C2961k.m18442e().mo18445b();
            } else {
                this.f22853f = this.f22849b.mo15663l().mo18445b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final String m14291d() {
        long j;
        synchronized (this.f22854g) {
            if (this.f22851d) {
                j = C2961k.m18442e().mo18445b();
            } else {
                j = this.f22849b.mo15663l().mo18445b();
            }
            if (Math.abs(j - this.f22853f) >= 1000) {
                return null;
            }
            return this.f22852e;
        }
    }

    @Keep
    public static AbstractC3678hd getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C3418mi a;
        if (C3418mi.m17275b(context) && (a = C3418mi.m17301a(context, (String) null, (String) null, (String) null, bundle)) != null) {
            return new C4014a(a);
        }
        return null;
    }
}
