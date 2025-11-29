package a.b.v.e.a;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.util.WeakHashMap;

/* compiled from: DisplayManagerCompat.java */
/* loaded from: classes.dex */
public final class a {
    public static final String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION";

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<Context, a> f378b = new WeakHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final Context f379a;

    private a(Context context) {
        this.f379a = context;
    }

    @g0
    public static a a(@g0 Context context) {
        a aVar;
        synchronized (f378b) {
            aVar = f378b.get(context);
            if (aVar == null) {
                aVar = new a(context);
                f378b.put(context, aVar);
            }
        }
        return aVar;
    }

    @h0
    public Display a(int i2) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f379a.getSystemService("display")).getDisplay(i2);
        }
        Display defaultDisplay = ((WindowManager) this.f379a.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getDisplayId() == i2) {
            return defaultDisplay;
        }
        return null;
    }

    @g0
    public Display[] a() {
        return Build.VERSION.SDK_INT >= 17 ? ((DisplayManager) this.f379a.getSystemService("display")).getDisplays() : new Display[]{((WindowManager) this.f379a.getSystemService("window")).getDefaultDisplay()};
    }

    @g0
    public Display[] a(@h0 String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((DisplayManager) this.f379a.getSystemService("display")).getDisplays(str);
        }
        return str == null ? new Display[0] : new Display[]{((WindowManager) this.f379a.getSystemService("window")).getDefaultDisplay()};
    }
}
