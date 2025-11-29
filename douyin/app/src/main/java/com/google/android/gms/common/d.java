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
import com.google.android.gms.base.R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.internal.r1;
import com.google.android.gms.common.api.internal.u1;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.i;
import com.google.android.gms.common.util.l;
import com.google.android.gms.common.util.v;
import com.google.android.gms.internal.base.o;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.n;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class d extends e {
    private static final Object h = new Object();
    private static final d i = new d();
    public static final int j = e.f5944a;
    public static final String k = "com.google.android.gms";
    @GuardedBy("mLock")
    private String g;

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class a extends o {

        /* renamed from: b  reason: collision with root package name */
        private final Context f5932b;

        public a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.f5932b = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int d2 = d.this.d(this.f5932b);
            if (d.this.c(d2)) {
                d.this.e(this.f5932b, d2);
            }
        }
    }

    public static d a() {
        return i;
    }

    public boolean b(Activity activity, int i2, int i3) {
        return b(activity, i2, i3, null);
    }

    @Override // com.google.android.gms.common.e
    public final boolean c(int i2) {
        return super.c(i2);
    }

    @Override // com.google.android.gms.common.e
    @HideFirstParty
    public int d(Context context) {
        return super.d(context);
    }

    public void e(Context context, int i2) {
        a(context, i2, (String) null, a(context, i2, 0, "n"));
    }

    @MainThread
    public k<Void> a(Activity activity) {
        int i2 = j;
        a0.a("makeGooglePlayServicesAvailable must be called from the main thread");
        int a2 = a(activity, i2);
        if (a2 == 0) {
            return n.a((Object) null);
        }
        u1 b2 = u1.b(activity);
        b2.b(new ConnectionResult(a2, null), 0);
        return b2.h();
    }

    public boolean b(Activity activity, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a2 = a(activity, i2, i3, onCancelListener);
        if (a2 == null) {
            return false;
        }
        a(activity, a2, f.m, onCancelListener);
        return true;
    }

    @Override // com.google.android.gms.common.e
    @ShowFirstParty
    @KeepForSdk
    public int c(Context context) {
        return super.c(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(Context context) {
        new a(context).sendEmptyMessageDelayed(1, 120000L);
    }

    public void b(Context context, ConnectionResult connectionResult) {
        a(context, connectionResult.X(), (String) null, a(context, connectionResult));
    }

    @VisibleForTesting(otherwise = 2)
    private final String b() {
        String str;
        synchronized (h) {
            str = this.g;
        }
        return str;
    }

    @TargetApi(26)
    public void b(@NonNull Context context, @NonNull String str) {
        if (v.n()) {
            a0.a(((NotificationManager) context.getSystemService("notification")).getNotificationChannel(str));
        }
        synchronized (h) {
            this.g = str;
        }
    }

    public Dialog a(Activity activity, int i2, int i3) {
        return a(activity, i2, i3, (DialogInterface.OnCancelListener) null);
    }

    public Dialog a(Activity activity, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        return a(activity, i2, i.a(activity, a(activity, i2, "d"), i3), onCancelListener);
    }

    public final boolean a(Activity activity, @NonNull com.google.android.gms.common.api.internal.k kVar, int i2, int i3, DialogInterface.OnCancelListener onCancelListener) {
        Dialog a2 = a(activity, i2, i.a(kVar, a(activity, i2, "d"), 2), onCancelListener);
        if (a2 == null) {
            return false;
        }
        a(activity, a2, f.m, onCancelListener);
        return true;
    }

    @Override // com.google.android.gms.common.e
    public final String b(int i2) {
        return super.b(i2);
    }

    public final boolean a(Context context, ConnectionResult connectionResult, int i2) {
        PendingIntent a2 = a(context, connectionResult);
        if (a2 == null) {
            return false;
        }
        a(context, connectionResult.X(), (String) null, GoogleApiActivity.a(context, a2, i2));
        return true;
    }

    public static Dialog a(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, 16842874);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(g.b(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        a(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    @Nullable
    public final zabq a(Context context, r1 r1Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabq zabqVar = new zabq(r1Var);
        context.registerReceiver(zabqVar, intentFilter);
        zabqVar.a(context);
        if (a(context, "com.google.android.gms")) {
            return zabqVar;
        }
        r1Var.a();
        zabqVar.a();
        return null;
    }

    public k<Void> a(h<?> hVar, h<?>... hVarArr) {
        a0.a(hVar, "Requested API must not be null.");
        for (h<?> hVar2 : hVarArr) {
            a0.a(hVar2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(hVarArr.length + 1);
        arrayList.add(hVar);
        arrayList.addAll(Arrays.asList(hVarArr));
        return com.google.android.gms.common.api.internal.g.e().a(arrayList).a(new q(this));
    }

    @Override // com.google.android.gms.common.e
    @ShowFirstParty
    @KeepForSdk
    public int a(Context context, int i2) {
        return super.a(context, i2);
    }

    @Override // com.google.android.gms.common.e
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent a(Context context, int i2, @Nullable String str) {
        return super.a(context, i2, str);
    }

    @Override // com.google.android.gms.common.e
    @Nullable
    public PendingIntent a(Context context, int i2, int i3) {
        return super.a(context, i2, i3);
    }

    @Nullable
    public PendingIntent a(Context context, ConnectionResult connectionResult) {
        if (connectionResult.a0()) {
            return connectionResult.Z();
        }
        return a(context, connectionResult.X(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Dialog a(Context context, int i2, i iVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i2 == 0) {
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
        builder.setMessage(g.b(context, i2));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String a2 = g.a(context, i2);
        if (a2 != null) {
            builder.setPositiveButton(a2, iVar);
        }
        String e = g.e(context, i2);
        if (e != null) {
            builder.setTitle(e);
        }
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        if (activity instanceof FragmentActivity) {
            k.a(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
            return;
        }
        ErrorDialogFragment.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    private final void a(Context context, int i2, String str, PendingIntent pendingIntent) {
        int i3;
        if (i2 == 18) {
            e(context);
        } else if (pendingIntent != null) {
            String d2 = g.d(context, i2);
            String c2 = g.c(context, i2);
            Resources resources = context.getResources();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationCompat.e a2 = new NotificationCompat.e(context).f(true).b(true).c((CharSequence) d2).a(new NotificationCompat.c().a(c2));
            if (l.e(context)) {
                a0.b(v.i());
                a2.g(context.getApplicationInfo().icon).f(2);
                if (l.f(context)) {
                    a2.a(R.drawable.common_full_open_on_phone, resources.getString(R.string.common_open_on_phone), pendingIntent);
                } else {
                    a2.a(pendingIntent);
                }
            } else {
                a2.g(17301642).e((CharSequence) resources.getString(R.string.common_google_play_services_notification_ticker)).b(System.currentTimeMillis()).a(pendingIntent).b((CharSequence) c2);
            }
            if (v.n()) {
                a0.b(v.n());
                String b2 = b();
                if (b2 == null) {
                    b2 = "com.google.android.gms.availability";
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel(b2);
                    String b3 = g.b(context);
                    if (notificationChannel == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel(b2, b3, 4));
                    } else if (!b3.contentEquals(notificationChannel.getName())) {
                        notificationChannel.setName(b3);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
                a2.c(b2);
            }
            Notification a3 = a2.a();
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                i3 = 10436;
                g.k.set(false);
            } else {
                i3 = 39789;
            }
            notificationManager.notify(i3, a3);
        } else if (i2 == 6) {
            Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        }
    }
}
