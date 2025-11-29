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
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.k;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.b5;
import com.google.android.gms.measurement.internal.d7;
import com.google.android.gms.measurement.internal.fa;
import com.google.android.gms.tasks.n;
import com.google.firebase.iid.FirebaseInstanceId;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class FirebaseAnalytics {
    private static volatile FirebaseAnalytics h;

    /* renamed from: a  reason: collision with root package name */
    private final b5 f6981a;

    /* renamed from: b  reason: collision with root package name */
    private final ic f6982b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6983c;

    /* renamed from: d  reason: collision with root package name */
    private String f6984d;
    private long e;
    private final Object f;
    private ExecutorService g;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* loaded from: classes.dex */
    public static class a {
        public static final String A = "view_search_results";
        public static final String B = "earn_virtual_currency";
        public static final String C = "remove_from_cart";
        public static final String D = "checkout_progress";
        public static final String E = "set_checkout_option";

        /* renamed from: a  reason: collision with root package name */
        public static final String f6985a = "add_payment_info";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6986b = "add_to_cart";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6987c = "add_to_wishlist";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6988d = "app_open";
        public static final String e = "begin_checkout";
        public static final String f = "campaign_details";
        public static final String g = "ecommerce_purchase";
        public static final String h = "generate_lead";
        public static final String i = "join_group";
        public static final String j = "level_end";
        public static final String k = "level_start";
        public static final String l = "level_up";
        public static final String m = "login";
        public static final String n = "post_score";
        public static final String o = "present_offer";
        public static final String p = "purchase_refund";
        public static final String q = "search";
        public static final String r = "select_content";
        public static final String s = "share";
        public static final String t = "sign_up";
        public static final String u = "spend_virtual_currency";
        public static final String v = "tutorial_begin";
        public static final String w = "tutorial_complete";
        public static final String x = "unlock_achievement";
        public static final String y = "view_item";
        public static final String z = "view_item_list";

        protected a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* loaded from: classes.dex */
    public static class b {
        public static final String A = "quantity";
        public static final String B = "score";
        public static final String C = "shipping";
        public static final String D = "transaction_id";
        public static final String E = "search_term";
        public static final String F = "success";
        public static final String G = "tax";
        public static final String H = "value";
        public static final String I = "virtual_currency_name";
        public static final String J = "campaign";
        public static final String K = "source";
        public static final String L = "medium";
        public static final String M = "term";
        public static final String N = "content";
        public static final String O = "aclid";
        public static final String P = "cp1";
        public static final String Q = "item_brand";
        public static final String R = "item_variant";
        public static final String S = "item_list";
        public static final String T = "checkout_step";
        public static final String U = "checkout_option";
        public static final String V = "creative_name";
        public static final String W = "creative_slot";
        public static final String X = "affiliation";
        public static final String Y = "index";

        /* renamed from: a  reason: collision with root package name */
        public static final String f6989a = "achievement_id";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6990b = "character";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6991c = "travel_class";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6992d = "content_type";
        public static final String e = "currency";
        public static final String f = "coupon";
        public static final String g = "start_date";
        public static final String h = "end_date";
        public static final String i = "extend_session";
        public static final String j = "flight_number";
        public static final String k = "group_id";
        public static final String l = "item_category";
        public static final String m = "item_id";
        public static final String n = "item_location_id";
        public static final String o = "item_name";
        public static final String p = "location";
        public static final String q = "level";
        public static final String r = "level_name";
        @Deprecated
        public static final String s = "sign_up_method";
        public static final String t = "method";
        public static final String u = "number_of_nights";
        public static final String v = "number_of_passengers";
        public static final String w = "number_of_rooms";
        public static final String x = "destination";
        public static final String y = "origin";
        public static final String z = "price";

        protected b() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6993a = "sign_up_method";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6994b = "allow_personalized_ads";

        protected c() {
        }
    }

    private FirebaseAnalytics(b5 b5Var) {
        a0.a(b5Var);
        this.f6981a = b5Var;
        this.f6982b = null;
        this.f6983c = false;
        this.f = new Object();
    }

    private final ExecutorService c() {
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            if (this.g == null) {
                this.g = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
            }
            executorService = this.g;
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d() {
        long j;
        synchronized (this.f) {
            if (this.f6983c) {
                j = k.e().a();
            } else {
                j = this.f6981a.l().a();
            }
            if (Math.abs(j - this.e) >= 1000) {
                return null;
            }
            return this.f6984d;
        }
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (h == null) {
            synchronized (FirebaseAnalytics.class) {
                if (h == null) {
                    if (ic.b(context)) {
                        h = new FirebaseAnalytics(ic.a(context));
                    } else {
                        h = new FirebaseAnalytics(b5.a(context, (zzv) null));
                    }
                }
            }
        }
        return h;
    }

    @Keep
    public static d7 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        ic a2;
        if (ic.b(context) && (a2 = ic.a(context, (String) null, (String) null, (String) null, bundle)) != null) {
            return new com.google.firebase.analytics.b(a2);
        }
        return null;
    }

    public final void a(@NonNull @Size(max = 40, min = 1) String str, @Nullable Bundle bundle) {
        if (this.f6983c) {
            this.f6982b.a(str, bundle);
        } else {
            this.f6981a.u().a("app", str, bundle, true);
        }
    }

    public final void b(long j) {
        if (this.f6983c) {
            this.f6982b.b(j);
        } else {
            this.f6981a.u().b(j);
        }
    }

    @Keep
    public final String getFirebaseInstanceId() {
        return FirebaseInstanceId.n().c();
    }

    @Keep
    @MainThread
    public final void setCurrentScreen(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f6983c) {
            this.f6982b.a(activity, str, str2);
        } else if (!fa.a()) {
            this.f6981a.b().x().a("setCurrentScreen must be called from the main thread");
        } else {
            this.f6981a.D().a(activity, str, str2);
        }
    }

    public final void a(@NonNull @Size(max = 24, min = 1) String str, @Nullable @Size(max = 36) String str2) {
        if (this.f6983c) {
            this.f6982b.a(str, str2);
        } else {
            this.f6981a.u().a("app", str, (Object) str2, false);
        }
    }

    public final void b() {
        b((String) null);
        if (this.f6983c) {
            this.f6982b.b();
        } else {
            this.f6981a.u().d(this.f6981a.l().b());
        }
    }

    private FirebaseAnalytics(ic icVar) {
        a0.a(icVar);
        this.f6981a = null;
        this.f6982b = icVar;
        this.f6983c = true;
        this.f = new Object();
    }

    public final void a(boolean z) {
        if (this.f6983c) {
            this.f6982b.a(z);
        } else {
            this.f6981a.u().a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        synchronized (this.f) {
            this.f6984d = str;
            if (this.f6983c) {
                this.e = k.e().a();
            } else {
                this.e = this.f6981a.l().a();
            }
        }
    }

    public final void a(@Nullable String str) {
        if (this.f6983c) {
            this.f6982b.a(str);
        } else {
            this.f6981a.u().a("app", FileDownloadModel.C0, (Object) str, true);
        }
    }

    @Deprecated
    public final void a(long j) {
        if (this.f6983c) {
            this.f6982b.a(j);
        } else {
            this.f6981a.u().a(j);
        }
    }

    @NonNull
    public final com.google.android.gms.tasks.k<String> a() {
        try {
            String d2 = d();
            if (d2 != null) {
                return n.a(d2);
            }
            return n.a(c(), new com.google.firebase.analytics.c(this));
        } catch (Exception e) {
            if (this.f6983c) {
                this.f6982b.a(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            } else {
                this.f6981a.b().x().a("Failed to schedule task for getAppInstanceId");
            }
            return n.a(e);
        }
    }
}
