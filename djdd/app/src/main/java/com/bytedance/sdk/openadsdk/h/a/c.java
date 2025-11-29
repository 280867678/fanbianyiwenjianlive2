package com.bytedance.sdk.openadsdk.h.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.ali.auth.third.core.model.Constants;
import com.bytedance.sdk.openadsdk.h.d;
import com.bytedance.sdk.openadsdk.h.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public class c extends com.bytedance.sdk.openadsdk.h.a.a {

    /* renamed from: a  reason: collision with root package name */
    public final File f3164a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashMap<String, File> f3165b = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: c  reason: collision with root package name */
    private final ReentrantReadWriteLock f3166c = new ReentrantReadWriteLock();

    /* renamed from: d  reason: collision with root package name */
    private final ReentrantReadWriteLock.ReadLock f3167d = this.f3166c.readLock();

    /* renamed from: e  reason: collision with root package name */
    private final ReentrantReadWriteLock.WriteLock f3168e = this.f3166c.writeLock();

    /* renamed from: f  reason: collision with root package name */
    private final Set<a> f3169f = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: g  reason: collision with root package name */
    private volatile long f3170g = 104857600;

    /* renamed from: h  reason: collision with root package name */
    private volatile float f3171h = 0.5f;

    /* renamed from: i  reason: collision with root package name */
    private final b f3172i = new b();

    /* renamed from: j  reason: collision with root package name */
    private final Executor f3173j = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.h.a.c.1
        /* renamed from: ًٍٍٍٍََََُُِِّٜٕٟٟٖٖٜٜٟٚٛٗٚٗٗٝٗٙٚٓٚٗٝٛٝٞ  reason: not valid java name and contains not printable characters */
        private static int m2131(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 33941201;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌَُِِِِِِِّّّّْْٕٕٕٜٕٟٜٞ٘ٗٔٝٔٚٓٙٓٙٙٚٙ  reason: not valid java name and contains not printable characters */
        private static String m2132(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28436));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47259));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58416));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(m2132("潐룲\ue443ﾔ潘룩\ue445ﾼ潵룸\ue458ﾚ漹룸\ue45cﾚ潵룵\ue445ﾏ漹").intern() + thread.getId());
            thread.setDaemon(true);
            return thread;
        }
    }, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.h.a.c.2
        /* renamed from: ًًًٌٌٌٌٌٍٍٍََُُُُُِّّْْٟٖٕٟٕٟٕٜٖ٘ٚٙٚٞٞ٘٘  reason: not valid java name and contains not printable characters */
        private static String m2133(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6546));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35545));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61632));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍَََُِّْْٕٟٕٟٜٟٖٟٖٟٟٜٜٖٕٞ٘ٛ٘ٗٙ٘ٝ٘ٞٝٞ  reason: not valid java name and contains not printable characters */
        private static int m2134(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-664188841);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (e.f3241c) {
                Log.w(m2133("ᧆ誘\uf087ﾠᧂ誋\uf08fﾧ\u19cb誆\uf084ﾖ᧡課\uf08cﾍ᧧誚\uf0a1ﾜ᧺誼").intern(), m2133("᧱誵\uf0a5ﾞ᧼諹\uf0b5ﾏᦲ誺\uf0afﾒ᧿誸\uf0aeﾛᦲ誫\uf0a5ﾕ᧷誺\uf0b4ﾚ᧶諸").intern());
            }
        }
    });

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f3174k = new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.3
        /* renamed from: ًًًٌَُُِّّْٜٖٖٕٜٟٟٜٖٕٞ٘ٞٝٙٝٛٚٚٗٚٚٞٓ٘ٔٞٞ٘  reason: not valid java name and contains not printable characters */
        private static int m2135(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 200051140;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٍٍٍَُُِِِّّّْْٖٖٜ٘ٙٓٙٓٛٙٝٞ٘ٛٙٗ٘٘ٛٓٝٚ  reason: not valid java name and contains not printable characters */
        private static String m2136(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26071));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61427));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f3173j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.3.1
                /* renamed from: ًٌٌٍَُِّّْْْْْٕٕٖٕٖٜٟٜٜٞٛٗٛ٘ٓٗٙ٘ٔ٘ٞ٘ٞٙٙٗ  reason: not valid java name and contains not printable characters */
                private static int m2137(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1215054917);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌَََََُُِِِّّّّْْٟٜٕٕٕٟٟٖٚٙٔٚٞٗٓٝٔٞ٘ٓ٘  reason: not valid java name and contains not printable characters */
                private static String m2138(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 3170));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 46561));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 62993));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.b(cVar.f3170g);
                }
            });
        }
    };
    private final Handler l = new Handler(Looper.getMainLooper());

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٍٍٍَُِّّّّّّٖٕٜٕٕٕٝٗٗ٘ٔٙٓٗٚٝٙٙٞٛٙٝٝٔ  reason: not valid java name and contains not printable characters */
        private static String m2147(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20419));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64390));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32605));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍٍٍَُُُِِّّّْْْْْْٕٜٟٟٟٖٜٟٙٔٚٙٝٙٛٗٓٚ٘ٝ٘  reason: not valid java name and contains not printable characters */
        private static int m2148(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-304548537);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(String str);

        void a(Set<String> set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, Integer> f3185a;

        private b() {
            this.f3185a = new HashMap();
        }

        /* renamed from: ٍٍٍَُُُِّّْٕٜٖٜٖٕٖٖٚٝ٘ٛٚٛٔٚٚٝٔٗٔٔٗٙٓٛٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m2149(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2027150591;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍََََُُُِِِْْْٕٕٖٟٜٖٕٝٚٗ٘٘ٓٞٓ٘ٛٙٚٔ  reason: not valid java name and contains not printable characters */
        private static String m2150(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19334));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61230));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52829));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        synchronized void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.f3185a.get(str);
                if (num == null) {
                    this.f3185a.put(str, 1);
                } else {
                    this.f3185a.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        synchronized void b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.f3185a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f3185a.remove(str);
                } else {
                    this.f3185a.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }

        synchronized boolean c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f3185a.containsKey(str);
        }
    }

    public c(File file) throws IOException {
        String str;
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = m2129("\u0cdd▂\uea7aﾍ\u0cdd█\uea66ﾓ\u0c91").intern();
            } else {
                str = m2129("ಘ▞\uea7aﾌಉ▕\uea29\uffdf").intern() + file.exists() + m2129("\u0cd1◆\uea7aﾌಹ▏\uea61ﾚಞ▒\uea7cﾍ\u0c84◜\uea33").intern() + file.isDirectory() + m2129("\u0cd1◆\uea70ﾞಓ▴\uea76ﾞಙ◜\uea33").intern() + file.canRead() + m2129("\u0cd1◆\uea70ﾞಓ▱\uea61ﾖಉ▃\uea29\uffdf").intern() + file.canWrite();
            }
            throw new IOException(m2129("ಙ▏\uea61\uffdfಘ▔\uea61ﾐಏ◇\uea33\uffdf").intern() + str);
        }
        this.f3164a = file;
        this.f3173j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.4
            /* renamed from: ًًٌٌٌٍٍٍٍَََُُُِِِّّّْْْْٟٕٖٖٖٛٙ٘ٞٓٔٛٓٗٓ  reason: not valid java name and contains not printable characters */
            private static String m2139(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 64916));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 22442));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 28185));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌََُِِّّْْٟٕٟٟٟٜٕٟٟٖٕٕٖٜٙٝ٘ٗٚٙٛٞٚٚٔٙٔٓٙ  reason: not valid java name and contains not printable characters */
            private static int m2140(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2130112095);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.b();
            }
        });
    }

    /* renamed from: ًًًٌٍٍَُِِِّّّْْٖٜٖٖٜٖٖٔٞٚٝٔٔٗٝ٘ٗٙ٘ٚٔٞٗٞ  reason: not valid java name and contains not printable characters */
    private static String m2129(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3325));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9702));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59923));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَََُُُُُِِّْْْْٟٕٕٜٜٖٕٕٙٝٛٝٚٓٛٛ٘ٔٙٞ  reason: not valid java name and contains not printable characters */
    private static int m2130(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 964219186;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File d(String str) {
        if (!this.f3167d.tryLock()) {
            return null;
        }
        File file = this.f3165b.get(str);
        this.f3167d.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public void b() {
        this.f3168e.lock();
        try {
            File[] listFiles = this.f3164a.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                final HashMap hashMap = new HashMap(listFiles.length);
                ArrayList arrayList = new ArrayList(listFiles.length);
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        hashMap.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.h.a.c.5
                    /* renamed from: ٌٍُُُِِِِِّّٖٜٖٟٕٖٟٝٓٚٚ٘ٞٔٚٛٛٙٗٛٓٞٝٛ٘ٔٓٓ  reason: not valid java name and contains not printable characters */
                    private static String m2141(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 47288));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 7556));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 49024));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًٌََُِِْْْٜٜٖٖٕٟٖٖ٘ٞٞٛٞٓٔٝٞٔٓٚ٘٘ٓٓٚٝٚٙ  reason: not valid java name and contains not printable characters */
                    private static int m2142(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 920374295;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: a */
                    public int compare(File file2, File file3) {
                        long longValue = ((Long) hashMap.get(file2)).longValue() - ((Long) hashMap.get(file3)).longValue();
                        if (longValue < 0) {
                            return -1;
                        }
                        return longValue > 0 ? 1 : 0;
                    }
                });
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    this.f3165b.put(a(file2), file2);
                }
            }
            this.f3168e.unlock();
            c();
        } catch (Throwable th) {
            this.f3168e.unlock();
            throw th;
        }
    }

    private void c() {
        this.l.removeCallbacks(this.f3174k);
        this.l.postDelayed(this.f3174k, Constants.mBusyControlThreshold);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f3169f.add(aVar);
        }
    }

    public void a(long j2) {
        this.f3170g = j2;
        c();
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File c(String str) {
        this.f3167d.lock();
        File file = this.f3165b.get(str);
        this.f3167d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f3164a, str);
        this.f3168e.lock();
        this.f3165b.put(str, file2);
        this.f3168e.unlock();
        for (a aVar : this.f3169f) {
            aVar.a(str);
        }
        c();
        return file2;
    }

    public void a() {
        d.c().d();
        Context a2 = e.a();
        if (a2 != null) {
            com.bytedance.sdk.openadsdk.h.b.c.a(a2).a(0);
        }
        this.l.removeCallbacks(this.f3174k);
        this.f3173j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.6
            /* renamed from: ًًًٌٍَُُُِِِّّْْٖٜٜٖٕٕٟٕٟٔٙٗٚٛٓٞٝ٘ٙٔٔ٘ٝٝ  reason: not valid java name and contains not printable characters */
            private static String m2143(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 799));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 31692));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13222));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌََُُِّّّْْٖٜٜٖٟٕٕٕٖٔٗٛٞٓٓٓٝٝٔٗٛٓٔ٘ٝٔٗ  reason: not valid java name and contains not printable characters */
            private static int m2144(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1914752596;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.b(0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f3172i.a(str);
        }
    }

    private String a(File file) {
        return file.getName();
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f3172i.b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5 A[LOOP:3: B:38:0x00df->B:40:0x00e5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r13) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.h.a.c.b(long):void");
    }
}
