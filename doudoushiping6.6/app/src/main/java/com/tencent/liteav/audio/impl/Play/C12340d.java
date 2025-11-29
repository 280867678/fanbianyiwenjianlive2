package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import android.media.AudioTrack;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.C12351a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.tencent.liteav.audio.impl.Play.d */
/* loaded from: classes5.dex */
public class C12340d {

    /* renamed from: c */
    private C12342a f42069c;

    /* renamed from: d */
    private boolean f42070d = false;

    /* renamed from: e */
    private volatile boolean f42071e = false;

    /* renamed from: f */
    private Context f42072f = null;

    /* renamed from: g */
    private int f42073g = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;

    /* renamed from: h */
    private volatile boolean f42074h = false;

    /* renamed from: i */
    private int f42075i = C12398a.f42306e;

    /* renamed from: j */
    private int f42076j = C12398a.f42308g;

    /* renamed from: k */
    private int f42077k = C12398a.f42309h;

    /* renamed from: b */
    private static final String f42068b = "AudioCenter:" + C12340d.class.getSimpleName();

    /* renamed from: a */
    static C12340d f42067a = new C12340d();

    /* renamed from: com.tencent.liteav.audio.impl.Play.d$a */
    /* loaded from: classes5.dex */
    class C12342a extends Thread {

        /* renamed from: b */
        volatile boolean f42079b = false;

        public C12342a(String str) {
            super(str);
        }

        /* renamed from: a */
        public void m30414a() {
            this.f42079b = true;
        }

        /* renamed from: b */
        public void m30413b() {
            this.f42079b = false;
        }
    }

    private C12340d() {
    }

    /* renamed from: a */
    public static C12340d m30427a() {
        return f42067a;
    }

    /* renamed from: b */
    public void m30423b() {
        TXCLog.m29913w(f42068b, "mult-track-player start!");
        if (this.f42071e) {
            TXCLog.m29916e(f42068b, "mult-track-player can not start because of has started!");
        } else if (this.f42075i == 0 || this.f42076j == 0) {
            String str = f42068b;
            TXCLog.m29916e(str, "strat mult-track-player failed with invalid audio info , samplerate:" + this.f42075i + ", channels:" + this.f42076j);
        } else {
            this.f42071e = true;
            if (this.f42069c == null) {
                this.f42069c = new C12342a("AUDIO_TRACK") { // from class: com.tencent.liteav.audio.impl.Play.d.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        m30414a();
                        try {
                            int i = C12340d.this.f42076j == 1 ? 2 : 3;
                            int i2 = C12340d.this.f42077k == 8 ? 3 : 2;
                            AudioTrack audioTrack = new AudioTrack(3, C12340d.this.f42075i, i, i2, AudioTrack.getMinBufferSize(C12340d.this.f42075i, i, i2), 1);
                            String str2 = C12340d.f42068b;
                            TXCLog.m29915i(str2, "create audio track, samplerate:" + C12340d.this.f42075i + ", channels:" + C12340d.this.f42076j + ", bits:" + C12340d.this.f42077k);
                            try {
                                audioTrack.play();
                                C12340d.this.f42074h = true;
                                C12340d dVar = C12340d.this;
                                dVar.m30426a(dVar.f42072f, C12340d.this.f42073g);
                                int i3 = 100;
                                int i4 = 0;
                                while (this.f42079b) {
                                    byte[] nativeGetMixedTracksData = C12338b.nativeGetMixedTracksData(C12340d.this.f42076j * 2048);
                                    if (nativeGetMixedTracksData == null || nativeGetMixedTracksData.length <= 0) {
                                        try {
                                            sleep(5L);
                                        } catch (InterruptedException unused) {
                                        }
                                    } else {
                                        if (C12340d.this.f42070d) {
                                            Arrays.fill(nativeGetMixedTracksData, (byte) 0);
                                        }
                                        if (i3 != 0 && i4 < 800) {
                                            short[] sArr = new short[nativeGetMixedTracksData.length / 2];
                                            ByteBuffer.wrap(nativeGetMixedTracksData).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
                                            for (int i5 = 0; i5 < sArr.length; i5++) {
                                                sArr[i5] = (short) (sArr[i5] / i3);
                                            }
                                            ByteBuffer.wrap(nativeGetMixedTracksData).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(sArr);
                                            i4 += nativeGetMixedTracksData.length / ((C12340d.this.f42075i * 2) / 1000);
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
                                TXCLog.m29916e(C12340d.f42068b, "mult-player thread stop finish!");
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                };
                this.f42069c.start();
            }
            TXCLog.m29913w(f42068b, "mult-track-player thread start finish!");
        }
    }

    /* renamed from: c */
    public void m30421c() {
        TXCLog.m29913w(f42068b, "mult-track-player stop!");
        if (!this.f42071e) {
            TXCLog.m29913w(f42068b, "mult-track-player can not stop because of not started yet!");
            return;
        }
        C12342a aVar = this.f42069c;
        if (aVar != null) {
            aVar.m30413b();
            this.f42069c = null;
        }
        this.f42073g = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;
        this.f42072f = null;
        this.f42074h = false;
        this.f42071e = false;
        TXCLog.m29913w(f42068b, "mult-track-player stop finish!");
    }

    /* renamed from: a */
    public synchronized void m30426a(Context context, int i) {
        this.f42072f = context;
        this.f42073g = i;
        if (this.f42074h) {
            C12351a.m30373a().m30372a(i);
        }
    }

    /* renamed from: d */
    public boolean m30419d() {
        return this.f42071e;
    }
}
