package android.databinding;

import android.annotation.TargetApi;
import android.arch.lifecycle.AbstractC0033d;
import android.arch.lifecycle.AbstractC0034e;
import android.arch.lifecycle.AbstractC0044l;
import android.arch.lifecycle.AbstractC0045m;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LiveData;
import android.content.res.ColorStateList;
import android.databinding.AbstractC0189s;
import android.databinding.AbstractC0191t;
import android.databinding.AbstractC0193u;
import android.databinding.C0175i;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.databinding.library.C3083R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class ViewDataBinding extends C0084a {
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final AbstractC0075a CREATE_LIST_LISTENER;
    private static final AbstractC0075a CREATE_LIVE_DATA_LISTENER;
    private static final AbstractC0075a CREATE_MAP_LISTENER;
    private static final AbstractC0075a CREATE_PROPERTY_LISTENER;
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final C0175i.AbstractC0176a<AbstractC0195v, ViewDataBinding, Void> REBIND_NOTIFIER;
    private static final int REBOUND = 3;
    private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER;
    private static final boolean USE_CHOREOGRAPHER;
    private static final ReferenceQueue<ViewDataBinding> sReferenceQueue;
    protected final DataBindingComponent mBindingComponent;
    private Choreographer mChoreographer;
    private ViewDataBinding mContainingBinding;
    private final Choreographer.FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private AbstractC0034e mLifecycleOwner;
    private C0081g[] mLocalFieldObservers;
    private OnStartListener mOnStartListener;
    private boolean mPendingRebind;
    private C0175i<AbstractC0195v, ViewDataBinding, Void> mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;
    static int SDK_INT = Build.VERSION.SDK_INT;
    private static final int BINDING_NUMBER_START = 8;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.databinding.ViewDataBinding$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0075a {
        /* renamed from: a */
        C0081g mo72462a(ViewDataBinding viewDataBinding, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.databinding.ViewDataBinding$d */
    /* loaded from: classes3.dex */
    public interface AbstractC0078d<T> {
        /* renamed from: a */
        C0081g<T> mo72449a();

        /* renamed from: a */
        void mo72448a(AbstractC0034e eVar);

        /* renamed from: a */
        void mo72446a(T t);

        /* renamed from: b */
        void mo72444b(T t);
    }

    protected abstract void executeBindings();

    public abstract boolean hasPendingBindings();

    public abstract void invalidateAll();

    protected abstract boolean onFieldChange(int i, Object obj, int i2);

    public abstract boolean setVariable(int i, @AbstractC0209ag Object obj);

    static {
        USE_CHOREOGRAPHER = SDK_INT >= 16;
        CREATE_PROPERTY_LISTENER = new AbstractC0075a() { // from class: android.databinding.ViewDataBinding.1
            @Override // android.databinding.ViewDataBinding.AbstractC0075a
            /* renamed from: a */
            public C0081g mo72462a(ViewDataBinding viewDataBinding, int i) {
                return new C0083i(viewDataBinding, i).mo72449a();
            }
        };
        CREATE_LIST_LISTENER = new AbstractC0075a() { // from class: android.databinding.ViewDataBinding.2
            @Override // android.databinding.ViewDataBinding.AbstractC0075a
            /* renamed from: a */
            public C0081g mo72462a(ViewDataBinding viewDataBinding, int i) {
                return new C0080f(viewDataBinding, i).mo72449a();
            }
        };
        CREATE_MAP_LISTENER = new AbstractC0075a() { // from class: android.databinding.ViewDataBinding.3
            @Override // android.databinding.ViewDataBinding.AbstractC0075a
            /* renamed from: a */
            public C0081g mo72462a(ViewDataBinding viewDataBinding, int i) {
                return new C0082h(viewDataBinding, i).mo72449a();
            }
        };
        CREATE_LIVE_DATA_LISTENER = new AbstractC0075a() { // from class: android.databinding.ViewDataBinding.4
            @Override // android.databinding.ViewDataBinding.AbstractC0075a
            /* renamed from: a */
            public C0081g mo72462a(ViewDataBinding viewDataBinding, int i) {
                return new C0077c(viewDataBinding, i).mo72449a();
            }
        };
        REBIND_NOTIFIER = new C0175i.AbstractC0176a<AbstractC0195v, ViewDataBinding, Void>() { // from class: android.databinding.ViewDataBinding.5
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo72245a(AbstractC0195v vVar, ViewDataBinding viewDataBinding, int i, Void r4) {
                if (i != 1) {
                    if (i == 2) {
                        vVar.m72249b(viewDataBinding);
                    } else if (i == 3) {
                        vVar.m72248c(viewDataBinding);
                    }
                } else if (!vVar.m72250a(viewDataBinding)) {
                    viewDataBinding.mRebindHalted = true;
                }
            }
        };
        sReferenceQueue = new ReferenceQueue<>();
        if (Build.VERSION.SDK_INT < 19) {
            ROOT_REATTACHED_LISTENER = null;
        } else {
            ROOT_REATTACHED_LISTENER = new View.OnAttachStateChangeListener() { // from class: android.databinding.ViewDataBinding.6
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                @TargetApi(19)
                public void onViewAttachedToWindow(View view) {
                    ViewDataBinding.getBinding(view).mRebindRunnable.run();
                    view.removeOnAttachStateChangeListener(this);
                }
            };
        }
    }

    protected ViewDataBinding(DataBindingComponent dataBindingComponent, View view, int i) {
        this.mRebindRunnable = new Runnable() { // from class: android.databinding.ViewDataBinding.7
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    ViewDataBinding.this.mPendingRebind = false;
                }
                ViewDataBinding.processReferenceQueue();
                if (Build.VERSION.SDK_INT < 19 || ViewDataBinding.this.mRoot.isAttachedToWindow()) {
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
        this.mLocalFieldObservers = new C0081g[i];
        this.mRoot = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        } else if (USE_CHOREOGRAPHER) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new Choreographer.FrameCallback() { // from class: android.databinding.ViewDataBinding.8
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j) {
                    ViewDataBinding.this.mRebindRunnable.run();
                }
            };
        } else {
            this.mFrameCallback = null;
            this.mUIThreadHandler = new Handler(Looper.myLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ViewDataBinding(Object obj, View view, int i) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void setRootTag(View view) {
        view.setTag(C3083R.C3085id.dataBinding, this);
    }

    protected void setRootTag(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(C3083R.C3085id.dataBinding, this);
        }
    }

    public static int getBuildSdkInt() {
        return SDK_INT;
    }

    @AbstractC0205ac
    public void setLifecycleOwner(@AbstractC0209ag AbstractC0034e eVar) {
        C0081g[] gVarArr;
        AbstractC0034e eVar2 = this.mLifecycleOwner;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.getLifecycle().mo72519b(this.mOnStartListener);
            }
            this.mLifecycleOwner = eVar;
            if (eVar != null) {
                if (this.mOnStartListener == null) {
                    this.mOnStartListener = new OnStartListener();
                }
                eVar.getLifecycle().mo72524a(this.mOnStartListener);
            }
            for (C0081g gVar : this.mLocalFieldObservers) {
                if (gVar != null) {
                    gVar.m72455a(eVar);
                }
            }
        }
    }

    @AbstractC0209ag
    public AbstractC0034e getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public void addOnRebindCallback(@AbstractC0208af AbstractC0195v vVar) {
        if (this.mRebindCallbacks == null) {
            this.mRebindCallbacks = new C0175i<>(REBIND_NOTIFIER);
        }
        this.mRebindCallbacks.m72304a((C0175i<AbstractC0195v, ViewDataBinding, Void>) vVar);
    }

    public void removeOnRebindCallback(@AbstractC0208af AbstractC0195v vVar) {
        C0175i<AbstractC0195v, ViewDataBinding, Void> iVar = this.mRebindCallbacks;
        if (iVar != null) {
            iVar.m72298b((C0175i<AbstractC0195v, ViewDataBinding, Void>) vVar);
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
            C0175i<AbstractC0195v, ViewDataBinding, Void> iVar = this.mRebindCallbacks;
            if (iVar != null) {
                iVar.mo72265a(this, 1, null);
                if (this.mRebindHalted) {
                    this.mRebindCallbacks.mo72265a(this, 2, null);
                }
            }
            if (!this.mRebindHalted) {
                executeBindings();
                C0175i<AbstractC0195v, ViewDataBinding, Void> iVar2 = this.mRebindCallbacks;
                if (iVar2 != null) {
                    iVar2.mo72265a(this, 3, null);
                }
            }
            this.mIsExecutingPendingBindings = false;
        }
    }

    protected static void executeBindingsOn(ViewDataBinding viewDataBinding) {
        viewDataBinding.executeBindingsInternal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void forceExecuteBindings() {
        executeBindings();
    }

    public void unbind() {
        C0081g[] gVarArr;
        for (C0081g gVar : this.mLocalFieldObservers) {
            if (gVar != null) {
                gVar.m72456a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ViewDataBinding getBinding(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(C3083R.C3085id.dataBinding);
        }
        return null;
    }

    @AbstractC0208af
    public View getRoot() {
        return this.mRoot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFieldChange(int i, Object obj, int i2) {
        if (!this.mInLiveDataRegisterObserver && onFieldChange(i, obj, i2)) {
            requestRebind();
        }
    }

    protected boolean unregisterFrom(int i) {
        C0081g gVar = this.mLocalFieldObservers[i];
        if (gVar != null) {
            return gVar.m72456a();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void requestRebind() {
        ViewDataBinding viewDataBinding = this.mContainingBinding;
        if (viewDataBinding != null) {
            viewDataBinding.requestRebind();
            return;
        }
        AbstractC0034e eVar = this.mLifecycleOwner;
        if (eVar == null || eVar.getLifecycle().mo72528a().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                if (!this.mPendingRebind) {
                    this.mPendingRebind = true;
                    if (USE_CHOREOGRAPHER) {
                        this.mChoreographer.postFrameCallback(this.mFrameCallback);
                    } else {
                        this.mUIThreadHandler.post(this.mRebindRunnable);
                    }
                }
            }
        }
    }

    protected Object getObservedField(int i) {
        C0081g gVar = this.mLocalFieldObservers[i];
        if (gVar == null) {
            return null;
        }
        return gVar.m72453b();
    }

    private boolean updateRegistration(int i, Object obj, AbstractC0075a aVar) {
        if (obj == null) {
            return unregisterFrom(i);
        }
        C0081g gVar = this.mLocalFieldObservers[i];
        if (gVar == null) {
            registerTo(i, obj, aVar);
            return true;
        } else if (gVar.m72453b() == obj) {
            return false;
        } else {
            unregisterFrom(i);
            registerTo(i, obj, aVar);
            return true;
        }
    }

    protected boolean updateRegistration(int i, AbstractC0189s sVar) {
        return updateRegistration(i, sVar, CREATE_PROPERTY_LISTENER);
    }

    protected boolean updateRegistration(int i, AbstractC0191t tVar) {
        return updateRegistration(i, tVar, CREATE_LIST_LISTENER);
    }

    protected boolean updateRegistration(int i, AbstractC0193u uVar) {
        return updateRegistration(i, uVar, CREATE_MAP_LISTENER);
    }

    protected boolean updateLiveDataRegistration(int i, LiveData<?> liveData) {
        this.mInLiveDataRegisterObserver = true;
        try {
            return updateRegistration(i, liveData, CREATE_LIVE_DATA_LISTENER);
        } finally {
            this.mInLiveDataRegisterObserver = false;
        }
    }

    protected void ensureBindingComponentIsNotNull(Class<?> cls) {
        if (this.mBindingComponent == null) {
            throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
        }
    }

    protected void registerTo(int i, Object obj, AbstractC0075a aVar) {
        if (obj != null) {
            C0081g gVar = this.mLocalFieldObservers[i];
            if (gVar == null) {
                gVar = aVar.mo72462a(this, i);
                this.mLocalFieldObservers[i] = gVar;
                AbstractC0034e eVar = this.mLifecycleOwner;
                if (eVar != null) {
                    gVar.m72455a(eVar);
                }
            }
            gVar.m72454a((C0081g) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ViewDataBinding bind(Object obj, View view, int i) {
        return C0178k.m72288a(checkAndCastToBindingComponent(obj), view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object[] mapBindings(DataBindingComponent dataBindingComponent, View view, int i, C0076b bVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i];
        mapBindings(dataBindingComponent, view, objArr, bVar, sparseIntArray, true);
        return objArr;
    }

    protected static boolean parse(String str, boolean z) {
        return str == null ? z : Boolean.parseBoolean(str);
    }

    protected static byte parse(String str, byte b) {
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b;
        }
    }

    protected static short parse(String str, short s) {
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s;
        }
    }

    protected static int parse(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    protected static long parse(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    protected static float parse(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    protected static double parse(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    protected static char parse(String str, char c) {
        return (str == null || str.isEmpty()) ? c : str.charAt(0);
    }

    protected static int getColorFromResource(View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return view.getContext().getColor(i);
        }
        return view.getResources().getColor(i);
    }

    protected static ColorStateList getColorStateListFromResource(View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return view.getContext().getColorStateList(i);
        }
        return view.getResources().getColorStateList(i);
    }

    protected static Drawable getDrawableFromResource(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getContext().getDrawable(i);
        }
        return view.getResources().getDrawable(i);
    }

    protected static <T> T getFromArray(T[] tArr, int i) {
        if (tArr == null || i < 0 || i >= tArr.length) {
            return null;
        }
        return tArr[i];
    }

    protected static <T> void setTo(T[] tArr, int i, T t) {
        if (tArr != null && i >= 0 && i < tArr.length) {
            tArr[i] = t;
        }
    }

    protected static boolean getFromArray(boolean[] zArr, int i) {
        if (zArr == null || i < 0 || i >= zArr.length) {
            return false;
        }
        return zArr[i];
    }

    protected static void setTo(boolean[] zArr, int i, boolean z) {
        if (zArr != null && i >= 0 && i < zArr.length) {
            zArr[i] = z;
        }
    }

    protected static byte getFromArray(byte[] bArr, int i) {
        if (bArr == null || i < 0 || i >= bArr.length) {
            return (byte) 0;
        }
        return bArr[i];
    }

    protected static void setTo(byte[] bArr, int i, byte b) {
        if (bArr != null && i >= 0 && i < bArr.length) {
            bArr[i] = b;
        }
    }

    protected static short getFromArray(short[] sArr, int i) {
        if (sArr == null || i < 0 || i >= sArr.length) {
            return (short) 0;
        }
        return sArr[i];
    }

    protected static void setTo(short[] sArr, int i, short s) {
        if (sArr != null && i >= 0 && i < sArr.length) {
            sArr[i] = s;
        }
    }

    protected static char getFromArray(char[] cArr, int i) {
        if (cArr == null || i < 0 || i >= cArr.length) {
            return (char) 0;
        }
        return cArr[i];
    }

    protected static void setTo(char[] cArr, int i, char c) {
        if (cArr != null && i >= 0 && i < cArr.length) {
            cArr[i] = c;
        }
    }

    protected static int getFromArray(int[] iArr, int i) {
        if (iArr == null || i < 0 || i >= iArr.length) {
            return 0;
        }
        return iArr[i];
    }

    protected static void setTo(int[] iArr, int i, int i2) {
        if (iArr != null && i >= 0 && i < iArr.length) {
            iArr[i] = i2;
        }
    }

    protected static long getFromArray(long[] jArr, int i) {
        if (jArr == null || i < 0 || i >= jArr.length) {
            return 0L;
        }
        return jArr[i];
    }

    protected static void setTo(long[] jArr, int i, long j) {
        if (jArr != null && i >= 0 && i < jArr.length) {
            jArr[i] = j;
        }
    }

    protected static float getFromArray(float[] fArr, int i) {
        if (fArr == null || i < 0 || i >= fArr.length) {
            return 0.0f;
        }
        return fArr[i];
    }

    protected static void setTo(float[] fArr, int i, float f) {
        if (fArr != null && i >= 0 && i < fArr.length) {
            fArr[i] = f;
        }
    }

    protected static double getFromArray(double[] dArr, int i) {
        if (dArr == null || i < 0 || i >= dArr.length) {
            return 0.0d;
        }
        return dArr[i];
    }

    protected static void setTo(double[] dArr, int i, double d) {
        if (dArr != null && i >= 0 && i < dArr.length) {
            dArr[i] = d;
        }
    }

    protected static <T> T getFromList(List<T> list, int i) {
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    protected static <T> void setTo(List<T> list, int i, T t) {
        if (list != null && i >= 0 && i < list.size()) {
            list.set(i, t);
        }
    }

    protected static <T> T getFromList(SparseArray<T> sparseArray, int i) {
        if (sparseArray == null || i < 0) {
            return null;
        }
        return sparseArray.get(i);
    }

    protected static <T> void setTo(SparseArray<T> sparseArray, int i, T t) {
        if (sparseArray != null && i >= 0 && i < sparseArray.size()) {
            sparseArray.put(i, t);
        }
    }

    @TargetApi(16)
    protected static <T> T getFromList(LongSparseArray<T> longSparseArray, int i) {
        if (longSparseArray == null || i < 0) {
            return null;
        }
        return longSparseArray.get(i);
    }

    @TargetApi(16)
    protected static <T> void setTo(LongSparseArray<T> longSparseArray, int i, T t) {
        if (longSparseArray != null && i >= 0 && i < longSparseArray.size()) {
            longSparseArray.put(i, t);
        }
    }

    protected static <T> T getFromList(android.support.p019v4.util.LongSparseArray<T> longSparseArray, int i) {
        if (longSparseArray == null || i < 0) {
            return null;
        }
        return longSparseArray.get(i);
    }

    protected static <T> void setTo(android.support.p019v4.util.LongSparseArray<T> longSparseArray, int i, T t) {
        if (longSparseArray != null && i >= 0 && i < longSparseArray.size()) {
            longSparseArray.put(i, t);
        }
    }

    protected static boolean getFromList(SparseBooleanArray sparseBooleanArray, int i) {
        if (sparseBooleanArray == null || i < 0) {
            return false;
        }
        return sparseBooleanArray.get(i);
    }

    protected static void setTo(SparseBooleanArray sparseBooleanArray, int i, boolean z) {
        if (sparseBooleanArray != null && i >= 0 && i < sparseBooleanArray.size()) {
            sparseBooleanArray.put(i, z);
        }
    }

    protected static int getFromList(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null || i < 0) {
            return 0;
        }
        return sparseIntArray.get(i);
    }

    protected static void setTo(SparseIntArray sparseIntArray, int i, int i2) {
        if (sparseIntArray != null && i >= 0 && i < sparseIntArray.size()) {
            sparseIntArray.put(i, i2);
        }
    }

    @TargetApi(18)
    protected static long getFromList(SparseLongArray sparseLongArray, int i) {
        if (sparseLongArray == null || i < 0) {
            return 0L;
        }
        return sparseLongArray.get(i);
    }

    @TargetApi(18)
    protected static void setTo(SparseLongArray sparseLongArray, int i, long j) {
        if (sparseLongArray != null && i >= 0 && i < sparseLongArray.size()) {
            sparseLongArray.put(i, j);
        }
    }

    protected static <K, T> T getFrom(Map<K, T> map, K k) {
        if (map == null) {
            return null;
        }
        return map.get(k);
    }

    protected static <K, T> void setTo(Map<K, T> map, K k, T t) {
        if (map != null) {
            map.put(k, t);
        }
    }

    protected static void setBindingInverseListener(ViewDataBinding viewDataBinding, AbstractC0180m mVar, AbstractC0079e eVar) {
        if (mVar != eVar) {
            if (mVar != null) {
                viewDataBinding.removeOnPropertyChangedCallback((AbstractC0079e) mVar);
            }
            if (eVar != null) {
                viewDataBinding.addOnPropertyChangedCallback(eVar);
            }
        }
    }

    protected static int safeUnbox(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    protected static long safeUnbox(Long l) {
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    protected static short safeUnbox(Short sh) {
        if (sh == null) {
            return (short) 0;
        }
        return sh.shortValue();
    }

    protected static byte safeUnbox(Byte b) {
        if (b == null) {
            return (byte) 0;
        }
        return b.byteValue();
    }

    protected static char safeUnbox(Character ch) {
        if (ch == null) {
            return (char) 0;
        }
        return ch.charValue();
    }

    protected static double safeUnbox(Double d) {
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    protected static float safeUnbox(Float f) {
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    protected static boolean safeUnbox(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    protected void setContainedBinding(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.mContainingBinding = this;
        }
    }

    protected static Object[] mapBindings(DataBindingComponent dataBindingComponent, View[] viewArr, int i, C0076b bVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i];
        for (View view : viewArr) {
            mapBindings(dataBindingComponent, view, objArr, bVar, sparseIntArray, true);
        }
        return objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void mapBindings(android.databinding.DataBindingComponent r16, android.view.View r17, java.lang.Object[] r18, android.databinding.ViewDataBinding.C0076b r19, android.util.SparseIntArray r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.databinding.ViewDataBinding.mapBindings(android.databinding.DataBindingComponent, android.view.View, java.lang.Object[], android.databinding.ViewDataBinding$b, android.util.SparseIntArray, boolean):void");
    }

    private static int findIncludeIndex(String str, int i, C0076b bVar, int i2) {
        CharSequence subSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = bVar.f120a[i2];
        int length = strArr.length;
        while (i < length) {
            if (TextUtils.equals(subSequence, strArr[i])) {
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
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            i2 = (i2 * 10) + (str.charAt(i) - '0');
            i++;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void processReferenceQueue() {
        while (true) {
            Reference<? extends ViewDataBinding> poll = sReferenceQueue.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof C0081g) {
                ((C0081g) poll).m72456a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public static <T extends ViewDataBinding> T inflateInternal(@AbstractC0208af LayoutInflater layoutInflater, int i, @AbstractC0209ag ViewGroup viewGroup, boolean z, @AbstractC0209ag Object obj) {
        return (T) C0178k.m72284a(layoutInflater, i, viewGroup, z, checkAndCastToBindingComponent(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.databinding.ViewDataBinding$g */
    /* loaded from: classes3.dex */
    public static class C0081g<T> extends WeakReference<ViewDataBinding> {

        /* renamed from: a */
        protected final int f127a;

        /* renamed from: b */
        private final AbstractC0078d<T> f128b;

        /* renamed from: c */
        private T f129c;

        public C0081g(ViewDataBinding viewDataBinding, int i, AbstractC0078d<T> dVar) {
            super(viewDataBinding, ViewDataBinding.sReferenceQueue);
            this.f127a = i;
            this.f128b = dVar;
        }

        /* renamed from: a */
        public void m72455a(AbstractC0034e eVar) {
            this.f128b.mo72448a(eVar);
        }

        /* renamed from: a */
        public void m72454a(T t) {
            m72456a();
            this.f129c = t;
            T t2 = this.f129c;
            if (t2 != null) {
                this.f128b.mo72444b(t2);
            }
        }

        /* renamed from: a */
        public boolean m72456a() {
            boolean z;
            T t = this.f129c;
            if (t != null) {
                this.f128b.mo72446a((AbstractC0078d<T>) t);
                z = true;
            } else {
                z = false;
            }
            this.f129c = null;
            return z;
        }

        /* renamed from: b */
        public T m72453b() {
            return this.f129c;
        }

        /* renamed from: c */
        protected ViewDataBinding m72452c() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) get();
            if (viewDataBinding == null) {
                m72456a();
            }
            return viewDataBinding;
        }
    }

    /* renamed from: android.databinding.ViewDataBinding$i */
    /* loaded from: classes3.dex */
    private static class C0083i extends AbstractC0189s.AbstractC0190a implements AbstractC0078d<AbstractC0189s> {

        /* renamed from: a */
        final C0081g<AbstractC0189s> f131a;

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public void mo72448a(AbstractC0034e eVar) {
        }

        public C0083i(ViewDataBinding viewDataBinding, int i) {
            this.f131a = new C0081g<>(viewDataBinding, i, this);
        }

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public C0081g<AbstractC0189s> mo72449a() {
            return this.f131a;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo72444b(AbstractC0189s sVar) {
            sVar.addOnPropertyChangedCallback(this);
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo72446a(AbstractC0189s sVar) {
            sVar.removeOnPropertyChangedCallback(this);
        }

        @Override // android.databinding.AbstractC0189s.AbstractC0190a
        /* renamed from: a */
        public void mo72259a(AbstractC0189s sVar, int i) {
            ViewDataBinding c = this.f131a.m72452c();
            if (c != null && this.f131a.m72453b() == sVar) {
                c.handleFieldChange(this.f131a.f127a, sVar, i);
            }
        }
    }

    /* renamed from: android.databinding.ViewDataBinding$f */
    /* loaded from: classes3.dex */
    private static class C0080f extends AbstractC0191t.AbstractC0192a implements AbstractC0078d<AbstractC0191t> {

        /* renamed from: a */
        final C0081g<AbstractC0191t> f126a;

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public void mo72448a(AbstractC0034e eVar) {
        }

        public C0080f(ViewDataBinding viewDataBinding, int i) {
            this.f126a = new C0081g<>(viewDataBinding, i, this);
        }

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public C0081g<AbstractC0191t> mo72449a() {
            return this.f126a;
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo72444b(AbstractC0191t tVar) {
            tVar.addOnListChangedCallback(this);
        }

        /* renamed from: c */
        public void mo72446a(AbstractC0191t tVar) {
            tVar.removeOnListChangedCallback(this);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.databinding.AbstractC0191t.AbstractC0192a
        /* renamed from: a */
        public void mo72258a(AbstractC0191t tVar) {
            AbstractC0191t b;
            ViewDataBinding c = this.f126a.m72452c();
            if (c != null && (b = this.f126a.m72453b()) == tVar) {
                c.handleFieldChange(this.f126a.f127a, b, 0);
            }
        }

        @Override // android.databinding.AbstractC0191t.AbstractC0192a
        /* renamed from: a */
        public void mo72257a(AbstractC0191t tVar, int i, int i2) {
            mo72258a(tVar);
        }

        @Override // android.databinding.AbstractC0191t.AbstractC0192a
        /* renamed from: b */
        public void mo72255b(AbstractC0191t tVar, int i, int i2) {
            mo72258a(tVar);
        }

        @Override // android.databinding.AbstractC0191t.AbstractC0192a
        /* renamed from: a */
        public void mo72256a(AbstractC0191t tVar, int i, int i2, int i3) {
            mo72258a(tVar);
        }

        @Override // android.databinding.AbstractC0191t.AbstractC0192a
        /* renamed from: c */
        public void mo72254c(AbstractC0191t tVar, int i, int i2) {
            mo72258a(tVar);
        }
    }

    /* renamed from: android.databinding.ViewDataBinding$h */
    /* loaded from: classes3.dex */
    private static class C0082h extends AbstractC0193u.AbstractC0194a implements AbstractC0078d<AbstractC0193u> {

        /* renamed from: a */
        final C0081g<AbstractC0193u> f130a;

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public void mo72448a(AbstractC0034e eVar) {
        }

        public C0082h(ViewDataBinding viewDataBinding, int i) {
            this.f130a = new C0081g<>(viewDataBinding, i, this);
        }

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public C0081g<AbstractC0193u> mo72449a() {
            return this.f130a;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo72444b(AbstractC0193u uVar) {
            uVar.mo72253a(this);
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo72446a(AbstractC0193u uVar) {
            uVar.mo72252b(this);
        }

        @Override // android.databinding.AbstractC0193u.AbstractC0194a
        /* renamed from: a */
        public void mo72251a(AbstractC0193u uVar, Object obj) {
            ViewDataBinding c = this.f130a.m72452c();
            if (c != null && uVar == this.f130a.m72453b()) {
                c.handleFieldChange(this.f130a.f127a, uVar, 0);
            }
        }
    }

    /* renamed from: android.databinding.ViewDataBinding$c */
    /* loaded from: classes3.dex */
    private static class C0077c implements AbstractC0044l, AbstractC0078d<LiveData<?>> {

        /* renamed from: a */
        final C0081g<LiveData<?>> f123a;

        /* renamed from: b */
        AbstractC0034e f124b;

        public C0077c(ViewDataBinding viewDataBinding, int i) {
            this.f123a = new C0081g<>(viewDataBinding, i, this);
        }

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public void mo72448a(AbstractC0034e eVar) {
            LiveData<?> b = this.f123a.m72453b();
            if (b != null) {
                if (this.f124b != null) {
                    b.removeObserver(this);
                }
                if (eVar != null) {
                    b.observe(eVar, this);
                }
            }
            this.f124b = eVar;
        }

        @Override // android.databinding.ViewDataBinding.AbstractC0078d
        /* renamed from: a */
        public C0081g<LiveData<?>> mo72449a() {
            return this.f123a;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo72444b(LiveData<?> liveData) {
            AbstractC0034e eVar = this.f124b;
            if (eVar != null) {
                liveData.observe(eVar, this);
            }
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo72446a(LiveData<?> liveData) {
            liveData.removeObserver(this);
        }

        @Override // android.arch.lifecycle.AbstractC0044l
        public void onChanged(@AbstractC0209ag Object obj) {
            ViewDataBinding c = this.f123a.m72452c();
            if (c != null) {
                c.handleFieldChange(this.f123a.f127a, this.f123a.m72453b(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.databinding.ViewDataBinding$b */
    /* loaded from: classes3.dex */
    public static class C0076b {

        /* renamed from: a */
        public final String[][] f120a;

        /* renamed from: b */
        public final int[][] f121b;

        /* renamed from: c */
        public final int[][] f122c;

        public C0076b(int i) {
            this.f120a = new String[i];
            this.f121b = new int[i];
            this.f122c = new int[i];
        }

        /* renamed from: a */
        public void m72461a(int i, String[] strArr, int[] iArr, int[] iArr2) {
            this.f120a[i] = strArr;
            this.f121b[i] = iArr;
            this.f122c[i] = iArr2;
        }
    }

    /* renamed from: android.databinding.ViewDataBinding$e */
    /* loaded from: classes3.dex */
    protected static abstract class AbstractC0079e extends AbstractC0189s.AbstractC0190a implements AbstractC0180m {

        /* renamed from: a */
        final int f125a;

        public AbstractC0079e(int i) {
            this.f125a = i;
        }

        @Override // android.databinding.AbstractC0189s.AbstractC0190a
        /* renamed from: a */
        public void mo72259a(AbstractC0189s sVar, int i) {
            if (i == this.f125a || i == 0) {
                m72277a();
            }
        }
    }

    /* loaded from: classes3.dex */
    static class OnStartListener implements AbstractC0033d {

        /* renamed from: a */
        final WeakReference<ViewDataBinding> f119a;

        private OnStartListener(ViewDataBinding viewDataBinding) {
            this.f119a = new WeakReference<>(viewDataBinding);
        }

        @AbstractC0045m(m72496a = Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f119a.get();
            if (viewDataBinding != null) {
                viewDataBinding.executePendingBindings();
            }
        }
    }
}
