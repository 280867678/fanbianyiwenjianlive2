package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.base.C2540R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2578h;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.AbstractC2632br;
import com.google.android.gms.common.api.internal.AbstractC2704k;
import com.google.android.gms.common.api.internal.C2635bu;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC2870i;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2868g;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.C2962l;
import com.google.android.gms.common.util.C2972v;
import com.google.android.gms.internal.base.HandlerC3051o;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3830n;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.common.d */
/* loaded from: classes.dex */
public class C2752d extends C2772e {

    /* renamed from: b */
    public static final String f19273b = "com.google.android.gms";
    @GuardedBy("mLock")

    /* renamed from: j */
    private String f19276j;

    /* renamed from: h */
    private static final Object f19274h = new Object();

    /* renamed from: i */
    private static final C2752d f19275i = new C2752d();

    /* renamed from: a */
    public static final int f19272a = C2772e.f19318c;

    /* renamed from: a */
    public static C2752d m19299a() {
        return f19275i;
    }

    @MainThread
    /* renamed from: a */
    public AbstractC3826k<Void> m19298a(Activity activity) {
        int i = f19272a;
        C2793aa.m19043b("makeGooglePlayServicesAvailable must be called from the main thread");
        int b = mo19190b(activity, i);
        if (b == 0) {
            return C3830n.m15556a((Object) null);
        }
        C2635bu b2 = C2635bu.m19643b(activity);
        b2.m19576b(new ConnectionResult(b, null), 0);
        return b2.m19641g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.gms.common.d$a */
    /* loaded from: classes.dex */
    public class HandlerC2753a extends HandlerC3051o {

        /* renamed from: a */
        private final Context f19277a;

        public HandlerC2753a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.f19277a = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                int i = message.what;
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int a = C2752d.this.mo19198a(this.f19277a);
            if (C2752d.this.mo19199a(a)) {
                C2752d.this.m19292a(this.f19277a, a);
            }
        }
    }

    /* renamed from: a */
    public Dialog m19297a(Activity activity, int i, int i2) {
        return m19296a(activity, i, i2, (DialogInterface.OnCancelListener) null);
    }

    /* renamed from: a */
    public Dialog m19296a(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return m19291a(activity, i, AbstractDialogInterface$OnClickListenerC2870i.m18896a(activity, mo19195a(activity, i, "d"), i2), onCancelListener);
    }

    /* renamed from: b */
    public boolean m19284b(Activity activity, int i, int i2) {
        return m19283b(activity, i, i2, null);
    }

    /* renamed from: a */
    public final boolean m19293a(Activity activity, @NonNull AbstractC2704k kVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a = m19291a(activity, i, AbstractDialogInterface$OnClickListenerC2870i.m18894a(kVar, mo19195a(activity, i, "d"), 2), onCancelListener);
        if (a == null) {
            return false;
        }
        m19295a(activity, a, C2776f.f19328a, onCancelListener);
        return true;
    }

    /* renamed from: b */
    public boolean m19283b(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a = m19296a(activity, i, i2, onCancelListener);
        if (a == null) {
            return false;
        }
        m19295a(activity, a, C2776f.f19328a, onCancelListener);
        return true;
    }

    /* renamed from: a */
    public void m19292a(Context context, int i) {
        m19290a(context, i, (String) null, m19196a(context, i, 0, "n"));
    }

    /* renamed from: a */
    public void m19289a(Context context, ConnectionResult connectionResult) {
        m19290a(context, connectionResult.m19898c(), (String) null, m19282b(context, connectionResult));
    }

    /* renamed from: a */
    public final boolean m19288a(Context context, ConnectionResult connectionResult, int i) {
        PendingIntent b = m19282b(context, connectionResult);
        if (b == null) {
            return false;
        }
        m19290a(context, connectionResult.m19898c(), (String) null, GoogleApiActivity.m19871a(context, b, i));
        return true;
    }

