package p477jc.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import android.view.View;
import com.alipay.sdk.util.C2794j;
import java.io.File;
import java.net.URL;
import p477jc.glide.load.engine.DiskCacheStrategy;
import p477jc.glide.load.resource.gif.GifDrawable;
import p477jc.glide.manager.ConnectivityMonitor;
import p477jc.glide.manager.ConnectivityMonitorFactory;
import p477jc.glide.manager.Lifecycle;
import p477jc.glide.manager.LifecycleListener;
import p477jc.glide.manager.RequestManagerTreeNode;
import p477jc.glide.manager.RequestTracker;
import p477jc.glide.manager.TargetTracker;
import p477jc.glide.request.Request;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.Target;
import p477jc.glide.request.target.ViewTarget;
import p477jc.glide.request.transition.Transition;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.RequestManager */
/* loaded from: classes.dex */
public class RequestManager implements ModelTypes<RequestBuilder<Drawable>>, LifecycleListener {
    private static final RequestOptions DECODE_TYPE_BITMAP = RequestOptions.decodeTypeOf(Bitmap.class).lock();
    private static final RequestOptions DECODE_TYPE_GIF = RequestOptions.decodeTypeOf(GifDrawable.class).lock();
    private static final RequestOptions DOWNLOAD_ONLY_OPTIONS = RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.DATA).priority(Priority.LOW).skipMemoryCache(true);
    private final Runnable addSelfToLifecycle;
    private final ConnectivityMonitor connectivityMonitor;
    protected final Context context;
    protected final Glide glide;
    final Lifecycle lifecycle;
    private final Handler mainHandler;
    private RequestOptions requestOptions;
    private final RequestTracker requestTracker;
    private final TargetTracker targetTracker;
    private final RequestManagerTreeNode treeNode;

    public RequestManager(@AbstractC0208af Glide glide, @AbstractC0208af Lifecycle lifecycle, @AbstractC0208af RequestManagerTreeNode requestManagerTreeNode, @AbstractC0208af Context context) {
        this(glide, lifecycle, requestManagerTreeNode, new RequestTracker(), glide.getConnectivityMonitorFactory(), context);
    }

    RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, RequestTracker requestTracker, ConnectivityMonitorFactory connectivityMonitorFactory, Context context) {
        this.targetTracker = new TargetTracker();
        this.addSelfToLifecycle = new Runnable() { // from class: jc.glide.RequestManager.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.this.lifecycle.addListener(RequestManager.this);
            }
        };
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.glide = glide;
        this.lifecycle = lifecycle;
        this.treeNode = requestManagerTreeNode;
        this.requestTracker = requestTracker;
        this.context = context;
        this.connectivityMonitor = connectivityMonitorFactory.build(context.getApplicationContext(), new RequestManagerConnectivityListener(requestTracker));
        if (Util.isOnBackgroundThread()) {
            this.mainHandler.post(this.addSelfToLifecycle);
        } else {
            lifecycle.addListener(this);
        }
        lifecycle.addListener(this.connectivityMonitor);
        setRequestOptions(glide.getGlideContext().getDefaultRequestOptions());
        glide.registerRequestManager(this);
    }

    protected void setRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        this.requestOptions = requestOptions.clone().autoClone();
    }

    private void updateRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        this.requestOptions = this.requestOptions.apply(requestOptions);
    }

    @AbstractC0208af
    public RequestManager applyDefaultRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        updateRequestOptions(requestOptions);
        return this;
    }

    @AbstractC0208af
    public RequestManager setDefaultRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        setRequestOptions(requestOptions);
        return this;
    }

    public boolean isPaused() {
        Util.assertMainThread();
        return this.requestTracker.isPaused();
    }

    public void pauseRequests() {
        Util.assertMainThread();
        this.requestTracker.pauseRequests();
    }

    public void pauseAllRequests() {
        Util.assertMainThread();
        this.requestTracker.pauseAllRequests();
    }

    public void pauseRequestsRecursive() {
        Util.assertMainThread();
        pauseRequests();
        for (RequestManager requestManager : this.treeNode.getDescendants()) {
            requestManager.pauseRequests();
        }
    }

    public void resumeRequests() {
        Util.assertMainThread();
        this.requestTracker.resumeRequests();
    }

    public void resumeRequestsRecursive() {
        Util.assertMainThread();
        resumeRequests();
        for (RequestManager requestManager : this.treeNode.getDescendants()) {
            requestManager.resumeRequests();
        }
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStart() {
        resumeRequests();
        this.targetTracker.onStart();
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStop() {
        pauseRequests();
        this.targetTracker.onStop();
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onDestroy() {
        this.targetTracker.onDestroy();
        for (Target<?> target : this.targetTracker.getAll()) {
            clear(target);
        }
        this.targetTracker.clear();
        this.requestTracker.clearRequests();
        this.lifecycle.removeListener(this);
        this.lifecycle.removeListener(this.connectivityMonitor);
        this.mainHandler.removeCallbacks(this.addSelfToLifecycle);
        this.glide.unregisterRequestManager(this);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Bitmap> asBitmap() {
        return m14659as(Bitmap.class).apply(DECODE_TYPE_BITMAP);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<GifDrawable> asGif() {
        return m14659as(GifDrawable.class).apply(DECODE_TYPE_GIF);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> asDrawable() {
        return m14659as(Drawable.class);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag Bitmap bitmap) {
        return asDrawable().load(bitmap);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag Drawable drawable) {
        return asDrawable().load(drawable);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag String str) {
        return asDrawable().load(str);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag Uri uri) {
        return asDrawable().load(uri);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag File file) {
        return asDrawable().load(file);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag @AbstractC0242p @AbstractC0212aj Integer num) {
        return asDrawable().load(num);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0236j
    @Deprecated
    public RequestBuilder<Drawable> load(@AbstractC0209ag URL url) {
        return asDrawable().load(url);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag byte[] bArr) {
        return asDrawable().load(bArr);
    }

    @Override // p477jc.glide.ModelTypes
    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<Drawable> load(@AbstractC0209ag Object obj) {
        return asDrawable().load(obj);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<File> downloadOnly() {
        return m14659as(File.class).apply(DOWNLOAD_ONLY_OPTIONS);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<File> download(@AbstractC0209ag Object obj) {
        return downloadOnly().load(obj);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestBuilder<File> asFile() {
        return m14659as(File.class).apply(RequestOptions.skipMemoryCacheOf(true));
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: as */
    public <ResourceType> RequestBuilder<ResourceType> m14659as(@AbstractC0208af Class<ResourceType> cls) {
        return new RequestBuilder<>(this.glide, this, cls, this.context);
    }

    public void clear(@AbstractC0208af View view) {
        clear(new ClearTarget(view));
    }

    public void clear(@AbstractC0209ag final Target<?> target) {
        if (target != null) {
            if (Util.isOnMainThread()) {
                untrackOrDelegate(target);
            } else {
                this.mainHandler.post(new Runnable() { // from class: jc.glide.RequestManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        RequestManager.this.clear(target);
                    }
                });
            }
        }
    }

    private void untrackOrDelegate(@AbstractC0208af Target<?> target) {
        if (!untrack(target) && !this.glide.removeFromManagers(target) && target.getRequest() != null) {
            Request request = target.getRequest();
            target.setRequest(null);
            request.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean untrack(@AbstractC0208af Target<?> target) {
        Request request = target.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.requestTracker.clearRemoveAndRecycle(request)) {
            return false;
        }
        this.targetTracker.untrack(target);
        target.setRequest(null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void track(@AbstractC0208af Target<?> target, @AbstractC0208af Request request) {
        this.targetTracker.track(target);
        this.requestTracker.runRequest(request);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestOptions getDefaultRequestOptions() {
        return this.requestOptions;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public <T> TransitionOptions<?, T> getDefaultTransitionOptions(Class<T> cls) {
        return this.glide.getGlideContext().getDefaultTransitionOptions(cls);
    }

    public String toString() {
        return super.toString() + "{tracker=" + this.requestTracker + ", treeNode=" + this.treeNode + C2794j.f5766d;
    }

    /* renamed from: jc.glide.RequestManager$RequestManagerConnectivityListener */
    /* loaded from: classes.dex */
    private static class RequestManagerConnectivityListener implements ConnectivityMonitor.ConnectivityListener {
        private final RequestTracker requestTracker;

        RequestManagerConnectivityListener(@AbstractC0208af RequestTracker requestTracker) {
            this.requestTracker = requestTracker;
        }

        @Override // p477jc.glide.manager.ConnectivityMonitor.ConnectivityListener
        public void onConnectivityChanged(boolean z) {
            if (z) {
                this.requestTracker.restartRequests();
            }
        }
    }

    /* renamed from: jc.glide.RequestManager$ClearTarget */
    /* loaded from: classes.dex */
    private static class ClearTarget extends ViewTarget<View, Object> {
        @Override // p477jc.glide.request.target.Target
        public void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition<? super Object> transition) {
        }

        ClearTarget(@AbstractC0208af View view) {
            super(view);
        }
    }
}
