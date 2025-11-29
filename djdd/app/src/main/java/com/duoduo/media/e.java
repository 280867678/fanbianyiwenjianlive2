package com.duoduo.media;

import com.duoduo.data.model.r;
import com.duoduo.service.DDService;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.p;
import com.duoduo.util.x;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DDPlayer.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: c  reason: collision with root package name */
    private static e f4022c = new e(false);

    /* renamed from: d  reason: collision with root package name */
    private static final String f4023d = "DDPlayer";

    /* renamed from: a  reason: collision with root package name */
    private h f4024a;

    /* renamed from: b  reason: collision with root package name */
    private String f4025b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDPlayer.java */
    /* loaded from: classes.dex */
    public class a implements com.duoduo.util.t0.c<r> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4026a;

        a(int i2) {
            this.f4026a = i2;
        }

        /* renamed from: ًٍَُُُِِِّّّّْٖٟٟٖٕٕٜٖ٘ٙ٘ٛٝٛٚٙٚ٘ٙٝٓٞٙٚٔٙ  reason: not valid java name and contains not printable characters */
        private static int m2937(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-532665744);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌَََِّّّْْْٜٟٜٟٕٖٟٟٙٓ٘ٔٝٓٚٙٓٝٔٗٛٙ٘ٞٗٞٙٙ  reason: not valid java name and contains not printable characters */
        private static String m2938(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14325));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25252));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28645));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public boolean a(r rVar) {
            return rVar.f3687a == this.f4026a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDPlayer.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f4028a;

        b(List list) {
            this.f4028a = list;
        }

        /* renamed from: ًٍٍٍٍََََََُُُِِِّْْْٟٖٖٟٜٕٙٓٙ٘ٚٗٓٞٞ٘ٚٔٗ  reason: not valid java name and contains not printable characters */
        private static int m2939(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2088575194;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍُِِِِّْْْٜٟٟٜٖٜٚٙٗٛٗٔٞٔٝٚٓٝٙٚٛٛٞٝٞٗٛ  reason: not valid java name and contains not printable characters */
        private static String m2940(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45473));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24866));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15458));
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
            try {
                p.a(m2940("뇭慃㰑ﾋ뇭態㰑ﾋ뇲慍㰌ﾘ").intern(), (ArrayList) this.f4028a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDPlayer.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًًًٌٌٍٍََُُُِِّّّْْْٜٟٜٟٜٝ٘ٙٛٗٓٗٗٗٛ٘٘ٚٙٔ  reason: not valid java name and contains not printable characters */
        private static int m2941(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 385167962;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌََُِّّٜٟٟٖٖٕٕٙٙٛٚٙٔٗٚٚٞٝٔٞٔ٘ٝٚٓٛٞٝ٘  reason: not valid java name and contains not printable characters */
        private static String m2942(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1174));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3198));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32812));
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
            List y = e.this.y();
            if (y != null && y.size() > 0) {
                int a2 = f0.a(m2942("Ӆ\u0c11聂ﾘӟఐ聈ﾚӮ").intern(), 0);
                if (a2 >= y.size()) {
                    a2 = 0;
                }
                com.duoduo.media.c cVar = new com.duoduo.media.c(y, a2);
                cVar.f4005a = 0;
                e.this.f4024a.b(cVar);
            }
        }
    }

    /* compiled from: DDPlayer.java */
    /* loaded from: classes.dex */
    public enum d {
        Queue,
        Single,
        Random;

        /* renamed from: ًًٌٌٍٍٍٍٍٍٍَُُّْٕٕٕٜٟٞٔٙٝٗٙٙٙٞٝٞٝٔٔٞٗ٘ٛٗ  reason: not valid java name and contains not printable characters */
        private static String m2943(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49625));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49863));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51431));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََُُُِِِِِِّّّّْْٜٖٜٟٟٜٝٚٔٗٛٞٛٛٝٓٙٚٙٙ  reason: not valid java name and contains not printable characters */
        private static int m2944(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-623279056);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public e(boolean z) {
        if (z) {
            this.f4024a = com.duoduo.media.a.l();
            z();
        }
    }

    public static e x() {
        if (DDService.h() != null) {
            return DDService.h();
        }
        com.duoduo.util.v0.a.b(m2935("棌\udb26쀰ﾓ棩\udb1b쀅ﾍ").intern(), m2935("\ue750럃ꝩ귢ㅃ衴餝").intern());
        return f4022c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<r> y() {
        try {
            return p.n(m2935("棄\udb03쀓ﾋ棄\udb0b쀓ﾋ棛\udb0d쀎ﾘ").intern());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void z() {
        if (this.f4024a != null) {
            new Thread(new c()).start();
        }
    }

    /* renamed from: ًٌٍٍََُُِّّْْْْٕٕٜٕٕٓٔٚٗٓٔٛٔٔٞٓٔ٘ٝ٘ٛ٘ٞٝٞ  reason: not valid java name and contains not printable characters */
    private static String m2935(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26760));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56162));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49248));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍٍََََِِّّْْٜٟٖٖٕٕٕٜ٘٘ٞٔٔ٘ٓٝٚٓٚ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m2936(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-564219193);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public float c() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return -1.0f;
        }
        return hVar.b();
    }

    public boolean d(int i2) {
        return n() && this.f4024a.a(i2);
    }

    public int e() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return -1;
        }
        return hVar.getDuration();
    }

    public int f() {
        com.duoduo.media.c d2;
        h hVar = this.f4024a;
        if (hVar == null || (d2 = hVar.d()) == null) {
            return -1;
        }
        return d2.d();
    }

    public com.duoduo.media.c g() {
        return this.f4024a.d();
    }

    public int h() {
        return f0.a(m2935("棻\udb12쀿ﾏ棤\udb03쀙ﾠ棥\udb0d쀄ﾚ").intern(), 0);
    }

    public List<r> i() {
        com.duoduo.media.c d2;
        h hVar = this.f4024a;
        if (hVar == null || (d2 = hVar.d()) == null) {
            return null;
        }
        return d2.h();
    }

    public String j() {
        return this.f4025b;
    }

    public int k() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return -1;
        }
        return hVar.getPosition();
    }

    public int l() {
        com.duoduo.media.c d2;
        h hVar = this.f4024a;
        if (hVar == null || (d2 = hVar.d()) == null) {
            return -1;
        }
        return d2.l().f3709a;
    }

    public r m() {
        com.duoduo.media.c d2;
        h hVar = this.f4024a;
        if (hVar == null || (d2 = hVar.d()) == null) {
            return null;
        }
        return d2.c();
    }

    public boolean n() {
        com.duoduo.media.c d2;
        h hVar = this.f4024a;
        return (hVar == null || (d2 = hVar.d()) == null || !d2.n()) ? false : true;
    }

    public boolean o() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return false;
        }
        com.duoduo.media.c d2 = hVar.d();
        return d2 == null || d2.o();
    }

    public boolean p() {
        h hVar = this.f4024a;
        return hVar != null && hVar.g();
    }

    public boolean q() {
        h hVar = this.f4024a;
        return hVar != null && hVar.isPlaying();
    }

    public boolean r() {
        h hVar = this.f4024a;
        return hVar != null && hVar.isPlaying();
    }

    public boolean s() {
        return n() && this.f4024a.next();
    }

    public void t() {
        h hVar = this.f4024a;
        if (hVar != null) {
            hVar.onDestroy();
            this.f4024a = null;
        }
    }

    public void u() {
        if (n()) {
            this.f4024a.pause();
        }
    }

    public void v() {
        if (n()) {
            this.f4024a.c();
        }
    }

    public boolean w() {
        return n() && this.f4024a.f();
    }

    public void a() {
        String intern = m2935("棻\udb12쀿ﾏ棤\udb03쀙ﾠ棥\udb0d쀄ﾚ").intern();
        f0.b(intern, (f0.a(intern, 0) + 1) % 3);
    }

    public void b(String str) {
        this.f4025b = str;
    }

    public String d() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return null;
        }
        return hVar.e();
    }

    public boolean b(List<r> list, int i2) {
        return b(list, i2, 0);
    }

    public boolean c(int i2) {
        return l() == i2;
    }

    private boolean b(List<r> list, int i2, int i3) {
        if (list == null || list.size() <= i2 || i2 <= -1) {
            return false;
        }
        b(list);
        return a(new com.duoduo.media.c(x.a(list), i2), i3);
    }

    public boolean a(List<r> list) {
        return b(list, 0, 0);
    }

    public boolean a(List<r> list, int i2) {
        return a(list, i2, 0);
    }

    public boolean a(List<r> list, int i2, int i3) {
        int b2 = x.b(list, new a(i2));
        if (b2 == -1) {
            return false;
        }
        b(list);
        return a(new com.duoduo.media.c(x.a(list), b2), i3);
    }

    public void b(List<r> list) {
        new Thread(new b(list)).start();
    }

    public boolean a(String str) {
        String d2 = d();
        if (k0.e(d2) || k0.e(str)) {
            return false;
        }
        return d2.equals(str);
    }

    public boolean b(int i2) {
        return n() && this.f4024a.b(i2);
    }

    public int b() {
        h hVar = this.f4024a;
        if (hVar == null) {
            return 0;
        }
        return hVar.getAudioSessionId();
    }

    public void a(int i2) {
        this.f4024a.d().a(i2);
    }

    private boolean a(com.duoduo.media.c cVar, int i2) {
        if (this.f4024a == null || cVar == null) {
            return false;
        }
        if (q() && c(cVar.l().f3709a)) {
            return true;
        }
        cVar.f4005a = i2;
        if (!cVar.n()) {
            return false;
        }
        this.f4024a.a(cVar);
        return true;
    }
}
