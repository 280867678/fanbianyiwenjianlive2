package com.amazonaws.mobileconnectors.p009s3.transferutility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import p067e.p068a.p075o.Log;
import p067e.p068a.p084r.p085a.p086a.S3ClientReference;
import p067e.p068a.p084r.p085a.p086a.TransferDBUtil;
import p067e.p068a.p084r.p085a.p086a.TransferRecord;
import p067e.p068a.p089u.p090a.AmazonS3;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler */
/* loaded from: classes.dex */
public class TransferNetworkLossHandler extends BroadcastReceiver {

    /* renamed from: d */
    public static final Log f263d = LogFactory.m21444a(TransferNetworkLossHandler.class);

    /* renamed from: e */
    public static TransferNetworkLossHandler f264e;

    /* renamed from: a */
    public final ConnectivityManager f265a;

    /* renamed from: b */
    public TransferDBUtil f266b;

    /* renamed from: c */
    public TransferStatusUpdater f267c;

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler$a */
    /* loaded from: classes.dex */
    public class RunnableC0568a implements Runnable {
        public RunnableC0568a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TransferNetworkLossHandler.this.m21430a()) {
                TransferNetworkLossHandler.this.m21425c();
            } else {
                TransferNetworkLossHandler.this.m21427b();
            }
        }
    }

    public TransferNetworkLossHandler(Context context) {
        this.f265a = (ConnectivityManager) context.getSystemService("connectivity");
        this.f266b = new TransferDBUtil(context);
        this.f267c = TransferStatusUpdater.m21417a(context);
    }

    /* renamed from: d */
    public static synchronized TransferNetworkLossHandler m21424d() throws TransferUtilityException {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f264e != null) {
                transferNetworkLossHandler = f264e;
            } else {
                f263d.mo10784d("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
                throw new TransferUtilityException("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
            }
        }
        return transferNetworkLossHandler;
    }

    /* renamed from: c */
    public final synchronized void m21425c() {
        TransferRecord a;
        int i = 0;
        TransferState[] transferStateArr = {TransferState.WAITING_FOR_NETWORK};
        f263d.mo10792a("Loading transfers from database...");
        ArrayList<Integer> arrayList = new ArrayList();
        Cursor a2 = this.f266b.m10746a(TransferType.ANY, transferStateArr);
        while (a2.moveToNext()) {
            int i2 = a2.getInt(a2.getColumnIndexOrThrow("_id"));
            if (this.f267c.m21422a(i2) == null) {
                TransferRecord hVar = new TransferRecord(i2);
                hVar.m10720a(a2);
                this.f267c.m21416a(hVar);
                i++;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        if (a2 != null) {
            f263d.mo10792a("Closing the cursor for resumeAllTransfers");
            a2.close();
        }
        try {
            for (Integer num : arrayList) {
                AmazonS3 a3 = S3ClientReference.m10761a(num);
                if (!(a3 == null || (a = this.f267c.m21422a(num.intValue())) == null || a.m10714b())) {
                    a.m10715a(a3, this.f266b, this.f267c, this.f265a);
                }
            }
        } catch (Exception e) {
            Log cVar = f263d;
            cVar.mo10784d("Error in resuming the transfers." + e.getMessage());
        }
        Log cVar2 = f263d;
        cVar2.mo10792a(i + " transfers are loaded from database.");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            f263d.mo10789b("Network connectivity changed detected.");
            boolean a = m21430a();
            Log cVar = f263d;
            cVar.mo10789b("Network connected: " + a);
            new Thread(new RunnableC0568a()).start();
        }
    }

    /* renamed from: a */
    public static synchronized TransferNetworkLossHandler m21429a(Context context) {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f264e == null) {
                f264e = new TransferNetworkLossHandler(context);
            }
            transferNetworkLossHandler = f264e;
        }
        return transferNetworkLossHandler;
    }

    /* renamed from: b */
    public final synchronized void m21427b() {
        for (TransferRecord hVar : this.f267c.m21423a().values()) {
            AmazonS3 a = S3ClientReference.m10761a(Integer.valueOf(hVar.f11910a));
            if (!(a == null || hVar == null || !hVar.m10716a(a, this.f267c, this.f265a))) {
                this.f267c.m21420a(hVar.f11910a, TransferState.WAITING_FOR_NETWORK);
            }
        }
    }

    /* renamed from: a */
    public boolean m21430a() {
        NetworkInfo activeNetworkInfo = this.f265a.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
