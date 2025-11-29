package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.util.SparseArray;
import androidx.annotation.NonNull;

public abstract class AnimationApi<T> {
    SparseArray<BaseAnimationConfig> configs;

    public T withAlpha(@NonNull AlphaConfig alphaConfig) {
        appendConfigs(alphaConfig);
        return this;
    }

    public T withScale(@NonNull ScaleConfig scaleConfig) {
        appendConfigs(scaleConfig);
        return this;
    }

    public T withTranslation(@NonNull TranslationConfig translationConfig) {
        appendConfigs(translationConfig);
        return this;
    }

    public T withRotation(@NonNull RotationConfig rotationConfig) {
        appendConfigs(rotationConfig);
        return this;
    }

    void appendConfigs(@NonNull BaseAnimationConfig baseAnimationConfig) {
        if (this.configs == null) {
            this.configs = new SparseArray();
        }
        this.configs.delete(baseAnimationConfig.key());
        this.configs.append(baseAnimationConfig.key(), baseAnimationConfig);
    }
}
