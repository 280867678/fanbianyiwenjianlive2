package e.j.a.a.s0;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.j0.g;
import java.nio.ByteBuffer;

/* compiled from: SimpleSubtitleDecoder.java */
/* loaded from: classes.dex */
public abstract class c extends g<h, i, SubtitleDecoderException> implements f {
    public c(String str) {
        super(new h[2], new i[2]);
        a(1024);
    }

    public abstract e a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException;

    @Override // e.j.a.a.s0.f
    public void a(long j) {
    }

    @Override // e.j.a.a.j0.g
    public final h d() {
        return new h();
    }

    @Override // e.j.a.a.j0.g
    public final i e() {
        return new d(this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.j0.g
    public final SubtitleDecoderException a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    public final void a(i iVar) {
        super.a((c) iVar);
    }

    public final SubtitleDecoderException a(h hVar, i iVar, boolean z) {
        try {
            ByteBuffer byteBuffer = hVar.f9096d;
            iVar.a(hVar.f9097e, a(byteBuffer.array(), byteBuffer.limit(), z), hVar.f10393g);
            iVar.c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e2) {
            return e2;
        }
    }
}
