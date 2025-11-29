package cd;

import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̙̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22400 {
    public static String HOST = "";

    /* renamed from: ̖̖̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    public static String f68051 = null;

    /* renamed from: ̖̖̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    public static String f68052 = "";

    /* renamed from: ̙̖̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    public static String f68053 = null;

    /* renamed from: ̙̙̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    public static String f68054 = null;

    /* renamed from: ̙̙̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    public static String f68055 = "http://log-report.com/report";

    public static void reload() {
        if (C22415.m69520(HOST)) {
            HOST = CryptoBox.decrypt("337D7058D6F6EE15CEB284C5F5DB87636621DEEE9F812ADB");
        }
        if (C22415.m69520(f68052)) {
            f68052 = CryptoBox.decrypt("DE15558774D90171A197E420570BC115DE61C903BB2A3FF5");
        }
        HOST = C22489.getHost();
        f68052 = C22489.m72877();
        f68053 = HOST + CryptoBox.decrypt("6FE62335E166A1BCE560E8F01A01C2A3");
        f68054 = HOST + CryptoBox.decrypt("6FE62335E166A1BC50C3E6D3549BB1FC84CD283878EE0363");
        f68051 = f68052 + CryptoBox.decrypt("F15E2C1A08995427");
    }
}
