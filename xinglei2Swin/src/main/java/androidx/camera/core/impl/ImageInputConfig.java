package androidx.camera.core.impl;

import androidx.camera.core.impl.Config.Option;

public interface ImageInputConfig {
    public static final Option<Integer> OPTION_INPUT_FORMAT = Option.create("camerax.core.imageInput.inputFormat", Integer.TYPE);

    int getInputFormat();
}
