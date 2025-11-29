package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* compiled from: TXCAudioSysRecord.java */
/* loaded from: classes3.dex */
public class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private static final String f722a = "AudioCenter:" + f.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private static f f723b = null;
    private Context c;
    private AudioRecord h;
    private WeakReference<h> j;
    private int d = TXRecordCommon.AUDIO_SAMPLERATE_48000;
    private int e = 1;
    private int f = 16;
    private int g = TXEAudioDef.TXE_AEC_NONE;
    private byte[] i = null;
    private Thread k = null;
    private boolean l = false;

    public static f a() {
        if (f723b == null) {
            synchronized (f.class) {
                if (f723b == null) {
                    f723b = new f();
                }
            }
        }
        return f723b;
    }

    private f() {
    }

    public synchronized void a(h hVar) {
        if (hVar == null) {
            this.j = null;
        } else {
            this.j = new WeakReference<>(hVar);
        }
    }

    public void a(Context context, int i, int i2, int i3, int i4) {
        b();
        this.c = context;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.l = true;
        this.k = new Thread(this, "AudioSysRecord Thread");
        this.k.start();
    }

    public void b() {
        this.l = false;
        long currentTimeMillis = System.currentTimeMillis();
        Thread thread = this.k;
        if (!(thread == null || !thread.isAlive() || Thread.currentThread().getId() == this.k.getId())) {
            try {
                this.k.join();
            } catch (Exception e) {
                e.printStackTrace();
                String str = f722a;
                TXCLog.e(str, "record stop Exception: " + e.getMessage());
            }
        }
        String str2 = f722a;
        TXCLog.i(str2, "stop record cost time(MS): " + (System.currentTimeMillis() - currentTimeMillis));
        this.k = null;
    }

    public synchronized boolean c() {
        return this.l;
    }

    private void d() {
        AudioRecord audioRecord;
        IllegalArgumentException e;
        int i = this.d;
        int i2 = this.e;
        int i3 = this.f;
        int i4 = this.g;
        int i5 = 3;
        TXCLog.i(f722a, String.format("audio record sampleRate = %d, channels = %d, bits = %d, aectype = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        int i6 = i2 == 1 ? 16 : 12;
        int i7 = i3 == 8 ? 3 : 2;
        int minBufferSize = AudioRecord.getMinBufferSize(i, i6, i7);
        try {
            try {
                if (i4 == TXEAudioDef.TXE_AEC_SYSTEM) {
                    TXCLog.i(f722a, "audio record type: system aec");
                    if (this.c != null) {
                        ((AudioManager) this.c.getSystemService("audio")).setMode(3);
                    }
                    i5 = minBufferSize;
                    this.h = new AudioRecord(7, i, i6, i7, minBufferSize * 2);
                    if (this.c != null) {
                        ((AudioManager) this.c.getSystemService("audio")).setMode(0);
                    }
                } else {
                    i5 = minBufferSize;
                    TXCLog.i(f722a, "audio record type: system normal");
                    this.h = new AudioRecord(1, i, i6, i7, i5 * 2);
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                e.printStackTrace();
                audioRecord = this.h;
                if (audioRecord == null) {
                }
                TXCLog.e(f722a, "audio record: initialize the mic failed.");
                e();
                a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "open mic failed!");
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            i5 = minBufferSize;
        }
        audioRecord = this.h;
        if (audioRecord == null && audioRecord.getState() == 1) {
            int i8 = ((i2 * 1024) * i3) / 8;
            if (i8 > i5) {
                this.i = new byte[i5];
            } else {
                this.i = new byte[i8];
            }
            TXCLog.i(f722a, String.format("audio record: mic open rate=%dHZ, channels=%d, bits=%d, buffer=%d/%d, state=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i5), Integer.valueOf(this.i.length), Integer.valueOf(this.h.getState())));
            AudioRecord audioRecord2 = this.h;
            if (audioRecord2 != null) {
                try {
                    audioRecord2.startRecording();
                } catch (Exception e4) {
                    e4.printStackTrace();
                    TXCLog.e(f722a, "mic startRecording failed.");
                    a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "start recording failed!");
                }
            }
        } else {
            TXCLog.e(f722a, "audio record: initialize the mic failed.");
            e();
            a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "open mic failed!");
        }
    }

    private void e() {
        if (this.h != null) {
            TXCLog.i(f722a, "stop mic");
            try {
                this.h.setRecordPositionUpdateListener(null);
                this.h.stop();
                this.h.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.h = null;
        this.i = null;
    }

    private void a(byte[] bArr, int i, long j) {
        h hVar;
        synchronized (this) {
            hVar = this.j != null ? this.j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordPCM(bArr, i, j);
        } else {
            TXCLog.e(f722a, "onRecordPcmData:no callback");
        }
    }

    private void a(int i, String str) {
        h hVar;
        synchronized (this) {
            hVar = this.j != null ? this.j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordError(i, str);
        } else {
            TXCLog.e(f722a, "onRecordError:no callback");
        }
    }

    private void f() {
        h hVar;
        synchronized (this) {
            hVar = this.j != null ? this.j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStart();
        } else {
            TXCLog.e(f722a, "onRecordStart:no callback");
        }
    }

    private void g() {
        h hVar;
        synchronized (this) {
            hVar = this.j != null ? this.j.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStop();
        } else {
            TXCLog.e(f722a, "onRecordStop:no callback");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        byte[] bArr;
        if (!this.l) {
            TXCLog.w(f722a, "audio record: abandom start audio sys record thread!");
            return;
        }
        f();
        d();
        loop0: while (true) {
            i = 0;
            int i2 = 0;
            while (this.l && !Thread.interrupted() && this.h != null && i <= 5) {
                System.currentTimeMillis();
                AudioRecord audioRecord = this.h;
                byte[] bArr2 = this.i;
                int read = audioRecord.read(bArr2, i2, bArr2.length - i2);
                bArr = this.i;
                if (read != bArr.length - i2) {
                    if (read <= 0) {
                        String str = f722a;
                        TXCLog.e(str, "read pcm eror, len =" + read);
                        i++;
                    } else {
                        i2 += read;
                    }
                }
            }
            a(bArr, bArr.length, TXCTimeUtil.getTimeTick());
        }
        e();
        if (i > 5) {
            a(TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT, "read data failed!");
        } else {
            g();
        }
    }
}
