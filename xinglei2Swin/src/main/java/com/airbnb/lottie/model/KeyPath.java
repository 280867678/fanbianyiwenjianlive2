package com.airbnb.lottie.model;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KeyPath {
    private final List<String> keys;
    @Nullable
    private KeyPathElement resolvedElement;

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    private KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }

    @CheckResult
    @RestrictTo({Scope.LIBRARY})
    public KeyPath addKey(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.keys.add(str);
        return keyPath;
    }

    @RestrictTo({Scope.LIBRARY})
    public KeyPath resolve(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.resolvedElement = keyPathElement;
        return keyPath;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY})
    public KeyPathElement getResolvedElement() {
        return this.resolvedElement;
    }

    @RestrictTo({Scope.LIBRARY})
    public boolean matches(String str, int i) {
        if (isContainer(str)) {
            return true;
        }
        if (i >= this.keys.size()) {
            return false;
        }
        if (((String) this.keys.get(i)).equals(str) == null && ((String) this.keys.get(i)).equals("**") == null) {
            if (((String) this.keys.get(i)).equals("*") == null) {
                return false;
            }
        }
        return true;
    }

    @RestrictTo({Scope.LIBRARY})
    public int incrementDepthBy(String str, int i) {
        if (isContainer(str)) {
            return 0;
        }
        if (!((String) this.keys.get(i)).equals("**")) {
            return 1;
        }
        if (i == this.keys.size() - 1 || ((String) this.keys.get(i + 1)).equals(str) == null) {
            return 0;
        }
        return 2;
    }

    @RestrictTo({Scope.LIBRARY})
    public boolean fullyResolvesTo(String str, int i) {
        boolean z = false;
        if (i >= this.keys.size()) {
            return false;
        }
        Object obj = i == this.keys.size() - 1 ? 1 : null;
        String str2 = (String) this.keys.get(i);
        if (str2.equals("**")) {
            Object obj2 = (obj == null && ((String) this.keys.get(i + 1)).equals(str)) ? 1 : null;
            if (obj2 != null) {
                if (i == this.keys.size() - 2 || (i == this.keys.size() - 3 && endsWithGlobstar() != null)) {
                    z = true;
                }
                return z;
            } else if (obj != null) {
                return true;
            } else {
                i++;
                if (i < this.keys.size() - 1) {
                    return false;
                }
                return ((String) this.keys.get(i)).equals(str);
            }
        }
        if (str2.equals(str) == null) {
            if (str2.equals("*") == null) {
                str = null;
                if ((obj != null || (i == this.keys.size() - 2 && endsWithGlobstar() != 0)) && r6 != null) {
                    z = true;
                }
                return z;
            }
        }
        str = true;
        z = true;
        return z;
    }

    @RestrictTo({Scope.LIBRARY})
    public boolean propagateToChildren(String str, int i) {
        boolean z = true;
        if (str.equals("__container") != null) {
            return true;
        }
        if (i >= this.keys.size() - 1) {
            if (((String) this.keys.get(i)).equals("**") == null) {
                z = false;
            }
        }
        return z;
    }

    private boolean isContainer(String str) {
        return str.equals("__container");
    }

    private boolean endsWithGlobstar() {
        List list = this.keys;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    public String keysToString() {
        return this.keys.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("KeyPath{keys=");
        stringBuilder.append(this.keys);
        stringBuilder.append(",resolved=");
        stringBuilder.append(this.resolvedElement != null);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
