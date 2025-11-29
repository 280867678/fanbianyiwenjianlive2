package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config.Option;
import java.util.Comparator;
import java.util.TreeMap;

public final class MutableOptionsBundle extends OptionsBundle implements MutableConfig {
    private static final Comparator<Option<?>> ID_COMPARE = new Comparator<Option<?>>() {
        public int compare(Option<?> option, Option<?> option2) {
            return option.getId().compareTo(option2.getId());
        }
    };

    private MutableOptionsBundle(TreeMap<Option<?>, Object> treeMap) {
        super(treeMap);
    }

    @NonNull
    public static MutableOptionsBundle create() {
        return new MutableOptionsBundle(new TreeMap(ID_COMPARE));
    }

    @NonNull
    public static MutableOptionsBundle from(@NonNull Config config) {
        TreeMap treeMap = new TreeMap(ID_COMPARE);
        for (Option option : config.listOptions()) {
            treeMap.put(option, config.retrieveOption(option));
        }
        return new MutableOptionsBundle(treeMap);
    }

    @Nullable
    public <ValueT> ValueT removeOption(@NonNull Option<ValueT> option) {
        return this.mOptions.remove(option);
    }

    public <ValueT> void insertOption(@NonNull Option<ValueT> option, @Nullable ValueT valueT) {
        this.mOptions.put(option, valueT);
    }
}
