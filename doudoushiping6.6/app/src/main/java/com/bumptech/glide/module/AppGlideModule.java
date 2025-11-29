package com.bumptech.glide.module;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.GlideBuilder;

/* loaded from: classes3.dex */
public abstract class AppGlideModule extends LibraryGlideModule implements AppliesOptions {
    public void applyOptions(@AbstractC0208af Context context, @AbstractC0208af GlideBuilder glideBuilder) {
    }

    public boolean isManifestParsingEnabled() {
        return true;
    }
}
