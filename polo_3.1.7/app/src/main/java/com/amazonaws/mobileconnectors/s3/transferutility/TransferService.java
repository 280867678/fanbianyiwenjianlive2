package com.amazonaws.mobileconnectors.s3.transferutility;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import e.a.r.a.a.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;

/* loaded from: classes.dex */
public class TransferService extends Service {

    /* renamed from: e  reason: collision with root package name */
    public static final c f121e = LogFactory.a(TransferService.class);

    /* renamed from: f  reason: collision with root package name */
    public static TransferNetworkLossHandler f122f;

    /* renamed from: b  reason: collision with root package name */
    public boolean f123b = true;

    /* renamed from: c  reason: collision with root package name */
    public int f124c = 1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f125d = true;

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if ((getApplicationInfo().flags & 2) != 0) {
            printWriter.printf("network status: %s\n", Boolean.valueOf(f122f.a()));
            Map<Integer, h> a2 = TransferStatusUpdater.a(this).a();
            printWriter.printf("# of active transfers: %d\n", Integer.valueOf(a2.size()));
            for (h hVar : a2.values()) {
                printWriter.printf("bucket: %s, key: %s, status: %s, total size: %d, current: %d\n", hVar.k, hVar.l, hVar.j, Long.valueOf(hVar.f7690f), Long.valueOf(hVar.f7691g));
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
        f121e.b("Starting Transfer Service to listen for network connectivity changes.");
        f122f = TransferNetworkLossHandler.a(getApplicationContext());
        synchronized (this) {
            if (this.f123b) {
                try {
                    try {
                        f121e.b("Registering the network receiver");
                        registerReceiver(f122f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        this.f123b = false;
                    } catch (IllegalStateException unused) {
                        f121e.c("Ignoring the leak in registering the receiver.");
                    }
                } catch (IllegalArgumentException unused2) {
                    f121e.c("Ignoring the exception trying to register the receiver for connectivity change.");
                }
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                f121e.b("Moving the service out of the Foreground state.");
                synchronized (this) {
                    stopForeground(this.f125d);
                }
            }
        } catch (Exception e2) {
            c cVar = f121e;
            cVar.d("Error in moving the service out of the foreground state: " + e2);
        }
        try {
            f121e.b("De-registering the network receiver.");
            synchronized (this) {
                if (!this.f123b) {
                    unregisterReceiver(f122f);
                    this.f123b = true;
                    f122f = null;
                }
            }
        } catch (IllegalArgumentException unused) {
            f121e.c("Exception trying to de-register the network receiver");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                synchronized (this) {
                    Notification notification = (Notification) intent.getParcelableExtra("notification");
                    if (notification != null) {
                        this.f124c = intent.getIntExtra("ongoing-notification-id", this.f124c);
                        this.f125d = intent.getBooleanExtra("remove-notification", this.f125d);
                        f121e.b("Putting the service in Foreground state.");
                        startForeground(this.f124c, notification);
                    } else {
                        f121e.d("No notification is passed in the intent. Unable to transition to foreground.");
                    }
                }
            } catch (Exception e2) {
                c cVar = f121e;
                cVar.d("Error in moving the service to foreground state: " + e2);
            }
        }
        synchronized (this) {
            if (this.f123b) {
                try {
                    f121e.b("Registering the network receiver");
                    registerReceiver(f122f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f123b = false;
                } catch (IllegalArgumentException unused) {
                    f121e.c("Ignoring the exception trying to register the receiver for connectivity change.");
                } catch (IllegalStateException unused2) {
                    f121e.c("Ignoring the leak in registering the receiver.");
                }
            }
        }
        return 1;
    }
}
