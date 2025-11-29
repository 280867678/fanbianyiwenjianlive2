package tencent.p804z5;

import android.util.SparseArray;
import tencent.p120d5.ExtractorsFactory;
import tencent.p712w6.AbstractC6127k;
import tencent.p804z5.ProgressiveMediaSource;

/* renamed from: tencent.z5.t */
/* loaded from: classes.dex */
public final class DefaultMediaSourceFactory implements MediaSourceFactory {

    /* renamed from: a */
    public final AbstractC6127k.AbstractC6128a f27213a;

    /* renamed from: b */
    public final SparseArray<MediaSourceFactory> f27214b;

    /* renamed from: c */
    public final int[] f27215c;

    public DefaultMediaSourceFactory(AbstractC6127k.AbstractC6128a aVar, ExtractorsFactory jVar) {
        this.f27213a = aVar;
        SparseArray<MediaSourceFactory> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(AbstractC6127k.AbstractC6128a.class).newInstance(aVar));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(AbstractC6127k.AbstractC6128a.class).newInstance(aVar));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(AbstractC6127k.AbstractC6128a.class).newInstance(aVar));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new ProgressiveMediaSource.C7151b(aVar, jVar));
        this.f27214b = sparseArray;
        this.f27215c = new int[sparseArray.size()];
        for (int i = 0; i < this.f27214b.size(); i++) {
            this.f27215c[i] = this.f27214b.keyAt(i);
        }
    }
}
