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
import com.google.android.gms.base.C2903R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2941h;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.AbstractC2995br;
import com.google.android.gms.common.api.internal.AbstractC3067k;
import com.google.android.gms.common.api.internal.C2998bu;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC3233i;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3231g;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.C3325l;
import com.google.android.gms.common.util.C3335v;
import com.google.android.gms.internal.base.HandlerC3414o;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4193n;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.common.d */
/* loaded from: classes.dex */
public class C3115d extends C3135e {

    /* renamed from: b */
    public static final String f21299b = "com.google.android.gms";
    @GuardedBy("mLock")

    /* renamed from: j */
    private String f21302j;

    /* renamed from: h */
    private static final Object f21300h = new Object();

    /* renamed from: i */
    private static final C3115d f21301i = new C3115d();

    /* renamed from: a */
    public static final int f21298a = C3135e.f21344c;

    /* renamed from: a */
    public static C3115d m21884a() {
        return f21301i;
    }

    @MainThread
    /* renamed from: a */
    public AbstractC4189k<Void> m21883a(Activity activity) {
        int i = f21298a;
        C3156aa.m21628b("makeGooglePlayServicesAvailable must be called from the main thread");
        int b = mo21775b(activity, i);
        if (b == 0) {
            return C4193n.m18141a((Object) null);
        }
        C2998bu b2 = C2998bu.m22228b(activity);
        b2.m22161b(new ConnectionResult(b, null), 0);
        return b2.m22226g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.gms.common.d$a */
    /* loaded from: classes.dex */
    public class HandlerC3116a extends HandlerC3414o {

        /* renamed from: a */
        private final Context f21303a;

        public HandlerC3116a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.f21303a = context.getApplicationContext();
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
            int a = C3115d.this.mo21783a(this.f21303a);
            if (C3115d.this.mo21784a(a)) {
                C3115d.this.m21877a(this.f21303a, a);
            }
        }
    }

    /* renamed from: a */
    public Dialog m21882a(Activity activity, int i, int i2) {
        return m21881a(activity, i, i2, (DialogInterface.OnCancelListener) null);
    }

    /* renamed from: a */
    public Dialog m21881a(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return m21876a(activity, i, AbstractDialogInterface$OnClickListenerC3233i.m21481a(activity, mo21780a(activity, i, "d"), i2), onCancelListener);
    }

    /* renamed from: b */
    public boolean m21869b(Activity activity, int i, int i2) {
        return m21868b(activity, i, i2, null);
    }

    /* renamed from: a */
    public final boolean m21878a(Activity activity, @NonNull AbstractC3067k kVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a = m21876a(activity, i, AbstractDialogInterface$OnClickListenerC3233i.m21479a(kVar, mo21780a(activity, i, "d"), 2), onCancelListener);
        if (a == null) {
            return false;
        }
        m21880a(activity, a, C3139f.f21354a, onCancelListener);
        return true;
    }

    /* renamed from: b */
    public boolean m21868b(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a = m21881a(activity, i, i2, onCancelListener);
        if (a == null) {
            return false;
        }
        m21880a(activity, a, C3139f.f21354a, onCancelListener);
        return true;
    }

    /* renamed from: a */
    public void m21877a(Context context, int i) {
        m21875a(context, i, (String) null, m21781a(context, i, 0, "n"));
    }

    /* renamed from: a */
    public void m21874a(Context context, ConnectionResult connectionResult) {
        m21875a(context, connectionResult.m22483c(), (String) null, m21867b(context, connectionResult));
    }

    /* renamed from: a */
    public final boolean m21873a(Context context, ConnectionResult connectionResult, int i) {
        PendingIntent b = m21867b(context, connectionResult);
        if (b == null) {
            return false;
        }
        m21875a(context, connectionResult.m22483c(), (String) null, GoogleApiActivity.m22456a(context, b, i));
        return true;
    }

