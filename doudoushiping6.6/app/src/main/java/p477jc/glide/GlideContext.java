package p477jc.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0225au;
import android.widget.ImageView;
import java.util.Map;
import p477jc.glide.load.engine.Engine;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.ImageViewTargetFactory;
import p477jc.glide.request.target.ViewTarget;

/* renamed from: jc.glide.GlideContext */
/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {
    @AbstractC0225au
    static final TransitionOptions<?, ?> DEFAULT_TRANSITION_OPTIONS = new GenericTransitionOptions();
    private final ArrayPool arrayPool;
    private final RequestOptions defaultRequestOptions;
    private final Map<Class<?>, TransitionOptions<?, ?>> defaultTransitionOptions;
    private final Engine engine;
    private final ImageViewTargetFactory imageViewTargetFactory;
    private final int logLevel;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Registry registry;

    public GlideContext(@AbstractC0208af Context context, @AbstractC0208af ArrayPool arrayPool, @AbstractC0208af Registry registry, @AbstractC0208af ImageViewTargetFactory imageViewTargetFactory, @AbstractC0208af RequestOptions requestOptions, @AbstractC0208af Map<Class<?>, TransitionOptions<?, ?>> map, @AbstractC0208af Engine engine, int i) {
        super(context.getApplicationContext());
        this.arrayPool = arrayPool;
        this.registry = registry;
        this.imageViewTargetFactory = imageViewTargetFactory;
        this.defaultRequestOptions = requestOptions;
        this.defaultTransitionOptions = map;
        this.engine = engine;
        this.logLevel = i;
    }

    public RequestOptions getDefaultRequestOptions() {
        return this.defaultRequestOptions;
    }

    @AbstractC0208af
    public <T> TransitionOptions<?, T> getDefaultTransitionOptions(@AbstractC0208af Class<T> cls) {
        TransitionOptions<?, T> transitionOptions = (TransitionOptions<?, T>) this.defaultTransitionOptions.get(cls);
        if (transitionOptions == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.defaultTransitionOptions.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    transitionOptions = (TransitionOptions<?, T>) entry.getValue();
                }
            }
        }
        return transitionOptions == null ? (TransitionOptions<?, T>) DEFAULT_TRANSITION_OPTIONS : transitionOptions;
    }

    @AbstractC0208af
    public <X> ViewTarget<ImageView, X> buildImageViewTarget(@AbstractC0208af ImageView imageView, @AbstractC0208af Class<X> cls) {
        return this.imageViewTargetFactory.buildTarget(imageView, cls);
    }

    @AbstractC0208af
    public Handler getMainHandler() {
        return this.mainHandler;
    }

    @AbstractC0208af
    public Engine getEngine() {
        return this.engine;
    }

    @AbstractC0208af
    public Registry getRegistry() {
        return this.registry;
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    @AbstractC0208af
    public ArrayPool getArrayPool() {
        return this.arrayPool;
    }
}
