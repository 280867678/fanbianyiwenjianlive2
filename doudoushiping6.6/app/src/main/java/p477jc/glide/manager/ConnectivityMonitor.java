package p477jc.glide.manager;

/* renamed from: jc.glide.manager.ConnectivityMonitor */
/* loaded from: classes.dex */
public interface ConnectivityMonitor extends LifecycleListener {

    /* renamed from: jc.glide.manager.ConnectivityMonitor$ConnectivityListener */
    /* loaded from: classes.dex */
    public interface ConnectivityListener {
        void onConnectivityChanged(boolean z);
    }
}
