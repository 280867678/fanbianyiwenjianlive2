package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.support.annotation.NonNull;
import android.util.SparseArray;

public abstract class AnimationApi<T> {
    SparseArray<BaseAnimationConfig> configs;

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationApi<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public T withAlpha(@NonNull AlphaConfig alphaConfig) {
        appendConfigs(alphaConfig);
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationApi<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public T withScale(@NonNull ScaleConfig scaleConfig) {
        appendConfigs(scaleConfig);
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationApi<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public T withTranslation(@NonNull TranslationConfig translationConfig) {
        appendConfigs(translationConfig);
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationApi<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public T withRotation(@NonNull RotationConfig rotationConfig) {
        appendConfigs(rotationConfig);
        return this;
    }

    /* access modifiers changed from: package-private */
    public void appendConfigs(@NonNull BaseAnimationConfig baseAnimationConfig) {
        if (this.configs == null) {
            this.configs = new SparseArray<>();
        }
        this.configs.delete(baseAnimationConfig.key());
        this.configs.append(baseAnimationConfig.key(), baseAnimationConfig);
    }
}
