package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class LensFacingConverter {
    private LensFacingConverter() {
    }

    @NonNull
    public static Integer[] values() {
        return new Integer[]{Integer.valueOf(0), Integer.valueOf(1)};
    }

    public static int valueOf(@Nullable String str) {
        if (str != null) {
            Object obj = -1;
            int hashCode = str.hashCode();
            if (hashCode != 2030823) {
                if (hashCode == 67167753) {
                    if (str.equals("FRONT")) {
                        obj = null;
                    }
                }
            } else if (str.equals("BACK")) {
                obj = 1;
            }
            if (obj == null) {
                return 0;
            }
            if (obj == 1) {
                return 1;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown len facing name ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new NullPointerException("name cannot be null");
    }

    @NonNull
    public static String nameOf(int i) {
        if (i == 0) {
            return "FRONT";
        }
        if (i == 1) {
            return "BACK";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown lens facing ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
