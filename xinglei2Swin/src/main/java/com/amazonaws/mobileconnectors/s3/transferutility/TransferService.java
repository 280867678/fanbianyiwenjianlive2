package com.amazonaws.mobileconnectors.s3.transferutility;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class TransferService extends Service {
    private static final int ANDROID_OREO = 26;
    public static final String INTENT_KEY_NOTIFICATION = "notification";
    public static final String INTENT_KEY_NOTIFICATION_ID = "ongoing-notification-id";
    public static final String INTENT_KEY_REMOVE_NOTIFICATION = "remove-notification";
    private static final Log LOGGER = LogFactory.getLog(TransferService.class);
    static TransferNetworkLossHandler transferNetworkLossHandler;
    boolean isReceiverNotRegistered = true;
    private int ongoingNotificationId = 1;
    private boolean removeNotification = true;

    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Can't bind to TransferService");
    }

    public void onCreate() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        super.onCreate();
        r0 = LOGGER;
        r1 = "Starting Transfer Service to listen for network connectivity changes.";
        r0.info(r1);
        r0 = r3.getApplicationContext();
        r0 = com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler.getInstance(r0);
        transferNetworkLossHandler = r0;
        monitor-enter(r3);
        r0 = r3.isReceiverNotRegistered;	 Catch:{ all -> 0x0041 }
        if (r0 == 0) goto L_0x003f;
    L_0x0019:
        r0 = LOGGER;	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r1 = "Registering the network receiver";	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r0.info(r1);	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r0 = transferNetworkLossHandler;	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r1 = new android.content.IntentFilter;	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r2 = "android.net.conn.CONNECTIVITY_CHANGE";	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r1.<init>(r2);	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r3.registerReceiver(r0, r1);	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r0 = 0;	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        r3.isReceiverNotRegistered = r0;	 Catch:{ IllegalArgumentException -> 0x0038, IllegalStateException -> 0x0030 }
        goto L_0x003f;
    L_0x0030:
        r0 = LOGGER;	 Catch:{ all -> 0x0041 }
        r1 = "Ignoring the leak in registering the receiver.";	 Catch:{ all -> 0x0041 }
        r0.warn(r1);	 Catch:{ all -> 0x0041 }
        goto L_0x003f;	 Catch:{ all -> 0x0041 }
    L_0x0038:
        r0 = LOGGER;	 Catch:{ all -> 0x0041 }
        r1 = "Ignoring the exception trying to register the receiver for connectivity change.";	 Catch:{ all -> 0x0041 }
        r0.warn(r1);	 Catch:{ all -> 0x0041 }
    L_0x003f:
        monitor-exit(r3);	 Catch:{ all -> 0x0041 }
        return;	 Catch:{ all -> 0x0041 }
    L_0x0041:
        r0 = move-exception;	 Catch:{ all -> 0x0041 }
        monitor-exit(r3);	 Catch:{ all -> 0x0041 }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferService.onCreate():void");
    }

    public int onStartCommand(android.content.Intent r2, int r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r3 = android.os.Build.VERSION.SDK_INT;
        r4 = 26;
        if (r3 < r4) goto L_0x0055;
    L_0x0006:
        monitor-enter(r1);	 Catch:{ Exception -> 0x003e }
        r3 = "notification";	 Catch:{ all -> 0x003b }
        r3 = r2.getParcelableExtra(r3);	 Catch:{ all -> 0x003b }
        r3 = (android.app.Notification) r3;	 Catch:{ all -> 0x003b }
        if (r3 == 0) goto L_0x0032;	 Catch:{ all -> 0x003b }
    L_0x0011:
        r4 = "ongoing-notification-id";	 Catch:{ all -> 0x003b }
        r0 = r1.ongoingNotificationId;	 Catch:{ all -> 0x003b }
        r4 = r2.getIntExtra(r4, r0);	 Catch:{ all -> 0x003b }
        r1.ongoingNotificationId = r4;	 Catch:{ all -> 0x003b }
        r4 = "remove-notification";	 Catch:{ all -> 0x003b }
        r0 = r1.removeNotification;	 Catch:{ all -> 0x003b }
        r2 = r2.getBooleanExtra(r4, r0);	 Catch:{ all -> 0x003b }
        r1.removeNotification = r2;	 Catch:{ all -> 0x003b }
        r2 = LOGGER;	 Catch:{ all -> 0x003b }
        r4 = "Putting the service in Foreground state.";	 Catch:{ all -> 0x003b }
        r2.info(r4);	 Catch:{ all -> 0x003b }
        r2 = r1.ongoingNotificationId;	 Catch:{ all -> 0x003b }
        r1.startForeground(r2, r3);	 Catch:{ all -> 0x003b }
        goto L_0x0039;	 Catch:{ all -> 0x003b }
    L_0x0032:
        r2 = LOGGER;	 Catch:{ all -> 0x003b }
        r3 = "No notification is passed in the intent. Unable to transition to foreground.";	 Catch:{ all -> 0x003b }
        r2.error(r3);	 Catch:{ all -> 0x003b }
    L_0x0039:
        monitor-exit(r1);	 Catch:{ all -> 0x003b }
        goto L_0x0055;	 Catch:{ all -> 0x003b }
    L_0x003b:
        r2 = move-exception;	 Catch:{ all -> 0x003b }
        monitor-exit(r1);	 Catch:{ all -> 0x003b }
        throw r2;	 Catch:{ Exception -> 0x003e }
    L_0x003e:
        r2 = move-exception;
        r3 = LOGGER;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r0 = "Error in moving the service to foreground state: ";
        r4.append(r0);
        r4.append(r2);
        r2 = r4.toString();
        r3.error(r2);
    L_0x0055:
        monitor-enter(r1);
        r2 = r1.isReceiverNotRegistered;	 Catch:{ all -> 0x0083 }
        if (r2 == 0) goto L_0x0080;
    L_0x005a:
        r2 = LOGGER;	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r3 = "Registering the network receiver";	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r2.info(r3);	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r2 = transferNetworkLossHandler;	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r3 = new android.content.IntentFilter;	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r4 = "android.net.conn.CONNECTIVITY_CHANGE";	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r3.<init>(r4);	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r1.registerReceiver(r2, r3);	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r2 = 0;	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        r1.isReceiverNotRegistered = r2;	 Catch:{ IllegalArgumentException -> 0x0079, IllegalStateException -> 0x0071 }
        goto L_0x0080;
    L_0x0071:
        r2 = LOGGER;	 Catch:{ all -> 0x0083 }
        r3 = "Ignoring the leak in registering the receiver.";	 Catch:{ all -> 0x0083 }
        r2.warn(r3);	 Catch:{ all -> 0x0083 }
        goto L_0x0080;	 Catch:{ all -> 0x0083 }
    L_0x0079:
        r2 = LOGGER;	 Catch:{ all -> 0x0083 }
        r3 = "Ignoring the exception trying to register the receiver for connectivity change.";	 Catch:{ all -> 0x0083 }
        r2.warn(r3);	 Catch:{ all -> 0x0083 }
    L_0x0080:
        monitor-exit(r1);	 Catch:{ all -> 0x0083 }
        r2 = 1;	 Catch:{ all -> 0x0083 }
        return r2;	 Catch:{ all -> 0x0083 }
    L_0x0083:
        r2 = move-exception;	 Catch:{ all -> 0x0083 }
        monitor-exit(r1);	 Catch:{ all -> 0x0083 }
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferService.onStartCommand(android.content.Intent, int, int):int");
    }

    public void onDestroy() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0018 }
        r1 = 26;	 Catch:{ Exception -> 0x0018 }
        if (r0 < r1) goto L_0x002f;	 Catch:{ Exception -> 0x0018 }
    L_0x0006:
        r0 = LOGGER;	 Catch:{ Exception -> 0x0018 }
        r1 = "Moving the service out of the Foreground state.";	 Catch:{ Exception -> 0x0018 }
        r0.info(r1);	 Catch:{ Exception -> 0x0018 }
        monitor-enter(r4);	 Catch:{ Exception -> 0x0018 }
        r0 = r4.removeNotification;	 Catch:{ all -> 0x0015 }
        r4.stopForeground(r0);	 Catch:{ all -> 0x0015 }
        monitor-exit(r4);	 Catch:{ all -> 0x0015 }
        goto L_0x002f;	 Catch:{ all -> 0x0015 }
    L_0x0015:
        r0 = move-exception;	 Catch:{ all -> 0x0015 }
        monitor-exit(r4);	 Catch:{ all -> 0x0015 }
        throw r0;	 Catch:{ Exception -> 0x0018 }
    L_0x0018:
        r0 = move-exception;
        r1 = LOGGER;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Error in moving the service out of the foreground state: ";
        r2.append(r3);
        r2.append(r0);
        r0 = r2.toString();
        r1.error(r0);
    L_0x002f:
        r0 = LOGGER;	 Catch:{ IllegalArgumentException -> 0x004b }
        r1 = "De-registering the network receiver.";	 Catch:{ IllegalArgumentException -> 0x004b }
        r0.info(r1);	 Catch:{ IllegalArgumentException -> 0x004b }
        monitor-enter(r4);	 Catch:{ IllegalArgumentException -> 0x004b }
        r0 = r4.isReceiverNotRegistered;	 Catch:{ all -> 0x0048 }
        if (r0 != 0) goto L_0x0046;	 Catch:{ all -> 0x0048 }
    L_0x003b:
        r0 = transferNetworkLossHandler;	 Catch:{ all -> 0x0048 }
        r4.unregisterReceiver(r0);	 Catch:{ all -> 0x0048 }
        r0 = 1;	 Catch:{ all -> 0x0048 }
        r4.isReceiverNotRegistered = r0;	 Catch:{ all -> 0x0048 }
        r0 = 0;	 Catch:{ all -> 0x0048 }
        transferNetworkLossHandler = r0;	 Catch:{ all -> 0x0048 }
    L_0x0046:
        monitor-exit(r4);	 Catch:{ all -> 0x0048 }
        goto L_0x0052;	 Catch:{ all -> 0x0048 }
    L_0x0048:
        r0 = move-exception;	 Catch:{ all -> 0x0048 }
        monitor-exit(r4);	 Catch:{ all -> 0x0048 }
        throw r0;	 Catch:{ IllegalArgumentException -> 0x004b }
    L_0x004b:
        r0 = LOGGER;
        r1 = "Exception trying to de-register the network receiver";
        r0.warn(r1);
    L_0x0052:
        super.onDestroy();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferService.onDestroy():void");
    }

    protected void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if ((getApplicationInfo().flags & 2) != null) {
            printWriter.printf("network status: %s\n", new Object[]{Boolean.valueOf(transferNetworkLossHandler.isNetworkConnected())});
            printWriter.printf("# of active transfers: %d\n", new Object[]{Integer.valueOf(TransferStatusUpdater.getInstance(this).getTransfers().size())});
            for (TransferRecord transferRecord : r0.values()) {
                printWriter.printf("bucket: %s, key: %s, status: %s, total size: %d, current: %d\n", new Object[]{transferRecord.bucketName, transferRecord.key, transferRecord.state, Long.valueOf(transferRecord.bytesTotal), Long.valueOf(transferRecord.bytesCurrent)});
            }
            printWriter.flush();
        }
    }
}
