package android.databinding;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.view.View;
import java.util.Collections;
import java.util.List;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.j */
/* loaded from: classes3.dex */
public abstract class AbstractC0177j {
    public abstract String convertBrIdToString(int i);

    public abstract ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i);

    public abstract ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i);

    public abstract int getLayoutId(String str);

    @AbstractC0208af
    public List<AbstractC0177j> collectDependencies() {
        return Collections.emptyList();
    }
}
