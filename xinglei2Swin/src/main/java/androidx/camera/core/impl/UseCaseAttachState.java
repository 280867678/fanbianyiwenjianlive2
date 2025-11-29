package androidx.camera.core.impl;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.SessionConfig.ValidatingBuilder;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class UseCaseAttachState {
    private static final String TAG = "UseCaseAttachState";
    private final Map<UseCase, UseCaseAttachInfo> mAttachedUseCasesToInfoMap = new HashMap();
    private final String mCameraId;

    private interface AttachStateFilter {
        boolean filter(UseCaseAttachInfo useCaseAttachInfo);
    }

    private static final class UseCaseAttachInfo {
        private boolean mActive = false;
        private boolean mOnline = false;
        @NonNull
        private final SessionConfig mSessionConfig;

        UseCaseAttachInfo(@NonNull SessionConfig sessionConfig) {
            this.mSessionConfig = sessionConfig;
        }

        @NonNull
        SessionConfig getSessionConfig() {
            return this.mSessionConfig;
        }

        boolean getOnline() {
            return this.mOnline;
        }

        void setOnline(boolean z) {
            this.mOnline = z;
        }

        boolean getActive() {
            return this.mActive;
        }

        void setActive(boolean z) {
            this.mActive = z;
        }
    }

    public UseCaseAttachState(@NonNull String str) {
        this.mCameraId = str;
    }

    public void setUseCaseActive(@NonNull UseCase useCase) {
        getOrCreateUseCaseAttachInfo(useCase).setActive(true);
    }

    public void setUseCaseInactive(@NonNull UseCase useCase) {
        if (this.mAttachedUseCasesToInfoMap.containsKey(useCase)) {
            UseCaseAttachInfo useCaseAttachInfo = (UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase);
            useCaseAttachInfo.setActive(false);
            if (!useCaseAttachInfo.getOnline()) {
                this.mAttachedUseCasesToInfoMap.remove(useCase);
            }
        }
    }

    public void setUseCaseOnline(@NonNull UseCase useCase) {
        getOrCreateUseCaseAttachInfo(useCase).setOnline(true);
    }

    public void setUseCaseOffline(@NonNull UseCase useCase) {
        if (this.mAttachedUseCasesToInfoMap.containsKey(useCase)) {
            UseCaseAttachInfo useCaseAttachInfo = (UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase);
            useCaseAttachInfo.setOnline(false);
            if (!useCaseAttachInfo.getActive()) {
                this.mAttachedUseCasesToInfoMap.remove(useCase);
            }
        }
    }

    public boolean isUseCaseOnline(@NonNull UseCase useCase) {
        if (this.mAttachedUseCasesToInfoMap.containsKey(useCase)) {
            return ((UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase)).getOnline();
        }
        return null;
    }

    @NonNull
    public Collection<UseCase> getOnlineUseCases() {
        return Collections.unmodifiableCollection(getUseCases(new AttachStateFilter() {
            public boolean filter(UseCaseAttachInfo useCaseAttachInfo) {
                return useCaseAttachInfo.getOnline();
            }
        }));
    }

    @NonNull
    public Collection<UseCase> getActiveAndOnlineUseCases() {
        return Collections.unmodifiableCollection(getUseCases(new AttachStateFilter() {
            public boolean filter(UseCaseAttachInfo useCaseAttachInfo) {
                return (!useCaseAttachInfo.getActive() || useCaseAttachInfo.getOnline() == null) ? null : true;
            }
        }));
    }

    public void updateUseCase(@NonNull UseCase useCase) {
        if (this.mAttachedUseCasesToInfoMap.containsKey(useCase)) {
            UseCaseAttachInfo useCaseAttachInfo = new UseCaseAttachInfo(useCase.getSessionConfig());
            UseCaseAttachInfo useCaseAttachInfo2 = (UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase);
            useCaseAttachInfo.setOnline(useCaseAttachInfo2.getOnline());
            useCaseAttachInfo.setActive(useCaseAttachInfo2.getActive());
            this.mAttachedUseCasesToInfoMap.put(useCase, useCaseAttachInfo);
        }
    }

    @NonNull
    public ValidatingBuilder getActiveAndOnlineBuilder() {
        ValidatingBuilder validatingBuilder = new ValidatingBuilder();
        List arrayList = new ArrayList();
        for (Entry entry : this.mAttachedUseCasesToInfoMap.entrySet()) {
            UseCaseAttachInfo useCaseAttachInfo = (UseCaseAttachInfo) entry.getValue();
            if (useCaseAttachInfo.getActive() && useCaseAttachInfo.getOnline()) {
                UseCase useCase = (UseCase) entry.getKey();
                validatingBuilder.add(useCaseAttachInfo.getSessionConfig());
                arrayList.add(useCase.getName());
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Active and online use case: ");
        stringBuilder.append(arrayList);
        stringBuilder.append(" for camera: ");
        stringBuilder.append(this.mCameraId);
        Log.d(TAG, stringBuilder.toString());
        return validatingBuilder;
    }

    @NonNull
    public ValidatingBuilder getOnlineBuilder() {
        ValidatingBuilder validatingBuilder = new ValidatingBuilder();
        List arrayList = new ArrayList();
        for (Entry entry : this.mAttachedUseCasesToInfoMap.entrySet()) {
            UseCaseAttachInfo useCaseAttachInfo = (UseCaseAttachInfo) entry.getValue();
            if (useCaseAttachInfo.getOnline()) {
                validatingBuilder.add(useCaseAttachInfo.getSessionConfig());
                arrayList.add(((UseCase) entry.getKey()).getName());
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("All use case: ");
        stringBuilder.append(arrayList);
        stringBuilder.append(" for camera: ");
        stringBuilder.append(this.mCameraId);
        Log.d(TAG, stringBuilder.toString());
        return validatingBuilder;
    }

    @NonNull
    public SessionConfig getUseCaseSessionConfig(@NonNull UseCase useCase) {
        if (this.mAttachedUseCasesToInfoMap.containsKey(useCase)) {
            return ((UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase)).getSessionConfig();
        }
        return SessionConfig.defaultEmptySessionConfig();
    }

    private UseCaseAttachInfo getOrCreateUseCaseAttachInfo(UseCase useCase) {
        Preconditions.checkArgument(useCase.getBoundCamera().getCameraInfoInternal().getCameraId().equals(this.mCameraId));
        UseCaseAttachInfo useCaseAttachInfo = (UseCaseAttachInfo) this.mAttachedUseCasesToInfoMap.get(useCase);
        if (useCaseAttachInfo != null) {
            return useCaseAttachInfo;
        }
        useCaseAttachInfo = new UseCaseAttachInfo(useCase.getSessionConfig());
        this.mAttachedUseCasesToInfoMap.put(useCase, useCaseAttachInfo);
        return useCaseAttachInfo;
    }

    private Collection<UseCase> getUseCases(AttachStateFilter attachStateFilter) {
        Collection arrayList = new ArrayList();
        for (Entry entry : this.mAttachedUseCasesToInfoMap.entrySet()) {
            if (attachStateFilter == null || attachStateFilter.filter((UseCaseAttachInfo) entry.getValue())) {
                arrayList.add((UseCase) entry.getKey());
            }
        }
        return arrayList;
    }
}
