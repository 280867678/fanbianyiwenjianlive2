package tencent.p488p;

import android.content.res.Resources;
import android.widget.SpinnerAdapter;

/* renamed from: tencent.p.g0 */
/* loaded from: classes.dex */
public interface ThemedSpinnerAdapter extends SpinnerAdapter {
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(Resources.Theme theme);
}
