package com.shuyu.gsyvideoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p325d.C11662a;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes4.dex */
public class C11634b implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnSeekCompleteListener {

    /* renamed from: a */
    public static String f39733a = "GSYPreViewManager";

    /* renamed from: b */
    private static C11634b f39734b = null;

    /* renamed from: c */
    private static final int f39735c = 0;

    /* renamed from: d */
    private static final int f39736d = 1;

    /* renamed from: e */
    private static final int f39737e = 2;

    /* renamed from: i */
    private boolean f39741i = true;

    /* renamed from: f */
    private IjkMediaPlayer f39738f = new IjkMediaPlayer();

    /* renamed from: g */
    private HandlerThread f39739g = new HandlerThread(f39733a);

    /* renamed from: h */
    private HandlerC11635a f39740h = new HandlerC11635a(this.f39739g.getLooper());

    /* renamed from: a */
    public static synchronized C11634b m33143a() {
        C11634b bVar;
        synchronized (C11634b.class) {
            if (f39734b == null) {
                f39734b = new C11634b();
            }
            bVar = f39734b;
        }
        return bVar;
    }

    private C11634b() {
        this.f39739g.start();
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$a */
    /* loaded from: classes4.dex */
    private class HandlerC11635a extends Handler {
        HandlerC11635a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                C11634b.this.m33142a(message);
            } else if (i == 1) {
                C11634b.this.m33132c(message);
            } else if (i == 2 && C11634b.this.f39738f != null) {
                C11634b.this.f39738f.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m33142a(Message message) {
        try {
            this.f39738f.release();
            m33135b(message);
            this.f39738f.setOnPreparedListener(this);
            this.f39738f.setOnSeekCompleteListener(this);
            this.f39738f.setVolume(0.0f, 0.0f);
            this.f39738f.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m33135b(Message message) {
        this.f39738f = new IjkMediaPlayer();
        this.f39738f.setAudioStreamType(3);
        try {
            this.f39738f.setDataSource(((C11662a) message.obj).m33053a(), ((C11662a) message.obj).m33047b());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m33132c(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f39738f) == null) {
            Surface surface = (Surface) message.obj;
            if (this.f39738f != null && surface.isValid()) {
                this.f39738f.setSurface(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.setSurface(null);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        iMediaPlayer.pause();
        this.f39741i = true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f39741i = true;
    }

    /* renamed from: a */
    public void m33138a(String str, Map<String, String> map, boolean z, float f) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new C11662a(str, map, z, f, false, null);
            this.f39740h.sendMessage(message);
        }
    }

    /* renamed from: b */
    public void m33136b() {
        Message message = new Message();
        message.what = 2;
        this.f39740h.sendMessage(message);
    }

    /* renamed from: a */
    public void m33141a(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        this.f39740h.sendMessage(message);
    }

    /* renamed from: c */
    public IjkMediaPlayer m33133c() {
        return this.f39738f;
    }

    /* renamed from: d */
    public boolean m33131d() {
        return this.f39741i;
    }

    /* renamed from: a */
    public void m33137a(boolean z) {
        this.f39741i = z;
    }
}
