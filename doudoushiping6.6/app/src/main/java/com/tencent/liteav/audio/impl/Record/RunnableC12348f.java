package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.audio.impl.Record.f */
/* loaded from: classes5.dex */
public class RunnableC12348f implements Runnable {

    /* renamed from: a */
    private static final String f42112a = "AudioCenter:" + RunnableC12348f.class.getSimpleName();

    /* renamed from: b */
    private static RunnableC12348f f42113b = null;

    /* renamed from: c */
    private Context f42114c;

    /* renamed from: h */
    private AudioRecord f42119h;

    /* renamed from: j */
    private WeakReference<AbstractC12350h> f42121j;

    /* renamed from: d */
    private int f42115d = TXRecordCommon.AUDIO_SAMPLERATE_48000;

    /* renamed from: e */
    private int f42116e = 1;

    /* renamed from: f */
    private int f42117f = 16;

    /* renamed from: g */
    private int f42118g = TXEAudioDef.TXE_AEC_NONE;

    /* renamed from: i */
    private byte[] f42120i = null;

    /* renamed from: k */
    private Thread f42122k = null;

    /* renamed from: l */
    private boolean f42123l = false;

    /* renamed from: a */
    public static RunnableC12348f m30384a() {
        if (f42113b == null) {
            synchronized (RunnableC12348f.class) {
                if (f42113b == null) {
                    f42113b = new RunnableC12348f();
                }
            }
        }
        return f42113b;
    }

    private RunnableC12348f() {
    }

    /* renamed from: a */
    public synchronized void m30381a(AbstractC12350h hVar) {
        if (hVar == null) {
            this.f42121j = null;
        } else {
            this.f42121j = new WeakReference<>(hVar);
        }
    }

    /* renamed from: a */
    public void m30382a(Context context, int i, int i2, int i3, int i4) {
        m30379b();
        this.f42114c = context;
        this.f42115d = i;
        this.f42116e = i2;
        this.f42117f = i3;
        this.f42118g = i4;
        this.f42123l = true;
        this.f42122k = new Thread(this, "AudioSysRecord Thread");
        this.f42122k.start();
    }

    /* renamed from: b */
    public void m30379b() {
        this.f42123l = false;
        long currentTimeMillis = System.currentTimeMillis();
        Thread thread = this.f42122k;
        if (!(thread == null || !thread.isAlive() || Thread.currentThread().getId() == this.f42122k.getId())) {
            try {
                this.f42122k.join();
            } catch (Exception e) {
                e.printStackTrace();
                String str = f42112a;
                TXCLog.m29916e(str, "record stop Exception: " + e.getMessage());
            }
        }
        String str2 = f42112a;
        TXCLog.m29915i(str2, "stop record cost time(MS): " + (System.currentTimeMillis() - currentTimeMillis));
        this.f42122k = null;
    }

    /* renamed from: c */
    public synchronized boolean m30378c() {
        return this.f42123l;
    }

