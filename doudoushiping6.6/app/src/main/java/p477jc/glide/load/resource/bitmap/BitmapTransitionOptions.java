package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.TransitionOptions;
import p477jc.glide.request.transition.BitmapTransitionFactory;
import p477jc.glide.request.transition.DrawableCrossFadeFactory;
import p477jc.glide.request.transition.TransitionFactory;

/* renamed from: jc.glide.load.resource.bitmap.BitmapTransitionOptions */
/* loaded from: classes.dex */
public final class BitmapTransitionOptions extends TransitionOptions<BitmapTransitionOptions, Bitmap> {
    @AbstractC0208af
    public static BitmapTransitionOptions withCrossFade() {
        return new BitmapTransitionOptions().crossFade();
    }

    @AbstractC0208af
    public static BitmapTransitionOptions withCrossFade(int i) {
        return new BitmapTransitionOptions().crossFade(i);
    }

    @AbstractC0208af
    public static BitmapTransitionOptions withCrossFade(@AbstractC0208af DrawableCrossFadeFactory drawableCrossFadeFactory) {
        return new BitmapTransitionOptions().crossFade(drawableCrossFadeFactory);
    }

    @AbstractC0208af
    public static BitmapTransitionOptions withCrossFade(@AbstractC0208af DrawableCrossFadeFactory.Builder builder) {
        return new BitmapTransitionOptions().crossFade(builder);
    }

    @AbstractC0208af
    public static BitmapTransitionOptions withWrapped(@AbstractC0208af TransitionFactory<Drawable> transitionFactory) {
        return new BitmapTransitionOptions().transitionUsing(transitionFactory);
    }

    @AbstractC0208af
    public static BitmapTransitionOptions with(@AbstractC0208af TransitionFactory<Bitmap> transitionFactory) {
        return new BitmapTransitionOptions().transition(transitionFactory);
    }

    @AbstractC0208af
    public BitmapTransitionOptions crossFade() {
        return crossFade(new DrawableCrossFadeFactory.Builder());
    }

    @AbstractC0208af
    public BitmapTransitionOptions crossFade(int i) {
        return crossFade(new DrawableCrossFadeFactory.Builder(i));
    }

    @AbstractC0208af
    public BitmapTransitionOptions crossFade(@AbstractC0208af DrawableCrossFadeFactory drawableCrossFadeFactory) {
        return transitionUsing(drawableCrossFadeFactory);
    }

    @AbstractC0208af
    public BitmapTransitionOptions transitionUsing(@AbstractC0208af TransitionFactory<Drawable> transitionFactory) {
        return transition(new BitmapTransitionFactory(transitionFactory));
    }

    @AbstractC0208af
    public BitmapTransitionOptions crossFade(@AbstractC0208af DrawableCrossFadeFactory.Builder builder) {
        return transitionUsing(builder.build());
    }
}
