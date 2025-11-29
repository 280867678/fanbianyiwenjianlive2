package com.tencent.liteav.e;

import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: AudioTrackRender.java */
/* loaded from: classes2.dex */
public class b {
    private volatile AudioTrack a;
    private volatile e b;
    private LinkedBlockingDeque<e> c = new LinkedBlockingDeque<>();
    private C0124b d;
    private volatile a e;
    private int f;
    private int g;

    /* compiled from: AudioTrackRender.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar) {
        if (this.b == null) {
            this.b = eVar;
        }
        if (eVar.f() == 4) {
            e();
            return;
        }
        byte[] array = eVar.b().array();
        int remaining = eVar.b().remaining();
        if (remaining != 0) {
            try {
                if (this.a != null && this.a.getPlayState() == 3) {
                    this.a.write(array, eVar.b().arrayOffset(), remaining);
                    this.c.remove();
                    if (this.e != null) {
                        this.e.a(this.c.size());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.b = eVar;
    }

    private void e() {
        try {
            if (this.a != null) {
                this.a.stop();
                this.a.release();
            }
            this.a = null;
        } catch (Exception e) {
            this.a = null;
            TXCLog.e("AudioTrackRender", "audio track stop exception: " + e);
        }
    }

    public void c() {
        a(this.g, this.f);
    }

    public void d() {
        this.c.clear();
        C0124b bVar = this.d;
        if (bVar != null) {
            bVar.a();
            this.d = null;
        }
        TXCLog.d("AudioTrackRender", "mPlayPCMThread:" + this.d);
        this.b = null;
        e();
    }

    /* compiled from: AudioTrackRender.java */
    /* renamed from: com.tencent.liteav.e.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static class C0124b extends Thread {
        private WeakReference<b> a;

        public C0124b(b bVar) {
            super("PlayPCMThread for Video Editer");
            this.a = new WeakReference<>(bVar);
        }

        private void a(e eVar) {
            c();
            this.a.get().b(eVar);
        }

        private e b() throws InterruptedException {
            c();
            return (e) this.a.get().c.peek();
        }

        private void c() {
            if (this.a.get() == null) {
                throw new RuntimeException("can't reach the object: AudioTrackRender");
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    e b = b();
                    if (b != null) {
                        a(b);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }

        public void a() {
            interrupt();
            this.a.clear();
            this.a = null;
        }
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public void a() {
        try {
            if (this.a != null) {
                this.a.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    public void b() {
        try {
            if (this.a != null && this.a.getPlayState() != 3) {
                this.a.play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(e eVar) {
        C0124b bVar = this.d;
        if (bVar == null || !bVar.isAlive() || this.d.isInterrupted()) {
            this.d = new C0124b(this);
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
        int i6 = i == 1 ? 4 : (i == 2 || i == 3) ? 12 : (i == 4 || i == 5) ? 204 : (i == 6 || i == 7) ? 252 : i == 8 ? 6396 : 0;
        if (this.a != null) {
            return false;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i6, 2);
        try {
            i5 = minBufferSize;
            i3 = i6;
            z = true;
            try {
                this.a = new AudioTrack(3, i2, i6, 2, i5, 1);
                this.a.play();
                return false;
            } catch (IllegalArgumentException e3) {
                e = e3;
                i4 = i5;
                e.printStackTrace();
                TXCLog.e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i4);
                this.a = null;
                return z;
            } catch (IllegalStateException e4) {
                e2 = e4;
                e2.printStackTrace();
                TXCLog.e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e2 + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i5);
                if (this.a != null) {
                    this.a.release();
                }
                this.a = null;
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
}
