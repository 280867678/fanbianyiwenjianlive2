package com.duoduo.media;

import android.media.MediaPlayer;
import com.duoduo.dj.App;
import com.duoduo.media.b;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DDMediaPlayer.java */
/* loaded from: classes.dex */
class d extends com.duoduo.media.b {
    private static final String p = "KwMediaPlayer";

    /* renamed from: f  reason: collision with root package name */
    private MediaPlayer f4010f;

    /* renamed from: g  reason: collision with root package name */
    private String f4011g;

    /* renamed from: h  reason: collision with root package name */
    private int f4012h;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4009e = false;

    /* renamed from: i  reason: collision with root package name */
    private int f4013i = 0;

    /* renamed from: j  reason: collision with root package name */
    private MediaPlayer.OnErrorListener f4014j = new a();

    /* renamed from: k  reason: collision with root package name */
    private MediaPlayer.OnSeekCompleteListener f4015k = new b();
    private MediaPlayer.OnCompletionListener l = new c();
    private MediaPlayer.OnPreparedListener m = new C0086d();
    private MediaPlayer.OnPreparedListener n = new e();
    private MediaPlayer.OnInfoListener o = new f();

    /* compiled from: DDMediaPlayer.java */
    /* loaded from: classes.dex */
    class a implements MediaPlayer.OnErrorListener {
        a() {
        }

