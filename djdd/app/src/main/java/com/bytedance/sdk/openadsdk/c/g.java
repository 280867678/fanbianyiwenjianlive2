package com.bytedance.sdk.openadsdk.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.openadsdk.c.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* compiled from: AdEventThread.java */
/* loaded from: classes.dex */
public class g<T extends i> extends HandlerThread implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public static String f1707a = "AdEventThread";

    /* renamed from: b  reason: collision with root package name */
    public static String f1708b = "ttad_bk";

    /* renamed from: c  reason: collision with root package name */
    public final e<T> f1709c;

    /* renamed from: d  reason: collision with root package name */
    public o<T> f1710d;

    /* renamed from: e  reason: collision with root package name */
    public final List<T> f1711e = Collections.synchronizedList(new LinkedList());

    /* renamed from: f  reason: collision with root package name */
    public long f1712f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1713g;

    /* renamed from: h  reason: collision with root package name */
    public int f1714h;

    /* renamed from: i  reason: collision with root package name */
    public Handler f1715i;

    /* renamed from: j  reason: collision with root package name */
    public final a f1716j;

    /* renamed from: k  reason: collision with root package name */
    public final b f1717k;

    /* compiled from: AdEventThread.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًٌٍٍٍََِِِِّّْْٖٟٜٖٜٕٖٕٕٔٛٙٗٙ٘ٝٗٛٛ٘ٔٙٓٛٛ  reason: not valid java name and contains not printable characters */
        private static String m1105(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47811));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21917));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41749));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌَََُِِِْْْٜٟٟٜٜٟٟٟٕٓٓ٘ٔٔٓٚٚ٘ٓٙ٘ٛٙٙ٘ٗٗ  reason: not valid java name and contains not printable characters */
        private static int m1106(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 344905334;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean a();
    }

    /* compiled from: AdEventThread.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final int f1718a;

        /* renamed from: b  reason: collision with root package name */
        final long f1719b;

        /* renamed from: c  reason: collision with root package name */
        final long f1720c;

        /* renamed from: d  reason: collision with root package name */
        final int f1721d;

        /* renamed from: e  reason: collision with root package name */
        final long f1722e;

        /* renamed from: f  reason: collision with root package name */
        final long f1723f;

        b(int i2, long j2, long j3, int i3, long j4, long j5) {
            this.f1718a = i2;
            this.f1719b = j2;
            this.f1720c = j3;
            this.f1721d = i3;
            this.f1722e = j4;
            this.f1723f = j5;
        }

        public static b a() {
            return new b(1, 120000L, 15000L, 5, 172800000L, 300000L);
        }

        public static b b() {
            return new b(3, 120000L, 15000L, 5, 172800000L, 300000L);
        }

        /* renamed from: ًًًًٍٍٍٍَُُِِْٜٟٜٕٟٜٜٓ٘ٓٝٝٓٗٔٚٙٚٝٞٓٙٛٚٓٔ  reason: not valid java name and contains not printable characters */
        private static int m1107(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 881640862;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍََُُِِّْْٕٖٕٟٟٖٕٕٚٞٛٚ٘ٝٗٞٙٞٚٛٔٙٔٞٔٛٙ  reason: not valid java name and contains not printable characters */
        private static String m1108(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34318));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57537));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63070));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public g(e<T> eVar, o<T> oVar, b bVar, a aVar) {
        super(f1708b);
        this.f1717k = bVar;
        this.f1716j = aVar;
        this.f1709c = eVar;
        this.f1710d = oVar;
    }

    private void a() {
        e<T> eVar = this.f1709c;
        b bVar = this.f1717k;
        eVar.a(bVar.f1721d, bVar.f1722e);
        this.f1713g = this.f1709c.b();
        this.f1714h = this.f1709c.c();
        if (this.f1713g) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱎ⟓빮ﾋⱂ⟋빢ﾑⱳ➝빴ﾚⱵ⟋빢ﾍⱅ⟈빴ﾆⰫ➝빵ﾚⱳ⟏빾ﾼⱨ⟈빩ﾋⰧ➀븧").intern() + this.f1714h);
            h();
            return;
        }
        b(this.f1709c.a());
        a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱎ⟓빮ﾋⱂ⟋빢ﾑⱳ➝빤ﾞⱤ⟕빢ﾻⱦ⟉빦\uffdfⱤ⟒빲ﾑⱳ➝븺\uffdf").intern() + this.f1711e.size());
        e();
    }

    private void b(List<T> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    HashSet hashSet = new HashSet();
                    for (T t : this.f1711e) {
                        hashSet.add(t.b());
                    }
                    for (T t2 : list) {
                        if (!hashSet.contains(t2.b())) {
                            this.f1711e.add(t2);
                        }
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        a(m1103("Ⱶ⟘빫ﾐⱦ⟙비ﾞⱤ⟕빢ﾳⱮ⟎빳\uffdfⱦ⟙빂ﾉⱢ⟓빳ﾳⱮ⟎빳\uffdfⱮ⟎븧ﾚⱪ⟍빳ﾆⰺ➀븺ￂⰺ➀").intern());
    }

    private void c() {
        if (!this.f1713g) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱕ⟒빲ﾋⱮ⟓빢ﾭⱢ⟉빵ﾆⱂ⟋빢ﾑⱳ").intern());
            e();
        }
    }

    private void d() {
        if (!this.f1713g) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱕ⟒빲ﾋⱮ⟓빢ﾪⱷ⟑빨ﾞⱣ⟸빱ﾚⱩ⟉").intern());
            e();
        }
    }

    private void e() {
        this.f1715i.removeMessages(3);
        this.f1715i.removeMessages(2);
        if (q.a(this.f1711e)) {
            this.f1712f = System.currentTimeMillis();
            j();
        } else if (!this.f1716j.a()) {
            a(m1103("Ᵽ⟒빕ﾐⱲ⟉빮ﾑⱢ⟨빷ﾓⱨ⟜빣\uffdfⱩ⟒븧ﾑⱢ⟉븫\uffdfⱰ⟜빮ﾋⰧ⟏빢ﾋⱵ⟄").intern());
            i();
        } else {
            h a2 = a(this.f1711e);
            if (a2 == null) {
                return;
            }
            if (a2.f1724a) {
                a(m1103("Ᵽ⟒빕ﾐⱲ⟉빮ﾑⱢ⟨빷ﾓⱨ⟜빣\uffdfⱴ⟈빤ﾜⱢ⟎빴").intern());
                g();
                f();
            } else if (a(a2)) {
                a(m1103("Ᵽ⟒빕ﾐⱲ⟉빮ﾑⱢ⟨빷ﾓⱨ⟜빣\uffdfⱴ⟘빵ﾉⱢ⟏빥ﾊⱴ⟄").intern());
                k();
            } else if (b(a2)) {
                g();
                f();
            } else if (!this.f1713g) {
                i();
                a(m1103("Ᵽ⟒빕ﾐⱲ⟉빮ﾑⱢ⟨빷ﾓⱨ⟜빣\uffdfⱩ⟘빳\uffdfⱡ⟜빮ﾓⰧ⟏빢ﾋⱵ⟄").intern());
            }
        }
    }

    private void f() {
        this.f1712f = System.currentTimeMillis();
        n();
        j();
    }

    private void g() {
        this.f1709c.a(this.f1711e);
        this.f1711e.clear();
    }

    private void h() {
        a(4, l());
    }

    private void i() {
        a(3, this.f1717k.f1720c);
    }

    private void j() {
        a(2, this.f1717k.f1719b);
    }

    private void k() {
        this.f1713g = true;
        this.f1709c.a(true);
        this.f1711e.clear();
        this.f1715i.removeMessages(3);
        this.f1715i.removeMessages(2);
        h();
    }

    private long l() {
        return ((this.f1714h % 3) + 1) * this.f1717k.f1723f;
    }

    private boolean m() {
        return !this.f1713g && (this.f1711e.size() >= this.f1717k.f1718a || System.currentTimeMillis() - this.f1712f >= this.f1717k.f1719b);
    }

    private void n() {
        this.f1713g = false;
        this.f1709c.a(false);
        this.f1714h = 0;
        this.f1709c.a(0);
        this.f1715i.removeMessages(4);
    }

    /* renamed from: ٌٌٍٍَََُِِِِّّّْْْٕٕٜٟٖٚٔٚٔٛٓٓ٘ٓٔٗٓٙٓٓٚٞ  reason: not valid java name and contains not printable characters */
    private static String m1103(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11271));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10173));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48647));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍََََُُُُّّْْٜٖٕٕٜٕٖٙ٘ٚٓٚٔٓٙٞٝٗٚٛٓٓٙٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1104(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 452170656;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            a((g<T>) ((i) message.obj));
        } else if (i2 == 2) {
            d();
        } else if (i2 == 3) {
            c();
        } else if (i2 == 4) {
            b();
        } else if (i2 == 5) {
            a();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        this.f1712f = System.currentTimeMillis();
        this.f1715i = new Handler(getLooper(), this);
    }

    public g(String str, String str2, e<T> eVar, o<T> oVar, b bVar, a aVar) {
        super(str);
        f1707a = str2;
        this.f1717k = bVar;
        this.f1716j = aVar;
        this.f1709c = eVar;
        this.f1710d = oVar;
    }

    private void b() {
        if (!this.f1716j.a()) {
            a(4, this.f1717k.f1720c);
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱔ⟘빵ﾉⱢ⟏빅ﾊⱴ⟄빕ﾚⱳ⟏빾ﾺⱱ⟘빩ﾋⰫ➝빩ﾐⰧ⟓빢ﾋ").intern());
            return;
        }
        List<T> a2 = this.f1709c.a();
        if (q.a(a2)) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱔ⟘빵ﾉⱢ⟏빅ﾊⱴ⟄빕ﾚⱳ⟏빾ﾺⱱ⟘빩ﾋⰫ➝빢ﾒⱷ⟉빾\uffdfⱫ⟔빴ﾋⰧ⟎빳ﾞⱵ⟉븧ﾍⱨ⟈빳ﾖⱩ⟘").intern());
            n();
            j();
            return;
        }
        h a3 = a(a2);
        if (a3 == null) {
            return;
        }
        if (a3.f1724a) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱔ⟘빵ﾉⱢ⟏빅ﾊⱴ⟄빕ﾚⱳ⟏빾ﾺⱱ⟘빩ﾋⰫ➝빴ﾊⱤ⟞빢ﾌⱴ").intern());
            g();
            f();
        } else if (a(a3)) {
            this.f1714h++;
            this.f1709c.a(this.f1714h);
            e<T> eVar = this.f1709c;
            b bVar = this.f1717k;
            eVar.a(a2, bVar.f1721d, bVar.f1722e);
            h();
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱔ⟘빵ﾉⱢ⟏빅ﾊⱴ⟄빕ﾚⱳ⟏빾ﾺⱱ⟘빩ﾋⰫ➝빴ﾚⱵ⟋빢ﾍⱥ⟈빴ﾆⰫ➝빤ﾐⱲ⟓빳\uffdfⰺ➝").intern() + this.f1714h);
        } else if (b(a3)) {
            g();
            f();
        } else {
            i();
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱔ⟘빵ﾉⱢ⟏빅ﾊⱴ⟄빕ﾚⱳ⟏빾ﾺⱱ⟘빩ﾋⰫ➝빩ﾚⱳ➝빡ﾞⱮ⟑").intern());
        }
    }

    public h a(List<T> list) {
        if (this.f1710d == null) {
            n.f();
        }
        o<T> oVar = this.f1710d;
        if (oVar == null) {
            return null;
        }
        return oVar.a(list);
    }

    private void a(T t) {
        this.f1709c.a((e<T>) t);
        if (!this.f1713g) {
            a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱕ⟘빤ﾚⱮ⟋빢ﾛⱆ⟙빂ﾉⱢ⟓빳").intern());
            this.f1711e.add(t);
            if (m()) {
                a(m1103("ⱨ⟓빏ﾞⱩ⟙빫ﾚⱕ⟘빤ﾚⱮ⟋빢ﾛⱆ⟙빂ﾉⱢ⟓빳\uffdfⱲ⟍빫ﾐⱦ⟙").intern());
                e();
            }
        }
    }

    private void a(int i2, long j2) {
        Message obtainMessage = this.f1715i.obtainMessage();
        obtainMessage.what = i2;
        this.f1715i.sendMessageDelayed(obtainMessage, j2);
    }

    private static boolean a(h hVar) {
        return hVar.f1725b == 509;
    }

    private void a(String str) {
        s.c(f1707a, str);
    }

    private static boolean b(h hVar) {
        return hVar.f1727d;
    }
}
