package cd;

import android.os.Process;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Hashtable;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̙̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22402 {

    /* renamed from: ̖̖̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static int f68056 = 2;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:25:0x0131
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: ̗ */
    public static java.lang.String m69555(java.lang.String r10, int r11, java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22402.m69555(java.lang.String, int, java.util.Map):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:26:0x0135
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: ̖ */
    public static java.lang.String m69557(java.lang.String r12, int r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22402.m69557(java.lang.String, int, java.util.Map):java.lang.String");
    }

    /* renamed from: ̗̙ */
    public static String m69553(String str, int i, Map<String, String> map) {
        String str2;
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (i > f68056) {
            return null;
        }
        try {
            if (C22415.m69530(map)) {
                map = new Hashtable();
            }
            str2 = m69554(map);
            httpURLConnection = (HttpURLConnection) new URL(str + CryptoBox.decrypt("62661CF6F711823A") + str2).openConnection();
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(2000);
            httpURLConnection.connect();
            bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), CryptoBox.decrypt("30CEBAA2240E4BC1")));
        } catch (Throwable unused) {
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
            String headerField = httpURLConnection.getHeaderField(CryptoBox.decrypt("0D8CD1352CEC94C2"));
            String headerField2 = httpURLConnection.getHeaderField(CryptoBox.decrypt("D39FBF41638DF016"));
            if (!C22415.m72736(headerField) || headerField.equals(C22357.m72639(sb.toString().concat(CryptoBox.decrypt("6037420E58A2AD07"))))) {
                if (C22415.m72736(headerField2)) {
                    try {
                        long optLong = new JSONObject(sb.toString()).optLong(CryptoBox.decrypt("FE4893123C5D6FDA"));
                        if (!headerField2.equals(C22357.m72639(str2 + optLong))) {
                            C22407.m69548(bufferedReader);
                            return null;
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        C22407.m69548(bufferedReader);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        C22407.m69548(bufferedReader2);
                        throw th;
                    }
                }
                String sb2 = sb.toString();
                C22407.m69548(bufferedReader);
                return sb2;
            }
            C22407.m69548(bufferedReader);
            return null;
        } catch (Throwable unused2) {
            bufferedReader2 = bufferedReader;
            try {
                if (C22415.m72736(str)) {
                    str.contains(C22400.f68055);
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused3) {
                }
                String str3 = m69553(str, i + 1, map);
                C22407.m69548(bufferedReader2);
                return str3;
            } catch (Throwable th2) {
                th = th2;
                C22407.m69548(bufferedReader2);
                throw th;
            }
        }
    }

    /* renamed from: ̖ */
    public static void m69556(final String str, final String str2) {
        C22353.m69640(C22372.m69602(App.getContext().getExternalCacheDir(), CryptoBox.decrypt("D66A7082D205A006A1A1D32CEEE0DEC6")), str2);
        App.f69809.execute(new Runnable() { // from class: cd.-$$Lambda$̖̖̙̖̙̙$3SnLBuVBVvgjieiPor3gdwTuiWw
            @Override // java.lang.Runnable
            public final void run() {
                C22402.m69552(str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̙ */
    public static /* synthetic */ void m69552(String str, String str2) {
        Hashtable hashtable = new Hashtable();
        hashtable.put(CryptoBox.decrypt("A72CE2E278B354E6"), App.APP_ID);
        hashtable.put(CryptoBox.decrypt("95F3AD89CB274DB4"), App.getContext().getPackageName());
        hashtable.put(CryptoBox.decrypt("BC1A9F359A42BABE"), str.concat("\n\n").concat(str2));
        m69557(C22400.f68055, 0, hashtable);
    }

    @Dex2C
    /* renamed from: ̗ */
    private static String m69554(Map<String, String> map) {
        if (!C22357.m72639(m72724(App.APP_ID)).equals(App.f69797)) {
            Process.killProcess(Process.myPid());
        }
        if (map == null) {
            return "";
        }
        TreeMap treeMap = new TreeMap(map);
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : treeMap.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + CryptoBox.decrypt("BB5F4C31F8CE015C") + ((String) entry.getValue()));
            stringBuffer.append(CryptoBox.decrypt("FA166F07411F427F"));
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.endsWith(CryptoBox.decrypt("FA166F07411F427F")) ? stringBuffer2.substring(0, stringBuffer2.length() - 1) : stringBuffer2;
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    private static String m72724(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}