    /* renamed from: d */
    private void m30377d() {
        AudioRecord audioRecord;
        IllegalArgumentException e;
        int i = this.f42115d;
        int i2 = this.f42116e;
        int i3 = this.f42117f;
        int i4 = this.f42118g;
        int i5 = 3;
        TXCLog.m29915i(f42112a, String.format("audio record sampleRate = %d, channels = %d, bits = %d, aectype = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        int i6 = i2 == 1 ? 16 : 12;
        int i7 = i3 == 8 ? 3 : 2;
        int minBufferSize = AudioRecord.getMinBufferSize(i, i6, i7);
        try {
            try {
                if (i4 == TXEAudioDef.TXE_AEC_SYSTEM) {
                    TXCLog.m29915i(f42112a, "audio record type: system aec");
                    if (this.f42114c != null) {
                        ((AudioManager) this.f42114c.getSystemService("audio")).setMode(3);
                    }
                    i5 = minBufferSize;
                    this.f42119h = new AudioRecord(7, i, i6, i7, minBufferSize * 2);
                    if (this.f42114c != null) {
                        ((AudioManager) this.f42114c.getSystemService("audio")).setMode(0);
                    }
                } else {
                    i5 = minBufferSize;
                    TXCLog.m29915i(f42112a, "audio record type: system normal");
                    this.f42119h = new AudioRecord(1, i, i6, i7, i5 * 2);
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                e.printStackTrace();
                audioRecord = this.f42119h;
                if (audioRecord == null) {
                }
                TXCLog.m29916e(f42112a, "audio record: initialize the mic failed.");
                m30376e();
                m30383a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "open mic failed!");
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            i5 = minBufferSize;
        }
        audioRecord = this.f42119h;
        if (audioRecord == null && audioRecord.getState() == 1) {
            int i8 = ((i2 * 1024) * i3) / 8;
            if (i8 > i5) {
                this.f42120i = new byte[i5];
            } else {
                this.f42120i = new byte[i8];
            }
            TXCLog.m29915i(f42112a, String.format("audio record: mic open rate=%dHZ, channels=%d, bits=%d, buffer=%d/%d, state=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i5), Integer.valueOf(this.f42120i.length), Integer.valueOf(this.f42119h.getState())));
            AudioRecord audioRecord2 = this.f42119h;
            if (audioRecord2 != null) {
                try {
                    audioRecord2.startRecording();
                } catch (Exception e4) {
                    e4.printStackTrace();
                    TXCLog.m29916e(f42112a, "mic startRecording failed.");
                    m30383a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "start recording failed!");
                }
            }
        } else {
            TXCLog.m29916e(f42112a, "audio record: initialize the mic failed.");
            m30376e();
            m30383a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "open mic failed!");
        }
    }

    /* renamed from: e */
    private void m30376e() {
        if (this.f42119h != null) {
            TXCLog.m29915i(f42112a, "stop mic");
            try {
                this.f42119h.setRecordPositionUpdateListener(null);
                this.f42119h.stop();
                this.f42119h.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f42119h = null;
        this.f42120i = null;
    }

    /* renamed from: a */
    private void m30380a(byte[] bArr, int i, long j) {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42121j != null ? this.f42121j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordPCM(bArr, i, j);
        } else {
            TXCLog.m29916e(f42112a, "onRecordPcmData:no callback");
        }
    }

    /* renamed from: a */
    private void m30383a(int i, String str) {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42121j != null ? this.f42121j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordError(i, str);
        } else {
            TXCLog.m29916e(f42112a, "onRecordError:no callback");
        }
    }

    /* renamed from: f */
    private void m30375f() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42121j != null ? this.f42121j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStart();
        } else {
            TXCLog.m29916e(f42112a, "onRecordStart:no callback");
        }
    }

    /* renamed from: g */
    private void m30374g() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42121j != null ? this.f42121j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStop();
        } else {
            TXCLog.m29916e(f42112a, "onRecordStop:no callback");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        byte[] bArr;
        if (!this.f42123l) {
            TXCLog.m29913w(f42112a, "audio record: abandom start audio sys record thread!");
            return;
        }
        m30375f();
        m30377d();
        loop0: while (true) {
            i = 0;
            int i2 = 0;
            while (this.f42123l && !Thread.interrupted() && this.f42119h != null && i <= 5) {
                System.currentTimeMillis();
                AudioRecord audioRecord = this.f42119h;
                byte[] bArr2 = this.f42120i;
                int read = audioRecord.read(bArr2, i2, bArr2.length - i2);
                bArr = this.f42120i;
                if (read != bArr.length - i2) {
                    if (read <= 0) {
                        String str = f42112a;
                        TXCLog.m29916e(str, "read pcm eror, len =" + read);
                        i++;
                    } else {
                        i2 += read;
                    }
                }
            }
            m30380a(bArr, bArr.length, TXCTimeUtil.getTimeTick());
        }
        m30376e();
        if (i > 5) {
            m30383a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "read data failed!");
        } else {
            m30374g();
        }
    }
}
