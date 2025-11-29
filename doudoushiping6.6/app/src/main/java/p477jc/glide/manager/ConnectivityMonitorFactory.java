package p477jc.glide.manager;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.manager.ConnectivityMonitor;

/* renamed from: jc.glide.manager.ConnectivityMonitorFactory */
/* loaded from: classes.dex */
public interface ConnectivityMonitorFactory {
    @AbstractC0208af
    ConnectivityMonitor build(@AbstractC0208af Context context, @AbstractC0208af ConnectivityMonitor.ConnectivityListener connectivityListener);
}
