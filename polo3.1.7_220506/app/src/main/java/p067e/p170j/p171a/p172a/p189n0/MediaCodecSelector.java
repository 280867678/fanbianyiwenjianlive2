package p067e.p170j.p171a.p172a.p189n0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.Collections;
import java.util.List;

/* renamed from: e.j.a.a.n0.b */
/* loaded from: classes.dex */
public interface MediaCodecSelector {

    /* renamed from: a */
    public static final MediaCodecSelector f14816a = new C4474a();

    /* compiled from: MediaCodecSelector.java */
    /* renamed from: e.j.a.a.n0.b$b */
    /* loaded from: classes.dex */
    public static class C4475b implements MediaCodecSelector {
        @Override // p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector
        /* renamed from: a */
        public List<MediaCodecInfo> mo7765a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m19132b(str, z);
        }

        @Override // p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector
        @Nullable
        /* renamed from: a */
        public MediaCodecInfo mo7766a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m19142a();
        }
    }

    static {
        new C4475b();
    }

    @Nullable
    /* renamed from: a */
    MediaCodecInfo mo7766a() throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    List<MediaCodecInfo> mo7765a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException;

    /* compiled from: MediaCodecSelector.java */
    /* renamed from: e.j.a.a.n0.b$a */
    /* loaded from: classes.dex */
    public static class C4474a implements MediaCodecSelector {
        @Override // p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector
        /* renamed from: a */
        public List<MediaCodecInfo> mo7765a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            List<MediaCodecInfo> b = MediaCodecUtil.m19132b(str, z);
            if (b.isEmpty()) {
                return Collections.emptyList();
            }
            return Collections.singletonList(b.get(0));
        }

        @Override // p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector
        @Nullable
        /* renamed from: a */
        public MediaCodecInfo mo7766a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m19142a();
        }
    }
}
