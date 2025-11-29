package dagger.internal;

public final class Preconditions {
    public static <T> T checkNotNull(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static <T> T checkNotNull(T t, String str, Object obj) {
        if (t != null) {
            return t;
        }
        t = "%s";
        if (!str.contains(t)) {
            throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
        } else if (str.indexOf(t) == str.lastIndexOf(t)) {
            if (obj instanceof Class) {
                obj = ((Class) obj).getCanonicalName();
            } else {
                obj = String.valueOf(obj);
            }
            throw new NullPointerException(str.replace(t, obj));
        } else {
            throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
        }
    }

    private Preconditions() {
    }
}