    /* renamed from: a */
    public static Dialog m21879a(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, 16842874);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(C3231g.m21485c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        m21880a(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    @Nullable
    /* renamed from: a */
    public final zabq m21872a(Context context, AbstractC2995br brVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabq zabqVar = new zabq(brVar);
        context.registerReceiver(zabqVar, intentFilter);
        zabqVar.m21937a(context);
        if (m21774b(context, "com.google.android.gms")) {
            return zabqVar;
        }
        brVar.mo22156a();
        zabqVar.m21938a();
        return null;
    }

    /* renamed from: a */
    public AbstractC4189k<Void> m21870a(C2941h<?> hVar, C2941h<?>... hVarArr) {
        C3156aa.m21634a(hVar, "Requested API must not be null.");
        for (C2941h<?> hVar2 : hVarArr) {
            C3156aa.m21634a(hVar2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(hVarArr.length + 1);
        arrayList.add(hVar);
        arrayList.addAll(Arrays.asList(hVarArr));
        return C3058g.m22084a().m22073a(arrayList).mo18171a(new C3269l(this));
    }

    @VisibleForTesting(otherwise = 2)
    /* renamed from: c */
    private final String m21866c() {
        String str;
        synchronized (f21300h) {
            str = this.f21302j;
        }
        return str;
    }

    @TargetApi(26)
    /* renamed from: a */
    public void m21871a(@NonNull Context context, @NonNull String str) {
        if (C3335v.m20981n()) {
            C3156aa.m21635a(((NotificationManager) context.getSystemService("notification")).getNotificationChannel(str));
        }
        synchronized (f21300h) {
            this.f21302j = str;
        }
    }

    @Override // com.google.android.gms.common.C3135e
    @HideFirstParty
    /* renamed from: a */
    public int mo21783a(Context context) {
        return super.mo21783a(context);
    }

    @Override // com.google.android.gms.common.C3135e
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo21775b(Context context, int i) {
        return super.mo21775b(context, i);
    }

    @Override // com.google.android.gms.common.C3135e
    /* renamed from: a */
    public final boolean mo21784a(int i) {
        return super.mo21784a(i);
    }

    @Override // com.google.android.gms.common.C3135e
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public Intent mo21780a(Context context, int i, @Nullable String str) {
        return super.mo21780a(context, i, str);
    }

    @Override // com.google.android.gms.common.C3135e
    @Nullable
    /* renamed from: a */
    public PendingIntent mo21782a(Context context, int i, int i2) {
        return super.mo21782a(context, i, i2);
    }

    @Nullable
    /* renamed from: b */
    public PendingIntent m21867b(Context context, ConnectionResult connectionResult) {
        if (connectionResult.m22487a()) {
            return connectionResult.m22482d();
        }
        return mo21782a(context, connectionResult.m22483c(), 0);
    }

    @Override // com.google.android.gms.common.C3135e
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo21776b(Context context) {
        return super.mo21776b(context);
    }

    @Override // com.google.android.gms.common.C3135e
    /* renamed from: b */
    public final String mo21777b(int i) {
        return super.mo21777b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Dialog m21876a(Context context, int i, AbstractDialogInterface$OnClickListenerC3233i iVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(C3231g.m21485c(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String e = C3231g.m21483e(context, i);
        if (e != null) {
            builder.setPositiveButton(e, iVar);
        }
        String a = C3231g.m21490a(context, i);
        if (a != null) {
            builder.setTitle(a);
        }
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21880a(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        if (activity instanceof FragmentActivity) {
            C3268k.m21252a(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
            return;
        }
        ErrorDialogFragment.m22479a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    /* renamed from: a */
    private final void m21875a(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        if (i == 18) {
            m21865c(context);
        } else if (pendingIntent != null) {
            String b = C3231g.m21486b(context, i);
            String d = C3231g.m21484d(context, i);
            Resources resources = context.getResources();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationCompat.C0466d a = new NotificationCompat.C0466d(context).m40159h(true).m40162g(true).m40204a((CharSequence) b).m40205a(new NotificationCompat.C0463b().m40243c(d));
            if (C3325l.m21025a(context)) {
                C3156aa.m21631a(C3335v.m20986i());
                a.m40223a(context.getApplicationInfo().icon).m40179d(2);
                if (C3325l.m21023b(context)) {
                    a.m40219a(C2903R.C2904drawable.common_full_open_on_phone, resources.getString(C2903R.string.common_open_on_phone), pendingIntent);
                } else {
                    a.m40215a(pendingIntent);
                }
            } else {
                a.m40223a(17301642).m40172e((CharSequence) resources.getString(C2903R.string.common_google_play_services_notification_ticker)).m40217a(System.currentTimeMillis()).m40215a(pendingIntent).m40189b((CharSequence) d);
            }
            if (C3335v.m20981n()) {
                C3156aa.m21631a(C3335v.m20981n());
                String c = m21866c();
                if (c == null) {
                    c = "com.google.android.gms.availability";
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel(c);
                    String b2 = C3231g.m21487b(context);
                    if (notificationChannel == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel(c, b2, 4));
                    } else if (!b2.contentEquals(notificationChannel.getName())) {
                        notificationChannel.setName(b2);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
                a.m40171e(c);
            }
            Notification d2 = a.m40180d();
            switch (i) {
                case 1:
                case 2:
                case 3:
                    i2 = 10436;
                    C3140g.f21368k.set(false);
                    break;
                default:
                    i2 = 39789;
                    break;
            }
            notificationManager.notify(i2, d2);
        } else if (i == 6) {
            Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m21865c(Context context) {
        new HandlerC3116a(context).sendEmptyMessageDelayed(1, 120000L);
    }
}
