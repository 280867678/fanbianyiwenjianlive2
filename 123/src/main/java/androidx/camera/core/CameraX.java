package androidx.camera.core;

import android.content.Context;
import android.util.Log;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.CameraSelector.Builder;
import androidx.camera.core.UseCaseGroupRepository.UseCaseGroupSetup;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.CameraFactory.Provider;
import androidx.camera.core.impl.CameraFilter;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraRepository;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.UseCaseGroup;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.UseCaseOccupancy;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Preconditions;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@MainThread
@RestrictTo({Scope.LIBRARY_GROUP})
public final class CameraX {
    private static final String TAG = "CameraX";
    private static final long WAIT_INITIALIZED_TIMEOUT = 3;
    @GuardedBy("sInitializeLock")
    @NonNull
    private static ListenableFuture<Void> sInitializeFuture = Futures.immediateFailedFuture(new IllegalStateException("CameraX is not initialized."));
    static final Object sInitializeLock = new Object();
    @GuardedBy("sInitializeLock")
    @Nullable
    static CameraX sInstance;
    @GuardedBy("sInitializeLock")
    @NonNull
    private static ListenableFuture<Void> sShutdownFuture = Futures.immediateFuture(null);
    @GuardedBy("sInitializeLock")
    private static boolean sTargetInitialized;
    private final Executor mCameraExecutor;
    private CameraFactory mCameraFactory;
    final CameraRepository mCameraRepository = new CameraRepository();
    private Context mContext;
    private UseCaseConfigFactory mDefaultConfigFactory;
    @GuardedBy("mInitializeLock")
    private InternalInitState mInitState = InternalInitState.UNINITIALIZED;
    private final Object mInitializeLock = new Object();
    @GuardedBy("mInitializeLock")
    private ListenableFuture<Void> mShutdownInternalFuture = Futures.immediateFuture(null);
    private CameraDeviceSurfaceManager mSurfaceManager;
    private final UseCaseGroupRepository mUseCaseGroupRepository = new UseCaseGroupRepository();

    class AnonymousClass1 implements FutureCallback<Void> {
        final /* synthetic */ CameraX val$cameraX;
        final /* synthetic */ Completer val$completer;

        AnonymousClass1(Completer completer, CameraX cameraX) {
            this.val$completer = completer;
            this.val$cameraX = cameraX;
        }

        public void onSuccess(@Nullable Void voidR) {
            this.val$completer.set(null);
        }

