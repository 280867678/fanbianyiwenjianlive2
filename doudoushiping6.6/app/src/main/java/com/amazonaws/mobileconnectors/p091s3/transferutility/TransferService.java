package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferService */
/* loaded from: classes2.dex */
public class TransferService extends Service {

    /* renamed from: a */
    static TransferNetworkLossHandler f7605a = null;

    /* renamed from: c */
    public static final String f7606c = "notification";

    /* renamed from: d */
    public static final String f7607d = "ongoing-notification-id";

    /* renamed from: e */
    public static final String f7608e = "remove-notification";

    /* renamed from: f */
    private static final Log f7609f = LogFactory.m65837a(TransferService.class);

    /* renamed from: i */
    private static final int f7610i = 26;

    /* renamed from: b */
    boolean f7611b = true;

    /* renamed from: g */
    private int f7612g = 1;

    /* renamed from: h */
    private boolean f7613h = true;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Can't bind to TransferService");
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f7609f.mo65847c("Starting Transfer Service to listen for network connectivity changes.");
        f7605a = TransferNetworkLossHandler.m64718a(getApplicationContext());
        synchronized (this) {
            if (this.f7611b) {
                try {
                    try {
                        f7609f.mo65847c("Registering the network receiver");
                        registerReceiver(f7605a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        this.f7611b = false;
                    } catch (IllegalStateException unused) {
                        f7609f.mo65844d("Ignoring the leak in registering the receiver.");
                    }
                } catch (IllegalArgumentException unused2) {
                    f7609f.mo65844d("Ignoring the exception trying to register the receiver for connectivity change.");
                }
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                synchronized (this) {
                    Notification notification = (Notification) intent.getParcelableExtra(f7606c);
                    if (notification != null) {
                        this.f7612g = intent.getIntExtra(f7607d, this.f7612g);
                        this.f7613h = intent.getBooleanExtra(f7608e, this.f7613h);
                        f7609f.mo65847c("Putting the service in Foreground state.");
                        startForeground(this.f7612g, notification);
                    } else {
                        f7609f.mo65841e("No notification is passed in the intent. Unable to transition to foreground.");
                    }
                }
            } catch (Exception e) {
                Log log = f7609f;
                log.mo65841e("Error in moving the service to foreground state: " + e);
            }
        }
        synchronized (this) {
            if (this.f7611b) {
                try {
                    f7609f.mo65847c("Registering the network receiver");
                    registerReceiver(f7605a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f7611b = false;
                } catch (IllegalArgumentException unused) {
                    f7609f.mo65844d("Ignoring the exception trying to register the receiver for connectivity change.");
                } catch (IllegalStateException unused2) {
                    f7609f.mo65844d("Ignoring the leak in registering the receiver.");
                }
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                f7609f.mo65847c("Moving the service out of the Foreground state.");
                synchronized (this) {
                    stopForeground(this.f7613h);
                }
            }
        } catch (Exception e) {
            Log log = f7609f;
            log.mo65841e("Error in moving the service out of the foreground state: " + e);
        }
        try {
            f7609f.mo65847c("De-registering the network receiver.");
            synchronized (this) {
                if (!this.f7611b) {
                    unregisterReceiver(f7605a);
                    this.f7611b = true;
                    f7605a = null;
                }
            }
        } catch (IllegalArgumentException unused) {
            f7609f.mo65844d("Exception trying to de-register the network receiver");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    protected void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if ((getApplicationInfo().flags & 2) != 0) {
            printWriter.printf("network status: %s\n", Boolean.valueOf(f7605a.m64716b()));
            Map<Integer, TransferRecord> a = TransferStatusUpdater.m64678a(this).m64684a();
            printWriter.printf("# of active transfers: %d\n", Integer.valueOf(a.size()));
            for (TransferRecord transferRecord : a.values()) {
                printWriter.printf("bucket: %s, key: %s, status: %s, total size: %d, current: %d\n", transferRecord.f7592p, transferRecord.f7593q, transferRecord.f7591o, Long.valueOf(transferRecord.f7584h), Long.valueOf(transferRecord.f7585i));
            }
            printWriter.flush();
        }
    }
}
