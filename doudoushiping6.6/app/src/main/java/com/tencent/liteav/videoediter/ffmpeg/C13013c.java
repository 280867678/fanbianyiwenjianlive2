package com.tencent.liteav.videoediter.ffmpeg;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.AbstractC12700b;
import com.tencent.liteav.videoediter.ffmpeg.jni.FFDecodedFrame;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFAudioDecoderJNI;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@TargetApi(16)
/* renamed from: com.tencent.liteav.videoediter.ffmpeg.c */
/* loaded from: classes5.dex */
public class C13013c implements AbstractC12700b {

    /* renamed from: a */
    public static String[] f45530a = {C6828n.f22589r, "audio/mpeg"};

    /* renamed from: b */
    private ByteBuffer f45531b;

    /* renamed from: c */
    private int f45532c;

    /* renamed from: d */
    private int f45533d;

    /* renamed from: e */
    private int f45534e;

    /* renamed from: f */
    private TXFFAudioDecoderJNI f45535f;

    /* renamed from: g */
    private List<C12586e> f45536g;

    /* renamed from: h */
    private AtomicBoolean f45537h = new AtomicBoolean(false);

    /* renamed from: i */
    private FFDecodedFrame f45538i;

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27469a(MediaFormat mediaFormat, Surface surface) {
    }

    /* renamed from: a */
    public static boolean m27467a(String str) {
        for (String str2 : f45530a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private int m27464b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -53558318) {
            if (hashCode == 1504831518 && str.equals("audio/mpeg")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(C6828n.f22589r)) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            return c != 1 ? -1 : 1;
        }
        return 0;
    }

    public C13013c() {
        this.f45536g = new LinkedList();
        this.f45536g = Collections.synchronizedList(this.f45536g);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27470a(MediaFormat mediaFormat) {
        mo27465b();
        this.f45532c = mediaFormat.getInteger("channel-count");
        this.f45533d = mediaFormat.getInteger("sample-rate");
        if (mediaFormat.containsKey("max-input-size")) {
            this.f45534e = mediaFormat.getInteger("max-input-size");
        }
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        String string = mediaFormat.getString("mime");
        this.f45535f = new TXFFAudioDecoderJNI();
        this.f45535f.configureInput(m27464b(string), byteBuffer, byteBuffer != null ? byteBuffer.capacity() : 0, this.f45533d, this.f45532c);
        int i = this.f45532c * 1024 * 2;
        int i2 = this.f45534e;
        if (i > i2) {
            i2 = i;
        }
        this.f45531b = ByteBuffer.allocateDirect(i2);
        TXCLog.m29915i("TXSWAudioDecoder", "createDecoderByFormat: type = " + string + ", mediaFormat = " + mediaFormat.toString() + ", calculateBufferSize = " + i + ", mMaxInputSize = " + this.f45534e);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27471a() {
        if (this.f45537h.get()) {
            TXCLog.m29913w("TXSWAudioDecoder", "start error: decoder have been started!");
            return;
        }
        this.f45536g.clear();
        this.f45537h.set(true);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: b */
    public void mo27465b() {
        if (!this.f45537h.get()) {
            TXCLog.m29913w("TXSWAudioDecoder", "stop error: decoder isn't starting yet!!");
            return;
        }
        this.f45536g.clear();
        TXFFAudioDecoderJNI tXFFAudioDecoderJNI = this.f45535f;
        if (tXFFAudioDecoderJNI != null) {
            tXFFAudioDecoderJNI.release();
            this.f45535f = null;
        }
        this.f45537h.set(false);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: c */
    public C12586e mo27463c() {
        if (!this.f45537h.get()) {
            TXCLog.m29913w("TXSWAudioDecoder", "find frame error: decoder isn't starting yet!!");
            return null;
        }
        this.f45531b.position(0);
        C12586e eVar = new C12586e();
        eVar.m29343a(this.f45531b);
        eVar.m29324h(this.f45532c);
        eVar.m29326g(this.f45533d);
        eVar.m29333d(this.f45531b.capacity());
        return eVar;
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27468a(C12586e eVar) {
        if (!this.f45537h.get()) {
            TXCLog.m29916e("TXSWAudioDecoder", "decode error: decoder isn't starting yet!!");
            return;
        }
        if (eVar.m29329f() == 1) {
            byte[] a = m27466a(eVar.m29340b(), eVar.m29327g());
            if (a == null) {
                this.f45538i = null;
                return;
            }
            this.f45538i = this.f45535f.decode(a, eVar.m29331e(), eVar.m29329f());
        } else if (eVar.m29329f() == 4) {
            this.f45538i = new FFDecodedFrame();
            FFDecodedFrame fFDecodedFrame = this.f45538i;
            fFDecodedFrame.data = new byte[0];
            fFDecodedFrame.flags = 4;
            fFDecodedFrame.pts = eVar.m29331e();
        }
        eVar.m29343a((ByteBuffer) null);
        eVar.m29333d(0);
        this.f45531b.position(0);
    }

    /* renamed from: a */
    private byte[] m27466a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        try {
            byteBuffer.get(bArr);
            return bArr;
        } catch (BufferUnderflowException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: d */
    public C12586e mo27462d() {
        if (!this.f45537h.get()) {
            TXCLog.m29916e("TXSWAudioDecoder", "decode error: decoder isn't starting yet!!");
            return null;
        }
        FFDecodedFrame fFDecodedFrame = this.f45538i;
        if (fFDecodedFrame == null || fFDecodedFrame.data == null) {
            return null;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.f45538i.data.length);
        allocateDirect.put(this.f45538i.data);
        allocateDirect.position(0);
        C12586e eVar = new C12586e();
        eVar.m29343a(allocateDirect);
        eVar.m29333d(this.f45538i.data.length);
        eVar.m29345a(this.f45538i.pts);
        eVar.m29336c(this.f45538i.flags);
        eVar.m29324h(this.f45532c);
        eVar.m29326g(this.f45538i.sampleRate);
        this.f45538i = null;
        return eVar;
    }
}
