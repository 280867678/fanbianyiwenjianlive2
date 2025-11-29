package com.bytedance.sdk.openadsdk.core.video.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* compiled from: AndroidMediaPlayer.java */
/* loaded from: classes.dex */
public class b extends com.bytedance.sdk.openadsdk.core.video.b.a {

    /* renamed from: a  reason: collision with root package name */
    private final MediaPlayer f2447a;

    /* renamed from: b  reason: collision with root package name */
    private final a f2448b;

    /* renamed from: c  reason: collision with root package name */
    private MediaDataSource f2449c;

    /* renamed from: d  reason: collision with root package name */
    private Surface f2450d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f2451e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private boolean f2452f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidMediaPlayer.java */
    /* loaded from: classes.dex */
    public class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<b> f2454b;

        public a(b bVar) {
            this.f2454b = new WeakReference<>(bVar);
        }

        /* renamed from: ًًًٌٌٌٌٍٍََََِِِِِّْْْٕٖٜٜٖٕٟٙٙٝٙٛٝٛٞٔٔ٘  reason: not valid java name and contains not printable characters */
        private static int m1561(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1617005875);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍَُُِِّّّْٜٖٖٜٕٜٜٕٜٙ٘٘٘ٗٞٛٗٝٗٙٙٚٛٚ٘  reason: not valid java name and contains not printable characters */
        private static String m1562(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42295));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58081));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43555));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
            try {
                if (this.f2454b.get() != null) {
                    b.this.a(i2);
                }
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾽꕂ\ue287ꩅﾚꕅ\ue288ꩍﾘꕢ\ue291ꩇﾞꕃ\ue284ꨃﾚꕅ\ue293ꩌﾍꔍ\ue2c1").intern(), th);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                if (this.f2454b.get() != null) {
                    b.this.c();
                }
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾼꕘ\ue28c꩓ﾓꕒ\ue295ꩊﾐꕙ\ue2c1ꩆﾍꕅ\ue28e꩑ￅꔗ").intern(), th);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                if (this.f2454b.get() != null) {
                    return b.this.a(i2, i3);
                }
                return false;
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾺꕅ\ue293ꩌﾍꔗ\ue284꩑ﾍꕘ\ue293ꨙ\uffdf").intern(), th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                if (this.f2454b.get() != null) {
                    return b.this.b(i2, i3);
                }
                return false;
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾶꕙ\ue287ꩌ\uffdfꕒ\ue293꩑ﾐꕅ\ue2dbꨃ").intern(), th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                if (this.f2454b.get() != null) {
                    b.this.b();
                }
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾯꕅ\ue284꩓ﾞꕅ\ue284ꩇ\uffdfꕒ\ue293꩑ﾐꕅ\ue2dbꨃ").intern(), th);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                if (this.f2454b.get() != null) {
                    b.this.d();
                }
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾬꕒ\ue284ꩈﾼꕘ\ue28c꩓ﾓꕒ\ue295ꩆ\uffdfꕒ\ue293꩑ﾐꕅ\ue2dbꨃ").intern(), th);
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                if (this.f2454b.get() != null) {
                    b.this.a(i2, i3, 1, 1);
                }
            } catch (Throwable th) {
                s.c(m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293").intern(), m1562("ꕶ\ue28fꩇﾍꕘ\ue288ꩇﾲꕒ\ue285ꩊﾞꕧ\ue28dꩂﾆꕒ\ue293ꩯﾖꕄ\ue295ꩆﾑꕒ\ue293ꩫﾐꕛ\ue285ꩆﾍꔙ\ue28eꩍﾩꕞ\ue285ꩆﾐꕤ\ue288꩙ﾚꕴ\ue289ꩂﾑꕐ\ue284ꩇ\uffdfꕒ\ue293꩑ﾐꕅ\ue2dbꨃ").intern(), th);
            }
        }
    }

    public b() {
        synchronized (this.f2451e) {
            this.f2447a = new MediaPlayer();
        }
        a(this.f2447a);
        try {
            this.f2447a.setAudioStreamType(3);
        } catch (Throwable th) {
            s.c(m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern(), m1559("컬秺끧ﾾ컪移끺ﾐ컌秫끡ﾚ컾秲끇ﾆ컯秺뀳ﾚ컭秭끼ﾍ캥禿").intern(), th);
        }
        this.f2448b = new a(this);
        n();
    }

    private void a(MediaPlayer mediaPlayer) {
        String intern = m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19 && i2 < 28) {
            try {
                Class<?> cls = Class.forName(m1559("컾秱끷ﾍ컰秶끷\uffd1컲秺끷ﾖ컾禱끞ﾚ컻秶끲ﾫ컶秲끶ﾯ컭称끥ﾖ컻秺끡").intern());
                Class<?> cls2 = Class.forName(m1559("컾秱끷ﾍ컰秶끷\uffd1컲秺끷ﾖ컾禱끀ﾊ컽秫끺ﾋ컳秺끐ﾐ컱秫끡ﾐ컳秳끶ﾍ").intern());
                Class<?> cls3 = Class.forName(m1559("컾秱끷ﾍ컰秶끷\uffd1컲秺끷ﾖ컾禱끀ﾊ컽秫끺ﾋ컳秺끐ﾐ컱秫끡ﾐ컳秳끶ﾍ캻秞끽ﾜ컷称끡").intern());
                Object newInstance = cls2.getConstructor(Context.class, cls, Class.forName(m1559("컾秱끷ﾍ컰秶끷\uffd1컲秺끷ﾖ컾禱끀ﾊ컽秫끺ﾋ컳秺끐ﾐ컱秫끡ﾐ컳秳끶ﾍ캻秓끺ﾌ컫秺끽ﾚ컭").intern())).newInstance(n.a(), null, null);
                Field declaredField = cls2.getDeclaredField(m1559("컲秗끲ﾑ컻秳끶ﾍ").intern());
                declaredField.setAccessible(true);
                declaredField.set(newInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod(m1559("컬秺끧ﾬ컪秽끧ﾖ컫秳끶ﾾ컱秼끻ﾐ컭").intern(), cls2, cls3).invoke(mediaPlayer, newInstance, null);
            } catch (Throwable th) {
                s.c(intern, m1559("컬秺끧ﾬ컪秽끧ﾖ컫秳끶ﾼ컰秱끧ﾍ컰秳끿ﾚ컭禿끶ﾍ컭称끡ￅ캿").intern(), th);
            }
        }
    }

    private void m() {
        MediaDataSource mediaDataSource = this.f2449c;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (Throwable th) {
                s.c(m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern(), m1559("컭秺끿ﾚ컾秬끶ﾲ컺移끺ﾞ컛秾끧ﾞ컌称끦ﾍ컼秺뀳ﾚ컭秭끼ﾍ캥禿").intern(), th);
            }
            this.f2449c = null;
        }
    }

    private void n() {
        this.f2447a.setOnPreparedListener(this.f2448b);
        this.f2447a.setOnBufferingUpdateListener(this.f2448b);
        this.f2447a.setOnCompletionListener(this.f2448b);
        this.f2447a.setOnSeekCompleteListener(this.f2448b);
        this.f2447a.setOnVideoSizeChangedListener(this.f2448b);
        this.f2447a.setOnErrorListener(this.f2448b);
        this.f2447a.setOnInfoListener(this.f2448b);
    }

    private void o() {
        try {
            if (this.f2450d != null) {
                this.f2450d.release();
                this.f2450d = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ًًًٌٌٌٍٍُِِّّْٖٟٖٟٖٕٜٖٞ٘ٚٔٙٚٚٞٚٙٝٔٝٓٝٔٔٙ  reason: not valid java name and contains not printable characters */
    private static String m1559(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52895));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31135));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45075));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌَََُُُِِّّٕٖٕٖٞ٘ٞٗٔٝٚٝٓٗٗٝٗٓٛٙٞٝٚٞٚٔٗٙٔ  reason: not valid java name and contains not printable characters */
    private static int m1560(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1476194919;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void b(boolean z) throws Throwable {
        this.f2447a.setLooping(z);
    }

    public MediaPlayer e() {
        return this.f2447a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void f() throws Throwable {
        this.f2447a.start();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void g() throws Throwable {
        this.f2447a.stop();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void h() throws Throwable {
        this.f2447a.pause();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public long i() {
        try {
            return this.f2447a.getCurrentPosition();
        } catch (Throwable th) {
            s.c(m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern(), m1559("컸秺끧ﾼ컪秭끡ﾚ컱秫끃ﾐ컬秶끧ﾖ컰秱뀳ﾚ컭秭끼ﾍ캥禿").intern(), th);
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public long j() {
        try {
            return this.f2447a.getDuration();
        } catch (Throwable th) {
            s.c(m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern(), m1559("컸秺끧ﾻ컪秭끲ﾋ컶称끽\uffdf컺秭끡ﾐ컭禥뀳").intern(), th);
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void k() throws Throwable {
        this.f2452f = true;
        this.f2447a.release();
        o();
        m();
        a();
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void l() throws Throwable {
        try {
            this.f2447a.reset();
        } catch (Throwable th) {
            s.c(m1559("컞秱끷ﾍ컰秶끷ﾲ컺移끺ﾞ컏秳끲ﾆ컺秭").intern(), m1559("컭秺끠ﾚ컫禿끶ﾍ컭称끡ￅ캿").intern(), th);
        }
        m();
        a();
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.f2451e) {
            if (!this.f2452f) {
                this.f2447a.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    @TargetApi(14)
    public void a(Surface surface) {
        o();
        this.f2450d = surface;
        this.f2447a.setSurface(surface);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(String str) throws Throwable {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase(m1559("컹秶끿ﾚ").intern())) {
            this.f2447a.setDataSource(str);
        } else {
            this.f2447a.setDataSource(parse.getPath());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(FileDescriptor fileDescriptor) throws Throwable {
        this.f2447a.setDataSource(fileDescriptor);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(boolean z) throws Throwable {
        this.f2447a.setScreenOnWhilePlaying(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(long j2) throws Throwable {
        this.f2447a.seekTo((int) j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(float f2, float f3) throws Throwable {
        this.f2447a.setVolume(f2, f3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public void a(Context context, int i2) throws Throwable {
        this.f2447a.setWakeMode(context, i2);
    }
}
