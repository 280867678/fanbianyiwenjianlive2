package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config.Option;
import androidx.camera.core.impl.Config.OptionMatcher;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class OptionsBundle implements Config {
    private static final OptionsBundle EMPTY_BUNDLE = new OptionsBundle(new TreeMap(new Comparator<Option<?>>() {
        public int compare(Option<?> option, Option<?> option2) {
            return option.getId().compareTo(option2.getId());
        }
    }));
    protected final TreeMap<Option<?>, Object> mOptions;

    OptionsBundle(TreeMap<Option<?>, Object> treeMap) {
        this.mOptions = treeMap;
    }

    @NonNull
    public static OptionsBundle from(@NonNull Config config) {
        if (OptionsBundle.class.equals(config.getClass())) {
            return (OptionsBundle) config;
        }
        TreeMap treeMap = new TreeMap(new Comparator<Option<?>>() {
            public int compare(Option<?> option, Option<?> option2) {
                return option.getId().compareTo(option2.getId());
            }
        });
        for (Option option : config.listOptions()) {
            treeMap.put(option, config.retrieveOption(option));
        }
        return new OptionsBundle(treeMap);
    }

    @NonNull
    public static OptionsBundle emptyBundle() {
        return EMPTY_BUNDLE;
    }

    @NonNull
    public Set<Option<?>> listOptions() {
        return Collections.unmodifiableSet(this.mOptions.keySet());
    }

    public boolean containsOption(@NonNull Option<?> option) {
        return this.mOptions.containsKey(option);
    }

    @Nullable
    public <ValueT> ValueT retrieveOption(@NonNull Option<ValueT> option) {
        if (this.mOptions.containsKey(option)) {
            return this.mOptions.get(option);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Option does not exist: ");
        stringBuilder.append(option);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @Nullable
    public <ValueT> ValueT retrieveOption(@NonNull Option<ValueT> option, @Nullable ValueT valueT) {
        return this.mOptions.containsKey(option) ? this.mOptions.get(option) : valueT;
    }

    public void findOptions(@NonNull String str, @NonNull OptionMatcher optionMatcher) {
        for (Entry entry : this.mOptions.tailMap(Option.create(str, Void.class)).entrySet()) {
            if (!((Option) entry.getKey()).getId().startsWith(str)) {
                return;
            }
            if (!optionMatcher.onOptionMatched((Option) entry.getKey())) {
                return;
            }
        }
    }
}
