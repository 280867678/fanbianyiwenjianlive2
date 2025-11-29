package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import android.media.AudioTrack;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: TXCMultAudioTrackPlayer.java */
/* loaded from: classes3.dex */
public class d {
    private a c;
    private boolean d = false;
    private volatile boolean e = false;
    private Context f = null;
    private int g = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;
    private volatile boolean h = false;
    private int i = com.tencent.liteav.basic.a.a.e;
    private int j = com.tencent.liteav.basic.a.a.g;
    private int k = com.tencent.liteav.basic.a.a.h;

    /* renamed from: b */
    private static final String f713b = "AudioCenter:" + d.class.getSimpleName();

    /* renamed from: a */
    static d f712a = new d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCMultAudioTrackPlayer.java */
    /* loaded from: classes3.dex */
    public class a extends Thread {

        /* renamed from: b */
        volatile boolean f715b = false;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(str);
            d.this = r1;
        }

        public void a() {
            this.f715b = true;
        }

        public void b() {
            this.f715b = false;
        }
    }

    private d() {
    }

    public static d a() {
        return f712a;
    }

    public void b() {
        TXCLog.w(f713b, "mult-track-player start!");
        if (this.e) {
            TXCLog.e(f713b, "mult-track-player can not start because of has started!");
        } else if (this.i == 0 || this.j == 0) {
            String str = f713b;
            TXCLog.e(str, "strat mult-track-player failed with invalid audio info , samplerate:" + this.i + ", channels:" + this.j);
        } else {
            this.e = true;
            if (this.c == null) {
                this.c = new a("AUDIO_TRACK") { // from class: com.tencent.liteav.audio.impl.Play.d.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        a();
                        try {
                            int i = d.this.j == 1 ? 2 : 3;
                            int i2 = d.this.k == 8 ? 3 : 2;
                            AudioTrack audioTrack = new AudioTrack(3, d.this.i, i, i2, AudioTrack.getMinBufferSize(d.this.i, i, i2), 1);
                            String str2 = d.f713b;
                            TXCLog.i(str2, "create audio track, samplerate:" + d.this.i + ", channels:" + d.this.j + ", bits:" + d.this.k);
                            try {
                                audioTrack.play();
                                d.this.h = true;
                                d dVar = d.this;
                                dVar.a(dVar.f, d.this.g);
                                int i3 = 100;
                                int i4 = 0;
                                while (this.f715b) {
                                    byte[] nativeGetMixedTracksData = TXCAudioBasePlayController.nativeGetMixedTracksData(d.this.j * 2048);
                                    if (nativeGetMixedTracksData == null || nativeGetMixedTracksData.length <= 0) {
                                        try {
                                            Thread.sleep(5L);
                                        } catch (InterruptedException unused) {
                                        }
                                    } else {
                                        if (d.this.d) {
                                            Arrays.fill(nativeGetMixedTracksData, (byte) 0);
                                        }
                                        if (i3 != 0 && i4 < 800) {
                                            short[] sArr = new short[nativeGetMixedTracksData.length / 2];
                                            ByteBuffer.wrap(nativeGetMixedTracksData).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
                                            for (int i5 = 0; i5 < sArr.length; i5++) {
                                                sArr[i5] = (short) (sArr[i5] / i3);
                                            }
                                            ByteBuffer.wrap(nativeGetMixedTracksData).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(sArr);
                                            i4 += nativeGetMixedTracksData.length / ((d.this.i * 2) / 1000);
                                            i3 = (i3 * (800 - i4)) / 800;
                                        }
                                        audioTrack.write(nativeGetMixedTracksData, 0, nativeGetMixedTracksData.length);
                                    }
                                }
                                try {
                                    audioTrack.pause();
                                    audioTrack.flush();
                                    audioTrack.stop();
                                    audioTrack.release();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                TXCLog.e(d.f713b, "mult-player thread stop finish!");
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                };
                this.c.start();
            }
            TXCLog.w(f713b, "mult-track-player thread start finish!");
        }
    }

    public void c() {
        TXCLog.w(f713b, "mult-track-player stop!");
        if (!this.e) {
            TXCLog.w(f713b, "mult-track-player can not stop because of not started yet!");
            return;
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.b();
            this.c = null;
        }
        this.g = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;
        this.f = null;
        this.h = false;
        this.e = false;
        TXCLog.w(f713b, "mult-track-player stop finish!");
    }

    public synchronized void a(Context context, int i) {
        this.f = context;
        this.g = i;
        if (this.h) {
            com.tencent.liteav.audio.impl.a.a().a(i);
        }
    }

    public boolean d() {
        return this.e;
    }
}
