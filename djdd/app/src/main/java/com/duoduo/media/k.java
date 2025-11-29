package com.duoduo.media;

import android.media.MediaPlayer;
import com.duoduo.dj.App;
import com.duoduo.util.o0;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SystemPlayer.java */
/* loaded from: classes.dex */
public class k extends b implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener {

    /* renamed from: h  reason: collision with root package name */
    private static final String f4044h = "SystemPlayer";

    /* renamed from: e  reason: collision with root package name */
    private MediaPlayer f4045e = new MediaPlayer();

    /* renamed from: f  reason: collision with root package name */
    private Exception f4046f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4047g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    public k() {
        this.f4045e.setOnCompletionListener(this);
        this.f4045e.setOnErrorListener(this);
        this.f4045e.setOnSeekCompleteListener(this);
        this.f4045e.setOnPreparedListener(this);
        this.f4045e.setOnErrorListener(this);
        this.f4045e.setOnInfoListener(this);
        this.f4045e.setWakeMode(App.d(), 1);
    }

    /* renamed from: ًٌٌٍٍٍَََِِِّّّْْٕٜٕٖٕٓٙ٘ٛ٘ٚٔٛٗٙٙٚٞٓٞ٘٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m2961(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28634));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49179));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51563));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍََََُُُِِّْٟٕٜٟٕٕٖٜٕٝٗٗٞٔٛٓٔٔٗٞٔٝٙٞٝٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2962(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1718397801;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.media.b
    public void a(int i2) {
    }

    @Override // com.duoduo.media.b
    public synchronized boolean a(String str, String str2) {
        String intern = m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern();
        a.d(intern, m2961("澪쁷줊ﾆ濺").intern() + str);
        l();
        this.f4047g = false;
        try {
            try {
                this.f4045e.setDataSource(str);
                this.f4045e.prepare();
                a(j.PREPARED);
                this.f4045e.start();
                a(j.PLAYING);
            } catch (Exception e2) {
                this.f4046f = e2;
                return false;
            }
        } catch (IOException unused) {
            this.f4045e.setDataSource(new FileInputStream(new File(str)).getFD());
            this.f4045e.prepare();
            a(j.PREPARED);
            this.f4045e.start();
            a(j.PLAYING);
            return true;
        } catch (Exception e3) {
            this.f4046f = e3;
            return false;
        }
        return true;
    }

    @Override // com.duoduo.media.b
    public void b(int i2) {
        try {
            if (this.f4045e != null) {
                try {
                    this.f4045e.seekTo(i2);
                } catch (IllegalStateException e2) {
                    a.a((Exception) e2);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.duoduo.media.b
    public int d() {
        MediaPlayer mediaPlayer = this.f4045e;
        if (mediaPlayer == null) {
            return 0;
        }
        try {
            return mediaPlayer.getCurrentPosition();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.duoduo.media.b
    public boolean g() {
        try {
            if (this.f4045e != null) {
                return this.f4045e.isPlaying();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.duoduo.media.b
    public synchronized boolean j() {
        a.d(m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern(), m2961("澪쁺줞ﾌ澿").intern());
        if (this.f4045e == null) {
            return false;
        }
        if (!g()) {
            return true;
        }
        try {
            this.f4045e.pause();
            a(j.PAUSED);
            return true;
        } catch (IllegalStateException e2) {
            a.a((Exception) e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public void k() {
        this.f4045e.release();
        this.f4045e = null;
        a(j.STOPPED);
    }

    @Override // com.duoduo.media.b
    protected void l() {
        this.f4045e.reset();
        a(j.STOPPED);
    }

    @Override // com.duoduo.media.b
    public synchronized boolean m() {
        a.d(m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern(), m2961("澨쁾줘ﾊ澷쁾").intern());
        if (!f()) {
            return true;
        }
        try {
            this.f4045e.start();
            a(j.PLAYING);
            return true;
        } catch (IllegalStateException e2) {
            a.a((Exception) e2);
            return false;
        }
    }

    protected Exception n() {
        return this.f4046f;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        a(j.TRACK_END);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        a.d(m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern(), m2961("澵쁵줮ﾍ澨쁴줙ￓ濺쁬줃ﾞ澮쀡").intern() + i2 + m2961("濺쁾줓ﾋ澨쁺쥑").intern() + i3);
        if ((i2 == -38 && i3 == 0) || i2 == 100 || i2 == Integer.MIN_VALUE || i2 == 44) {
            return true;
        }
        if (i2 == 1 && i3 == -1004) {
            return false;
        }
        return a(i2, i3);
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
        String intern = m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern();
        if (i2 == 1) {
            a.c(intern, m2961("澗쁞줯ﾶ澛쁄줢ﾱ澜쁔줴ﾪ澔쁐줥ﾰ澍쁕쥋ﾚ澢쁯줊ﾍ濺쁲줘\uffdf濠").intern() + i3);
            return false;
        } else if (i2 != 700) {
            switch (i2) {
                case 800:
                    a.c(intern, m2961("澗쁞줯ﾶ澛쁄줢ﾱ澜쁔줴ﾽ澛쁟줴ﾶ澔쁏줮ﾭ澖쁞줪ﾩ澓쁕줬\uffdf澿쁣줟ﾞ澨쀻줂ﾌ濺쀡").intern() + i3);
                    return false;
                case 801:
                    a.c(intern, m2961("澗쁞줯ﾶ澛쁄줢ﾱ澜쁔줴ﾱ澕쁏줴ﾬ澟쁞줠ﾾ澘쁗줮\uffdf澿쁣줟ﾞ澨쀻줂ﾌ濺쀡").intern() + i3);
                    return true;
                case 802:
                    a.c(intern, m2961("澗쁞줯ﾶ澛쁄줢ﾱ澜쁔줴ﾲ澟쁏줪ﾻ澛쁏줪ﾠ澏쁋줯ﾾ澎쁞쥋ﾚ澢쁯줊ﾍ濺쁲줘\uffdf濠").intern() + i3);
                    return false;
                default:
                    return false;
            }
        } else {
            a.c(intern, m2961("澗쁞줯ﾶ澛쁄줢ﾱ澜쁔줴ﾩ澓쁟줮ﾰ澅쁏줹ﾾ澙쁐줴ﾳ澛쁜줬ﾶ澔쁜쥋ﾚ澢쁯줊ﾍ濺쁲줘\uffdf濠").intern() + i3);
            return false;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        String intern = m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern();
        a.d(intern, m2961("澵쁵줻ﾍ澿쁫줊ﾍ澿쁿").intern());
        if (this.f4047g) {
            a(j.PREPARED);
            try {
                this.f4045e.start();
                a(j.PLAYING);
                o0.d(m2961("澊쁷줊ﾆ濨").intern(), m2961("澉쁮줈ﾜ澿쁨줘").intern());
            } catch (Exception e2) {
                a.c(intern, m2961("澪쁷줊ﾆ濺쁽줊ﾖ澶쁾줏\uffde").intern());
                a.a(e2);
                a(e2);
            }
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        try {
            a.c(m2961("澉쁢줘ﾋ澿쁶줻ﾓ澻쁢줎ﾍ").intern(), m2961("澻쁽줟ﾚ澨쀻줘ﾚ澿쁰").intern());
            this.f4045e.start();
            a(j.PLAYING);
        } catch (IllegalStateException e2) {
            a(e2);
        } catch (Exception e3) {
            a(e3);
        }
    }

    @Override // com.duoduo.media.b
    public int b() {
        try {
            if (this.f4045e != null) {
                return this.f4045e.getDuration();
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.media.b
    public int a() {
        MediaPlayer mediaPlayer = this.f4045e;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getAudioSessionId();
    }
}
