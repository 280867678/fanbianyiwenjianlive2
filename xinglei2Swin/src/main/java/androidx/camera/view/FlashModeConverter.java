package androidx.camera.view;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

final class FlashModeConverter {
    private FlashModeConverter() {
    }

    public static int valueOf(@Nullable String str) {
        if (str != null) {
            Object obj = -1;
            int hashCode = str.hashCode();
            if (hashCode != 2527) {
                if (hashCode != 78159) {
                    if (hashCode == 2020783) {
                        if (str.equals("AUTO")) {
                            obj = null;
                        }
                    }
                } else if (str.equals("OFF")) {
                    obj = 2;
                }
            } else if (str.equals("ON")) {
                obj = 1;
            }
            if (obj == null) {
                return 0;
            }
            if (obj == 1) {
                return 1;
            }
            if (obj == 2) {
                return 2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown flash mode name ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new NullPointerException("name cannot be null");
    }

    @NonNull
    public static String nameOf(int i) {
        if (i == 0) {
            return "AUTO";
        }
        if (i == 1) {
            return "ON";
        }
        if (i == 2) {
            return "OFF";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown flash mode ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
