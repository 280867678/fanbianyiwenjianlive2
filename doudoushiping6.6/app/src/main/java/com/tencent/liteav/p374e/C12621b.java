package com.tencent.liteav.p374e;

import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: com.tencent.liteav.e.b */
/* loaded from: classes5.dex */
public class C12621b {

    /* renamed from: a */
    private volatile AudioTrack f43565a;

    /* renamed from: b */
    private volatile C12586e f43566b;

    /* renamed from: c */
    private LinkedBlockingDeque<C12586e> f43567c = new LinkedBlockingDeque<>();

    /* renamed from: d */
    private C12623b f43568d;

    /* renamed from: e */
    private volatile AbstractC12622a f43569e;

    /* renamed from: f */
    private int f43570f;

    /* renamed from: g */
    private int f43571g;

    /* renamed from: com.tencent.liteav.e.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12622a {
        /* renamed from: a */
        void mo28487a(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29187b(C12586e eVar) {
        if (this.f43566b == null) {
            this.f43566b = eVar;
        }
        if (eVar.m29329f() == 4) {
            m29184e();
            return;
        }
        byte[] array = eVar.m29340b().array();
        int remaining = eVar.m29340b().remaining();
        if (remaining != 0) {
            try {
                if (this.f43565a != null && this.f43565a.getPlayState() == 3) {
                    this.f43565a.write(array, eVar.m29340b().arrayOffset(), remaining);
                    this.f43567c.remove();
                    if (this.f43569e != null) {
                        this.f43569e.mo28487a(this.f43567c.size());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f43566b = eVar;
    }

    /* renamed from: a */
    public void m29191a(AbstractC12622a aVar) {
        this.f43569e = aVar;
    }

    /* renamed from: a */
    public void m29195a() {
        try {
            if (this.f43565a != null) {
                this.f43565a.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m29188b() {
        try {
            if (this.f43565a != null && this.f43565a.getPlayState() != 3) {
                this.f43565a.play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m29186c() {
        m29194a(this.f43571g, this.f43570f);
    }

    /* renamed from: a */
    public void m29193a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            m29184e();
        } else if (Build.VERSION.SDK_INT >= 16) {
            int integer = mediaFormat.getInteger("sample-rate");
            int integer2 = mediaFormat.getInteger("channel-count");
            if (!(this.f43570f == integer && this.f43571g == integer2)) {
                m29184e();
            }
            this.f43570f = integer;
            this.f43571g = integer2;
            TXCLog.m29915i("AudioTrackRender", "setAudioFormat sampleRate=" + integer + ",channelCount=" + integer2);
        }
    }

    /* renamed from: a */
    public void m29192a(C12586e eVar) {
        C12623b bVar = this.f43568d;
        if (bVar == null || !bVar.isAlive() || this.f43568d.isInterrupted()) {
            this.f43568d = new C12623b(this);
            this.f43568d.start();
        }
        this.f43567c.add(eVar);
        if (this.f43569e != null) {
            this.f43569e.mo28487a(this.f43567c.size());
        }
    }

    /* renamed from: a */
    private boolean m29194a(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        IllegalArgumentException e;
        int i5;
        IllegalStateException e2;
        int i6 = i == 1 ? 4 : (i == 2 || i == 3) ? 12 : (i == 4 || i == 5) ? 204 : (i == 6 || i == 7) ? 252 : i == 8 ? 6396 : 0;
        if (this.f43565a != null) {
            return false;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i6, 2);
        try {
            i5 = minBufferSize;
            i3 = i6;
            z = true;
            try {
                this.f43565a = new AudioTrack(3, i2, i6, 2, i5, 1);
                this.f43565a.play();
                return false;
            } catch (IllegalArgumentException e3) {
                e = e3;
                i4 = i5;
                e.printStackTrace();
                TXCLog.m29916e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i4);
                this.f43565a = null;
                return z;
            } catch (IllegalStateException e4) {
                e2 = e4;
                e2.printStackTrace();
                TXCLog.m29916e("AudioTrackRender", "new AudioTrack IllegalArgumentException: " + e2 + ", sampleRate: " + i2 + ", channelType: " + i3 + ", minBufferLen: " + i5);
                if (this.f43565a != null) {
                    this.f43565a.release();
                }
                this.f43565a = null;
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

    /* renamed from: e */
    private void m29184e() {
        try {
            if (this.f43565a != null) {
                this.f43565a.stop();
                this.f43565a.release();
            }
            this.f43565a = null;
        } catch (Exception e) {
            this.f43565a = null;
            TXCLog.m29916e("AudioTrackRender", "audio track stop exception: " + e);
        }
    }

    /* renamed from: d */
    public void m29185d() {
        this.f43567c.clear();
        C12623b bVar = this.f43568d;
        if (bVar != null) {
            bVar.m29183a();
            this.f43568d = null;
        }
        TXCLog.m29917d("AudioTrackRender", "mPlayPCMThread:" + this.f43568d);
        this.f43566b = null;
        m29184e();
    }

    /* renamed from: com.tencent.liteav.e.b$b */
    /* loaded from: classes5.dex */
    private static class C12623b extends Thread {

        /* renamed from: a */
        private WeakReference<C12621b> f43572a;

        public C12623b(C12621b bVar) {
            super("PlayPCMThread for Video Editer");
            this.f43572a = new WeakReference<>(bVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    C12586e b = m29181b();
                    if (b != null) {
                        m29182a(b);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }

        /* renamed from: a */
        private void m29182a(C12586e eVar) {
            m29180c();
            this.f43572a.get().m29187b(eVar);
        }

        /* renamed from: b */
        private C12586e m29181b() throws InterruptedException {
            m29180c();
            return (C12586e) this.f43572a.get().f43567c.peek();
        }

        /* renamed from: c */
        private void m29180c() {
            if (this.f43572a.get() == null) {
                throw new RuntimeException("can't reach the object: AudioTrackRender");
            }
        }

        /* renamed from: a */
        public void m29183a() {
            interrupt();
            this.f43572a.clear();
            this.f43572a = null;
        }
    }
}
