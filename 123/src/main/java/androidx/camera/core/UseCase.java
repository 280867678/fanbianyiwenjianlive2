package androidx.camera.core;

import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config.Option;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfig.Builder;
import androidx.camera.core.internal.TargetConfig;
import androidx.core.util.Preconditions;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class UseCase {
    private Size mAttachedResolution;
    private SessionConfig mAttachedSessionConfig = SessionConfig.defaultEmptySessionConfig();
    @GuardedBy("mBoundCameraLock")
    private CameraInternal mBoundCamera;
    private final Object mBoundCameraLock = new Object();
    private State mState = State.INACTIVE;
    private final Set<StateChangeCallback> mStateChangeCallbacks = new HashSet();
    private UseCaseConfig<?> mUseCaseConfig;

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$UseCase$State = new int[State.values().length];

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
            r0 = androidx.camera.core.UseCase.State.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$core$UseCase$State = r0;
            r0 = $SwitchMap$androidx$camera$core$UseCase$State;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.core.UseCase.State.INACTIVE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$core$UseCase$State;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.core.UseCase.State.ACTIVE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.UseCase.1.<clinit>():void");
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public interface EventCallback {
        void onBind(@NonNull String str);

        void onUnbind();
    }

    enum State {
        ACTIVE,
        INACTIVE
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public interface StateChangeCallback {
        void onUseCaseActive(@NonNull UseCase useCase);

        void onUseCaseInactive(@NonNull UseCase useCase);

        void onUseCaseReset(@NonNull UseCase useCase);

        void onUseCaseUpdated(@NonNull UseCase useCase);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void clear() {
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected Builder<?, ?, ?> getDefaultBuilder(@Nullable CameraInfo cameraInfo) {
        return null;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected void onCameraControlReady() {
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void onDestroy() {
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void onStateOffline() {
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void onStateOnline() {
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected abstract Size onSuggestedResolutionUpdated(@NonNull Size size);

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected UseCase(@NonNull UseCaseConfig<?> useCaseConfig) {
        updateUseCaseConfig(useCaseConfig);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void updateUseCaseConfig(@NonNull UseCaseConfig<?> useCaseConfig) {
        this.mUseCaseConfig = applyDefaults(useCaseConfig, getDefaultBuilder(getBoundCamera() == null ? null : getBoundCamera().getCameraInfo()));
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected UseCaseConfig<?> applyDefaults(@NonNull UseCaseConfig<?> useCaseConfig, @Nullable Builder<?, ?, ?> builder) {
        if (builder == null) {
            return useCaseConfig;
        }
        MutableConfig mutableConfig = builder.getMutableConfig();
        if (useCaseConfig.containsOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO) && mutableConfig.containsOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO_CUSTOM)) {
            mutableConfig.removeOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO_CUSTOM);
        }
        for (Option option : useCaseConfig.listOptions()) {
            mutableConfig.insertOption(option, useCaseConfig.retrieveOption(option));
        }
        return builder.getUseCaseConfig();
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected void updateSessionConfig(@NonNull SessionConfig sessionConfig) {
        this.mAttachedSessionConfig = sessionConfig;
    }

    private void addStateChangeCallback(@NonNull StateChangeCallback stateChangeCallback) {
        this.mStateChangeCallbacks.add(stateChangeCallback);
    }

    private void removeStateChangeCallback(@NonNull StateChangeCallback stateChangeCallback) {
        this.mStateChangeCallbacks.remove(stateChangeCallback);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public SessionConfig getSessionConfig() {
        return this.mAttachedSessionConfig;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void notifyActive() {
        this.mState = State.ACTIVE;
        notifyState();
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void notifyInactive() {
        this.mState = State.INACTIVE;
        notifyState();
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void notifyUpdated() {
        for (StateChangeCallback onUseCaseUpdated : this.mStateChangeCallbacks) {
            onUseCaseUpdated.onUseCaseUpdated(this);
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void notifyReset() {
        for (StateChangeCallback onUseCaseReset : this.mStateChangeCallbacks) {
            onUseCaseReset.onUseCaseReset(this);
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected final void notifyState() {
        int i = AnonymousClass1.$SwitchMap$androidx$camera$core$UseCase$State[this.mState.ordinal()];
        if (i == 1) {
            for (StateChangeCallback onUseCaseInactive : this.mStateChangeCallbacks) {
                onUseCaseInactive.onUseCaseInactive(this);
            }
        } else if (i == 2) {
            for (StateChangeCallback onUseCaseInactive2 : this.mStateChangeCallbacks) {
                onUseCaseInactive2.onUseCaseActive(this);
            }
        }
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected String getBoundCameraId() {
        CameraInternal boundCamera = getBoundCamera();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No camera bound to use case: ");
        stringBuilder.append(this);
        return ((CameraInternal) Preconditions.checkNotNull(boundCamera, stringBuilder.toString())).getCameraInfoInternal().getCameraId();
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected boolean isCurrentlyBoundCamera(@NonNull String str) {
        if (getBoundCamera() == null) {
            return null;
        }
        return Objects.equals(str, getBoundCameraId());
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public String getName() {
        TargetConfig targetConfig = this.mUseCaseConfig;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<UnknownUseCase-");
        stringBuilder.append(hashCode());
        stringBuilder.append(">");
        return targetConfig.getTargetName(stringBuilder.toString());
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public UseCaseConfig<?> getUseCaseConfig() {
        return this.mUseCaseConfig;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public CameraInternal getBoundCamera() {
        CameraInternal cameraInternal;
        synchronized (this.mBoundCameraLock) {
            cameraInternal = this.mBoundCamera;
        }
        return cameraInternal;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public Size getAttachedSurfaceResolution() {
        return this.mAttachedResolution;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void updateSuggestedResolution(@NonNull Size size) {
        this.mAttachedResolution = onSuggestedResolutionUpdated(size);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected void onAttach(@NonNull CameraInternal cameraInternal) {
        synchronized (this.mBoundCameraLock) {
            this.mBoundCamera = cameraInternal;
            addStateChangeCallback(cameraInternal);
        }
        updateUseCaseConfig(this.mUseCaseConfig);
        EventCallback useCaseEventCallback = this.mUseCaseConfig.getUseCaseEventCallback(null);
        if (useCaseEventCallback != null) {
            useCaseEventCallback.onBind(cameraInternal.getCameraInfoInternal().getCameraId());
        }
        onCameraControlReady();
    }

    @RestrictTo({Scope.LIBRARY})
    public void onDetach() {
        clear();
        EventCallback useCaseEventCallback = this.mUseCaseConfig.getUseCaseEventCallback(null);
        if (useCaseEventCallback != null) {
            useCaseEventCallback.onUnbind();
        }
        synchronized (this.mBoundCameraLock) {
            if (this.mBoundCamera != null) {
                this.mBoundCamera.removeOnlineUseCase(Collections.singleton(this));
                removeStateChangeCallback(this.mBoundCamera);
                this.mBoundCamera = null;
            }
        }
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected CameraControlInternal getCameraControl() {
        synchronized (this.mBoundCameraLock) {
            if (this.mBoundCamera == null) {
                CameraControlInternal cameraControlInternal = CameraControlInternal.DEFAULT_EMPTY_INSTANCE;
                return cameraControlInternal;
            }
            cameraControlInternal = this.mBoundCamera.getCameraControlInternal();
            return cameraControlInternal;
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public int getImageFormat() {
        return this.mUseCaseConfig.getInputFormat();
    }
}
