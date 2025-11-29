package com.tencent.liteav;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* compiled from: TXIPlayer.java */
/* loaded from: classes3.dex */
public abstract class s {
    protected Context c;
    protected WeakReference<a> e;

    /* renamed from: b  reason: collision with root package name */
    protected i f1424b = null;
    protected TXCloudVideoView d = null;

    public int a(String str) {
        return -1;
    }

    public abstract int a(String str, int i);

    public abstract int a(boolean z);

    public abstract void a(int i);

    public void a(int i, int i2) {
    }

    public void a(Context context, int i) {
    }

    public void a(Surface surface) {
    }

    public void a(t tVar) {
    }

    public void a(TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener) {
    }

    public void a(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
    }

    public boolean a(byte[] bArr) {
        return false;
    }

    public abstract void b(int i);

    public abstract void b(boolean z);

    public abstract int c(int i);

    public abstract boolean c();

    public TextureView d() {
        return null;
    }

    public abstract int e();

    public boolean f() {
        return false;
    }

    public void g() {
    }

    public s(Context context) {
        this.c = null;
        if (context != null) {
            this.c = context.getApplicationContext();
        }
    }

    public i p() {
        return this.f1424b;
    }

    public void a(i iVar) {
        this.f1424b = iVar;
        if (this.f1424b == null) {
            this.f1424b = new i();
        }
    }

    public void a() {
        TXCLog.w("TXIPlayer", "pause not support");
    }

    public void b() {
        TXCLog.w("TXIPlayer", "resume not support");
    }

    public void a_(int i) {
        TXCLog.w("TXIPlayer", "seek not support");
    }

    public void a(TXCloudVideoView tXCloudVideoView) {
        this.d = tXCloudVideoView;
    }

    public void a(a aVar) {
        this.e = new WeakReference<>(aVar);
    }

    public void c(boolean z) {
        TXCLog.w("TXIPlayer", "autoPlay not implement");
    }

    public void b(float f) {
        TXCLog.w("TXIPlayer", "rate not implement");
    }
}