        public void onFailure(Throwable th) {
            Log.w(CameraX.TAG, "CameraX initialize() failed", th);
            synchronized (CameraX.sInitializeLock) {
                if (CameraX.sInstance == this.val$cameraX) {
                    CameraX.shutdown();
                }
            }
            this.val$completer.setException(th);
        }
    }

    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$CameraX$InternalInitState = new int[InternalInitState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
            /*
            r0 = androidx.camera.core.CameraX.InternalInitState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$core$CameraX$InternalInitState = r0;
            r0 = $SwitchMap$androidx$camera$core$CameraX$InternalInitState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.core.CameraX.InternalInitState.UNINITIALIZED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$core$CameraX$InternalInitState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.core.CameraX.InternalInitState.INITIALIZING;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$camera$core$CameraX$InternalInitState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.camera.core.CameraX.InternalInitState.INITIALIZED;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$camera$core$CameraX$InternalInitState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.camera.core.CameraX.InternalInitState.SHUTDOWN;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.3.<clinit>():void");
        }
    }

    private enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        SHUTDOWN
    }

    static /* synthetic */ CameraX lambda$getInstanceLocked$4(CameraX cameraX, Void voidR) {
        return cameraX;
    }

    CameraX(@NonNull Executor executor) {
        Preconditions.checkNotNull(executor);
        this.mCameraExecutor = executor;
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static Camera bindToLifecycle(@NonNull LifecycleOwner lifecycleOwner, @NonNull CameraSelector cameraSelector, @NonNull UseCase... useCaseArr) {
        int length;
        UseCase useCase;
        Threads.checkMainThread();
        CameraX checkInitialized = checkInitialized();
        lifecycleOwner = checkInitialized.getOrCreateUseCaseGroup(lifecycleOwner);
        UseCaseGroup useCaseGroup = lifecycleOwner.getUseCaseGroup();
        Collection<UseCaseGroupLifecycleController> useCaseGroups = checkInitialized.mUseCaseGroupRepository.getUseCaseGroups();
        int i = 0;
        for (UseCase useCase2 : useCaseArr) {
            for (UseCaseGroupLifecycleController useCaseGroup2 : useCaseGroups) {
                UseCaseGroup useCaseGroup3 = useCaseGroup2.getUseCaseGroup();
                if (useCaseGroup3.contains(useCase2)) {
                    if (useCaseGroup3 != useCaseGroup) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", new Object[]{useCase2}));
                    }
                }
            }
        }
        cameraSelector = Builder.fromSelector(cameraSelector);
        for (UseCase useCase3 : useCaseArr) {
            CameraSelector cameraSelector2 = useCase3.getUseCaseConfig().getCameraSelector(null);
            if (cameraSelector2 != null) {
                Iterator it = cameraSelector2.getCameraFilterSet().iterator();
                while (it.hasNext()) {
                    cameraSelector.appendFilter((CameraFilter) it.next());
                }
            }
        }
        cameraSelector = getCameraWithCameraSelector(cameraSelector.build());
        List arrayList = new ArrayList();
        for (UseCase useCase32 : useCaseGroup.getUseCases()) {
            CameraInternal boundCamera = useCase32.getBoundCamera();
            if (boundCamera != null && cameraSelector.equals(boundCamera)) {
                arrayList.add(useCase32);
            }
        }
        if (useCaseArr.length != 0) {
            if (UseCaseOccupancy.checkUseCaseLimitNotExceeded(arrayList, Arrays.asList(useCaseArr))) {
                Map calculateSuggestedResolutions = calculateSuggestedResolutions(cameraSelector.getCameraInfoInternal(), arrayList, Arrays.asList(useCaseArr));
                length = useCaseArr.length;
                while (i < length) {
                    useCase32 = useCaseArr[i];
                    useCase32.onAttach(cameraSelector);
                    useCase32.updateSuggestedResolution((Size) calculateSuggestedResolutions.get(useCase32));
                    useCaseGroup.addUseCase(useCase32);
                    i++;
                }
            } else {
                throw new IllegalArgumentException("Attempting to bind too many ImageCapture or VideoCapture instances");
            }
        }
        lifecycleOwner.notifyState();
        return cameraSelector;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static boolean isBound(@NonNull UseCase useCase) {
        for (UseCaseGroupLifecycleController useCaseGroup : checkInitialized().mUseCaseGroupRepository.getUseCaseGroups()) {
            if (useCaseGroup.getUseCaseGroup().contains(useCase)) {
                return true;
            }
        }
        return null;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static void unbind(@NonNull UseCase... useCaseArr) {
        Threads.checkMainThread();
        Collection<UseCaseGroupLifecycleController> useCaseGroups = checkInitialized().mUseCaseGroupRepository.getUseCaseGroups();
        for (UseCase useCase : useCaseArr) {
            Object obj = null;
            for (UseCaseGroupLifecycleController useCaseGroup : useCaseGroups) {
                if (useCaseGroup.getUseCaseGroup().removeUseCase(useCase)) {
                    obj = 1;
                }
            }
            if (obj != null) {
                useCase.onDetach();
                useCase.onDestroy();
            }
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static void unbindAll() {
        Threads.checkMainThread();
        Collection<UseCaseGroupLifecycleController> useCaseGroups = checkInitialized().mUseCaseGroupRepository.getUseCaseGroups();
        List arrayList = new ArrayList();
        for (UseCaseGroupLifecycleController useCaseGroup : useCaseGroups) {
            arrayList.addAll(useCaseGroup.getUseCaseGroup().getUseCases());
        }
        unbind((UseCase[]) arrayList.toArray(new UseCase[0]));
    }

    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    public static boolean hasCamera(@androidx.annotation.NonNull androidx.camera.core.CameraSelector r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = checkInitialized();
        r0 = r0.getCameraRepository();	 Catch:{ IllegalArgumentException -> 0x0011 }
        r0 = r0.getCameras();	 Catch:{ IllegalArgumentException -> 0x0011 }
        r1.select(r0);	 Catch:{ IllegalArgumentException -> 0x0011 }
        r1 = 1;
        return r1;
    L_0x0011:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.hasCamera(androidx.camera.core.CameraSelector):boolean");
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static String getCameraWithLensFacing(int i) throws CameraInfoUnavailableException {
        checkInitialized();
        return getCameraFactory().cameraIdForLensFacing(i);
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static CameraInternal getCameraWithCameraSelector(@NonNull CameraSelector cameraSelector) {
        return cameraSelector.select(checkInitialized().getCameraRepository().getCameras());
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static int getDefaultLensFacing() throws CameraInfoUnavailableException {
        checkInitialized();
        for (Integer num : Arrays.asList(new Integer[]{Integer.valueOf(1), Integer.valueOf(0)})) {
            if (getCameraFactory().cameraIdForLensFacing(num.intValue()) != null) {
                break;
            }
        }
        Integer num2 = null;
        if (num2 != null) {
            return num2.intValue();
        }
        throw new IllegalStateException("Unable to get default lens facing.");
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static CameraInfoInternal getCameraInfo(String str) {
        return checkInitialized().getCameraRepository().getCamera(str).getCameraInfoInternal();
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static CameraDeviceSurfaceManager getSurfaceManager() {
        return checkInitialized().getCameraDeviceSurfaceManager();
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static <C extends UseCaseConfig<?>> C getDefaultUseCaseConfig(Class<C> cls, @Nullable CameraInfo cameraInfo) {
        return checkInitialized().getDefaultConfigFactory().getConfig(cls, cameraInfo);
    }

    @NonNull
    public static ListenableFuture<Void> initialize(@NonNull Context context, @NonNull CameraXConfig cameraXConfig) {
        synchronized (sInitializeLock) {
            context = initializeLocked(context, cameraXConfig);
        }
        return context;
    }

    @GuardedBy("sInitializeLock")
    @NonNull
    private static ListenableFuture<Void> initializeLocked(@NonNull Context context, @NonNull CameraXConfig cameraXConfig) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(cameraXConfig);
        Preconditions.checkState(sTargetInitialized ^ true, "Must call CameraX.shutdown() first.");
        sTargetInitialized = true;
        Executor cameraExecutor = cameraXConfig.getCameraExecutor(null);
        if (cameraExecutor == null) {
            cameraExecutor = new CameraExecutor();
        }
        CameraX cameraX = new CameraX(cameraExecutor);
        sInstance = cameraX;
        sInitializeFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$CameraX$FR7eKDFrmm030DhYj6aYstpPnQI(cameraX, context, cameraXConfig));
        return sInitializeFuture;
    }

    static /* synthetic */ Object lambda$initializeLocked$1(CameraX cameraX, Context context, CameraXConfig cameraXConfig, Completer completer) throws Exception {
        synchronized (sInitializeLock) {
            Futures.addCallback(FutureChain.from(sShutdownFuture).transformAsync(new -$$Lambda$CameraX$nXEorhu9nbvBlP4_ggP_D3Foh8Y(cameraX, context, cameraXConfig), CameraXExecutors.directExecutor()), new AnonymousClass1(completer, cameraX), CameraXExecutors.directExecutor());
            cameraX = "CameraX-initialize";
        }
        return cameraX;
    }

    @NonNull
    public static ListenableFuture<Void> shutdown() {
        ListenableFuture<Void> shutdownLocked;
        synchronized (sInitializeLock) {
            shutdownLocked = shutdownLocked();
        }
        return shutdownLocked;
    }

    @GuardedBy("sInitializeLock")
    @NonNull
    private static ListenableFuture<Void> shutdownLocked() {
        if (!sTargetInitialized) {
            return sShutdownFuture;
        }
        sTargetInitialized = false;
        CameraX cameraX = sInstance;
        sInstance = null;
        sShutdownFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$CameraX$41c4Yl7XOftWrniEb_aDSAzTLpg(cameraX));
        return sShutdownFuture;
    }

    static /* synthetic */ Object lambda$shutdownLocked$3(CameraX cameraX, Completer completer) throws Exception {
        synchronized (sInitializeLock) {
            sInitializeFuture.addListener(new -$$Lambda$CameraX$qp611FlDN557gPqej19s7_cB2Pw(cameraX, completer), CameraXExecutors.directExecutor());
            cameraX = "CameraX shutdown";
        }
        return cameraX;
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static Context getContext() {
        return checkInitialized().mContext;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static boolean isInitialized() {
        boolean z;
        synchronized (sInitializeLock) {
            z = sInstance != null && sInstance.isInitializedInternal();
        }
        return z;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static Collection<UseCase> getActiveUseCases() {
        for (UseCaseGroupLifecycleController useCaseGroupLifecycleController : checkInitialized().mUseCaseGroupRepository.getUseCaseGroups()) {
            if (useCaseGroupLifecycleController.getUseCaseGroup().isActive()) {
                return useCaseGroupLifecycleController.getUseCaseGroup().getUseCases();
            }
        }
        return null;
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static CameraFactory getCameraFactory() {
        CameraFactory cameraFactory = checkInitialized().mCameraFactory;
        if (cameraFactory != null) {
            return cameraFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    private static CameraX checkInitialized() {
        CameraX waitInitialized = waitInitialized();
        Preconditions.checkState(waitInitialized.isInitializedInternal(), "Must call CameraX.initialize() first");
        return waitInitialized;
    }

    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    public static com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX> getOrCreateInstance(@androidx.annotation.NonNull android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = "Context must not be null.";
        androidx.core.util.Preconditions.checkNotNull(r5, r0);
        r0 = sInitializeLock;
        monitor-enter(r0);
        r1 = getInstanceLocked();	 Catch:{ all -> 0x007e }
        r2 = r1.isDone();	 Catch:{ all -> 0x007e }
        r3 = 0;
        if (r2 == 0) goto L_0x0025;
    L_0x0013:
        r1.get();	 Catch:{ InterruptedException -> 0x001c, ExecutionException -> 0x0017 }
        goto L_0x0025;
    L_0x0017:
        shutdownLocked();	 Catch:{ all -> 0x007e }
        r1 = r3;	 Catch:{ all -> 0x007e }
        goto L_0x0025;	 Catch:{ all -> 0x007e }
    L_0x001c:
        r5 = move-exception;	 Catch:{ all -> 0x007e }
        r1 = new java.lang.RuntimeException;	 Catch:{ all -> 0x007e }
        r2 = "Unexpected thread interrupt. Should not be possible since future is already complete.";	 Catch:{ all -> 0x007e }
        r1.<init>(r2, r5);	 Catch:{ all -> 0x007e }
        throw r1;	 Catch:{ all -> 0x007e }
    L_0x0025:
        if (r1 != 0) goto L_0x007c;	 Catch:{ all -> 0x007e }
    L_0x0027:
        r5 = r5.getApplicationContext();	 Catch:{ all -> 0x007e }
        r5 = (android.app.Application) r5;	 Catch:{ all -> 0x007e }
        r1 = r5 instanceof androidx.camera.core.CameraXConfig.Provider;	 Catch:{ all -> 0x007e }
        if (r1 == 0) goto L_0x0035;	 Catch:{ all -> 0x007e }
    L_0x0031:
        r3 = r5;	 Catch:{ all -> 0x007e }
        r3 = (androidx.camera.core.CameraXConfig.Provider) r3;	 Catch:{ all -> 0x007e }
        goto L_0x0066;
    L_0x0035:
        r1 = r5.getResources();	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r2 = androidx.camera.core.R.string.androidx_camera_default_config_provider;	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r1 = r1.getString(r2);	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r1 = java.lang.Class.forName(r1);	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r2 = 0;	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r4 = new java.lang.Class[r2];	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r1 = r1.getDeclaredConstructor(r4);	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r2 = new java.lang.Object[r2];	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r1 = r1.newInstance(r2);	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r1 = (androidx.camera.core.CameraXConfig.Provider) r1;	 Catch:{ NotFoundException -> 0x005e, ClassNotFoundException -> 0x005c, InstantiationException -> 0x005a, InvocationTargetException -> 0x0058, NoSuchMethodException -> 0x0056, IllegalAccessException -> 0x0054 }
        r3 = r1;
        goto L_0x0066;
    L_0x0054:
        r1 = move-exception;
        goto L_0x005f;
    L_0x0056:
        r1 = move-exception;
        goto L_0x005f;
    L_0x0058:
        r1 = move-exception;
        goto L_0x005f;
    L_0x005a:
        r1 = move-exception;
        goto L_0x005f;
    L_0x005c:
        r1 = move-exception;
        goto L_0x005f;
    L_0x005e:
        r1 = move-exception;
    L_0x005f:
        r2 = "CameraX";	 Catch:{ all -> 0x007e }
        r4 = "Failed to retrieve default CameraXConfig.Provider from resources";	 Catch:{ all -> 0x007e }
        android.util.Log.e(r2, r4, r1);	 Catch:{ all -> 0x007e }
    L_0x0066:
        if (r3 == 0) goto L_0x0074;	 Catch:{ all -> 0x007e }
    L_0x0068:
        r1 = r3.getCameraXConfig();	 Catch:{ all -> 0x007e }
        initializeLocked(r5, r1);	 Catch:{ all -> 0x007e }
        r1 = getInstanceLocked();	 Catch:{ all -> 0x007e }
        goto L_0x007c;	 Catch:{ all -> 0x007e }
    L_0x0074:
        r5 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x007e }
        r1 = "CameraX is not initialized properly. Either the CameraXConfig.Provider interface must be implemented by your Application class or a CameraXConfig must be explicitly provided for initialization.";	 Catch:{ all -> 0x007e }
        r5.<init>(r1);	 Catch:{ all -> 0x007e }
        throw r5;	 Catch:{ all -> 0x007e }
    L_0x007c:
        monitor-exit(r0);	 Catch:{ all -> 0x007e }
        return r1;	 Catch:{ all -> 0x007e }
    L_0x007e:
        r5 = move-exception;	 Catch:{ all -> 0x007e }
        monitor-exit(r0);	 Catch:{ all -> 0x007e }
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.getOrCreateInstance(android.content.Context):com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
    }

    @NonNull
    private static ListenableFuture<CameraX> getInstance() {
        ListenableFuture<CameraX> instanceLocked;
        synchronized (sInitializeLock) {
            instanceLocked = getInstanceLocked();
        }
        return instanceLocked;
    }

    @GuardedBy("sInitializeLock")
    @NonNull
    private static ListenableFuture<CameraX> getInstanceLocked() {
        if (!sTargetInitialized) {
            return Futures.immediateFailedFuture(new IllegalStateException("Must call CameraX.initialize() first"));
        }
        return Futures.transform(sInitializeFuture, new -$$Lambda$CameraX$VEE9dh7_HJjJWwjbSbma-1Kbo5Y(sInstance), CameraXExecutors.directExecutor());
    }

    @NonNull
    private static CameraX waitInitialized() {
        try {
            return (CameraX) getInstance().get(3, TimeUnit.SECONDS);
        } catch (Throwable e) {
            throw new IllegalStateException(e);
        } catch (Throwable e2) {
            throw new IllegalStateException(e2);
        } catch (Throwable e22) {
            throw new IllegalStateException(e22);
        }
    }

    private static Map<UseCase, Size> calculateSuggestedResolutions(@NonNull CameraInfoInternal cameraInfoInternal, @NonNull List<UseCase> list, @NonNull List<UseCase> list2) {
        List arrayList = new ArrayList();
        String cameraId = cameraInfoInternal.getCameraId();
        for (UseCase useCase : list) {
            arrayList.add(getSurfaceManager().transformSurfaceConfig(cameraId, useCase.getImageFormat(), useCase.getAttachedSurfaceResolution()));
        }
        list = new HashMap();
        for (UseCase useCase2 : list2) {
            list.put(useCase2.applyDefaults(useCase2.getUseCaseConfig(), useCase2.getDefaultBuilder(cameraInfoInternal)), useCase2);
        }
        cameraInfoInternal = getSurfaceManager().getSuggestedResolutions(cameraId, arrayList, new ArrayList(list.keySet()));
        list2 = new HashMap();
        list = list.entrySet().iterator();
        while (list.hasNext()) {
            Entry entry = (Entry) list.next();
            list2.put((UseCase) entry.getValue(), (Size) cameraInfoInternal.get(entry.getKey()));
        }
        return list2;
    }

    private CameraDeviceSurfaceManager getCameraDeviceSurfaceManager() {
        CameraDeviceSurfaceManager cameraDeviceSurfaceManager = this.mSurfaceManager;
        if (cameraDeviceSurfaceManager != null) {
            return cameraDeviceSurfaceManager;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    private UseCaseConfigFactory getDefaultConfigFactory() {
        UseCaseConfigFactory useCaseConfigFactory = this.mDefaultConfigFactory;
        if (useCaseConfigFactory != null) {
            return useCaseConfigFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    private ListenableFuture<Void> initInternal(Context context, CameraXConfig cameraXConfig) {
        synchronized (this.mInitializeLock) {
            Preconditions.checkState(this.mInitState == InternalInitState.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.mInitState = InternalInitState.INITIALIZING;
            context = CallbackToFutureAdapter.getFuture(new -$$Lambda$CameraX$4E6qa025Kj0hVMOg15hnO-5sf0U(this, context, cameraXConfig));
        }
        return context;
    }

    public /* synthetic */ Object lambda$initInternal$6$CameraX(Context context, CameraXConfig cameraXConfig, Completer completer) throws Exception {
        this.mCameraExecutor.execute(new -$$Lambda$CameraX$3UkmbcilvKeDwVZepadUQuL9RvE(this, context, cameraXConfig, completer));
        return "CameraX initInternal";
    }

    public /* synthetic */ void lambda$initInternal$5$CameraX(Context context, CameraXConfig cameraXConfig, Completer completer) {
        try {
            this.mContext = context.getApplicationContext();
            Provider cameraFactoryProvider = cameraXConfig.getCameraFactoryProvider(null);
            if (cameraFactoryProvider == null) {
                context = new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory.");
                synchronized (this.mInitializeLock) {
                    this.mInitState = InternalInitState.INITIALIZED;
                }
                completer.setException(context);
                return;
            }
            this.mCameraFactory = cameraFactoryProvider.newInstance(context);
            CameraDeviceSurfaceManager.Provider deviceSurfaceManagerProvider = cameraXConfig.getDeviceSurfaceManagerProvider(null);
            if (deviceSurfaceManagerProvider == null) {
                context = new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager.");
                synchronized (this.mInitializeLock) {
                    this.mInitState = InternalInitState.INITIALIZED;
                }
                completer.setException(context);
                return;
            }
            this.mSurfaceManager = deviceSurfaceManagerProvider.newInstance(context);
            cameraXConfig = cameraXConfig.getUseCaseConfigFactoryProvider(null);
            if (cameraXConfig == null) {
                context = new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory.");
                synchronized (this.mInitializeLock) {
                    this.mInitState = InternalInitState.INITIALIZED;
                }
                completer.setException(context);
                return;
            }
            this.mDefaultConfigFactory = cameraXConfig.newInstance(context);
            if ((this.mCameraExecutor instanceof CameraExecutor) != null) {
                ((CameraExecutor) this.mCameraExecutor).init(this.mCameraFactory);
            }
            this.mCameraRepository.init(this.mCameraFactory);
            synchronized (this.mInitializeLock) {
                this.mInitState = InternalInitState.INITIALIZED;
            }
            completer.set(null);
        } catch (Throwable th) {
            synchronized (this.mInitializeLock) {
                this.mInitState = InternalInitState.INITIALIZED;
                completer.set(null);
            }
        }
    }

    @NonNull
    private ListenableFuture<Void> shutdownInternal() {
        synchronized (this.mInitializeLock) {
            int i = AnonymousClass3.$SwitchMap$androidx$camera$core$CameraX$InternalInitState[this.mInitState.ordinal()];
            ListenableFuture<Void> immediateFuture;
            if (i == 1) {
                this.mInitState = InternalInitState.SHUTDOWN;
                immediateFuture = Futures.immediateFuture(null);
                return immediateFuture;
            } else if (i != 2) {
                if (i == 3) {
                    this.mInitState = InternalInitState.SHUTDOWN;
                    this.mShutdownInternalFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$CameraX$kZGZ3U2NTHv0y-Uj9y-NdcLq1kc());
                }
                immediateFuture = this.mShutdownInternalFuture;
                return immediateFuture;
            } else {
                throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
            }
        }
    }

    public /* synthetic */ Object lambda$shutdownInternal$8$CameraX(Completer completer) throws Exception {
        this.mCameraRepository.deinit().addListener(new -$$Lambda$CameraX$BBLp8ivDOEjJMvoAB2UwnVF57GQ(this, completer), this.mCameraExecutor);
        return "CameraX shutdownInternal";
    }

    public /* synthetic */ void lambda$shutdownInternal$7$CameraX(Completer completer) {
        Executor executor = this.mCameraExecutor;
        if (executor instanceof CameraExecutor) {
            ((CameraExecutor) executor).deinit();
        }
        completer.set(null);
    }

    private boolean isInitializedInternal() {
        boolean z;
        synchronized (this.mInitializeLock) {
            z = this.mInitState == InternalInitState.INITIALIZED;
        }
        return z;
    }

    private UseCaseGroupLifecycleController getOrCreateUseCaseGroup(LifecycleOwner lifecycleOwner) {
        return this.mUseCaseGroupRepository.getOrCreateUseCaseGroup(lifecycleOwner, new UseCaseGroupSetup() {
            public void setup(UseCaseGroup useCaseGroup) {
                useCaseGroup.setListener(CameraX.this.mCameraRepository);
            }
        });
    }

    private CameraRepository getCameraRepository() {
        return this.mCameraRepository;
    }
}
