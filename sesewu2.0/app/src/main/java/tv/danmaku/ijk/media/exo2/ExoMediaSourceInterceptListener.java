package tv.danmaku.ijk.media.exo2;

import java.io.File;
import java.util.Map;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.TransferListener;
import tencent.p804z5.AbstractC7134d0;

/* loaded from: classes.dex */
public interface ExoMediaSourceInterceptListener {
    AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z);

    AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file);
}
