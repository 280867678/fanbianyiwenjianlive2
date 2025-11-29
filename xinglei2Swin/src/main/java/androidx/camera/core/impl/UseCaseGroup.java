package androidx.camera.core.impl;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.camera.core.UseCase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class UseCaseGroup {
    private static final String TAG = "UseCaseGroup";
    private volatile boolean mIsActive = false;
    private final Object mListenerLock = new Object();
    @GuardedBy("mListenerLock")
    private StateChangeCallback mStateChangeCallback;
    @GuardedBy("mUseCasesLock")
    private final Set<UseCase> mUseCases = new HashSet();
    private final Object mUseCasesLock = new Object();

    public interface StateChangeCallback {
        void onGroupActive(@NonNull UseCaseGroup useCaseGroup);

        void onGroupInactive(@NonNull UseCaseGroup useCaseGroup);
    }

    public void start() {
        synchronized (this.mListenerLock) {
            if (this.mStateChangeCallback != null) {
                this.mStateChangeCallback.onGroupActive(this);
            }
            this.mIsActive = true;
        }
    }

    public void stop() {
        synchronized (this.mListenerLock) {
            if (this.mStateChangeCallback != null) {
                this.mStateChangeCallback.onGroupInactive(this);
            }
            this.mIsActive = false;
        }
    }

    public void setListener(@NonNull StateChangeCallback stateChangeCallback) {
        synchronized (this.mListenerLock) {
            this.mStateChangeCallback = stateChangeCallback;
        }
    }

    public boolean addUseCase(@NonNull UseCase useCase) {
        synchronized (this.mUseCasesLock) {
            useCase = this.mUseCases.add(useCase);
        }
        return useCase;
    }

    public boolean contains(@NonNull UseCase useCase) {
        synchronized (this.mUseCasesLock) {
            useCase = this.mUseCases.contains(useCase);
        }
        return useCase;
    }

    public boolean removeUseCase(@NonNull UseCase useCase) {
        synchronized (this.mUseCasesLock) {
            useCase = this.mUseCases.remove(useCase);
        }
        return useCase;
    }

    public void destroy() {
        List<UseCase> arrayList = new ArrayList();
        synchronized (this.mUseCasesLock) {
            arrayList.addAll(this.mUseCases);
            this.mUseCases.clear();
        }
        for (UseCase useCase : arrayList) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Destroying use case: ");
            stringBuilder.append(useCase.getName());
            Log.d(TAG, stringBuilder.toString());
            useCase.onDetach();
            useCase.onDestroy();
        }
    }

    @NonNull
    public Collection<UseCase> getUseCases() {
        Collection<UseCase> unmodifiableCollection;
        synchronized (this.mUseCasesLock) {
            unmodifiableCollection = Collections.unmodifiableCollection(this.mUseCases);
        }
        return unmodifiableCollection;
    }

    @NonNull
    public Map<String, Set<UseCase>> getCameraIdToUseCaseMap() {
        Map hashMap = new HashMap();
        synchronized (this.mUseCasesLock) {
            for (UseCase useCase : this.mUseCases) {
                CameraInternal boundCamera = useCase.getBoundCamera();
                if (boundCamera != null) {
                    String cameraId = boundCamera.getCameraInfoInternal().getCameraId();
                    Set set = (Set) hashMap.get(cameraId);
                    if (set == null) {
                        set = new HashSet();
                    }
                    set.add(useCase);
                    hashMap.put(cameraId, set);
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public boolean isActive() {
        return this.mIsActive;
    }
}
