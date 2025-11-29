package cd;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.os.Build;
import android.text.TextUtils;
import com.cloudinject.feature.ann.Dex2C;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̗̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22371 {
    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    public static boolean m72678(Context context) {
        return m72674(context) || m72677(context);
    }

    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    private static boolean m72674(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService(CryptoBox.decrypt("1FC618E831D14ADCDE7B948E1891DA9A"))).getNetworkInfo(0);
        return networkInfo != null && networkInfo.isConnected();
    }

    /* renamed from: ̙̗̗  reason: not valid java name and contains not printable characters */
    private static boolean m72677(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService(CryptoBox.decrypt("1FC618E831D14ADCDE7B948E1891DA9A"))).getNetworkInfo(1);
        return networkInfo != null && networkInfo.isConnected();
    }

    /* renamed from: ̙̖̗  reason: not valid java name and contains not printable characters */
    public static boolean m72676(Context context) {
        String str;
        int i;
        if (Build.VERSION.SDK_INT >= 14) {
            str = System.getProperty(CryptoBox.decrypt("556AC84FD8C24C420DD4A8B059DF1779"));
            String property = System.getProperty(CryptoBox.decrypt("556AC84FD8C24C421FE8B40889575B33"));
            if (property == null) {
                property = CryptoBox.decrypt("7356AB4934EFE748");
            }
            i = Integer.parseInt(property);
        } else {
            String host = Proxy.getHost(context);
            i = Proxy.getPort(context);
            str = host;
        }
        return !TextUtils.isEmpty(str) && i != -1;
    }

    /* renamed from: ̗̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    public static boolean m72675() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            Iterator it2 = Collections.list(networkInterfaces).iterator();
            while (it2.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it2.next();
                if (networkInterface.isUp() && networkInterface.getInterfaceAddresses().size() != 0 && (CryptoBox.decrypt("6EF12A8491AE779A").equals(networkInterface.getName()) || CryptoBox.decrypt("0A619AA875621E42").equals(networkInterface.getName()))) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
