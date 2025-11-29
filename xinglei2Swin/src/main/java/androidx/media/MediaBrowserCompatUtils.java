package androidx.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;

@RestrictTo({Scope.LIBRARY_GROUP})
public class MediaBrowserCompatUtils {
    public static boolean areSameOptions(Bundle bundle, Bundle bundle2) {
        boolean z = true;
        if (bundle == bundle2) {
            return true;
        }
        String str = MediaBrowserCompat.EXTRA_PAGE_SIZE;
        String str2 = MediaBrowserCompat.EXTRA_PAGE;
        if (bundle == null) {
            if (bundle2.getInt(str2, -1) != -1 || bundle2.getInt(str, -1) != -1) {
                z = false;
            }
            return z;
        } else if (bundle2 == null) {
            if (bundle.getInt(str2, -1) != -1 || bundle.getInt(str, -1) != -1) {
                z = false;
            }
            return z;
        } else {
            if (bundle.getInt(str2, -1) != bundle2.getInt(str2, -1) || bundle.getInt(str, -1) != bundle2.getInt(str, -1)) {
                z = false;
            }
            return z;
        }
    }

    public static boolean hasDuplicatedItems(Bundle bundle, Bundle bundle2) {
        int i;
        String str = MediaBrowserCompat.EXTRA_PAGE;
        int i2 = bundle == null ? -1 : bundle.getInt(str, -1);
        if (bundle2 == null) {
            i = -1;
        } else {
            i = bundle2.getInt(str, -1);
        }
        String str2 = MediaBrowserCompat.EXTRA_PAGE_SIZE;
        if (bundle == null) {
            bundle = -1;
        } else {
            bundle = bundle.getInt(str2, -1);
        }
        if (bundle2 == null) {
            bundle2 = -1;
        } else {
            bundle2 = bundle2.getInt(str2, -1);
        }
        int i3 = Integer.MAX_VALUE;
        if (i2 != -1) {
            if (bundle != -1) {
                i2 *= bundle;
                bundle = (bundle + i2) - 1;
                if (i != -1) {
                    if (bundle2 == -1) {
                        i *= bundle2;
                        i3 = (bundle2 + i) - 1;
                        return bundle < i && i3 >= i2;
                    }
                }
                i = 0;
                if (bundle < i) {
                }
            }
        }
        bundle = Integer.MAX_VALUE;
        i2 = 0;
        if (i != -1) {
            if (bundle2 == -1) {
                i *= bundle2;
                i3 = (bundle2 + i) - 1;
                if (bundle < i) {
                }
            }
        }
        i = 0;
        if (bundle < i) {
        }
    }

    private MediaBrowserCompatUtils() {
    }
}
