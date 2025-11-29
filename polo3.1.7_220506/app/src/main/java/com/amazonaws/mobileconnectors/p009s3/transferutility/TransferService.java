package com.amazonaws.mobileconnectors.p009s3.transferutility;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import com.amazonaws.logging.LogFactory;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import p067e.p068a.p075o.Log;
import p067e.p068a.p084r.p085a.p086a.TransferRecord;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferService */
/* loaded from: classes.dex */
public class TransferService extends Service {

    /* renamed from: e */
    public static final Log f269e = LogFactory.m21444a(TransferService.class);

    /* renamed from: f */
    public static TransferNetworkLossHandler f270f;

    /* renamed from: b */
    public boolean f271b = true;

    /* renamed from: c */
    public int f272c = 1;

    /* renamed from: d */
    public boolean f273d = true;

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if ((getApplicationInfo().flags & 2) != 0) {
            printWriter.printf("network status: %s\n", Boolean.valueOf(f270f.m21430a()));
            Map<Integer, TransferRecord> a = TransferStatusUpdater.m21417a(this).m21423a();
            printWriter.printf("# of active transfers: %d\n", Integer.valueOf(a.size()));
            for (TransferRecord hVar : a.values()) {
                printWriter.printf("bucket: %s, key: %s, status: %s, total size: %d, current: %d\n", hVar.f11920k, hVar.f11921l, hVar.f11919j, Long.valueOf(hVar.f11915f), Long.valueOf(hVar.f11916g));
            }
            printWriter.flush();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Can't bind to TransferService");
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f269e.mo10789b("Starting Transfer Service to listen for network connectivity changes.");
        f270f = TransferNetworkLossHandler.m21429a(getApplicationContext());
        synchronized (this) {
            if (this.f271b) {
                try {
                    try {
                        f269e.mo10789b("Registering the network receiver");
                        registerReceiver(f270f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        this.f271b = false;
                    } catch (IllegalStateException unused) {
                        f269e.mo10786c("Ignoring the leak in registering the receiver.");
                    }
                } catch (IllegalArgumentException unused2) {
                    f269e.mo10786c("Ignoring the exception trying to register the receiver for connectivity change.");
                }
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                f269e.mo10789b("Moving the service out of the Foreground state.");
                synchronized (this) {
                    stopForeground(this.f273d);
                }
            }
        } catch (Exception e) {
            Log cVar = f269e;
            cVar.mo10784d("Error in moving the service out of the foreground state: " + e);
        }
        try {
            f269e.mo10789b("De-registering the network receiver.");
            synchronized (this) {
                if (!this.f271b) {
                    unregisterReceiver(f270f);
                    this.f271b = true;
                    f270f = null;
                }
            }
        } catch (IllegalArgumentException unused) {
            f269e.mo10786c("Exception trying to de-register the network receiver");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                synchronized (this) {
                    Notification notification = (Notification) intent.getParcelableExtra("notification");
                    if (notification != null) {
                        this.f272c = intent.getIntExtra("ongoing-notification-id", this.f272c);
                        this.f273d = intent.getBooleanExtra("remove-notification", this.f273d);
                        f269e.mo10789b("Putting the service in Foreground state.");
                        startForeground(this.f272c, notification);
                    } else {
                        f269e.mo10784d("No notification is passed in the intent. Unable to transition to foreground.");
                    }
                }
            } catch (Exception e) {
                Log cVar = f269e;
                cVar.mo10784d("Error in moving the service to foreground state: " + e);
            }
        }
        synchronized (this) {
            if (this.f271b) {
                try {
                    f269e.mo10789b("Registering the network receiver");
                    registerReceiver(f270f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f271b = false;
                } catch (IllegalArgumentException unused) {
                    f269e.mo10786c("Ignoring the exception trying to register the receiver for connectivity change.");
                } catch (IllegalStateException unused2) {
                    f269e.mo10786c("Ignoring the leak in registering the receiver.");
                }
            }
        }
        return 1;
    }
}
