package com.duoduo.media;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;

/* compiled from: BasePlayer.java */
/* loaded from: classes.dex */
public abstract class b {
    public static final int ERROR_AUDIO_TRACK = 6;
    public static final int ERROR_DECODER_LOAD_ERR = 7;
    public static final int ERROR_ERROR_HEADER = 3;
    public static final int ERROR_FILE_LOAD_ERR = 4;
    public static final int ERROR_FORMAT_ERROR = 5;
    public static final int ERROR_NO_DECODER = 2;
    public static final int ERROR_NO_FORMAT = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final String f3999d = "BasePlayer";

    /* renamed from: a  reason: collision with root package name */
    private final Object f4000a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private j f4001b = j.STOPPED;

    /* renamed from: c  reason: collision with root package name */
    protected AbstractC0085b f4002c;

    /* compiled from: BasePlayer.java */
    /* loaded from: classes.dex */
    class a extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ j f4003e;

        a(j jVar) {
            this.f4003e = jVar;
        }

        /* renamed from: ًًًٌٍََََُّّْٟٜٖٕٖٖٖٕٝٗٞٚٝٞ٘ٚٝٞٞٙٝٔٞٛ٘ٙٞ  reason: not valid java name and contains not printable characters */
        private static int m2915(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1304731943);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌَُُُّْْٖٖٖٟٜٖٟٟٙٞٗٛٙٗٛٙ٘٘ٙ٘ٚٛٓٛ٘ٓٛٗٝ  reason: not valid java name and contains not printable characters */
        private static String m2916(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37052));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40608));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60253));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            AbstractC0085b bVar = b.this.f4002c;
            if (bVar != null) {
                bVar.a(this.f4003e);
            }
        }
    }

    /* compiled from: BasePlayer.java */
    /* renamed from: com.duoduo.media.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0085b {
        /* renamed from: ًًًًٌٍٍَُِِِِِّّْْٕٕٗٞٞٚ٘ٙٛٗٝٓٙٚٝٛٗٓٞ٘٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m2917(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31616));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36581));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32735));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌَُِِِّّٖٖٖٕٖٖٕٕٖٚ٘ٗٙٝٗٚٔ٘ٛٓٔٔٙٔ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m2918(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1930791420;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(j jVar);

        boolean a(int i2, int i3);

        boolean a(Exception exc);
    }

    /* renamed from: ًٌٌٍٍٍَََُُُِِّْْٖٟٟٖٕٕٕٜٖٞٔٚٛٞٚٔٞٓٞٗٞٔٚ  reason: not valid java name and contains not printable characters */
    private static int m2913(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1464513301);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍَََُِِِّْٖٓٝٓٞٛٗٛٚٙ٘٘ٙٓٗٙٞٗٛٓٝٞٓٓٛ  reason: not valid java name and contains not printable characters */
    private static String m2914(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63712));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44899));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9413));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int a();

    public abstract void a(int i2);

    public void a(AbstractC0085b bVar) {
        this.f4002c = bVar;
    }

    public abstract boolean a(String str, String str2);

    public abstract int b();

    public abstract void b(int i2);

    public j c() {
        j jVar;
        synchronized (this.f4000a) {
            jVar = this.f4001b;
        }
        return jVar;
    }

    public abstract int d();

    public boolean e() {
        return c() == j.COMPLETED;
    }

    public boolean f() {
        return c() == j.PAUSED;
    }

    public boolean g() {
        return c() == j.PLAYING;
    }

    public boolean h() {
        return c() == j.PREPARING;
    }

    public boolean i() {
        boolean e2 = e();
        int d2 = d();
        int b2 = b();
        com.duoduo.util.v0.a.d(m2914("\uf8a2꼂Ⓐﾚ\uf8b0꼏⒤ﾆ\uf885꼑").intern(), m2914("\uf889꼐⒗ﾚ\uf881꼏⒆ﾐ\uf88d꼓⒩ﾚ\uf894꼆ⓩ\uffdf\uf88c꼆⒫ￎ\uf8da").intern() + d2 + m2914("\uf8c0꼏⒠ﾑ\uf8d2꽙").intern() + b2 + m2914("\uf8c0꼊Ⓐﾼ\uf88f꼎⒵ﾓ\uf885꼗⒠ￅ").intern() + e2);
        boolean z = Math.abs(d2 - b2) < 5000;
        if (!e2 || !z) {
            return e2 && d2 == 0;
        }
        return true;
    }

    public abstract boolean j();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void k();

    protected abstract void l();

    public abstract boolean m();

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(j jVar) {
        String intern = m2914("\uf8a2꼂Ⓐﾚ\uf8b0꼏⒤ﾆ\uf885꼑").intern();
        com.duoduo.util.v0.a.a(intern, m2914("獞퀍噳\u9ffeߺ").intern() + jVar.toString());
        this.f4001b = jVar;
        c.b().a(new a(jVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Exception exc) {
        if (exc != null) {
            exc.printStackTrace();
            com.duoduo.util.v0.a.c(m2914("\uf8a2꼂Ⓐﾚ\uf8b0꼏⒤ﾆ\uf885꼑").intern(), "" + exc.getMessage());
        }
        AbstractC0085b bVar = this.f4002c;
        if (bVar != null) {
            bVar.a(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(int i2, int i3) {
        AbstractC0085b bVar = this.f4002c;
        if (bVar != null) {
            return bVar.a(i2, i3);
        }
        return false;
    }
}
