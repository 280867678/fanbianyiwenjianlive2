package androidx.databinding;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.Choreographer.FrameCallback;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnAttachStateChangeListener;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.databinding.CallbackRegistry.NotifierCallback;
import androidx.databinding.Observable.OnPropertyChangedCallback;
import androidx.databinding.ObservableList.OnListChangedCallback;
import androidx.databinding.ObservableMap.OnMapChangedCallback;
import androidx.databinding.library.R;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

public abstract class ViewDataBinding extends BaseObservable {
    private static final int BINDING_NUMBER_START = 8;
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final CreateWeakListener CREATE_LIST_LISTENER = new CreateWeakListener() {
        public WeakListener create(ViewDataBinding viewDataBinding, int i) {
            return new WeakListListener(viewDataBinding, i).getListener();
        }
    };
    private static final CreateWeakListener CREATE_LIVE_DATA_LISTENER = new CreateWeakListener() {
        public WeakListener create(ViewDataBinding viewDataBinding, int i) {
            return new LiveDataListener(viewDataBinding, i).getListener();
        }
    };
    private static final CreateWeakListener CREATE_MAP_LISTENER = new CreateWeakListener() {
        public WeakListener create(ViewDataBinding viewDataBinding, int i) {
            return new WeakMapListener(viewDataBinding, i).getListener();
        }
    };
    private static final CreateWeakListener CREATE_PROPERTY_LISTENER = new CreateWeakListener() {
        public WeakListener create(ViewDataBinding viewDataBinding, int i) {
            return new WeakPropertyListener(viewDataBinding, i).getListener();
        }
    };
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final NotifierCallback<OnRebindCallback, ViewDataBinding, Void> REBIND_NOTIFIER = new NotifierCallback<OnRebindCallback, ViewDataBinding, Void>() {
        public void onNotifyCallback(OnRebindCallback onRebindCallback, ViewDataBinding viewDataBinding, int i, Void voidR) {
            if (i != 1) {
                if (i == 2) {
                    onRebindCallback.onCanceled(viewDataBinding);
                } else if (i == 3) {
                    onRebindCallback.onBound(viewDataBinding);
                }
            } else if (onRebindCallback.onPreBind(viewDataBinding) == null) {
                viewDataBinding.mRebindHalted = true;
            }
        }
    };
    private static final int REBOUND = 3;
    private static final OnAttachStateChangeListener ROOT_REATTACHED_LISTENER;
    static int SDK_INT = VERSION.SDK_INT;
    private static final boolean USE_CHOREOGRAPHER = (SDK_INT >= 16);
    private static final ReferenceQueue<ViewDataBinding> sReferenceQueue = new ReferenceQueue();
    protected final DataBindingComponent mBindingComponent;
    private Choreographer mChoreographer;
    private ViewDataBinding mContainingBinding;
    private final FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private LifecycleOwner mLifecycleOwner;
    private WeakListener[] mLocalFieldObservers;
    private OnStartListener mOnStartListener;
    private boolean mPendingRebind;
    private CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;

    private interface CreateWeakListener {
        WeakListener create(ViewDataBinding viewDataBinding, int i);
    }

    protected static class IncludedLayouts {
        public final int[][] indexes;
        public final int[][] layoutIds;
        public final String[][] layouts;

        public IncludedLayouts(int i) {
            this.layouts = new String[i][];
            this.indexes = new int[i][];
            this.layoutIds = new int[i][];
        }

        public void setIncludes(int i, String[] strArr, int[] iArr, int[] iArr2) {
            this.layouts[i] = strArr;
            this.indexes[i] = iArr;
            this.layoutIds[i] = iArr2;
        }
    }

    private interface ObservableReference<T> {
        void addListener(T t);

        WeakListener<T> getListener();

        void removeListener(T t);

        void setLifecycleOwner(LifecycleOwner lifecycleOwner);
    }

    private static class LiveDataListener implements Observer, ObservableReference<LiveData<?>> {
        LifecycleOwner mLifecycleOwner;
        final WeakListener<LiveData<?>> mListener;

        public LiveDataListener(ViewDataBinding viewDataBinding, int i) {
            this.mListener = new WeakListener(viewDataBinding, i, this);
        }

        public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
            LiveData liveData = (LiveData) this.mListener.getTarget();
            if (liveData != null) {
                if (this.mLifecycleOwner != null) {
                    liveData.removeObserver(this);
                }
                if (lifecycleOwner != null) {
                    liveData.observe(lifecycleOwner, this);
                }
            }
            this.mLifecycleOwner = lifecycleOwner;
        }

        public WeakListener<LiveData<?>> getListener() {
            return this.mListener;
        }

