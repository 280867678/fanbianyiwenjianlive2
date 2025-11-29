package p477jc.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.TransitionOptions;
import p477jc.glide.request.transition.DrawableCrossFadeFactory;
import p477jc.glide.request.transition.TransitionFactory;

/* renamed from: jc.glide.load.resource.drawable.DrawableTransitionOptions */
/* loaded from: classes.dex */
public final class DrawableTransitionOptions extends TransitionOptions<DrawableTransitionOptions, Drawable> {
    @AbstractC0208af
    public static DrawableTransitionOptions withCrossFade() {
        return new DrawableTransitionOptions().crossFade();
    }

    @AbstractC0208af
    public static DrawableTransitionOptions withCrossFade(int i) {
        return new DrawableTransitionOptions().crossFade(i);
    }

    @AbstractC0208af
    public static DrawableTransitionOptions withCrossFade(@AbstractC0208af DrawableCrossFadeFactory drawableCrossFadeFactory) {
        return new DrawableTransitionOptions().crossFade(drawableCrossFadeFactory);
    }

    @AbstractC0208af
    public static DrawableTransitionOptions withCrossFade(@AbstractC0208af DrawableCrossFadeFactory.Builder builder) {
        return new DrawableTransitionOptions().crossFade(builder);
    }

    @AbstractC0208af
    public static DrawableTransitionOptions with(@AbstractC0208af TransitionFactory<Drawable> transitionFactory) {
        return new DrawableTransitionOptions().transition(transitionFactory);
    }

    @AbstractC0208af
    public DrawableTransitionOptions crossFade() {
        return crossFade(new DrawableCrossFadeFactory.Builder());
    }

    @AbstractC0208af
    public DrawableTransitionOptions crossFade(int i) {
        return crossFade(new DrawableCrossFadeFactory.Builder(i));
    }

    @AbstractC0208af
    public DrawableTransitionOptions crossFade(@AbstractC0208af DrawableCrossFadeFactory drawableCrossFadeFactory) {
        return transition(drawableCrossFadeFactory);
    }

    @AbstractC0208af
    public DrawableTransitionOptions crossFade(@AbstractC0208af DrawableCrossFadeFactory.Builder builder) {
        return crossFade(builder.build());
    }
}
