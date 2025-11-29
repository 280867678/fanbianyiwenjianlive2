package p477jc.glide.request;

import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.engine.GlideException;
import p477jc.glide.request.target.Target;

/* renamed from: jc.glide.request.RequestListener */
/* loaded from: classes.dex */
public interface RequestListener<R> {
    boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<R> target, boolean z);

    boolean onResourceReady(R r, Object obj, Target<R> target, DataSource dataSource, boolean z);
}
