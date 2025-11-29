package com.duoduo.media;

import android.media.AudioTrack;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DuoDuoPlayer.java */
/* loaded from: classes.dex */
class g extends com.duoduo.media.b {
    private static final String o = "DuoduoAudioPlayer";
    private static final int p = 4096;

    /* renamed from: h  reason: collision with root package name */
    private f f4035h;

    /* renamed from: e  reason: collision with root package name */
    private final Object f4032e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private AudioTrack f4033f = null;

    /* renamed from: g  reason: collision with root package name */
    private final Object f4034g = new Object();

    /* renamed from: i  reason: collision with root package name */
    private short[] f4036i = null;

    /* renamed from: j  reason: collision with root package name */
    private int f4037j = 0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4038k = false;
    private boolean l = false;
    private b m = null;
    private c n = null;

    /* compiled from: DuoDuoPlayer.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        /* renamed from: ًًًًٌٍٍَِِِْْْٜٖٜٖٕٜٕٙ٘ٗٝ٘٘ٓٙٛٓٓٚٛ٘ٚٝٓٚٝ  reason: not valid java name and contains not printable characters */
        private static String m2949(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23406));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22657));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9903));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍٍٍََُُِّّّْٟٖٟٟٟٕٖٖٜٖٟٝٙٚٙٝ٘ٗٛ٘ٚٞٝ٘  reason: not valid java name and contains not printable characters */
        private static int m2950(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1418648693;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DuoDuoPlayer.java */
    /* loaded from: classes.dex */
    public class c extends Thread {
        private c() {
        }

        /* renamed from: ًًًٌٌٌَََُِِّْْٖٟٕٟٖٖٟٜٕٔٙٚ٘٘ٗٚٞٚٓٗٛٙٚٗٙ  reason: not valid java name and contains not printable characters */
        private static String m2953(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 63920));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58191));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2543));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ََُِِِِّْْْْْٜٟٟٟٕٜٓٔٗٗٛٔٞٓٔٙٝٙٗٝٝٗٓٞٞٝٗ  reason: not valid java name and contains not printable characters */
        private static int m2954(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2108074372);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!g.this.f4038k && !g.this.n()) {
                while (g.this.f()) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e2) {
                        com.duoduo.util.v0.a.a(e2);
                        return;
                    }
                }
                g.this.r();
                try {
                    Thread.sleep(20L);
                } catch (Exception unused) {
                    return;
                }
            }
        }

        /* synthetic */ c(g gVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int p() {
        int i2;
        int i3;
        while (true) {
            i2 = 0;
            if (this.f4037j <= 0) {
                break;
            }
            try {
                wait(10L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
                return 0;
            }
        }
        synchronized (this.f4034g) {
            this.f4037j = this.f4035h.a(this.f4036i);
            if (this.f4037j == 0) {
                this.l = this.f4035h.b();
                i3 = 0;
            } else {
                i3 = this.f4035h.e();
            }
        }
        if (this.f4037j > 0 && i3 > 0) {
            i2 = this.f4037j / i3;
        }
        notifyAll();
        return i2;
    }

    private void q() {
        this.f4038k = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r() {
        int write;
        while (this.f4037j == 0 && !this.l) {
            try {
                wait(10L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (this.f4037j > 0) {
            synchronized (this.f4032e) {
                write = this.f4033f.write(this.f4036i, 0, this.f4037j);
            }
            if (write == -3 || write == -2) {
                a(0, 0);
                return;
            }
            this.f4037j = 0;
        }
        notifyAll();
    }

    /* renamed from: ًٌٌٌٍٍَََّّْٜٜٜٕٖٜٜٜٟٖ٘ٓ٘ٗٗٞٙٙٗٗٚٛٞٔ٘ٞٛٙ  reason: not valid java name and contains not printable characters */
    private static String m2947(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43448));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41443));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30613));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٍٍَُِّْْٕٖٟٟٟٕٖٟٕٕٕٗٚٗٚ٘ٔٗٝٚٞٚٞ٘  reason: not valid java name and contains not printable characters */
    private static int m2948(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1499751558);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.media.b
    public boolean j() {
        com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧞ꆖ矻ﾜꦂꇃ知ﾞ꧍ꆐ矰").intern());
        if (!g()) {
            return true;
        }
        a(j.PAUSED);
        synchronized (this.f4032e) {
            if (this.f4033f != null) {
                try {
                    this.f4033f.pause();
                } catch (IllegalStateException e2) {
                    com.duoduo.util.v0.a.a((Exception) e2);
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public void k() {
        com.duoduo.util.v0.a.d(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧞ꆖ矻ﾜꦂꇃ矧ﾚ꧔ꆆ矴ﾌ\ua9dd").intern());
        l();
        this.f4002c = null;
    }

    @Override // com.duoduo.media.b
    protected void l() {
        com.duoduo.util.v0.a.d(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧞ꆖ矻ﾜꦂꇃ矧ﾚ꧋ꆆ矡").intern());
        q();
        b bVar = this.m;
        if (bVar != null && bVar.isAlive()) {
            try {
                this.m.interrupt();
                this.m.join();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.m = null;
        }
        c cVar = this.n;
        if (cVar != null && cVar.isAlive()) {
            try {
                this.n.interrupt();
                this.n.join();
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            this.n = null;
        }
        synchronized (this.f4034g) {
            if (this.f4035h != null) {
                this.f4035h.a();
            }
            this.f4037j = 0;
            this.l = false;
            this.f4035h = null;
        }
        synchronized (this.f4032e) {
            if (this.f4033f != null) {
                try {
                    this.f4033f.stop();
                } catch (IllegalStateException e4) {
                    e4.printStackTrace();
                }
                this.f4033f.release();
                this.f4033f = null;
            }
        }
        a(j.STOPPED);
        com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧔ꆆ矴ﾉ\ua9ddꇃ矧ﾚ꧋ꆆ矡\uffd1").intern());
    }

    @Override // com.duoduo.media.b
    public boolean m() {
        com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧞ꆖ矻ﾜꦂꇃ矧ﾚ꧋ꆖ矸ﾚ").intern());
        if (!f()) {
            com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧖ꆌ矡\uffdf꧈ꆂ矠ﾌ\ua9ddꆇ").intern());
            return false;
        }
        synchronized (this.f4032e) {
            if (this.f4033f != null) {
                try {
                    this.f4033f.play();
                } catch (IllegalStateException e2) {
                    com.duoduo.util.v0.a.a((Exception) e2);
                    return false;
                }
            }
        }
        a(j.PLAYING);
        return true;
    }

    public boolean n() {
        return c() == j.TRACK_END || c() == j.STOPPED || c() == j.COMPLETED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DuoDuoPlayer.java */
    /* loaded from: classes.dex */
    public class b extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4039a;

        private b() {
            this.f4039a = false;
        }

        /* renamed from: ًًًًٌٌٍَُُِّّْْٖٕٖٜٕٟٟٕٟٖٜٟٜٕٜٞٛٓٚٗٞٙٞ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m2951(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61249));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12904));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59839));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٌٍََََُُُُِِِِٟٕٖٟٛٙٗٝٔٙٚٛٗٔٗٗٓٚٔ  reason: not valid java name and contains not printable characters */
        private static int m2952(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1869717141;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            String intern = m2951("\uef05㈝\ue9d0ﾛ\uef34㈇\ue9feﾊ\uef25㈁\ue9d0ﾯ\uef2d㈉\ue9c6ﾚ\uef33").intern();
            com.duoduo.util.v0.a.a(intern, m2951("\uef2c㈸\ue9d3ﾞ\uef38㈧\ue9c9ﾚ\uef33㉈\ue982\uffdf").intern() + g.this.f4038k);
            while (true) {
                if (g.this.f4038k) {
                    break;
                } else if (this.f4039a) {
                    com.duoduo.util.v0.a.a(intern, m2951("\uef27㈁\ue9d1ﾖ\uef32㈀\ue99fﾛ\uef24㈋\ue9d0ﾛ\uef28㈆\ue9d8\uffde").intern());
                    g.this.a(j.TRACK_END);
                    break;
                } else if (g.this.n()) {
                    break;
                } else {
                    if (g.this.p() == 0) {
                        this.f4039a = g.this.o();
                    }
                    try {
                        Thread.sleep(30L);
                    } catch (Exception unused) {
                    }
                }
            }
            com.duoduo.util.v0.a.c(intern, m2951("\uef25㈍\ue9dcﾐ\uef25㈍\ue9cd\uffdf\uef28㈛\ue99fﾌ\uef35㈇\ue9cfﾏ\uef28㈆\ue9d8\uffd1\uef6f㉆").intern());
        }

        /* synthetic */ b(g gVar, a aVar) {
            this();
        }
    }

    @Override // com.duoduo.media.b
    public boolean a(String str, String str2) {
        boolean z;
        l();
        this.f4038k = false;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        f fVar = this.f4035h;
        if (fVar != null) {
            String[] f2 = fVar.f();
            int length = f2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                } else if (f2[i2].equalsIgnoreCase(str2)) {
                    com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧍ꆐ矰ﾼ꧍ꆑ矧ﾚ꧖ꆗ矑ﾚ\ua9dbꆌ矱ﾚ꧊ꇃ瞨\uffdf꧌ꆑ矠ﾚꦙ").intern());
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                this.f4035h = null;
            }
        }
        if (this.f4035h == null) {
            if (str2.equalsIgnoreCase(m2947("꧙ꆂ矶").intern()) || str2.equalsIgnoreCase(m2947("꧕ꇗ矴").intern())) {
                this.f4035h = new NativeAACDecoder();
            } else if (str2.equalsIgnoreCase(m2947("꧕ꆓ瞦").intern())) {
                this.f4035h = new NativeMP3Decoder();
            } else {
                a(0, 2);
                return false;
            }
        }
        a(j.PREPARING);
        com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧈ꆏ矴ﾆꦔꇃ矻ﾐꧏꇃ矹ﾐ꧙ꆇ瞵ﾙ꧑ꆏ矰\uffd1").intern());
        synchronized (this.f4034g) {
            if (!(this.f4035h == null || this.f4035h.a(str) == -1)) {
                int e2 = this.f4035h.e();
                int c2 = this.f4035h.c();
                int h2 = this.f4035h.h();
                int duration = this.f4035h.getDuration();
                int d2 = this.f4035h.d();
                if (!(e2 == 0 || c2 == 0 || h2 == 0 || duration == 0 || d2 == 0)) {
                    com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("꧈ꆏ矴ﾆꦔꇃ石ﾖ꧖ꆊ矦ﾗꦘꆏ矺ﾞ\ua9dcꆊ矻ﾘꦘꆅ矼ﾓ\ua9ddꇍ").intern());
                    com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("\ua9fbꆋ矴ﾑ꧖ꆆ矹ﾱ꧍ꆎ瞯\uffdf").intern() + e2 + m2947("ꦘꇃ矆ﾞ꧕ꆓ矹ﾚ\ua9eaꆂ矡ﾚꦂꇃ").intern() + c2 + m2947("ꦘꇃ矗ﾖ꧌ꆑ矴ﾋ\ua9ddꇙ瞵").intern() + h2 + m2947("ꦘꇃ矑ﾊ꧊ꆂ矡ﾖ꧗ꆍ瞯\uffdf").intern() + duration + m2947("ꦘꆰ矴ﾒ꧈ꆏ矰ﾯ\ua9ddꆑ矓ﾞ꧕ꆆ瞯\uffdf").intern() + d2);
                    int i3 = e2 <= 1 ? 16 : 12;
                    int minBufferSize = AudioTrack.getMinBufferSize(c2, i3, 2) << 1;
                    if (minBufferSize == -2 || minBufferSize == -1) {
                        a(0, 5);
                        a(j.STOPPED);
                        return false;
                    }
                    try {
                        this.f4033f = new AudioTrack(3, c2, i3, 2, minBufferSize, 1);
                        int i4 = (((minBufferSize >> 1) + 4096) - 1) & (-4096);
                        short[] sArr = this.f4036i;
                        if (sArr == null || sArr.length != i4) {
                            this.f4036i = null;
                            this.f4036i = new short[i4];
                        }
                        a(j.PREPARED);
                        synchronized (this.f4032e) {
                            try {
                                if (this.f4033f == null) {
                                    a(j.STOPPED);
                                    return false;
                                }
                                this.f4033f.play();
                                a(j.PLAYING);
                                o0.d(m2947("\ua9e8ꆏ矴ﾆꦊ").intern(), m2947("\ua9ebꆖ矶ﾜ\ua9ddꆐ矦").intern());
                                this.m = new b(this, null);
                                this.m.setName(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矑ﾚ\ua9dbꆌ矱ﾚ\ua9ecꆋ矧ﾚ꧙ꆇ").intern());
                                this.n = new c(this, null);
                                this.n.setName(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矅ﾓ꧙ꆚ矁ﾗ꧊ꆆ矴ﾛ").intern());
                                this.m.start();
                                this.n.start();
                                return true;
                            } catch (Exception e3) {
                                com.duoduo.util.v0.a.a(m2947("\ua9fcꆖ矺ﾛ꧍ꆌ矔ﾊ\ua9dcꆊ矺ﾯ꧔ꆂ矬ﾚ꧊").intern(), m2947("\ua9f9ꆖ矱ﾖ꧗ꆷ矧ﾞ\ua9dbꆈ瞻ﾏ꧔ꆂ矬\uffdf\ua9fdꆑ矧ﾐ꧊ꇂ瞵\ufff5\ua9daꆖ石ﾙ\ua9ddꆑ矆ﾖ꧂ꆆ瞵ￂꦘ").intern() + i4 + m2947("ꦲꆓ矴ﾋ꧐ꇃ瞨\uffdf").intern() + str);
                                e3.printStackTrace();
                                a(j.STOPPED);
                                return false;
                            }
                        }
                    } catch (Exception e4) {
                        com.duoduo.util.v0.a.a(e4);
                        a(0, 6);
                        a(j.STOPPED);
                        return false;
                    }
                }
                a(j.STOPPED);
                return false;
            }
            a(0, 4);
            a(j.STOPPED);
            return false;
        }
    }

    @Override // com.duoduo.media.b
    public int b() {
        f fVar = this.f4035h;
        if (fVar == null) {
            return 0;
        }
        return fVar.getDuration() * 1000;
    }

    @Override // com.duoduo.media.b
    public int d() {
        f fVar = this.f4035h;
        if (fVar == null) {
            return 0;
        }
        return fVar.getCurrentPosition();
    }

    @Override // com.duoduo.media.b
    public void b(int i2) {
        synchronized (this.f4034g) {
            if (this.f4035h != null) {
                this.f4035h.seekTo(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public int a() {
        AudioTrack audioTrack = this.f4033f;
        if (audioTrack == null) {
            return 0;
        }
        return audioTrack.getAudioSessionId();
    }

    @Override // com.duoduo.media.b
    public void a(int i2) {
        if (i2 == 0 && this.f4035h != null) {
            i2 = d();
        }
        b(i2);
        m();
    }
}
