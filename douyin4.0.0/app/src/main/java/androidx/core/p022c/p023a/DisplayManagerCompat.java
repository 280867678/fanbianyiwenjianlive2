package androidx.core.p022c.p023a;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.WeakHashMap;

/* renamed from: androidx.core.c.a.a */
/* loaded from: classes.dex */
public final class DisplayManagerCompat {

    /* renamed from: a */
    public static final String f4625a = "android.hardware.display.category.PRESENTATION";

    /* renamed from: b */
    private static final WeakHashMap<Context, DisplayManagerCompat> f4626b = new WeakHashMap<>();

    /* renamed from: c */
    private final Context f4627c;

    private DisplayManagerCompat(Context context) {
        this.f4627c = context;
    }

    @NonNull
    /* renamed from: a */
    public static DisplayManagerCompat m39772a(@NonNull Context context) {
        DisplayManagerCompat aVar;
        synchronized (f4626b) {
            aVar = f4626b.get(context);
            if (aVar == null) {
                aVar = new DisplayManagerCompat(context);
                f4626b.put(context, aVar);
            }
        }
        return aVar;
    }

    @Nullable
    /* renamed from: a */
    public Display m39773a(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f4627c.getSystemService("display")).getDisplay(i);
        }
        Display defaultDisplay = ((WindowManager) this.f4627c.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getDisplayId() == i) {
            return defaultDisplay;
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public Display[] m39774a() {
        return Build.VERSION.SDK_INT >= 17 ? ((DisplayManager) this.f4627c.getSystemService("display")).getDisplays() : new Display[]{((WindowManager) this.f4627c.getSystemService("window")).getDefaultDisplay()};
    }

    @NonNull
    /* renamed from: a */
    public Display[] m39771a(@Nullable String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f4627c.getSystemService("display")).getDisplays(str);
        }
        return str == null ? new Display[0] : new Display[]{((WindowManager) this.f4627c.getSystemService("window")).getDefaultDisplay()};
    }
}
