package androidx.core.p019c.p020a;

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
    public static final String f3268a = "android.hardware.display.category.PRESENTATION";

    /* renamed from: b */
    private static final WeakHashMap<Context, DisplayManagerCompat> f3269b = new WeakHashMap<>();

    /* renamed from: c */
    private final Context f3270c;

    private DisplayManagerCompat(Context context) {
        this.f3270c = context;
    }

    @NonNull
    /* renamed from: a */
    public static DisplayManagerCompat m35975a(@NonNull Context context) {
        DisplayManagerCompat aVar;
        synchronized (f3269b) {
            aVar = f3269b.get(context);
            if (aVar == null) {
                aVar = new DisplayManagerCompat(context);
                f3269b.put(context, aVar);
            }
        }
        return aVar;
    }

    @Nullable
    /* renamed from: a */
    public Display m35976a(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f3270c.getSystemService("display")).getDisplay(i);
        }
        Display defaultDisplay = ((WindowManager) this.f3270c.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getDisplayId() == i) {
            return defaultDisplay;
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public Display[] m35977a() {
        return Build.VERSION.SDK_INT >= 17 ? ((DisplayManager) this.f3270c.getSystemService("display")).getDisplays() : new Display[]{((WindowManager) this.f3270c.getSystemService("window")).getDefaultDisplay()};
    }

    @NonNull
    /* renamed from: a */
    public Display[] m35974a(@Nullable String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f3270c.getSystemService("display")).getDisplays(str);
        }
        return str == null ? new Display[0] : new Display[]{((WindowManager) this.f3270c.getSystemService("window")).getDefaultDisplay()};
    }
}
