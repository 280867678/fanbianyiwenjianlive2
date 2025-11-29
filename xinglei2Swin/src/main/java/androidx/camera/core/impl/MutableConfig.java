package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config.Option;

public interface MutableConfig extends Config {
    <ValueT> void insertOption(@NonNull Option<ValueT> option, @Nullable ValueT valueT);

    @Nullable
    <ValueT> ValueT removeOption(@NonNull Option<ValueT> option);
}
