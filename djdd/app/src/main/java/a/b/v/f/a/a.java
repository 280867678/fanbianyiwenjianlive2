package a.b.v.f.a;

import a.b.a.o0;
import android.view.Menu;

/* compiled from: SupportMenu.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public interface a extends Menu {
    public static final int CATEGORY_MASK = -65536;
    public static final int CATEGORY_SHIFT = 16;
    public static final int FLAG_KEEP_OPEN_ON_SUBMENU_OPENED = 4;
    public static final int SUPPORTED_MODIFIERS_MASK = 69647;
    public static final int USER_MASK = 65535;
    public static final int USER_SHIFT = 0;

    @Override // android.view.Menu
    void setGroupDividerEnabled(boolean z);
}
