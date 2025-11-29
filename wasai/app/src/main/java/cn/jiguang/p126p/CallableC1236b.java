package cn.jiguang.p126p;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.ArrayMap;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p127q.C1239a;
import java.util.concurrent.Callable;

@TargetApi(21)
/* renamed from: cn.jiguang.p.b */
/* loaded from: classes.dex */
public class CallableC1236b implements Callable<ArrayMap<String, C1239a>> {

    /* renamed from: a */
    private Context f6283a;

    /* renamed from: b */
    private BluetoothAdapter f6284b;

    /* renamed from: c */
    private ArrayMap<String, C1239a> f6285c = new ArrayMap<>();

    /* renamed from: d */
    private boolean f6286d = false;

    /* renamed from: e */
    private final BroadcastReceiver f6287e = new BroadcastReceiver() { // from class: cn.jiguang.p.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                CallableC1236b.this.m19070a(new C1239a((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"), intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0)));
            } else if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                C0972a.m20678b("JBtCallable", "scan bt finish");
                CallableC1236b.this.f6286d = true;
            } else if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                C0972a.m20678b("JBtCallable", "scan bt start");
            }
        }
    };

    public CallableC1236b(Context context) {
        this.f6283a = context;
        try {
            this.f6284b = BluetoothAdapter.getDefaultAdapter();
        } catch (Throwable unused) {
        }
        context.registerReceiver(this.f6287e, new IntentFilter("android.bluetooth.device.action.FOUND"));
        context.registerReceiver(this.f6287e, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_STARTED"));
        context.registerReceiver(this.f6287e, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19070a(C1239a aVar) {
        if (aVar == null) {
            return;
        }
        if (!this.f6285c.containsKey(aVar.m19062c()) || m19068b(aVar)) {
            this.f6285c.put(aVar.m19062c(), aVar);
        }
    }

    /* renamed from: b */
    private void m19069b() {
        C0972a.m20678b("JBtCallable", "doDiscovery() and state is " + this.f6284b.getState());
        BluetoothAdapter bluetoothAdapter = this.f6284b;
        if (bluetoothAdapter != null && bluetoothAdapter.getState() == 12) {
            if (this.f6284b.isDiscovering()) {
                this.f6284b.cancelDiscovery();
            }
            this.f6284b.startDiscovery();
        }
    }

    /* renamed from: b */
    private boolean m19068b(C1239a aVar) {
        if (aVar.m19052m() == null || aVar.m19052m().length <= 0 || (this.f6285c.get(aVar.m19062c()).m19052m() != null && this.f6285c.get(aVar.m19062c()).m19052m().length != 0)) {
            return !TextUtils.isEmpty(aVar.m19061d()) && TextUtils.isEmpty(this.f6285c.get(aVar.m19062c()).m19061d());
        }
        return true;
    }

    /* renamed from: a */
    public ArrayMap<String, C1239a> call() {
        m19069b();
        while (!this.f6286d) {
            try {
                Thread.sleep(1000L);
            } catch (Throwable unused) {
            }
        }
        BluetoothAdapter bluetoothAdapter = this.f6284b;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.cancelDiscovery();
        }
        this.f6283a.unregisterReceiver(this.f6287e);
        this.f6284b = null;
        C0972a.m20678b("JBtCallable", "devices size is " + this.f6285c.size());
        return this.f6285c;
    }
}
