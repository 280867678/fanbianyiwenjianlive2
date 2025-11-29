package com.bumptech.glide.manager;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* loaded from: classes3.dex */
public interface ConnectivityMonitorFactory {
    @AbstractC0208af
    ConnectivityMonitor build(@AbstractC0208af Context context, @AbstractC0208af ConnectivityMonitor.ConnectivityListener connectivityListener);
}
