package p477jc.glide;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.util.Set;
import p477jc.glide.manager.RequestManagerRetriever;
import p477jc.glide.module.AppGlideModule;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.glide.GeneratedAppGlideModule */
/* loaded from: classes.dex */
public abstract class GeneratedAppGlideModule extends AppGlideModule {
    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public abstract Set<Class<?>> getExcludedModuleClasses();

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    public RequestManagerRetriever.RequestManagerFactory getRequestManagerFactory() {
        return null;
    }

    GeneratedAppGlideModule() {
    }
}
