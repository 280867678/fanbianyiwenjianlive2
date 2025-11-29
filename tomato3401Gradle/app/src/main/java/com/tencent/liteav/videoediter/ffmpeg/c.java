package com.tencent.liteav.videoediter.ffmpeg;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.g.b;
import com.tencent.liteav.videoediter.ffmpeg.jni.FFDecodedFrame;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFAudioDecoderJNI;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TXSWAudioDecoder.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public static String[] f1528a = {"audio/mp4a-latm", "audio/mpeg"};

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f1529b;
    private int c;
    private int d;
    private int e;
    private TXFFAudioDecoderJNI f;
    private List<e> g;
    private AtomicBoolean h = new AtomicBoolean(false);
    private FFDecodedFrame i;

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat, Surface surface) {
    }

    public static boolean a(String str) {
        for (String str2 : f1528a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -53558318) {
            if (hashCode == 1504831518 && str.equals("audio/mpeg")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("audio/mp4a-latm")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            return c != 1 ? -1 : 1;
        }
        return 0;
    }

    public c() {
        this.g = new LinkedList();
        this.g = Collections.synchronizedList(this.g);
    }

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat) {
        b();
        this.c = mediaFormat.getInteger("channel-count");
        this.d = mediaFormat.getInteger("sample-rate");
        if (mediaFormat.containsKey("max-input-size")) {
            this.e = mediaFormat.getInteger("max-input-size");
        }
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        String string = mediaFormat.getString("mime");
        this.f = new TXFFAudioDecoderJNI();
        this.f.configureInput(b(string), byteBuffer, byteBuffer != null ? byteBuffer.capacity() : 0, this.d, this.c);
        int i = this.c * 1024 * 2;
        int i2 = this.e;
        if (i > i2) {
            i2 = i;
        }
        this.f1529b = ByteBuffer.allocateDirect(i2);
        TXCLog.i("TXSWAudioDecoder", "createDecoderByFormat: type = " + string + ", mediaFormat = " + mediaFormat.toString() + ", calculateBufferSize = " + i + ", mMaxInputSize = " + this.e);
    }

    @Override // com.tencent.liteav.g.b
    public void a() {
        if (this.h.get()) {
            TXCLog.w("TXSWAudioDecoder", "start error: decoder have been started!");
            return;
        }
        this.g.clear();
        this.h.set(true);
    }

    @Override // com.tencent.liteav.g.b
    public void b() {
        if (!this.h.get()) {
            TXCLog.w("TXSWAudioDecoder", "stop error: decoder isn't starting yet!!");
            return;
        }
        this.g.clear();
        TXFFAudioDecoderJNI tXFFAudioDecoderJNI = this.f;
        if (tXFFAudioDecoderJNI != null) {
            tXFFAudioDecoderJNI.release();
            this.f = null;
        }
        this.h.set(false);
    }

    @Override // com.tencent.liteav.g.b
    public e c() {
        if (!this.h.get()) {
            TXCLog.w("TXSWAudioDecoder", "find frame error: decoder isn't starting yet!!");
            return null;
        }
        this.f1529b.position(0);
        e eVar = new e();
        eVar.a(this.f1529b);
        eVar.h(this.c);
        eVar.g(this.d);
        eVar.d(this.f1529b.capacity());
        return eVar;
    }

    @Override // com.tencent.liteav.g.b
    public void a(e eVar) {
        if (!this.h.get()) {
            TXCLog.e("TXSWAudioDecoder", "decode error: decoder isn't starting yet!!");
            return;
        }
        if (eVar.f() == 1) {
            byte[] a2 = a(eVar.b(), eVar.g());
            if (a2 == null) {
                this.i = null;
                return;
            }
            this.i = this.f.decode(a2, eVar.e(), eVar.f());
        } else if (eVar.f() == 4) {
            this.i = new FFDecodedFrame();
            FFDecodedFrame fFDecodedFrame = this.i;
            fFDecodedFrame.data = new byte[0];
            fFDecodedFrame.flags = 4;
            fFDecodedFrame.pts = eVar.e();
        }
        eVar.a((ByteBuffer) null);
        eVar.d(0);
        this.f1529b.position(0);
    }

    private byte[] a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        try {
            byteBuffer.get(bArr);
            return bArr;
        } catch (BufferUnderflowException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.tencent.liteav.g.b
    public e d() {
        byte[] bArr;
        if (!this.h.get()) {
            TXCLog.e("TXSWAudioDecoder", "decode error: decoder isn't starting yet!!");
            return null;
        }
        FFDecodedFrame fFDecodedFrame = this.i;
        if (fFDecodedFrame == null || (bArr = fFDecodedFrame.data) == null) {
            return null;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bArr.length);
        allocateDirect.put(this.i.data);
        allocateDirect.position(0);
        e eVar = new e();
        eVar.a(allocateDirect);
        eVar.d(this.i.data.length);
        eVar.a(this.i.pts);
        eVar.c(this.i.flags);
        eVar.h(this.c);
        eVar.g(this.i.sampleRate);
        this.i = null;
        return eVar;
    }
}
