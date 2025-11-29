package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.UseCase.EventCallback;
import androidx.camera.core.impl.Config.Option;

public interface UseCaseEventConfig {
    public static final Option<EventCallback> OPTION_USE_CASE_EVENT_CALLBACK = Option.create("camerax.core.useCaseEventCallback", EventCallback.class);

    public interface Builder<B> {
        @NonNull
        B setUseCaseEventCallback(@NonNull EventCallback eventCallback);
    }

    @NonNull
    EventCallback getUseCaseEventCallback();

    @Nullable
    EventCallback getUseCaseEventCallback(@Nullable EventCallback eventCallback);
}
