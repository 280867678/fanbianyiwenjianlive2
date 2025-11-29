package p477jc.glide.load.resource.gif;

import p477jc.glide.load.DecodeFormat;
import p477jc.glide.load.Option;

/* renamed from: jc.glide.load.resource.gif.GifOptions */
/* loaded from: classes.dex */
public final class GifOptions {
    public static final Option<DecodeFormat> DECODE_FORMAT = Option.memory("GifOptions.DecodeFormat", DecodeFormat.DEFAULT);
    public static final Option<Boolean> DISABLE_ANIMATION = Option.memory("GifOptions.DisableAnimation", false);

    private GifOptions() {
    }
}