    /* renamed from: a */
    public static Dialog m19294a(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, 16842874);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(C2868g.m18900c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        m19295a(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    @Nullable
    /* renamed from: a */
    public final zabq m19287a(Context context, AbstractC2632br brVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabq zabqVar = new zabq(brVar);
        context.registerReceiver(zabqVar, intentFilter);
        zabqVar.m19352a(context);
        if (m19189b(context, "com.google.android.gms")) {
            return zabqVar;
        }
        brVar.mo19571a();
        zabqVar.m19353a();
        return null;
    }

    /* renamed from: a */
    public AbstractC3826k<Void> m19285a(C2578h<?> hVar, C2578h<?>... hVarArr) {
        C2793aa.m19049a(hVar, "Requested API must not be null.");
        for (C2578h<?> hVar2 : hVarArr) {
            C2793aa.m19049a(hVar2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(hVarArr.length + 1);
        arrayList.add(hVar);
        arrayList.addAll(Arrays.asList(hVarArr));
        return C2695g.m19499a().m19488a(arrayList).mo15586a(new C2906l(this));
    }

    @VisibleForTesting(otherwise = 2)
    /* renamed from: c */
    private final String m19281c() {
        String str;
        synchronized (f19274h) {
            str = this.f19276j;
        }
        return str;
    }

    @TargetApi(26)
    /* renamed from: a */
    public void m19286a(@NonNull Context context, @NonNull String str) {
        if (C2972v.m18396n()) {
            C2793aa.m19050a(((NotificationManager) context.getSystemService("notification")).getNotificationChannel(str));
        }
        synchronized (f19274h) {
            this.f19276j = str;
        }
    }

    @Override // com.google.android.gms.common.C2772e
    @HideFirstParty
    /* renamed from: a */
    public int mo19198a(Context context) {
        return super.mo19198a(context);
    }

    @Override // com.google.android.gms.common.C2772e
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo19190b(Context context, int i) {
        return super.mo19190b(context, i);
    }

    @Override // com.google.android.gms.common.C2772e
    /* renamed from: a */
    public final boolean mo19199a(int i) {
        return super.mo19199a(i);
    }

    @Override // com.google.android.gms.common.C2772e
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public Intent mo19195a(Context context, int i, @Nullable String str) {
        return super.mo19195a(context, i, str);
    }

    @Override // com.google.android.gms.common.C2772e
    @Nullable
    /* renamed from: a */
    public PendingIntent mo19197a(Context context, int i, int i2) {
        return super.mo19197a(context, i, i2);
    }

    @Nullable
    /* renamed from: b */
    public PendingIntent m19282b(Context context, ConnectionResult connectionResult) {
        if (connectionResult.m19902a()) {
            return connectionResult.m19897d();
        }
        return mo19197a(context, connectionResult.m19898c(), 0);
    }

    @Override // com.google.android.gms.common.C2772e
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo19191b(Context context) {
        return super.mo19191b(context);
    }

    @Override // com.google.android.gms.common.C2772e
    /* renamed from: b */
    public final String mo19192b(int i) {
        return super.mo19192b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Dialog m19291a(Context context, int i, AbstractDialogInterface$OnClickListenerC2870i iVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843529, typedValue, true);
        if ("Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(context, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(C2868g.m18900c(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String e = C2868g.m18898e(context, i);
        if (e != null) {
            builder.setPositiveButton(e, iVar);
        }
        String a = C2868g.m18905a(context, i);
        if (a != null) {
            builder.setTitle(a);
        }
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19295a(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        if (activity instanceof FragmentActivity) {
            C2905k.m18667a(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
            return;
        }
        ErrorDialogFragment.m19894a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    /* renamed from: a */
    private final void m19290a(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        if (i == 18) {
            m19280c(context);
        } else if (pendingIntent != null) {
            String b = C2868g.m18901b(context, i);
            String d = C2868g.m18899d(context, i);
            Resources resources = context.getResources();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationCompat.C0350c a = new NotificationCompat.C0350c(context).m36352g(true).m36355f(true).m36394a((CharSequence) b).m36395a(new NotificationCompat.C0349b().m36414c(d));
            if (C2962l.m18440a(context)) {
                C2793aa.m19046a(C2972v.m18401i());
                a.m36412a(context.getApplicationInfo().icon).m36369d(2);
                if (C2962l.m18438b(context)) {
                    a.m36408a(C2540R.C2541drawable.common_full_open_on_phone, resources.getString(C2540R.string.common_open_on_phone), pendingIntent);
                } else {
                    a.m36404a(pendingIntent);
                }
            } else {
                a.m36412a(17301642).m36362e((CharSequence) resources.getString(C2540R.string.common_google_play_services_notification_ticker)).m36406a(System.currentTimeMillis()).m36404a(pendingIntent).m36379b((CharSequence) d);
            }
            if (C2972v.m18396n()) {
                C2793aa.m19046a(C2972v.m18396n());
                String c = m19281c();
                if (c == null) {
                    c = "com.google.android.gms.availability";
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel(c);
                    String b2 = C2868g.m18902b(context);
                    if (notificationChannel == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel(c, b2, 4));
                    } else if (!b2.contentEquals(notificationChannel.getName())) {
                        notificationChannel.setName(b2);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
                a.m36361e(c);
            }
            Notification c2 = a.m36376c();
            switch (i) {
                case 1:
                case 2:
                case 3:
                    i2 = 10436;
                    C2777g.f19342k.set(false);
                    break;
                default:
                    i2 = 39789;
                    break;
            }
            notificationManager.notify(i2, c2);
        } else if (i == 6) {
            Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m19280c(Context context) {
        new HandlerC2753a(context).sendEmptyMessageDelayed(1, 120000L);
    }
}
