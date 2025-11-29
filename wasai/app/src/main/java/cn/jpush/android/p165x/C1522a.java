package cn.jpush.android.p165x;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1326d;
import cn.jpush.android.p141ad.C1332h;
import cn.jpush.android.p141ad.C1333i;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jpush.android.x.a */
/* loaded from: classes.dex */
public class C1522a {

    /* renamed from: a */
    public static final String f7309a = C1326d.m18600b(new byte[]{32, 0, 14, 41, 38, 38, 63, 1, 23, 43});

    /* renamed from: b */
    private static final String f7310b = C1326d.m18600b(new byte[]{62, 82, 38, 113, 19, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 73, 85, 84, 2, 23, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 49, 82});

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:28:0x00fe in {1, 8, 15, 16, 17, 23, 24, 26, 27, 30, 32, 35, 36, 37, 42, 43} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m17632a(android.content.Context r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p165x.C1522a.m17632a(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:29:0x0095
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m17628a(java.lang.String r9, int r10, long r11) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p165x.C1522a.m17628a(java.lang.String, int, long):java.lang.String");
    }

    /* renamed from: a */
    public static HttpURLConnection m17633a(Context context, String str) {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        URL url = new URL(str);
        if (context != null) {
            try {
                if (!(context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0 || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null || (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap")))) {
                    return (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(f7309a, 80)));
                }
            } catch (Throwable unused) {
            }
        }
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    public static byte[] m17631a(InputStream inputStream) {
        return C1333i.m18573b(inputStream);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0069
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private static byte[] m17630a(java.lang.String r6, int r7) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p165x.C1522a.m17630a(java.lang.String, int):byte[]");
    }

    /* renamed from: a */
    public static byte[] m17629a(String str, int i, int i2) {
        byte[] bArr = null;
        for (int i3 = 0; i3 < i; i3++) {
            bArr = m17630a(str, i2);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m17627a(String str, int i, long j, int i2) {
        byte[] bArr = null;
        for (int i3 = 0; i3 < i2; i3++) {
            bArr = m17625b(str, i, j);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    /* renamed from: b */
    private static String m17626b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String appKey = JCoreHelper.getAppKey(context);
        String c = C1332h.m18582c(str);
        String c2 = C1332h.m18582c(appKey + f7310b + c);
        if (TextUtils.isEmpty(c2)) {
            return null;
        }
        try {
            return Base64.encodeToString((appKey + ":" + c2).getBytes(), 10);
        } catch (Exception unused) {
            Logger.m18388w("generateAuthForBlackListConfig", "basic authorization encode failed");
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
        if (r7 == null) goto L_0x00c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c3, code lost:
        if (r7 == null) goto L_0x00c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m17625b(java.lang.String r10, int r11, long r12) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p165x.C1522a.m17625b(java.lang.String, int, long):byte[]");
    }
}
