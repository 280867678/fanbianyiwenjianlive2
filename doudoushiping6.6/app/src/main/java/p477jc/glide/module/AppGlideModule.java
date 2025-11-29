package p477jc.glide.module;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.GlideBuilder;

/* renamed from: jc.glide.module.AppGlideModule */
/* loaded from: classes.dex */
public abstract class AppGlideModule extends LibraryGlideModule implements AppliesOptions {
    @Override // p477jc.glide.module.AppliesOptions
    public void applyOptions(@AbstractC0208af Context context, @AbstractC0208af GlideBuilder glideBuilder) {
    }

    public boolean isManifestParsingEnabled() {
        return true;
    }
}
