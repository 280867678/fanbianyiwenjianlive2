package com.bytedance.sdk.openadsdk.h.g;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.h.b.c;
import com.bytedance.sdk.openadsdk.h.e;
import com.bytedance.sdk.openadsdk.h.e.a;
import com.bytedance.sdk.openadsdk.h.e.f;
import com.bytedance.sdk.openadsdk.h.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static final Handler f3313b = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f3312a = Charset.forName(m2245("繞㑊\ud81bￒ縳").intern());

    /* renamed from: c  reason: collision with root package name */
    private static final ExecutorService f3314c = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int b(String str) {
        return a(str, 0);
    }

    public static boolean c(String str) {
        return str != null && (str.startsWith(m2245("繽㑷\ud839ﾚ繤㐱").intern()) || m2245("繪㑮\ud82dﾓ繢㑽\ud83cﾋ繢㑱\ud833\uffd0繤㑽\ud829ﾚ繿㐳\ud82eﾋ繹㑻\ud83cﾒ").intern().equals(str) || m2245("繩㑷\ud833ﾞ繹㑧\ud872ﾐ繨㑪\ud838ﾋ縦㑭\ud829ﾍ繮㑿\ud830").intern().equals(str));
    }

    /* renamed from: ًًٌٌٌٍٍٍََََُُِْْٕٕٟٜٟٕٜٓ٘ٙٛٗٔٓٙٔ٘ٔٗٗٝٞٞ  reason: not valid java name and contains not printable characters */
    private static String m2245(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32267));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13342));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55389));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًًٌٌٍٍَُِّْْٟٖٖٜٟٟٗٚٞٙٚٚٙٚٚٓٝٗٝٛٞٓٝ  reason: not valid java name and contains not printable characters */
    private static int m2246(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1494211329);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String b(int i2, int i3) {
        String intern = m2245("縦").intern();
        if (i2 >= 0 && i3 > 0) {
            return i2 + intern + i3;
        } else if (i2 > 0) {
            return i2 + intern;
        } else if (i2 >= 0 || i3 <= 0) {
            return null;
        } else {
            return intern + i3;
        }
    }

    public static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean b() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static boolean a(String str) {
        return str != null && (str.startsWith(m2245("繣㑪\ud829ﾏ縱㐱\ud872").intern()) || str.startsWith(m2245("繣㑪\ud829ﾏ繸㐤\ud872\uffd0").intern()));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (b()) {
            runnable.run();
        } else {
            f3313b.post(runnable);
        }
    }

    public static int a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public static String a(a aVar, int i2) {
        int a2;
        if (aVar == null || !aVar.b()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.e().toUpperCase());
        sb.append(' ');
        sb.append(aVar.a());
        sb.append(' ');
        sb.append(aVar.f());
        String intern = m2245("縆㐔").intern();
        sb.append(intern);
        if (e.f3241c) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar.e().toUpperCase());
            String intern2 = m2245("縫").intern();
            sb2.append(intern2);
            sb2.append(aVar.a());
            sb2.append(intern2);
            sb2.append(aVar.f());
            Log.i(m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud835ﾚ繪㑺\ud838ﾍ繸").intern(), sb2.toString());
        }
        List<i.b> a3 = a(aVar.c());
        boolean z = true;
        if (a3 != null) {
            int size = a3.size();
            boolean z2 = true;
            for (int i3 = 0; i3 < size; i3++) {
                i.b bVar = a3.get(i3);
                if (bVar != null) {
                    String str = bVar.f3327a;
                    String str2 = bVar.f3328b;
                    sb.append(str);
                    sb.append(m2245("縱㐾").intern());
                    sb.append(str2);
                    sb.append(intern);
                    if (m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繙㑿\ud833ﾘ繮").intern().equalsIgnoreCase(str) || (m2245("繊㑽\ud83eﾚ繻㑪\ud870ﾭ繪㑰\ud83aﾚ繸").intern().equalsIgnoreCase(str) && m2245("繩㑧\ud829ﾚ繸").intern().equalsIgnoreCase(str2))) {
                        z2 = false;
                    }
                }
            }
            z = z2;
        }
        if (z && (a2 = a(aVar)) > 0) {
            sb.append(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繙㑿\ud833ﾘ繮㐤\ud87dﾝ繲㑪\ud838ﾌ縫").intern());
            sb.append(Math.max(i2, 0));
            sb.append(m2245("縦").intern());
            sb.append(a2 - 1);
            sb.append(m2245("縤").intern());
            sb.append(a2);
            sb.append(intern);
        }
        sb.append(m2245("繈㑱\ud833ﾑ繮㑽\ud829ﾖ繤㑰\ud867\uffdf繨㑲\ud832ﾌ繮").intern());
        sb.append(intern);
        sb.append(intern);
        String sb3 = sb.toString();
        if (e.f3241c) {
            Log.i(m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud80aﾭ繂㑊\ud818ﾠ繟㑑\ud802ﾲ繛").intern(), sb3);
        }
        return sb3;
    }

    public static String b(List<i.b> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            i.b bVar = list.get(0);
            if (bVar != null) {
                sb.append(bVar.f3327a);
                sb.append(m2245("縱㐾").intern());
                sb.append(bVar.f3328b);
                sb.append(m2245("縆㐔").intern());
            }
        }
        return sb.toString();
    }

    public static String b(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append((Object) entry.getKey());
            sb.append(m2245("縱㐾").intern());
            sb.append((Object) entry.getValue());
            sb.append(m2245("縆㐔").intern());
        }
        return sb.toString();
    }

    public static String a(int i2, int i3) {
        String b2 = b(i2, i3);
        if (b2 == null) {
            return null;
        }
        return m2245("繩㑧\ud829ﾚ繸㐣").intern() + b2;
    }

    public static List<String> a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (a(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String a(com.bytedance.sdk.openadsdk.h.b.a aVar, int i2) {
        StringBuilder sb = new StringBuilder();
        String intern = m2245("縆㐔").intern();
        if (i2 <= 0) {
            sb.append(m2245("繃㑊\ud809ﾯ縤㐯\ud873ￎ縫㐬\ud86dￏ縫㑑\ud816").intern());
            sb.append(intern);
        } else {
            sb.append(m2245("繃㑊\ud809ﾯ縤㐯\ud873ￎ縫㐬\ud86d\uffc9縫㑎\ud83cﾍ繿㑷\ud83cﾓ縫㑝\ud832ﾑ繿㑻\ud833ﾋ").intern());
            sb.append(intern);
        }
        sb.append(m2245("繊㑽\ud83eﾚ繻㑪\ud870ﾭ繪㑰\ud83aﾚ繸㐤\ud87dﾝ繲㑪\ud838ﾌ").intern());
        sb.append(intern);
        sb.append(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繟㑧\ud82dﾚ縱㐾").intern());
        sb.append(aVar.f3187b);
        sb.append(intern);
        String intern2 = m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繇㑻\ud833ﾘ繿㑶\ud867\uffdf").intern();
        if (i2 <= 0) {
            sb.append(intern2);
            sb.append(aVar.f3188c);
            sb.append(intern);
        } else {
            sb.append(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繙㑿\ud833ﾘ繮㐤\ud87dﾝ繲㑪\ud838ﾌ縫").intern());
            sb.append(i2);
            sb.append(m2245("縦").intern());
            sb.append(aVar.f3188c - 1);
            sb.append(m2245("縤").intern());
            sb.append(aVar.f3188c);
            sb.append(intern);
            sb.append(intern2);
            sb.append(aVar.f3188c - i2);
            sb.append(intern);
        }
        sb.append(m2245("繈㑱\ud833ﾑ繮㑽\ud829ﾖ繤㑰\ud867\uffdf繨㑲\ud832ﾌ繮").intern());
        sb.append(intern);
        sb.append(intern);
        String sb2 = sb.toString();
        if (e.f3241c) {
            Log.i(m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud80aﾭ繂㑊\ud818ﾠ繟㑑\ud802ﾲ繛").intern(), sb2);
        }
        return sb2;
    }

    public static int a() {
        File[] listFiles;
        if (Build.VERSION.SDK_INT >= 17) {
            return Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        try {
            File file = new File(m2245("縤㑭\ud824ﾌ縤㑺\ud838ﾉ繢㑽\ud838ﾌ縤㑭\ud824ﾌ繿㑻\ud830\uffd0繨㑮\ud828\uffd0").intern());
            if (!file.exists() || (listFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.sdk.openadsdk.h.g.d.1

                /* renamed from: a  reason: collision with root package name */
                private Pattern f3315a = Pattern.compile(m2248("뿯⪊顒ﾊ뿪⫙頏ￆ뿬⫂順").intern());

                /* renamed from: ًٌٍٍٍََُُِِِِِّّْْٕٖٜٜٖٕٟٕٛٗٝٓٗ٘ٝٙٔٚٙٛٗٝ  reason: not valid java name and contains not printable characters */
                private static int m2247(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 484102649;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًًًٌٌٌٌٍٍَََُِٖٕٟٖٟٜٟٝٚٗٝٝٗٗٙٔ٘ٗٙ٘٘ٚٝ٘  reason: not valid java name and contains not printable characters */
                private static String m2248(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 49073));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 10985));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 38946));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return this.f3315a.matcher(str).matches();
                }
            })) == null) {
                return 1;
            }
            return Math.max(listFiles.length, 1);
        } catch (Throwable unused) {
            return 1;
        }
    }

    public static int a(a aVar) {
        int lastIndexOf;
        if (aVar == null) {
            return -1;
        }
        if (aVar.a() == 200) {
            return a(aVar.a(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繇㑻\ud833ﾘ繿㑶").intern(), null), -1);
        }
        if (aVar.a() == 206) {
            String a2 = aVar.a(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繙㑿\ud833ﾘ繮").intern(), null);
            if (!TextUtils.isEmpty(a2) && (lastIndexOf = a2.lastIndexOf(m2245("縤").intern())) >= 0 && lastIndexOf < a2.length() - 1) {
                return a(a2.substring(lastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static String a(a aVar, boolean z, boolean z2) {
        String a2;
        String intern = m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud80fﾚ繸㑮\ud832ﾑ繸㑻").intern();
        if (aVar == null) {
            boolean z3 = e.f3241c;
            String intern2 = m2245("繹㑻\ud82eﾏ繤㑰\ud82eﾚ縫㑰\ud828ﾓ繧").intern();
            if (z3) {
                Log.e(intern, intern2);
            }
            return intern2;
        } else if (!aVar.b()) {
            boolean z4 = e.f3241c;
            String intern3 = m2245("繹㑻\ud82eﾏ繤㑰\ud82eﾚ縫㑽\ud832ﾛ繮㐤\ud87d").intern();
            if (z4) {
                Log.e(intern, intern3 + aVar.a());
            }
            return intern3 + aVar.a();
        } else {
            String a3 = aVar.a(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繟㑧\ud82dﾚ").intern(), null);
            if (!c(a3)) {
                boolean z5 = e.f3241c;
                String intern4 = m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繟㑧\ud82dﾚ縱㐾").intern();
                if (z5) {
                    Log.e(intern, intern4 + a3);
                }
                return intern4 + a3;
            }
            int a4 = a(aVar);
            if (a4 <= 0) {
                boolean z6 = e.f3241c;
                String intern5 = m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繇㑻\ud833ﾘ繿㑶\ud867\uffdf").intern();
                if (z6) {
                    Log.e(intern, intern5 + a4);
                }
                return intern5 + a4;
            } else if (z && ((a2 = aVar.a(m2245("繊㑽\ud83eﾚ繻㑪\ud870ﾭ繪㑰\ud83aﾚ繸").intern(), null)) == null || !a2.contains(m2245("繩㑧\ud829ﾚ繸").intern()))) {
                boolean z7 = e.f3241c;
                String intern6 = m2245("繊㑽\ud83eﾚ繻㑪\ud870ﾭ繪㑰\ud83aﾚ繸㐤\ud87d").intern();
                if (z7) {
                    Log.e(intern, intern6 + a2);
                }
                return intern6 + a2;
            } else if (!z2 || aVar.d() != null) {
                return null;
            } else {
                boolean z8 = e.f3241c;
                String intern7 = m2245("繹㑻\ud82eﾏ繤㑰\ud82eﾚ縫㑼\ud832ﾛ繲㐾\ud833ﾊ繧㑲").intern();
                if (z8) {
                    Log.e(intern, intern7);
                }
                return intern7;
            }
        }
    }

    public static void a(Runnable runnable) {
        if (runnable != null) {
            boolean b2 = b();
            String intern = m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud808ﾫ繂㑒").intern();
            if (b2) {
                f3314c.execute(runnable);
                if (e.f3241c) {
                    Log.e(intern, m2245("繢㑰\ud82bﾐ繠㑻\ud87dﾖ繥㐾\ud82dﾐ繤㑲\ud87dﾋ繣㑬\ud838ﾞ繯").intern());
                    return;
                }
                return;
            }
            runnable.run();
            if (e.f3241c) {
                Log.e(intern, m2245("繢㑰\ud82bﾐ繠㑻\ud87dﾜ繪㑲\ud831ﾖ繥㑹\ud87dﾋ繣㑬\ud838ﾞ繯").intern());
            }
        }
    }

    public static List<i.b> a(List<i.b> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        boolean z = e.f3241c;
        String intern = m2245("縱㐾").intern();
        if (z) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                i.b bVar = list.get(i2);
                if (bVar != null) {
                    Log.i(m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud80dﾭ繎㑁\ud81bﾶ繇㑊\ud818ﾭ").intern(), bVar.f3327a + intern + bVar.f3327a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (i.b bVar2 : list) {
            if (!m2245("繃㑱\ud82eﾋ").intern().equals(bVar2.f3327a)) {
                if (!m2245("繀㑻\ud838ﾏ縦㑟\ud831ﾖ繽㑻").intern().equals(bVar2.f3327a)) {
                    if (!m2245("繈㑱\ud833ﾑ繮㑽\ud829ﾖ繤㑰").intern().equals(bVar2.f3327a)) {
                        if (m2245("繛㑬\ud832ﾇ繲㐳\ud81eﾐ繥㑰\ud838ﾜ繿㑷\ud832ﾑ").intern().equals(bVar2.f3327a)) {
                        }
                    }
                }
            }
            arrayList.add(bVar2);
        }
        list.removeAll(arrayList);
        if (e.f3241c) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                i.b bVar3 = list.get(i3);
                if (bVar3 != null) {
                    Log.i(m2245("繟㑟\ud81aﾠ繛㑌\ud812ﾧ繒㑁\ud80dﾰ繘㑊\ud802ﾹ繂㑒\ud809ﾺ繙").intern(), bVar3.f3327a + intern + bVar3.f3328b);
                }
            }
        }
        return list;
    }

    public static List<i.b> a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> entrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : entrySet) {
                    arrayList.add(new i.b(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static com.bytedance.sdk.openadsdk.h.b.a a(a aVar, c cVar, String str, int i2) {
        String str2;
        String str3;
        String str4;
        com.bytedance.sdk.openadsdk.h.b.a a2 = cVar.a(str, i2);
        if (a2 == null) {
            int a3 = a(aVar);
            String a4 = aVar.a(m2245("繈㑱\ud833ﾋ繮㑰\ud829ￒ繟㑧\ud82dﾚ").intern(), null);
            if (a3 > 0 && !TextUtils.isEmpty(a4)) {
                f g2 = aVar.g();
                if (g2 != null) {
                    str2 = g2.f3255b;
                    str3 = b(g2.f3258e);
                } else {
                    str3 = "";
                    str2 = str3;
                }
                String b2 = b(aVar.c());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(m2245("繹㑻\ud82cﾊ繮㑭\ud829ﾪ繹㑲").intern(), str2);
                    jSONObject.put(m2245("繹㑻\ud82cﾊ繮㑭\ud829ﾷ繮㑿\ud839ﾚ繹㑭").intern(), str3);
                    jSONObject.put(m2245("繹㑻\ud82eﾏ繤㑰\ud82eﾚ繃㑻\ud83cﾛ繮㑬\ud82e").intern(), b2);
                    str4 = jSONObject.toString();
                } catch (Throwable unused) {
                    str4 = "";
                }
                com.bytedance.sdk.openadsdk.h.b.a aVar2 = new com.bytedance.sdk.openadsdk.h.b.a(str, a4, a3, i2, str4);
                cVar.a(aVar2);
                return aVar2;
            }
        }
        return a2;
    }
}
