package p477jc.glide.request;

import p477jc.glide.load.DataSource;
import p477jc.glide.load.engine.GlideException;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.request.ResourceCallback */
/* loaded from: classes.dex */
public interface ResourceCallback {
    void onLoadFailed(GlideException glideException);

    void onResourceReady(Resource<?> resource, DataSource dataSource);
}
