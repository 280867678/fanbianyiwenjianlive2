package org.fourthline.cling.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager.MulticastLock;
import android.net.wifi.WifiManager.WifiLock;
import com.slzhibo.library.analytics.AopConstants;
import io.reactivex.annotations.SchedulerSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpServiceConfiguration;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.RouterException;
import org.fourthline.cling.transport.RouterImpl;
import org.fourthline.cling.transport.spi.InitializationException;
import org.seamless.util.Exceptions;

public class AndroidRouter extends RouterImpl {
    private static final Logger log = Logger.getLogger(Router.class.getName());
    protected BroadcastReceiver broadcastReceiver;
    private final Context context;
    protected MulticastLock multicastLock;
    protected NetworkInfo networkInfo;
    protected WifiLock wifiLock;
    private final WifiManager wifiManager;

    class ConnectivityBroadcastReceiver extends BroadcastReceiver {
        ConnectivityBroadcastReceiver() {
        }

        public void onReceive(android.content.Context r6, android.content.Intent r7) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = r7.getAction();
            r1 = "android.net.conn.CONNECTIVITY_CHANGE";
            r0 = r0.equals(r1);
            if (r0 != 0) goto L_0x000d;
        L_0x000c:
            return;
        L_0x000d:
            r5.displayIntentInfo(r7);
            r7 = org.fourthline.cling.android.NetworkUtils.getConnectedNetworkInfo(r6);
            r0 = org.fourthline.cling.android.AndroidRouter.this;
            r0 = r0.networkInfo;
            if (r0 == 0) goto L_0x0053;
        L_0x001a:
            if (r7 != 0) goto L_0x0053;
        L_0x001c:
            r0 = 1;
            r1 = r7;
            r7 = 1;
        L_0x001f:
            r2 = 3;
            if (r7 > r2) goto L_0x0054;
        L_0x0022:
            r1 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
            java.lang.Thread.sleep(r1);	 Catch:{ InterruptedException -> 0x0052 }
            r1 = org.fourthline.cling.android.AndroidRouter.log;
            r2 = 2;
            r2 = new java.lang.Object[r2];
            r3 = 0;
            r4 = org.fourthline.cling.android.AndroidRouter.this;
            r4 = r4.networkInfo;
            r4 = r4.getTypeName();
            r2[r3] = r4;
            r3 = java.lang.Integer.valueOf(r7);
            r2[r0] = r3;
            r3 = "%s => NONE network transition, waiting for new network... retry #%d";
            r2 = java.lang.String.format(r3, r2);
            r1.warning(r2);
            r1 = org.fourthline.cling.android.NetworkUtils.getConnectedNetworkInfo(r6);
            if (r1 == 0) goto L_0x004f;
        L_0x004e:
            goto L_0x0054;
        L_0x004f:
            r7 = r7 + 1;
            goto L_0x001f;
        L_0x0052:
            return;
        L_0x0053:
            r1 = r7;
        L_0x0054:
            r6 = org.fourthline.cling.android.AndroidRouter.this;
            r6 = r6.networkInfo;
            r6 = r5.isSameNetworkType(r6, r1);
            if (r6 == 0) goto L_0x0068;
        L_0x005e:
            r6 = org.fourthline.cling.android.AndroidRouter.log;
            r7 = "No actual network change... ignoring event!";
            r6.info(r7);
            goto L_0x0078;
        L_0x0068:
            r6 = org.fourthline.cling.android.AndroidRouter.this;	 Catch:{ RouterException -> 0x0072 }
            r7 = org.fourthline.cling.android.AndroidRouter.this;	 Catch:{ RouterException -> 0x0072 }
            r7 = r7.networkInfo;	 Catch:{ RouterException -> 0x0072 }
            r6.onNetworkTypeChange(r7, r1);	 Catch:{ RouterException -> 0x0072 }
            goto L_0x0078;
        L_0x0072:
            r6 = move-exception;
            r7 = org.fourthline.cling.android.AndroidRouter.this;
            r7.handleRouterExceptionOnNetworkTypeChange(r6);
        L_0x0078:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.android.AndroidRouter.ConnectivityBroadcastReceiver.onReceive(android.content.Context, android.content.Intent):void");
        }