        public void addListener(LiveData<?> liveData) {
            LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
            if (lifecycleOwner != null) {
                liveData.observe(lifecycleOwner, this);
            }
        }

        public void removeListener(LiveData<?> liveData) {
            liveData.removeObserver(this);
        }

        public void onChanged(@Nullable Object obj) {
            obj = this.mListener.getBinder();
            if (obj != null) {
                WeakListener weakListener = this.mListener;
                obj.handleFieldChange(weakListener.mLocalFieldId, weakListener.getTarget(), 0);
            }
        }
    }

    static class OnStartListener implements LifecycleObserver {
        final WeakReference<ViewDataBinding> mBinding;

        private OnStartListener(ViewDataBinding viewDataBinding) {
            this.mBinding = new WeakReference(viewDataBinding);
        }

        @OnLifecycleEvent(Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) this.mBinding.get();
            if (viewDataBinding != null) {
                viewDataBinding.executePendingBindings();
            }
        }
    }

    protected static abstract class PropertyChangedInverseListener extends OnPropertyChangedCallback implements InverseBindingListener {
        final int mPropertyId;

        public PropertyChangedInverseListener(int i) {
            this.mPropertyId = i;
        }

        public void onPropertyChanged(Observable observable, int i) {
            if (i == this.mPropertyId || i == 0) {
                onChange();
            }
        }
    }

    private static class WeakListListener extends OnListChangedCallback implements ObservableReference<ObservableList> {
        final WeakListener<ObservableList> mListener;

        public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        }

        public WeakListListener(ViewDataBinding viewDataBinding, int i) {
            this.mListener = new WeakListener(viewDataBinding, i, this);
        }

        public WeakListener<ObservableList> getListener() {
            return this.mListener;
        }

        public void addListener(ObservableList observableList) {
            observableList.addOnListChangedCallback(this);
        }

        public void removeListener(ObservableList observableList) {
            observableList.removeOnListChangedCallback(this);
        }

        public void onChanged(ObservableList observableList) {
            ViewDataBinding binder = this.mListener.getBinder();
            if (binder != null) {
                ObservableList observableList2 = (ObservableList) this.mListener.getTarget();
                if (observableList2 == observableList) {
                    binder.handleFieldChange(this.mListener.mLocalFieldId, observableList2, 0);
                }
            }
        }

        public void onItemRangeChanged(ObservableList observableList, int i, int i2) {
            onChanged(observableList);
        }

        public void onItemRangeInserted(ObservableList observableList, int i, int i2) {
            onChanged(observableList);
        }

        public void onItemRangeMoved(ObservableList observableList, int i, int i2, int i3) {
            onChanged(observableList);
        }

        public void onItemRangeRemoved(ObservableList observableList, int i, int i2) {
            onChanged(observableList);
        }
    }

    private static class WeakListener<T> extends WeakReference<ViewDataBinding> {
        protected final int mLocalFieldId;
        private final ObservableReference<T> mObservable;
        private T mTarget;

        public WeakListener(ViewDataBinding viewDataBinding, int i, ObservableReference<T> observableReference) {
            super(viewDataBinding, ViewDataBinding.sReferenceQueue);
            this.mLocalFieldId = i;
            this.mObservable = observableReference;
        }

        public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
            this.mObservable.setLifecycleOwner(lifecycleOwner);
        }

        public void setTarget(T t) {
            unregister();
            this.mTarget = t;
            t = this.mTarget;
            if (t != null) {
                this.mObservable.addListener(t);
            }
        }

        public boolean unregister() {
            boolean z;
            Object obj = this.mTarget;
            if (obj != null) {
                this.mObservable.removeListener(obj);
                z = true;
            } else {
                z = false;
            }
            this.mTarget = null;
            return z;
        }

        public T getTarget() {
            return this.mTarget;
        }

        protected ViewDataBinding getBinder() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) get();
            if (viewDataBinding == null) {
                unregister();
            }
            return viewDataBinding;
        }
    }

    private static class WeakMapListener extends OnMapChangedCallback implements ObservableReference<ObservableMap> {
        final WeakListener<ObservableMap> mListener;

        public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        }

        public WeakMapListener(ViewDataBinding viewDataBinding, int i) {
            this.mListener = new WeakListener(viewDataBinding, i, this);
        }

        public WeakListener<ObservableMap> getListener() {
            return this.mListener;
        }

        public void addListener(ObservableMap observableMap) {
            observableMap.addOnMapChangedCallback(this);
        }

        public void removeListener(ObservableMap observableMap) {
            observableMap.removeOnMapChangedCallback(this);
        }

        public void onMapChanged(ObservableMap observableMap, Object obj) {
            obj = this.mListener.getBinder();
            if (obj == null) {
                return;
            }
            if (observableMap == this.mListener.getTarget()) {
                obj.handleFieldChange(this.mListener.mLocalFieldId, observableMap, 0);
            }
        }
    }

    private static class WeakPropertyListener extends OnPropertyChangedCallback implements ObservableReference<Observable> {
        final WeakListener<Observable> mListener;

        public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        }

        public WeakPropertyListener(ViewDataBinding viewDataBinding, int i) {
            this.mListener = new WeakListener(viewDataBinding, i, this);
        }

        public WeakListener<Observable> getListener() {
            return this.mListener;
        }

        public void addListener(Observable observable) {
            observable.addOnPropertyChangedCallback(this);
        }

        public void removeListener(Observable observable) {
            observable.removeOnPropertyChangedCallback(this);
        }

        public void onPropertyChanged(Observable observable, int i) {
            ViewDataBinding binder = this.mListener.getBinder();
            if (binder != null && ((Observable) this.mListener.getTarget()) == observable) {
                binder.handleFieldChange(this.mListener.mLocalFieldId, observable, i);
            }
        }
    }

    protected abstract void executeBindings();

    public abstract boolean hasPendingBindings();

    public abstract void invalidateAll();

    protected abstract boolean onFieldChange(int i, Object obj, int i2);

    public abstract boolean setVariable(int i, @Nullable Object obj);

    static {
        if (VERSION.SDK_INT < 19) {
            ROOT_REATTACHED_LISTENER = null;
        } else {
            ROOT_REATTACHED_LISTENER = new OnAttachStateChangeListener() {
                public void onViewDetachedFromWindow(View view) {
                }

                @TargetApi(19)
                public void onViewAttachedToWindow(View view) {
                    ViewDataBinding.getBinding(view).mRebindRunnable.run();
                    view.removeOnAttachStateChangeListener(this);
                }
            };
        }
    }

    protected ViewDataBinding(DataBindingComponent dataBindingComponent, View view, int i) {
        this.mRebindRunnable = new Runnable() {
            public void run() {
                synchronized (this) {
                    ViewDataBinding.this.mPendingRebind = false;
                }
                ViewDataBinding.processReferenceQueue();
                if (VERSION.SDK_INT < 19 || ViewDataBinding.this.mRoot.isAttachedToWindow()) {
                    ViewDataBinding.this.executePendingBindings();
                    return;
                }
                ViewDataBinding.this.mRoot.removeOnAttachStateChangeListener(ViewDataBinding.ROOT_REATTACHED_LISTENER);
                ViewDataBinding.this.mRoot.addOnAttachStateChangeListener(ViewDataBinding.ROOT_REATTACHED_LISTENER);
            }
        };
        this.mPendingRebind = false;
        this.mRebindHalted = false;
        this.mBindingComponent = dataBindingComponent;
        this.mLocalFieldObservers = new WeakListener[i];
        this.mRoot = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        } else if (USE_CHOREOGRAPHER != null) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new FrameCallback() {
                public void doFrame(long j) {
                    ViewDataBinding.this.mRebindRunnable.run();
                }
            };
        } else {
            this.mFrameCallback = null;
            this.mUIThreadHandler = new Handler(Looper.myLooper());
        }
    }

    protected ViewDataBinding(Object obj, View view, int i) {
        this(checkAndCastToBindingComponent(obj), view, i);
    }

    private static DataBindingComponent checkAndCastToBindingComponent(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    protected void setRootTag(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    protected void setRootTag(View[] viewArr) {
        for (View tag : viewArr) {
            tag.setTag(R.id.dataBinding, this);
        }
    }

    public static int getBuildSdkInt() {
        return SDK_INT;
    }

    @MainThread
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = this.mLifecycleOwner;
        if (lifecycleOwner2 != lifecycleOwner) {
            if (lifecycleOwner2 != null) {
                lifecycleOwner2.getLifecycle().removeObserver(this.mOnStartListener);
            }
            this.mLifecycleOwner = lifecycleOwner;
            if (lifecycleOwner != null) {
                if (this.mOnStartListener == null) {
                    this.mOnStartListener = new OnStartListener();
                }
                lifecycleOwner.getLifecycle().addObserver(this.mOnStartListener);
            }
            for (WeakListener weakListener : this.mLocalFieldObservers) {
                if (weakListener != null) {
                    weakListener.setLifecycleOwner(lifecycleOwner);
                }
            }
        }
    }

    @Nullable
    public LifecycleOwner getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public void addOnRebindCallback(@NonNull OnRebindCallback onRebindCallback) {
        if (this.mRebindCallbacks == null) {
            this.mRebindCallbacks = new CallbackRegistry(REBIND_NOTIFIER);
        }
        this.mRebindCallbacks.add(onRebindCallback);
    }

    public void removeOnRebindCallback(@NonNull OnRebindCallback onRebindCallback) {
        CallbackRegistry callbackRegistry = this.mRebindCallbacks;
        if (callbackRegistry != null) {
            callbackRegistry.remove(onRebindCallback);
        }
    }

    public void executePendingBindings() {
        ViewDataBinding viewDataBinding = this.mContainingBinding;
        if (viewDataBinding == null) {
            executeBindingsInternal();
        } else {
            viewDataBinding.executePendingBindings();
        }
    }

    private void executeBindingsInternal() {
        if (this.mIsExecutingPendingBindings) {
            requestRebind();
        } else if (hasPendingBindings()) {
            this.mIsExecutingPendingBindings = true;
            this.mRebindHalted = false;
            CallbackRegistry callbackRegistry = this.mRebindCallbacks;
            if (callbackRegistry != null) {
                callbackRegistry.notifyCallbacks(this, 1, null);
                if (this.mRebindHalted) {
                    this.mRebindCallbacks.notifyCallbacks(this, 2, null);
                }
            }
            if (!this.mRebindHalted) {
                executeBindings();
                CallbackRegistry callbackRegistry2 = this.mRebindCallbacks;
                if (callbackRegistry2 != null) {
                    callbackRegistry2.notifyCallbacks(this, 3, null);
                }
            }
            this.mIsExecutingPendingBindings = false;
        }
    }

    protected static void executeBindingsOn(ViewDataBinding viewDataBinding) {
        viewDataBinding.executeBindingsInternal();
    }

    void forceExecuteBindings() {
        executeBindings();
    }

    public void unbind() {
        for (WeakListener weakListener : this.mLocalFieldObservers) {
            if (weakListener != null) {
                weakListener.unregister();
            }
        }
    }

    static ViewDataBinding getBinding(View view) {
        return view != null ? (ViewDataBinding) view.getTag(R.id.dataBinding) : null;
    }

    @NonNull
    public View getRoot() {
        return this.mRoot;
    }

    private void handleFieldChange(int i, Object obj, int i2) {
        if (!(this.mInLiveDataRegisterObserver || onFieldChange(i, obj, i2) == 0)) {
            requestRebind();
        }
    }

    protected boolean unregisterFrom(int i) {
        i = this.mLocalFieldObservers[i];
        return i != 0 ? i.unregister() : false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void requestRebind() {
        /*
        r2 = this;
        r0 = r2.mContainingBinding;
        if (r0 == 0) goto L_0x0008;
    L_0x0004:
        r0.requestRebind();
        goto L_0x003b;
    L_0x0008:
        r0 = r2.mLifecycleOwner;
        if (r0 == 0) goto L_0x001d;
    L_0x000c:
        r0 = r0.getLifecycle();
        r0 = r0.getCurrentState();
        r1 = androidx.lifecycle.Lifecycle.State.STARTED;
        r0 = r0.isAtLeast(r1);
        if (r0 != 0) goto L_0x001d;
    L_0x001c:
        return;
    L_0x001d:
        monitor-enter(r2);
        r0 = r2.mPendingRebind;	 Catch:{ all -> 0x003c }
        if (r0 == 0) goto L_0x0024;
    L_0x0022:
        monitor-exit(r2);	 Catch:{ all -> 0x003c }
        return;
    L_0x0024:
        r0 = 1;
        r2.mPendingRebind = r0;	 Catch:{ all -> 0x003c }
        monitor-exit(r2);	 Catch:{ all -> 0x003c }
        r0 = USE_CHOREOGRAPHER;
        if (r0 == 0) goto L_0x0034;
    L_0x002c:
        r0 = r2.mChoreographer;
        r1 = r2.mFrameCallback;
        r0.postFrameCallback(r1);
        goto L_0x003b;
    L_0x0034:
        r0 = r2.mUIThreadHandler;
        r1 = r2.mRebindRunnable;
        r0.post(r1);
    L_0x003b:
        return;
    L_0x003c:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x003c }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.requestRebind():void");
    }

    protected Object getObservedField(int i) {
        i = this.mLocalFieldObservers[i];
        if (i == 0) {
            return 0;
        }
        return i.getTarget();
    }

    private boolean updateRegistration(int i, Object obj, CreateWeakListener createWeakListener) {
        if (obj == null) {
            return unregisterFrom(i);
        }
        WeakListener weakListener = this.mLocalFieldObservers[i];
        if (weakListener == null) {
            registerTo(i, obj, createWeakListener);
            return true;
        } else if (weakListener.getTarget() == obj) {
            return false;
        } else {
            unregisterFrom(i);
            registerTo(i, obj, createWeakListener);
            return true;
        }
    }

    protected boolean updateRegistration(int i, Observable observable) {
        return updateRegistration(i, observable, CREATE_PROPERTY_LISTENER);
    }

    protected boolean updateRegistration(int i, ObservableList observableList) {
        return updateRegistration(i, observableList, CREATE_LIST_LISTENER);
    }

    protected boolean updateRegistration(int i, ObservableMap observableMap) {
        return updateRegistration(i, observableMap, CREATE_MAP_LISTENER);
    }

    protected boolean updateLiveDataRegistration(int i, LiveData<?> liveData) {
        this.mInLiveDataRegisterObserver = true;
        try {
            i = updateRegistration(i, liveData, CREATE_LIVE_DATA_LISTENER);
            return i;
        } finally {
            this.mInLiveDataRegisterObserver = false;
        }
    }

    protected void ensureBindingComponentIsNotNull(Class<?> cls) {
        if (this.mBindingComponent == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Required DataBindingComponent is null in class ");
            stringBuilder.append(ViewDataBinding.class.getSimpleName());
            stringBuilder.append(". A BindingAdapter in ");
            stringBuilder.append(cls.getCanonicalName());
            stringBuilder.append(" is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    protected void registerTo(int i, Object obj, CreateWeakListener createWeakListener) {
        if (obj != null) {
            WeakListener weakListener = this.mLocalFieldObservers[i];
            if (weakListener == null) {
                weakListener = createWeakListener.create(this, i);
                this.mLocalFieldObservers[i] = weakListener;
                i = this.mLifecycleOwner;
                if (i != 0) {
                    weakListener.setLifecycleOwner(i);
                }
            }
            weakListener.setTarget(obj);
        }
    }

    protected static ViewDataBinding bind(Object obj, View view, int i) {
        return DataBindingUtil.bind(checkAndCastToBindingComponent(obj), view, i);
    }

    protected static Object[] mapBindings(DataBindingComponent dataBindingComponent, View view, int i, IncludedLayouts includedLayouts, SparseIntArray sparseIntArray) {
        i = new Object[i];
        mapBindings(dataBindingComponent, view, i, includedLayouts, sparseIntArray, true);
        return i;
    }

    protected static boolean parse(String str, boolean z) {
        return str == null ? z : Boolean.parseBoolean(str);
    }

    protected static byte parse(java.lang.String r0, byte r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Byte.parseByte(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, byte):byte");
    }

    protected static short parse(java.lang.String r0, short r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Short.parseShort(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, short):short");
    }

    protected static int parse(java.lang.String r0, int r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, int):int");
    }

    protected static long parse(java.lang.String r0, long r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, long):long");
    }

    protected static float parse(java.lang.String r0, float r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Float.parseFloat(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, float):float");
    }

    protected static double parse(java.lang.String r0, double r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Double.parseDouble(r0);	 Catch:{ NumberFormatException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.parse(java.lang.String, double):double");
    }

    protected static char parse(String str, char c) {
        if (str != null) {
            if (!str.isEmpty()) {
                return str.charAt('\u0000');
            }
        }
        return c;
    }

    protected static int getColorFromResource(View view, int i) {
        if (VERSION.SDK_INT >= 23) {
            return view.getContext().getColor(i);
        }
        return view.getResources().getColor(i);
    }

    protected static ColorStateList getColorStateListFromResource(View view, int i) {
        if (VERSION.SDK_INT >= 23) {
            return view.getContext().getColorStateList(i);
        }
        return view.getResources().getColorStateList(i);
    }

    protected static Drawable getDrawableFromResource(View view, int i) {
        if (VERSION.SDK_INT >= 21) {
            return view.getContext().getDrawable(i);
        }
        return view.getResources().getDrawable(i);
    }

    protected static <T> T getFromArray(T[] tArr, int i) {
        if (tArr != null && i >= 0) {
            if (i < tArr.length) {
                return tArr[i];
            }
        }
        return null;
    }

    protected static <T> void setTo(T[] tArr, int i, T t) {
        if (tArr != null && i >= 0) {
            if (i < tArr.length) {
                tArr[i] = t;
            }
        }
    }

    protected static boolean getFromArray(boolean[] zArr, int i) {
        if (zArr != null && i >= 0) {
            if (i < zArr.length) {
                return zArr[i];
            }
        }
        return null;
    }

    protected static void setTo(boolean[] zArr, int i, boolean z) {
        if (zArr != null && i >= 0) {
            if (i < zArr.length) {
                zArr[i] = z;
            }
        }
    }

    protected static byte getFromArray(byte[] bArr, int i) {
        if (bArr != null && i >= 0) {
            if (i < bArr.length) {
                return bArr[i];
            }
        }
        return null;
    }

    protected static void setTo(byte[] bArr, int i, byte b) {
        if (bArr != null && i >= 0) {
            if (i < bArr.length) {
                bArr[i] = b;
            }
        }
    }

    protected static short getFromArray(short[] sArr, int i) {
        if (sArr != null && i >= 0) {
            if (i < sArr.length) {
                return sArr[i];
            }
        }
        return null;
    }

    protected static void setTo(short[] sArr, int i, short s) {
        if (sArr != null && i >= 0) {
            if (i < sArr.length) {
                sArr[i] = s;
            }
        }
    }

    protected static char getFromArray(char[] cArr, int i) {
        if (cArr != null && i >= 0) {
            if (i < cArr.length) {
                return cArr[i];
            }
        }
        return null;
    }

    protected static void setTo(char[] cArr, int i, char c) {
        if (cArr != null && i >= 0) {
            if (i < cArr.length) {
                cArr[i] = c;
            }
        }
    }

    protected static int getFromArray(int[] iArr, int i) {
        if (iArr != null && i >= 0) {
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        return null;
    }

    protected static void setTo(int[] iArr, int i, int i2) {
        if (iArr != null && i >= 0) {
            if (i < iArr.length) {
                iArr[i] = i2;
            }
        }
    }

    protected static long getFromArray(long[] jArr, int i) {
        if (jArr != null && i >= 0) {
            if (i < jArr.length) {
                return jArr[i];
            }
        }
        return null;
    }

    protected static void setTo(long[] jArr, int i, long j) {
        if (jArr != null && i >= 0) {
            if (i < jArr.length) {
                jArr[i] = j;
            }
        }
    }

    protected static float getFromArray(float[] fArr, int i) {
        if (fArr != null && i >= 0) {
            if (i < fArr.length) {
                return fArr[i];
            }
        }
        return null;
    }

    protected static void setTo(float[] fArr, int i, float f) {
        if (fArr != null && i >= 0) {
            if (i < fArr.length) {
                fArr[i] = f;
            }
        }
    }

    protected static double getFromArray(double[] dArr, int i) {
        if (dArr != null && i >= 0) {
            if (i < dArr.length) {
                return dArr[i];
            }
        }
        return null;
    }

    protected static void setTo(double[] dArr, int i, double d) {
        if (dArr != null && i >= 0) {
            if (i < dArr.length) {
                dArr[i] = d;
            }
        }
    }

    protected static <T> T getFromList(List<T> list, int i) {
        if (list != null && i >= 0) {
            if (i < list.size()) {
                return list.get(i);
            }
        }
        return null;
    }

    protected static <T> void setTo(List<T> list, int i, T t) {
        if (list != null && i >= 0) {
            if (i < list.size()) {
                list.set(i, t);
            }
        }
    }

    protected static <T> T getFromList(SparseArray<T> sparseArray, int i) {
        if (sparseArray != null) {
            if (i >= 0) {
                return sparseArray.get(i);
            }
        }
        return null;
    }

    protected static <T> void setTo(SparseArray<T> sparseArray, int i, T t) {
        if (sparseArray != null && i >= 0) {
            if (i < sparseArray.size()) {
                sparseArray.put(i, t);
            }
        }
    }

    @TargetApi(16)
    protected static <T> T getFromList(LongSparseArray<T> longSparseArray, int i) {
        if (longSparseArray != null) {
            if (i >= 0) {
                return longSparseArray.get((long) i);
            }
        }
        return null;
    }

    @TargetApi(16)
    protected static <T> void setTo(LongSparseArray<T> longSparseArray, int i, T t) {
        if (longSparseArray != null && i >= 0) {
            if (i < longSparseArray.size()) {
                longSparseArray.put((long) i, t);
            }
        }
    }

    protected static <T> T getFromList(androidx.collection.LongSparseArray<T> longSparseArray, int i) {
        if (longSparseArray != null) {
            if (i >= 0) {
                return longSparseArray.get((long) i);
            }
        }
        return null;
    }

    protected static <T> void setTo(androidx.collection.LongSparseArray<T> longSparseArray, int i, T t) {
        if (longSparseArray != null && i >= 0) {
            if (i < longSparseArray.size()) {
                longSparseArray.put((long) i, t);
            }
        }
    }

    protected static boolean getFromList(SparseBooleanArray sparseBooleanArray, int i) {
        if (sparseBooleanArray != null) {
            if (i >= 0) {
                return sparseBooleanArray.get(i);
            }
        }
        return null;
    }

    protected static void setTo(SparseBooleanArray sparseBooleanArray, int i, boolean z) {
        if (sparseBooleanArray != null && i >= 0) {
            if (i < sparseBooleanArray.size()) {
                sparseBooleanArray.put(i, z);
            }
        }
    }

    protected static int getFromList(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray != null) {
            if (i >= 0) {
                return sparseIntArray.get(i);
            }
        }
        return null;
    }

    protected static void setTo(SparseIntArray sparseIntArray, int i, int i2) {
        if (sparseIntArray != null && i >= 0) {
            if (i < sparseIntArray.size()) {
                sparseIntArray.put(i, i2);
            }
        }
    }

    @TargetApi(18)
    protected static long getFromList(SparseLongArray sparseLongArray, int i) {
        if (sparseLongArray != null) {
            if (i >= 0) {
                return sparseLongArray.get(i);
            }
        }
        return null;
    }

    @TargetApi(18)
    protected static void setTo(SparseLongArray sparseLongArray, int i, long j) {
        if (sparseLongArray != null && i >= 0) {
            if (i < sparseLongArray.size()) {
                sparseLongArray.put(i, j);
            }
        }
    }

    protected static <K, T> T getFrom(Map<K, T> map, K k) {
        return map == null ? null : map.get(k);
    }

    protected static <K, T> void setTo(Map<K, T> map, K k, T t) {
        if (map != null) {
            map.put(k, t);
        }
    }

    protected static void setBindingInverseListener(ViewDataBinding viewDataBinding, InverseBindingListener inverseBindingListener, PropertyChangedInverseListener propertyChangedInverseListener) {
        if (inverseBindingListener != propertyChangedInverseListener) {
            if (inverseBindingListener != null) {
                viewDataBinding.removeOnPropertyChangedCallback((PropertyChangedInverseListener) inverseBindingListener);
            }
            if (propertyChangedInverseListener != null) {
                viewDataBinding.addOnPropertyChangedCallback(propertyChangedInverseListener);
            }
        }
    }

    protected static int safeUnbox(Integer num) {
        return num == null ? null : num.intValue();
    }

    protected static long safeUnbox(Long l) {
        return l == null ? 0 : l.longValue();
    }

    protected static short safeUnbox(Short sh) {
        return sh == null ? null : sh.shortValue();
    }

    protected static byte safeUnbox(Byte b) {
        return b == null ? null : b.byteValue();
    }

    protected static char safeUnbox(Character ch) {
        return ch == null ? null : ch.charValue();
    }

    protected static double safeUnbox(Double d) {
        return d == null ? 0.0d : d.doubleValue();
    }

    protected static float safeUnbox(Float f) {
        return f == null ? null : f.floatValue();
    }

    protected static boolean safeUnbox(Boolean bool) {
        return bool == null ? null : bool.booleanValue();
    }

    protected void setContainedBinding(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.mContainingBinding = this;
        }
    }

    protected static Object[] mapBindings(DataBindingComponent dataBindingComponent, View[] viewArr, int i, IncludedLayouts includedLayouts, SparseIntArray sparseIntArray) {
        i = new Object[i];
        for (View mapBindings : viewArr) {
            mapBindings(dataBindingComponent, mapBindings, i, includedLayouts, sparseIntArray, true);
        }
        return i;
    }

    private static void mapBindings(DataBindingComponent dataBindingComponent, View view, Object[] objArr, IncludedLayouts includedLayouts, SparseIntArray sparseIntArray, boolean z) {
        DataBindingComponent dataBindingComponent2 = dataBindingComponent;
        View view2 = view;
        IncludedLayouts includedLayouts2 = includedLayouts;
        SparseIntArray sparseIntArray2 = sparseIntArray;
        if (getBinding(view) == null) {
            int lastIndexOf;
            int parseTagInt;
            int i;
            Object tag = view.getTag();
            String str = tag instanceof String ? (String) tag : null;
            String str2 = TtmlNode.TAG_LAYOUT;
            int i2 = 1;
            if (z && str != null && str.startsWith(str2)) {
                lastIndexOf = str.lastIndexOf(95);
                if (lastIndexOf > 0) {
                    lastIndexOf++;
                    if (isNumeric(str, lastIndexOf)) {
                        parseTagInt = parseTagInt(str, lastIndexOf);
                        if (objArr[parseTagInt] == null) {
                            objArr[parseTagInt] = view2;
                        }
                        if (includedLayouts2 == null) {
                            parseTagInt = -1;
                        }
                        lastIndexOf = parseTagInt;
                        tag = 1;
                        i = lastIndexOf;
                    }
                }
                tag = null;
                lastIndexOf = -1;
                i = lastIndexOf;
            } else if (str == null || !str.startsWith(BINDING_TAG_PREFIX)) {
                tag = null;
                i = -1;
            } else {
                parseTagInt = parseTagInt(str, BINDING_NUMBER_START);
                if (objArr[parseTagInt] == null) {
                    objArr[parseTagInt] = view2;
                }
                if (includedLayouts2 == null) {
                    parseTagInt = -1;
                }
                i = parseTagInt;
                tag = 1;
            }
            if (tag == null) {
                parseTagInt = view.getId();
                if (parseTagInt > 0 && sparseIntArray2 != null) {
                    parseTagInt = sparseIntArray2.get(parseTagInt, -1);
                    if (parseTagInt >= 0 && objArr[parseTagInt] == null) {
                        objArr[parseTagInt] = view2;
                    }
                }
            }
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                int i3 = 0;
                parseTagInt = 0;
                while (i3 < childCount) {
                    int i4;
                    int i5;
                    View childAt = viewGroup.getChildAt(i3);
                    if (i >= 0 && (childAt.getTag() instanceof String)) {
                        String str3 = (String) childAt.getTag();
                        if (str3.endsWith("_0") && str3.startsWith(str2) && str3.indexOf(47) > 0) {
                            lastIndexOf = findIncludeIndex(str3, parseTagInt, includedLayouts2, i);
                            if (lastIndexOf >= 0) {
                                parseTagInt = lastIndexOf + 1;
                                int i6 = includedLayouts2.indexes[i][lastIndexOf];
                                lastIndexOf = includedLayouts2.layoutIds[i][lastIndexOf];
                                int findLastMatching = findLastMatching(viewGroup, i3);
                                if (findLastMatching == i3) {
                                    objArr[i6] = DataBindingUtil.bind(dataBindingComponent2, childAt, lastIndexOf);
                                    i4 = i3;
                                    i5 = parseTagInt;
                                } else {
                                    findLastMatching = (findLastMatching - i3) + i2;
                                    View[] viewArr = new View[findLastMatching];
                                    for (i4 = 0; i4 < findLastMatching; i4++) {
                                        viewArr[i4] = viewGroup.getChildAt(i3 + i4);
                                    }
                                    objArr[i6] = DataBindingUtil.bind(dataBindingComponent2, viewArr, lastIndexOf);
                                    i4 = i3 + (findLastMatching - 1);
                                    i5 = parseTagInt;
                                    i2 = 1;
                                }
                                if (i2 == 0) {
                                    mapBindings(dataBindingComponent, childAt, objArr, includedLayouts, sparseIntArray, false);
                                }
                                i3 = i4 + 1;
                                parseTagInt = i5;
                                i2 = 1;
                            }
                        }
                    }
                    i4 = i3;
                    i5 = parseTagInt;
                    i2 = 0;
                    if (i2 == 0) {
                        mapBindings(dataBindingComponent, childAt, objArr, includedLayouts, sparseIntArray, false);
                    }
                    i3 = i4 + 1;
                    parseTagInt = i5;
                    i2 = 1;
                }
            }
        }
    }

    private static int findIncludeIndex(String str, int i, IncludedLayouts includedLayouts, int i2) {
        str = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        includedLayouts = includedLayouts.layouts[i2];
        i2 = includedLayouts.length;
        while (i < i2) {
            if (TextUtils.equals(str, includedLayouts[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static int findLastMatching(ViewGroup viewGroup, int i) {
        String str = (String) viewGroup.getChildAt(i).getTag();
        String substring = str.substring(0, str.length() - 1);
        int length = substring.length();
        int childCount = viewGroup.getChildCount();
        for (int i2 = i + 1; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(substring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    return i;
                }
                if (isNumeric(str2, length)) {
                    i = i2;
                }
            }
        }
        return i;
    }

    private static boolean isNumeric(String str, int i) {
        int length = str.length();
        if (length == i) {
            return false;
        }
        while (i < length) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
            i++;
        }
        return true;
    }

    private static int parseTagInt(String str, int i) {
        int i2 = 0;
        while (i < str.length()) {
            i2 = (i2 * 10) + (str.charAt(i) - 48);
            i++;
        }
        return i2;
    }

    private static void processReferenceQueue() {
        while (true) {
            Reference poll = sReferenceQueue.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof WeakListener) {
                ((WeakListener) poll).unregister();
            }
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected static <T extends ViewDataBinding> T inflateInternal(@NonNull LayoutInflater layoutInflater, int i, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return DataBindingUtil.inflate(layoutInflater, i, viewGroup, z, checkAndCastToBindingComponent(obj));
    }
}
