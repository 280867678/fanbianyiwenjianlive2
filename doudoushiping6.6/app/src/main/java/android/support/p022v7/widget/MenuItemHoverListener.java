package android.support.p022v7.widget;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.p022v7.view.menu.MenuBuilder;
import android.view.MenuItem;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.v7.widget.MenuItemHoverListener */
/* loaded from: classes2.dex */
public interface MenuItemHoverListener {
    void onItemHoverEnter(@AbstractC0208af MenuBuilder menuBuilder, @AbstractC0208af MenuItem menuItem);

    void onItemHoverExit(@AbstractC0208af MenuBuilder menuBuilder, @AbstractC0208af MenuItem menuItem);
}
