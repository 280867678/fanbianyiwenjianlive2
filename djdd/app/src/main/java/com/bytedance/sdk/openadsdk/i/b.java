package com.bytedance.sdk.openadsdk.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.i;
import d.c.b.a.e.p;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: TrackAdUrlImpl.java */
/* loaded from: classes.dex */
public class b implements com.bytedance.sdk.openadsdk.i.a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3346a;

    /* renamed from: b  reason: collision with root package name */
    private final f f3347b;

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f3348c = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TrackAdUrlImpl.java */
    @SuppressLint({"StaticFieldLeak"})
    /* loaded from: classes.dex */
    public class a extends AsyncTask<Void, Void, Void> {

        /* renamed from: b  reason: collision with root package name */
        private final e f3354b;

        /* renamed from: c  reason: collision with root package name */
        private final String f3355c;

        private String c(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            String intern = m2279("渿扳㦩ﾂ").intern();
            boolean contains = str.contains(intern);
            String intern2 = m2279("減扸㦮ﾬ減扸").intern();
            if (contains || str.contains(intern2)) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace(intern, String.valueOf(currentTimeMillis)).replace(intern2, String.valueOf(currentTimeMillis));
            }
            String intern3 = m2279("渿扲㦳ﾻ渹").intern();
            boolean contains2 = str.contains(intern3);
            String intern4 = m2279("減扸㦯ﾶ渀扸㦥").intern();
            if ((contains2 || str.contains(intern4)) && !TextUtils.isEmpty(this.f3355c)) {
                str = str.replace(intern3, this.f3355c).replace(intern4, this.f3355c);
            }
            String a2 = v.a();
            String intern5 = m2279("渿扨㦻ﾶ渀扚").intern();
            boolean contains3 = str.contains(intern5);
            String intern6 = m2279("減扸㦵ﾾ渍扣㦥ﾠ").intern();
            return ((contains3 || str.contains(intern6)) && !TextUtils.isEmpty(a2)) ? str.replace(intern5, a2).replace(intern6, a2) : str;
        }

        /* renamed from: ًًٌٌٍٍٍٍٍٍََُُِّّٕٟٕٜٖٕٜٜٖ٘ٚٙٔٚٔٙٝٗٓ٘ٓٔٙ  reason: not valid java name and contains not printable characters */
        private static String m2279(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28228));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25127));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14842));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍٍََُُُِّْْٕٜٖٕٖٕٟٜٜٜٜ٘ٝٛٗٙٓٞ٘٘ٓٓ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m2280(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1172950786;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith(m2279("測打㦎ﾏ湾戈㧕").intern()) || str.startsWith(m2279("測打㦎ﾏ渷戝㧕\uffd0").intern()));
        }

        String b(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace(m2279("渟扔㦉ﾠ渶扆㦔ﾛ渫扊㦧").intern(), String.valueOf(new Random().nextLong())).replace(m2279("渟扔㦉ﾠ渰扎㦗ﾚ渷打㦛ﾒ渴扺").intern(), String.valueOf(System.currentTimeMillis()));
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }

        private a(e eVar, String str) {
            this.f3354b = eVar;
            this.f3355c = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            p pVar;
            if (!j.a() || !a(this.f3354b.b())) {
                return null;
            }
            if (this.f3354b.d() == 0) {
                b.this.f3347b.c(this.f3354b);
                return null;
            }
            while (true) {
                if (this.f3354b.d() <= 0 || isCancelled()) {
                    break;
                }
                try {
                    if (this.f3354b.d() == 5) {
                        b.this.f3347b.a(this.f3354b);
                    }
                } catch (Throwable unused) {
                }
                if (!u.a(b.this.b())) {
                    break;
                }
                String c2 = c(this.f3354b.b());
                if (this.f3354b.c()) {
                    c2 = b(c2);
                }
                i a2 = i.a();
                new d.c.b.a.b.j(0, c2, a2).setRetryPolicy(e.b().a(10000)).build(e.a(b.this.b()).d());
                try {
                    pVar = a2.get();
                } catch (Throwable unused2) {
                    pVar = null;
                }
                String intern = m2279("渰払㦛ﾜ港扒㦈ﾓ").intern();
                if (pVar == null || !pVar.a()) {
                    if (s.c()) {
                        s.c(intern, m2279("渰払㦛ﾜ港戇㦜ﾞ渭手㧚ￅ湤").intern() + this.f3354b.b());
                    }
                    this.f3354b.a(this.f3354b.d() - 1);
                    if (this.f3354b.d() == 0) {
                        b.this.f3347b.c(this.f3354b);
                        if (s.c()) {
                            s.c(intern, m2279("渰払㦛ﾜ港戇㦜ﾞ渭手㧚ﾞ渪扃㧚ﾛ渡手㦟ﾋ渡戇㧀\uffdf").intern() + this.f3354b.b());
                        }
                    } else {
                        b.this.f3347b.b(this.f3354b);
                    }
                } else {
                    b.this.f3347b.c(this.f3354b);
                    if (s.c()) {
                        s.c(intern, m2279("渰払㦛ﾜ港戇㦉ﾊ渧扄㦟ﾌ渷戇㧀\uffdf").intern() + this.f3354b.b());
                    }
                }
            }
            return null;
        }
    }

    public b(Context context, f fVar) {
        this.f3346a = context;
        this.f3347b = fVar;
    }

    public static com.bytedance.sdk.openadsdk.i.a c() {
        return d.b();
    }

    /* renamed from: ًًًًٌٌُُُُُِّْْٟٟٖٕٖٕٖٟٟٞٗٝٔٗٛٝٛٔٙٙ٘ٙٚٙٚ  reason: not valid java name and contains not printable characters */
    private static String m2273(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37339));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61158));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34372));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌَََُِِْْْٕٖٕٜٖٕٖٙٚٚٞٓٗٚ٘٘ٚٝٔٗٞٙٔٞٝٙٛٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2274(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 835025173;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Context b() {
        Context context = this.f3346a;
        return context == null ? n.a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str, List<String> list, boolean z) {
        if (j.a() && q.b(list)) {
            for (String str2 : list) {
                new a(new e(UUID.randomUUID().toString() + m2273("醄").intern() + System.currentTimeMillis(), str2, z, 5), str).executeOnExecutor(this.f3348c, new Void[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(final String str) {
        if (j.a()) {
            this.f3348c.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.b.1
                /* renamed from: ًٌٌٍٍَُُُُِِّْٜٖٖٖٟٜٖٛٚٗٙٓٚٔٝٔٞٗٞٛٝٛٙٝٞٝ  reason: not valid java name and contains not printable characters */
                private static int m2275(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1454593764;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًًًٌٍَََُُُُِِّّٟٕٜٖٕٟٕٜٞٗٔ٘ٗٙٓٙٓٔٓٛٛ٘  reason: not valid java name and contains not printable characters */
                private static String m2276(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 21103));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 25704));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 25052));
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
                    final List<e> a2 = b.this.f3347b.a();
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.b.1.1
                        /* renamed from: ًًٌٌٍُُِِِّْٖٕٟٟٖٟٟٜٕٜ٘ٞٝٔٝ٘٘٘ٚٗٗٝٚٙٝٔٚ٘  reason: not valid java name and contains not printable characters */
                        private static String m2277(String str2) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str2.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 36289));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 51491));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 24085));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًٌٍٍََََُِِْْْْْْٟٕٖٖٕٟٖٚٙٚٔٙ٘ٔٙٚٛٓ٘ٓٓ  reason: not valid java name and contains not printable characters */
                        private static int m2278(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1008406838);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 r0 = AnonymousClass1.this;
                            b.this.a(a2, str);
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a() {
        try {
            this.f3348c.shutdownNow();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<e> list, String str) {
        if (q.b(list)) {
            for (e eVar : list) {
                new a(eVar, str).executeOnExecutor(this.f3348c, new Void[0]);
            }
        }
    }
}
