package e.j.a.a.n0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.Collections;
import java.util.List;

/* compiled from: MediaCodecSelector.java */
/* loaded from: classes.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f9796a = new a();

    /* compiled from: MediaCodecSelector.java */
    /* renamed from: e.j.a.a.n0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0095b implements b {
        @Override // e.j.a.a.n0.b
        public List<e.j.a.a.n0.a> a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.b(str, z);
        }

        @Override // e.j.a.a.n0.b
        @Nullable
        public e.j.a.a.n0.a a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.a();
        }
    }

    static {
        new C0095b();
    }

    @Nullable
    e.j.a.a.n0.a a() throws MediaCodecUtil.DecoderQueryException;

    List<e.j.a.a.n0.a> a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException;

    /* compiled from: MediaCodecSelector.java */
    /* loaded from: classes.dex */
    public static class a implements b {
        @Override // e.j.a.a.n0.b
        public List<e.j.a.a.n0.a> a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            List<e.j.a.a.n0.a> b2 = MediaCodecUtil.b(str, z);
            if (b2.isEmpty()) {
                return Collections.emptyList();
            }
            return Collections.singletonList(b2.get(0));
        }

        @Override // e.j.a.a.n0.b
        @Nullable
        public e.j.a.a.n0.a a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.a();
        }
    }
}