        /* renamed from: ًًٌٍٍٍٍَََُِِّّّٖٖٖٜٕٜٜٟٕٕٖٕٙٛٝٔٙٛٛٓٔٚٝٚ  reason: not valid java name and contains not printable characters */
        private static int m2923(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 532326903;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍٍَُُِّْٜٕٖٜٖ٘ٔٚٔٔ٘ٛٓٚٚٙ٘ٝٓٝٓٞٛٔ٘ٔٗ  reason: not valid java name and contains not printable characters */
        private static String m2924(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4430));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13575));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29980));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            com.duoduo.util.v0.a.d(m2924("ᄅ㕰畑ﾚᄪ㕮畽ﾯᄢ㕦略ﾚᄼ").intern(), m2924("ᄡ㕩留ﾍᄼ㕨畮ￓᅮ㕰畴ﾞᄺ㔽").intern() + i2 + m2924("ᅮ㕢畤ﾋᄼ㕦甦").intern() + i3);
            if ((i2 == -38 && i3 == 0) || i2 == 100 || i2 == Integer.MIN_VALUE || i2 == 44) {
                return true;
            }
            if (i2 == 1 && i3 == -1004) {
                return false;
            }
            return d.this.a(i2, i3);
        }
    }

    /* compiled from: DDMediaPlayer.java */
    /* loaded from: classes.dex */
    class b implements MediaPlayer.OnSeekCompleteListener {
        b() {
        }

        /* renamed from: ًًًًًًٌٌٍَُِّْْٖٖٜٜٕٕٜٙٞٞٚٚٛٛٓٗ٘ٝٚٙٓٝٞٝٗ  reason: not valid java name and contains not printable characters */
        private static int m2925(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 205084502;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍََُُِِّٖٕٟٟٜٟٕٓٗٗٓٙٓٔٗٞٓٔٛٞٝٙٗٝٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m2926(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43114));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48031));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27282));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                com.duoduo.util.v0.a.c(m2926("ꠡ믨櫟ﾚꠎ믶櫳ﾯ꠆믾櫫ﾚꠘ").intern(), m2926("ꠋ믹櫦ﾚꠘ뮿櫡ﾚꠏ믴").intern());
                d.this.f4010f.start();
                d.this.b(j.PLAYING);
            } catch (IllegalStateException e2) {
                d.this.a(e2);
            } catch (Exception e3) {
                d.this.a(e3);
            }
        }
    }

    /* compiled from: DDMediaPlayer.java */
    /* loaded from: classes.dex */
    class c implements MediaPlayer.OnCompletionListener {
        c() {
        }

        /* renamed from: ًًٌٌٌٌٌٍٍََُّْْْْْْٟٟٜٕٖٜٖٕٟٛٗٞٓ٘ٞ٘ٚ٘ٛ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m2927(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1542280623);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍَََِِِِّّّّْٜٟٕٕٜٕٜٕٞٔٙٙٚٗٙٗٚٙٞٔٞٚٗٚٗ  reason: not valid java name and contains not printable characters */
        private static String m2928(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25303));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2184));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 714));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            d.this.b(j.TRACK_END);
        }
    }

    /* compiled from: DDMediaPlayer.java */
    /* renamed from: com.duoduo.media.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0086d implements MediaPlayer.OnPreparedListener {
        C0086d() {
        }

        /* renamed from: ًٌٌٌٍٍٍَََُُُِِِّْْْٕٜٖٜٖٟٗٚٞٗٗ٘ٙٚٙٛٝٙٓٙ  reason: not valid java name and contains not printable characters */
        private static String m2929(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22590));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30454));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26303));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍٍٍََُِِْٕٕٕٖٖٟٗ٘ٔٝٓ٘ٚٞٔٚٗٔٞ٘ٚٚٔٗٝٔ  reason: not valid java name and contains not printable characters */
        private static int m2930(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 401693729;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            String intern = m2929("塵皁曲ﾚ塚皟曞ﾯ塒皗曆ﾚ塌").intern();
            com.duoduo.util.v0.a.b(intern, m2929("塟皐曋ﾚ塌盖曏ﾍ塛皆曞ﾍ塛").intern());
            d.this.b(j.PREPARED);
            d.this.f4009e = true;
            try {
                int b2 = d.this.b();
                if (d.this.f4012h <= 0 || (b2 != 0 && d.this.f4012h >= b2)) {
                    d.this.f4010f.start();
                    d.this.b(j.PLAYING);
                } else {
                    d.this.f4010f.seekTo(d.this.f4012h);
                }
                o0.d(m2929("塮皚曞ﾆ堌").intern(), m2929("塭皃曜ﾜ塛皅曌").intern());
            } catch (Exception e2) {
                com.duoduo.util.v0.a.b(intern, m2929("塟皐曋ﾚ塌盖曏ﾍ塛皆曞ﾍ塛盖曚ﾍ塌皙曍").intern());
                d.this.a(e2);
            }
        }
    }

    /* compiled from: DDMediaPlayer.java */
    /* loaded from: classes.dex */
    class e implements MediaPlayer.OnPreparedListener {
        e() {
        }

        /* renamed from: ًًٌٌٌٌٍٍَُِّْْْْٜٕٟٖٕٜ٘٘ٛٞٓٓٔٓٚٔٛ٘ٚٚٛٓٞٚ  reason: not valid java name and contains not printable characters */
        private static String m2931(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21894));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53543));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47909));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍََِْْٜٟٜٜٟٖٕٖٖٜٟٚٞ٘ٝٞٙٚ٘ٗٝٝٝٙٔٞٞٗٔٙ٘  reason: not valid java name and contains not printable characters */
        private static int m2932(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1902278581;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            d.this.f4009e = true;
            try {
                int b2 = d.this.b();
                if (d.this.f4013i <= 0 || (b2 != 0 && d.this.f4013i >= b2)) {
                    d.this.f4010f.start();
                    d.this.b(j.PLAYING);
                    return;
                }
                com.duoduo.util.v0.a.c(m2931("嗍텐뭨ﾚ嗢텎뭄ﾯ嗪텆뭜ﾚ嗴").intern(), m2931("嗤텂뭃ﾐ嗴텂묅ﾌ嗣텂뭎").intern());
                d.this.f4010f.seekTo(d.this.f4013i);
            } catch (Exception e2) {
                d.this.a(e2);
            }
        }
    }

    /* compiled from: DDMediaPlayer.java */
    /* loaded from: classes.dex */
    class f implements MediaPlayer.OnInfoListener {
        f() {
        }

        /* renamed from: ًًٌٌٌٍٍُِّّّْٟٖٜٖٕٜٜٟ٘ٔٝ٘٘ٚٙٚٝٓ٘ٗٛٗٔٚ٘٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m2933(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13175));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30167));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50553));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍَََُُُِِّْْْٜٖٕٜٖٖٚٙٓٓٝٚٚٛٗٚٝٝٔٗٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2934(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1274163524);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            String intern = m2933("㌼疠씴ﾚ㌓疾씘ﾯ㌛疶씀ﾚ㌅").intern();
            if (i2 == 1) {
                com.duoduo.util.v0.a.c(intern, m2933("㌺疒씽ﾶ㌶疈씰ﾱ㌱疘씦ﾪ㌹疜씷ﾰ㌠疙앙ﾚ㌏疣씘ﾍ㍗疾씊\uffdf㍍").intern() + i3);
                return false;
            } else if (i2 != 700) {
                switch (i2) {
                    case 800:
                        com.duoduo.util.v0.a.c(intern, m2933("㌺疒씽ﾶ㌶疈씰ﾱ㌱疘씦ﾽ㌶疓씦ﾶ㌹疃씼ﾭ㌻疒씸ﾩ㌾疙씾\uffdf㌒疯씍ﾞ㌅痷씐ﾌ㍗痭").intern() + i3);
                        return false;
                    case 801:
                        com.duoduo.util.v0.a.c(intern, m2933("㌺疒씽ﾶ㌶疈씰ﾱ㌱疘씦ﾱ㌸疃씦ﾬ㌲疒씲ﾾ㌵疛씼\uffdf㌒疯씍ﾞ㌅痷씐ﾌ㍗痭").intern() + i3);
                        return true;
                    case 802:
                        com.duoduo.util.v0.a.c(intern, m2933("㌺疒씽ﾶ㌶疈씰ﾱ㌱疘씦ﾲ㌲疃씸ﾻ㌶疃씸ﾠ㌢疇씽ﾾ㌣疒앙ﾚ㌏疣씘ﾍ㍗疾씊\uffdf㍍").intern() + i3);
                        return false;
                    default:
                        return false;
                }
            } else {
                com.duoduo.util.v0.a.c(intern, m2933("㌺疒씽ﾶ㌶疈씰ﾱ㌱疘씦ﾩ㌾疓씼ﾰ㌨疃씫ﾾ㌴疜씦ﾳ㌶疐씾ﾶ㌹疐앙ﾚ㌏疣씘ﾍ㍗疾씊\uffdf㍍").intern() + i3);
                return false;
            }
        }
    }

    /* renamed from: ًًًٌٍََُِِّّْْٖٕٟٕ٘٘ٔ٘٘ٔٓٙٝٙٓٝٓ٘٘ٝٞ٘ٞٝٗٝ  reason: not valid java name and contains not printable characters */
    private static String m2921(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56024));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8575));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22297));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٌََََُِّْْْٖٕٕٟٖٜٜٜٖٖٛ٘ٗٚٞٛٔٝٞٙٔ  reason: not valid java name and contains not printable characters */
    private static int m2922(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1819400878;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.media.b
    public int d() {
        try {
            if (this.f4010f == null || !this.f4009e) {
                return 0;
            }
            return this.f4010f.getCurrentPosition();
        } catch (Exception e2) {
            com.duoduo.util.v0.a.a(m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern(), e2);
            return 0;
        }
    }

    @Override // com.duoduo.media.b
    public boolean j() {
        MediaPlayer mediaPlayer = this.f4010f;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            if (!mediaPlayer.isPlaying()) {
                return true;
            }
            this.f4010f.pause();
            b(j.PAUSED);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public void k() {
        this.f4010f.release();
        this.f4010f = null;
        a(j.STOPPED);
    }

    @Override // com.duoduo.media.b
    protected void l() {
        this.f4010f.reset();
        a(j.STOPPED);
    }

    @Override // com.duoduo.media.b
    public boolean m() {
        MediaPlayer mediaPlayer = this.f4010f;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                return true;
            }
            this.f4010f.start();
            b(j.PLAYING);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public synchronized void n() {
        com.duoduo.util.v0.a.c(m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern(), m2921("\uda99℻坝\uffdf\uda96℺坁ﾫ\udaf8ℯ坐ﾺ\uda9b℺圹ￏ").intern());
        a(0);
    }

    public int o() {
        int b2 = b();
        if (b2 == 0) {
            return 0;
        }
        return (d() * 100) / b2;
    }

    public void p() {
        MediaPlayer mediaPlayer = this.f4010f;
        if (mediaPlayer != null && this.f4009e) {
            try {
                mediaPlayer.stop();
            } catch (IllegalStateException e2) {
                com.duoduo.util.v0.a.b(m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern(), m2921("빵䑁ű瀧뙹䙶Ԅ\ua634觎\ude65").intern() + e2.getMessage());
            }
            b(j.STOPPED);
        }
    }

    @Override // com.duoduo.media.b
    public void b(int i2) {
        MediaPlayer mediaPlayer = this.f4010f;
        if (mediaPlayer != null && this.f4009e) {
            try {
                mediaPlayer.seekTo(i2);
            } catch (IllegalStateException e2) {
                com.duoduo.util.v0.a.b(m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern(), m2921("빵䑁ű瀧뙹䙶Ԅ\ua634觎\ude65").intern() + e2.getMessage());
            }
        }
    }

    @Override // com.duoduo.media.b
    public boolean a(String str, String str2) {
        return a(str, str2, 0);
    }

    public synchronized boolean a(String str, String str2, int i2) {
        if (str == null) {
            return false;
        }
        l();
        try {
            Thread.sleep(100L);
        } catch (Exception unused) {
        }
        String intern = m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern();
        com.duoduo.util.v0.a.b(intern, m2921("\udabe№坵ﾚ\udaa8℞坭ﾗ\udae2").intern() + str);
        this.f4011g = str;
        this.f4012h = i2;
        try {
            this.f4010f = a(this.m);
            if (this.f4010f == null) {
                a(new Exception(k0.b(m2922(-777932870))));
                return false;
            }
            this.f4010f.setDataSource(str);
            String intern2 = m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern();
            com.duoduo.util.v0.a.c(intern2, m2921("\udaabℚ坭\uffdf\udaa8℞坭ﾗ\udae2").intern() + str);
            this.f4010f.prepareAsync();
            return true;
        } catch (IllegalArgumentException e2) {
            a(e2);
            return false;
        } catch (Exception e3) {
            a(e3);
            return false;
        }
    }

    @Override // com.duoduo.media.b
    public int b() {
        try {
            if (this.f4010f == null || !this.f4009e) {
                return 0;
            }
            return this.f4010f.getDuration();
        } catch (Exception e2) {
            com.duoduo.util.v0.a.a(m2921("\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa").intern(), e2);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(j jVar) {
        b.AbstractC0085b bVar = this.f4002c;
        if (bVar != null) {
            bVar.a(jVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad, TRY_LEAVE, TryCatch #6 {IllegalStateException -> 0x00a2, Exception -> 0x0098, blocks: (B:8:0x0030, B:10:0x0034, B:11:0x003d, B:12:0x003f, B:14:0x004e, B:17:0x0063), top: B:33:0x0030, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063 A[Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IllegalStateException -> 0x00a2, Exception -> 0x0098, blocks: (B:8:0x0030, B:10:0x0034, B:11:0x003d, B:12:0x003f, B:14:0x004e, B:17:0x0063), top: B:33:0x0030, outer: #5 }] */
    @Override // com.duoduo.media.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa"
            java.lang.String r0 = m2921(r0)     // Catch: all -> 0x00ad
            java.lang.String r0 = r0.intern()     // Catch: all -> 0x00ad
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00ad
            r1.<init>()     // Catch: all -> 0x00ad
            java.lang.String r2 = "\uda99℻坝\uffdf\uda96℺坁ﾫ\udaf8ℯ坐ﾺ\uda9b℺圹ￅ\udae2"
            java.lang.String r2 = m2921(r2)     // Catch: all -> 0x00ad
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00ad
            r1.append(r2)     // Catch: all -> 0x00ad
            r1.append(r4)     // Catch: all -> 0x00ad
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x00ad
            com.duoduo.util.v0.a.b(r0, r1)     // Catch: all -> 0x00ad
            r0 = 10
            java.lang.Thread.sleep(r0)     // Catch: Exception -> 0x002d, all -> 0x00ad
            goto L_0x002e
        L_0x002d:
        L_0x002e:
            if (r4 != 0) goto L_0x003d
            android.media.MediaPlayer r0 = r3.f4010f     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            if (r0 == 0) goto L_0x003d
            android.media.MediaPlayer r4 = r3.f4010f     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            int r4 = r4.getCurrentPosition()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r3.f4013i = r4     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            goto L_0x003f
        L_0x003d:
            r3.f4013i = r4     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
        L_0x003f:
            r3.k()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            android.media.MediaPlayer$OnPreparedListener r4 = r3.n     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            android.media.MediaPlayer r4 = r3.a(r4)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r3.f4010f = r4     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            android.media.MediaPlayer r4 = r3.f4010f     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            if (r4 != 0) goto L_0x0063
            java.lang.Exception r4 = new java.lang.Exception     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r0 = -777932870(0xffffffffd1a1afba, float:-8.6804742E10)
            int r0 = m2922(r0)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r0 = com.duoduo.util.k0.b(r0)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r4.<init>(r0)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r3.a(r4)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            monitor-exit(r3)
            return
        L_0x0063:
            android.media.MediaPlayer r4 = r3.f4010f     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r0 = r3.f4011g     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r4.setDataSource(r0)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r4 = "\uda93℈坔ﾚ\udabc№坸ﾯ\udab4℞坠ﾚ\udaaa"
            java.lang.String r4 = m2921(r4)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r4 = r4.intern()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r0.<init>()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r1 = "\udab9ℛ坽ﾱ\udabdℇ坭ﾯ\udab1ℚ坺ﾚ\udaf8ℌ坼ﾋ\udaf8ℏ坸ﾋ\udab0ⅅ"
            java.lang.String r1 = m2921(r1)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r1 = r1.intern()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r0.append(r1)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r1 = r3.f4011g     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r0.append(r1)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            com.duoduo.util.v0.a.c(r4, r0)     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            android.media.MediaPlayer r4 = r3.f4010f     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            r4.prepareAsync()     // Catch: Exception -> 0x0098, IOException -> 0x009d, IllegalStateException -> 0x00a2, IllegalArgumentException -> 0x00a7, all -> 0x00ad
            goto L_0x00ab
        L_0x0098:
            r4 = move-exception
            r3.a(r4)     // Catch: all -> 0x00ad
            goto L_0x00ab
        L_0x009d:
            r4 = move-exception
            r3.a(r4)     // Catch: all -> 0x00ad
            goto L_0x00ab
        L_0x00a2:
            r4 = move-exception
            r3.a(r4)     // Catch: all -> 0x00ad
            goto L_0x00ab
        L_0x00a7:
            r4 = move-exception
            r3.a(r4)     // Catch: all -> 0x00ad
        L_0x00ab:
            monitor-exit(r3)
            return
        L_0x00ad:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.media.d.a(int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public int a() {
        MediaPlayer mediaPlayer = this.f4010f;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getAudioSessionId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context, com.duoduo.dj.App] */
    private MediaPlayer a(MediaPlayer.OnPreparedListener onPreparedListener) {
        try {
            this.f4009e = false;
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setOnCompletionListener(this.l);
            mediaPlayer.setOnPreparedListener(onPreparedListener);
            mediaPlayer.setOnSeekCompleteListener(this.f4015k);
            mediaPlayer.setOnErrorListener(this.f4014j);
            mediaPlayer.setOnInfoListener(this.o);
            mediaPlayer.setWakeMode(App.d(), 1);
            return mediaPlayer;
        } catch (Exception e2) {
            a(e2);
            return null;
        }
    }
}
