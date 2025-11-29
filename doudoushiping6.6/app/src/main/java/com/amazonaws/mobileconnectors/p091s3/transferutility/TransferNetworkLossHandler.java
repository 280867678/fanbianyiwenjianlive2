package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.AmazonS3;
import java.util.ArrayList;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler */
/* loaded from: classes2.dex */
public class TransferNetworkLossHandler extends BroadcastReceiver {

    /* renamed from: c */
    private static final Log f7547c = LogFactory.m65837a(TransferNetworkLossHandler.class);

    /* renamed from: e */
    private static TransferNetworkLossHandler f7548e;

    /* renamed from: a */
    final ConnectivityManager f7549a;

    /* renamed from: b */
    TransferStatusUpdater f7550b;

    /* renamed from: d */
    private TransferDBUtil f7551d;

    private TransferNetworkLossHandler(Context context) {
        this.f7549a = (ConnectivityManager) context.getSystemService("connectivity");
        this.f7551d = new TransferDBUtil(context);
        this.f7550b = TransferStatusUpdater.m64678a(context);
    }

    /* renamed from: a */
    public static synchronized TransferNetworkLossHandler m64718a(Context context) {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f7548e == null) {
                f7548e = new TransferNetworkLossHandler(context);
            }
            transferNetworkLossHandler = f7548e;
        }
        return transferNetworkLossHandler;
    }

    /* renamed from: a */
    public static synchronized TransferNetworkLossHandler m64719a() throws TransferUtilityException {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f7548e != null) {
                transferNetworkLossHandler = f7548e;
            } else {
                f7547c.mo65841e("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
                throw new TransferUtilityException("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
            }
        }
        return transferNetworkLossHandler;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            f7547c.mo65847c("Network connectivity changed detected.");
            boolean b = m64716b();
            Log log = f7547c;
            log.mo65847c("Network connected: " + b);
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TransferNetworkLossHandler.this.m64716b()) {
                        TransferNetworkLossHandler.this.m64714c();
                    } else {
                        TransferNetworkLossHandler.this.m64713d();
                    }
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m64716b() {
        NetworkInfo activeNetworkInfo = this.f7549a.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m64714c() {
        TransferRecord a;
        int i = 0;
        TransferState[] transferStateArr = {TransferState.WAITING_FOR_NETWORK};
        f7547c.mo65850b("Loading transfers from database...");
        ArrayList<Integer> arrayList = new ArrayList();
        Cursor a2 = this.f7551d.m64743a(TransferType.ANY, transferStateArr);
        while (a2.moveToNext()) {
            int i2 = a2.getInt(a2.getColumnIndexOrThrow(TransferTable.f7658b));
            if (this.f7550b.m64683a(i2) == null) {
                TransferRecord transferRecord = new TransferRecord(i2);
                transferRecord.m64693a(a2);
                this.f7550b.m64677a(transferRecord);
                i++;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        if (a2 != null) {
            f7547c.mo65850b("Closing the cursor for resumeAllTransfers");
            a2.close();
        }
        try {
            for (Integer num : arrayList) {
                AmazonS3 a3 = S3ClientReference.m64770a(num);
                if (!(a3 == null || (a = this.f7550b.m64683a(num.intValue())) == null || a.m64695a())) {
                    a.m64690a(a3, this.f7551d, this.f7550b, this.f7549a);
                }
            }
        } catch (Exception e) {
            Log log = f7547c;
            log.mo65841e("Error in resuming the transfers." + e.getMessage());
        }
        Log log2 = f7547c;
        log2.mo65850b(i + " transfers are loaded from database.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m64713d() {
        for (TransferRecord transferRecord : this.f7550b.m64684a().values()) {
            AmazonS3 a = S3ClientReference.m64770a(Integer.valueOf(transferRecord.f7577a));
            if (!(a == null || transferRecord == null || !transferRecord.m64688a(a, this.f7550b, this.f7549a))) {
                this.f7550b.m64680a(transferRecord.f7577a, TransferState.WAITING_FOR_NETWORK);
            }
        }
    }
}
