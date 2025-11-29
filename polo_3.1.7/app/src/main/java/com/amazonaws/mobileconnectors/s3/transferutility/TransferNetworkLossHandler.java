package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import e.a.r.a.a.b;
import e.a.r.a.a.d;
import e.a.r.a.a.h;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class TransferNetworkLossHandler extends BroadcastReceiver {

    /* renamed from: d  reason: collision with root package name */
    public static final c f115d = LogFactory.a(TransferNetworkLossHandler.class);

    /* renamed from: e  reason: collision with root package name */
    public static TransferNetworkLossHandler f116e;

    /* renamed from: a  reason: collision with root package name */
    public final ConnectivityManager f117a;

    /* renamed from: b  reason: collision with root package name */
    public d f118b;

    /* renamed from: c  reason: collision with root package name */
    public TransferStatusUpdater f119c;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TransferNetworkLossHandler.this.a()) {
                TransferNetworkLossHandler.this.c();
            } else {
                TransferNetworkLossHandler.this.b();
            }
        }
    }

    public TransferNetworkLossHandler(Context context) {
        this.f117a = (ConnectivityManager) context.getSystemService("connectivity");
        this.f118b = new d(context);
        this.f119c = TransferStatusUpdater.a(context);
    }

    public static synchronized TransferNetworkLossHandler d() throws TransferUtilityException {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f116e != null) {
                transferNetworkLossHandler = f116e;
            } else {
                f115d.d("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
                throw new TransferUtilityException("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
            }
        }
        return transferNetworkLossHandler;
    }

    public final synchronized void c() {
        h a2;
        int i2 = 0;
        TransferState[] transferStateArr = {TransferState.WAITING_FOR_NETWORK};
        f115d.a("Loading transfers from database...");
        ArrayList<Integer> arrayList = new ArrayList();
        Cursor a3 = this.f118b.a(TransferType.ANY, transferStateArr);
        while (a3.moveToNext()) {
            int i3 = a3.getInt(a3.getColumnIndexOrThrow("_id"));
            if (this.f119c.a(i3) == null) {
                h hVar = new h(i3);
                hVar.a(a3);
                this.f119c.a(hVar);
                i2++;
            }
            arrayList.add(Integer.valueOf(i3));
        }
        if (a3 != null) {
            f115d.a("Closing the cursor for resumeAllTransfers");
            a3.close();
        }
        try {
            for (Integer num : arrayList) {
                e.a.u.a.a a4 = b.a(num);
                if (!(a4 == null || (a2 = this.f119c.a(num.intValue())) == null || a2.b())) {
                    a2.a(a4, this.f118b, this.f119c, this.f117a);
                }
            }
        } catch (Exception e2) {
            c cVar = f115d;
            cVar.d("Error in resuming the transfers." + e2.getMessage());
        }
        c cVar2 = f115d;
        cVar2.a(i2 + " transfers are loaded from database.");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            f115d.b("Network connectivity changed detected.");
            boolean a2 = a();
            c cVar = f115d;
            cVar.b("Network connected: " + a2);
            new Thread(new a()).start();
        }
    }

    public static synchronized TransferNetworkLossHandler a(Context context) {
        TransferNetworkLossHandler transferNetworkLossHandler;
        synchronized (TransferNetworkLossHandler.class) {
            if (f116e == null) {
                f116e = new TransferNetworkLossHandler(context);
            }
            transferNetworkLossHandler = f116e;
        }
        return transferNetworkLossHandler;
    }

    public final synchronized void b() {
        for (h hVar : this.f119c.a().values()) {
            e.a.u.a.a a2 = b.a(Integer.valueOf(hVar.f7685a));
            if (!(a2 == null || hVar == null || !hVar.a(a2, this.f119c, this.f117a))) {
                this.f119c.a(hVar.f7685a, TransferState.WAITING_FOR_NETWORK);
            }
        }
    }

    public boolean a() {
        NetworkInfo activeNetworkInfo = this.f117a.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
