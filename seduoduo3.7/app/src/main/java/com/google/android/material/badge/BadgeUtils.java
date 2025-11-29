package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.C3162R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.ToolbarUtils;

@ExperimentalBadgeUtils
/* loaded from: classes.dex */
public class BadgeUtils {

    /* renamed from: a */
    public static final boolean f22289a;

    /* renamed from: com.google.android.material.badge.BadgeUtils$1 */
    /* loaded from: classes.dex */
    public final class RunnableC31811 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Toolbar f22290a;

        /* renamed from: b */
        public final /* synthetic */ int f22291b;

        /* renamed from: c */
        public final /* synthetic */ BadgeDrawable f22292c;

        /* renamed from: d */
        public final /* synthetic */ FrameLayout f22293d;

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuItemView a = ToolbarUtils.m20494a(this.f22290a, this.f22291b);
            if (a != null) {
                BadgeUtils.m21617a(this.f22292c, this.f22290a.getResources());
                BadgeUtils.m21615a(this.f22292c, a, this.f22293d);
            }
        }
    }

    static {
        f22289a = Build.VERSION.SDK_INT < 18;
    }

    /* renamed from: a */
    public static void m21619a(@NonNull Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }

    /* renamed from: b */
    public static void m21614b(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, @Nullable FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        badgeDrawable.setBounds(rect);
        badgeDrawable.m21670a(view, frameLayout);
    }

    /* renamed from: a */
    public static void m21615a(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, @Nullable FrameLayout frameLayout) {
        m21614b(badgeDrawable, view, frameLayout);
        if (badgeDrawable.m21660d() != null) {
            badgeDrawable.m21660d().setForeground(badgeDrawable);
        } else if (!f22289a) {
            view.getOverlay().add(badgeDrawable);
        } else {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        }
    }

    /* renamed from: a */
    public static void m21616a(@Nullable BadgeDrawable badgeDrawable, @NonNull View view) {
        if (badgeDrawable != null) {
            if (f22289a || badgeDrawable.m21660d() != null) {
                badgeDrawable.m21660d().setForeground(null);
            } else {
                view.getOverlay().remove(badgeDrawable);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m21617a(BadgeDrawable badgeDrawable, Resources resources) {
        badgeDrawable.m21678a(resources.getDimensionPixelOffset(C3162R.dimen.mtrl_badge_toolbar_action_menu_item_horizontal_offset));
        badgeDrawable.m21665b(resources.getDimensionPixelOffset(C3162R.dimen.mtrl_badge_toolbar_action_menu_item_vertical_offset));
    }

    @NonNull
    /* renamed from: a */
    public static ParcelableSparseArray m21618a(@NonNull SparseArray<BadgeDrawable> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            BadgeDrawable valueAt = sparseArray.valueAt(i);
            if (valueAt != null) {
                parcelableSparseArray.put(keyAt, valueAt.m21652h());
            } else {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
        }
        return parcelableSparseArray;
    }

    @NonNull
    /* renamed from: a */
    public static SparseArray<BadgeDrawable> m21620a(Context context, @NonNull ParcelableSparseArray parcelableSparseArray) {
        SparseArray<BadgeDrawable> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        for (int i = 0; i < parcelableSparseArray.size(); i++) {
            int keyAt = parcelableSparseArray.keyAt(i);
            BadgeDrawable.SavedState savedState = (BadgeDrawable.SavedState) parcelableSparseArray.valueAt(i);
            if (savedState != null) {
                sparseArray.put(keyAt, BadgeDrawable.m21673a(context, savedState));
            } else {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
        }
        return sparseArray;
    }
}
