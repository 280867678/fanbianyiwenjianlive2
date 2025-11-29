package com.tencent.liteav.e;

import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: AudioTrackRender.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private volatile AudioTrack f1046a;

    /* renamed from: b  reason: collision with root package name */
    private volatile e f1047b;
    private LinkedBlockingDeque<e> c = new LinkedBlockingDeque<>();
    private C0080b d;
    private volatile a e;
    private int f;
    private int g;

    /* compiled from: AudioTrackRender.java */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar) {
        if (this.f1047b == null) {
            this.f1047b = eVar;
        }
        if (eVar.f() == 4) {
            e();
            return;
        }
        byte[] array = eVar.b().array();
        int remaining = eVar.b().remaining();
        if (remaining != 0) {
            try {
                if (this.f1046a != null && this.f1046a.getPlayState() == 3) {
                    this.f1046a.write(array, eVar.b().arrayOffset(), remaining);
                    this.c.remove();
                    if (this.e != null) {
                        this.e.a(this.c.size());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f1047b = eVar;
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public void a() {
        try {
            if (this.f1046a != null) {
                this.f1046a.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        try {
            if (this.f1046a != null && this.f1046a.getPlayState() != 3) {
                this.f1046a.play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c() {
        a(this.g, this.f);
    }

    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            e();
        } else if (Build.VERSION.SDK_INT >= 16) {
            int integer = mediaFormat.getInteger("sample-rate");
            int integer2 = mediaFormat.getInteger("channel-count");
            if (!(this.f == integer && this.g == integer2)) {
                e();
            }
            this.f = integer;
            this.g = integer2;
            TXCLog.i("AudioTrackRender", "setAudioFormat sampleRate=" + integer + ",channelCount=" + integer2);
        }
    }

    public void a(e eVar) {
        C0080b bVar = this.d;
        if (bVar == null || !bVar.isAlive() || this.d.isInterrupted()) {
            this.d = new C0080b(this);
            this.d.start();
        }
        this.c.add(eVar);
        if (this.e != null) {
            this.e.a(this.c.size());
        }
    }

    private boolean a(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        IllegalArgumentException e;
        int i5;
        IllegalStateException e2;
        int i6 = i == 1 ? 4 : (i == 2 || i == 3) ? 12 : (i == 4 || i == 5) ? TbsListener.ErrorCode.APK_INVALID : (i == 6 || i == 7) ? 252 : i == 8 ? 6396 : 0;
        if (this.f1046a != null) {
            return false;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i6, 2);
        try {
            i5 = minBufferSize;
            i3 = i6;
            z = true;
            try {
                this.f1046a = new AudioTrack(3, i2, i6, 2, i5, 1);
                this.f1046a.play();
                return false;
            } catch (IllegalArgumentException e3) {
                e = e3;
                i4 = i5;
                e.printStackTrace();
                TXCLog.e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i4);
                this.f1046a = null;
                return z;
            } catch (IllegalStateException e4) {
                e2 = e4;
                e2.printStackTrace();
                TXCLog.e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e2 + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i5);
                if (this.f1046a != null) {
                    this.f1046a.release();
                }
                this.f1046a = null;
                return z;
            }
        } catch (IllegalArgumentException e5) {
            e = e5;
            i4 = minBufferSize;
            i3 = i6;
            z = true;
        } catch (IllegalStateException e6) {
            e2 = e6;
            i5 = minBufferSize;
            i3 = i6;
            z = true;
        }
    }

    private void e() {
        try {
            if (this.f1046a != null) {
                this.f1046a.stop();
                this.f1046a.release();
            }
            this.f1046a = null;
        } catch (Exception e) {
            this.f1046a = null;
            TXCLog.e("AudioTrackRender", "audio track stop exception: " + e);
        }
    }

    public void d() {
        this.c.clear();
        C0080b bVar = this.d;
        if (bVar != null) {
            bVar.a();
            this.d = null;
        }
        TXCLog.d("AudioTrackRender", "mPlayPCMThread:" + this.d);
        this.f1047b = null;
        e();
    }

    /* compiled from: AudioTrackRender.java */
    /* renamed from: com.tencent.liteav.e.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0080b extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<b> f1048a;

        public C0080b(b bVar) {
            super("PlayPCMThread for Video Editer");
            this.f1048a = new WeakReference<>(bVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    e b2 = b();
                    if (b2 != null) {
                        a(b2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }

        private void a(e eVar) {
            c();
            this.f1048a.get().b(eVar);
        }

        private e b() throws InterruptedException {
            c();
            return (e) this.f1048a.get().c.peek();
        }

        private void c() {
            if (this.f1048a.get() == null) {
                throw new RuntimeException("can't reach the object: AudioTrackRender");
            }
        }

        public void a() {
            interrupt();
            this.f1048a.clear();
            this.f1048a = null;
        }
    }
}
