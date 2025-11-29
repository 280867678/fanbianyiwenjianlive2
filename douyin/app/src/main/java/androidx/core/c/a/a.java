package androidx.core.c.a;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.WeakHashMap;

/* compiled from: DisplayManagerCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<Context, a> f815b = new WeakHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public static final String f816c = "android.hardware.display.category.PRESENTATION";

    /* renamed from: a  reason: collision with root package name */
    private final Context f817a;

    private a(Context context) {
        this.f817a = context;
    }

    @NonNull
    public static a a(@NonNull Context context) {
        a aVar;
        synchronized (f815b) {
            aVar = f815b.get(context);
            if (aVar == null) {
                aVar = new a(context);
                f815b.put(context, aVar);
            }
        }
        return aVar;
    }

    @Nullable
    public Display a(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f817a.getSystemService("display")).getDisplay(i);
        }
        Display defaultDisplay = ((WindowManager) this.f817a.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getDisplayId() == i) {
            return defaultDisplay;
        }
        return null;
    }

    @NonNull
    public Display[] a() {
        return Build.VERSION.SDK_INT >= 17 ? ((DisplayManager) this.f817a.getSystemService("display")).getDisplays() : new Display[]{((WindowManager) this.f817a.getSystemService("window")).getDefaultDisplay()};
    }

    @NonNull
    public Display[] a(@Nullable String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f817a.getSystemService("display")).getDisplays(str);
        }
        return str == null ? new Display[0] : new Display[]{((WindowManager) this.f817a.getSystemService("window")).getDefaultDisplay()};
    }
}