        protected boolean isSameNetworkType(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
            boolean z = true;
            if (networkInfo == null && networkInfo2 == null) {
                return true;
            }
            if (networkInfo != null) {
                if (networkInfo2 != null) {
                    if (networkInfo.getType() != networkInfo2.getType()) {
                        z = false;
                    }
                    return z;
                }
            }
            return false;
        }

        protected void displayIntentInfo(Intent intent) {
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            String stringExtra = intent.getStringExtra("reason");
            boolean booleanExtra2 = intent.getBooleanExtra("isFailover", false);
            Object obj = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("otherNetwork");
            AndroidRouter.log.info("Connectivity change detected...");
            Logger access$000 = AndroidRouter.log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("EXTRA_NO_CONNECTIVITY: ");
            stringBuilder.append(booleanExtra);
            access$000.info(stringBuilder.toString());
            Logger access$0002 = AndroidRouter.log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EXTRA_REASON: ");
            stringBuilder2.append(stringExtra);
            access$0002.info(stringBuilder2.toString());
            access$0002 = AndroidRouter.log;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("EXTRA_IS_FAILOVER: ");
            stringBuilder3.append(booleanExtra2);
            access$0002.info(stringBuilder3.toString());
            Logger access$0003 = AndroidRouter.log;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("EXTRA_NETWORK_INFO: ");
            Object obj2 = SchedulerSupport.NONE;
            if (obj == null) {
                obj = obj2;
            }
            stringBuilder4.append(obj);
            access$0003.info(stringBuilder4.toString());
            access$0003 = AndroidRouter.log;
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append("EXTRA_OTHER_NETWORK_INFO: ");
            if (networkInfo != null) {
                obj2 = networkInfo;
            }
            stringBuilder4.append(obj2);
            access$0003.info(stringBuilder4.toString());
            access$0003 = AndroidRouter.log;
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append("EXTRA_EXTRA_INFO: ");
            stringBuilder4.append(intent.getStringExtra("extraInfo"));
            access$0003.info(stringBuilder4.toString());
        }
    }

    protected int getLockTimeoutMillis() {
        return 15000;
    }

    public AndroidRouter(UpnpServiceConfiguration upnpServiceConfiguration, ProtocolFactory protocolFactory, Context context) throws InitializationException {
        super(upnpServiceConfiguration, protocolFactory);
        this.context = context;
        this.wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
        this.networkInfo = NetworkUtils.getConnectedNetworkInfo(context);
        if (ModelUtil.ANDROID_EMULATOR == null) {
            this.broadcastReceiver = createConnectivityBroadcastReceiver();
            context.registerReceiver(this.broadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    protected BroadcastReceiver createConnectivityBroadcastReceiver() {
        return new ConnectivityBroadcastReceiver();
    }

    public void shutdown() throws RouterException {
        super.shutdown();
        unregisterBroadcastReceiver();
    }

    public boolean enable() throws RouterException {
        lock(this.writeLock);
        try {
            boolean enable = super.enable();
            if (enable && isWifi()) {
                setWiFiMulticastLock(true);
                setWifiLock(true);
            }
            unlock(this.writeLock);
            return enable;
        } catch (Throwable th) {
            unlock(this.writeLock);
        }
    }

    public boolean disable() throws RouterException {
        lock(this.writeLock);
        try {
            if (isWifi()) {
                setWiFiMulticastLock(false);
                setWifiLock(false);
            }
            boolean disable = super.disable();
            return disable;
        } finally {
            unlock(this.writeLock);
        }
    }

    public NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    public boolean isMobile() {
        return NetworkUtils.isMobile(this.networkInfo);
    }

    public boolean isWifi() {
        return NetworkUtils.isWifi(this.networkInfo);
    }

    public boolean isEthernet() {
        return NetworkUtils.isEthernet(this.networkInfo);
    }

    public boolean enableWiFi() {
        log.info("Enabling WiFi...");
        try {
            return this.wifiManager.setWifiEnabled(true);
        } catch (Throwable th) {
            log.log(Level.WARNING, "SetWifiEnabled failed", th);
            return false;
        }
    }

    public void unregisterBroadcastReceiver() {
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver != null) {
            this.context.unregisterReceiver(broadcastReceiver);
            this.broadcastReceiver = null;
        }
    }

    protected void setWiFiMulticastLock(boolean z) {
        if (this.multicastLock == null) {
            this.multicastLock = this.wifiManager.createMulticastLock(AndroidRouter.class.getSimpleName());
        }
        if (z) {
            if (this.multicastLock.isHeld()) {
                log.warning("WiFi multicast lock already acquired");
                return;
            }
            log.info("WiFi multicast lock acquired");
            this.multicastLock.acquire();
        } else if (this.multicastLock.isHeld()) {
            log.info("WiFi multicast lock released");
            this.multicastLock.release();
        } else {
            log.warning("WiFi multicast lock already released");
        }
    }

    protected void setWifiLock(boolean z) {
        if (this.wifiLock == null) {
            this.wifiLock = this.wifiManager.createWifiLock(3, AndroidRouter.class.getSimpleName());
        }
        if (z) {
            if (this.wifiLock.isHeld()) {
                log.warning("WiFi lock already acquired");
                return;
            }
            log.info("WiFi lock acquired");
            this.wifiLock.acquire();
        } else if (this.wifiLock.isHeld()) {
            log.info("WiFi lock released");
            this.wifiLock.release();
        } else {
            log.warning("WiFi lock already released");
        }
    }

    protected void onNetworkTypeChange(NetworkInfo networkInfo, NetworkInfo networkInfo2) throws RouterException {
        String str;
        String str2;
        Logger logger = log;
        Object[] objArr = new Object[2];
        if (networkInfo == null) {
            str = "";
        } else {
            str = networkInfo.getTypeName();
        }
        objArr[0] = str;
        str = "NONE";
        if (networkInfo2 == null) {
            str2 = str;
        } else {
            str2 = networkInfo2.getTypeName();
        }
        objArr[1] = str2;
        logger.info(String.format("Network type changed %s => %s", objArr));
        if (disable()) {
            logger = log;
            objArr = new Object[1];
            if (networkInfo == null) {
                networkInfo = str;
            } else {
                networkInfo = networkInfo.getTypeName();
            }
            objArr[0] = networkInfo;
            logger.info(String.format("Disabled router on network type change (old network: %s)", objArr));
        }
        this.networkInfo = networkInfo2;
        if (enable() != null) {
            networkInfo = log;
            Object[] objArr2 = new Object[1];
            if (networkInfo2 != null) {
                str = networkInfo2.getTypeName();
            }
            objArr2[0] = str;
            networkInfo.info(String.format("Enabled router on network type change (new network: %s)", objArr2));
        }
    }

    protected void handleRouterExceptionOnNetworkTypeChange(RouterException routerException) {
        Throwable unwrap = Exceptions.unwrap(routerException);
        if (unwrap instanceof InterruptedException) {
            Logger logger = log;
            Level level = Level.INFO;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Router was interrupted: ");
            stringBuilder.append(routerException);
            logger.log(level, stringBuilder.toString(), unwrap);
            return;
        }
        Logger logger2 = log;
        Level level2 = Level.WARNING;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Router error on network change: ");
        stringBuilder2.append(routerException);
        logger2.log(level2, stringBuilder2.toString(), routerException);
    }
}
