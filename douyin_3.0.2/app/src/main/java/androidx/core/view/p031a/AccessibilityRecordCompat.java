package androidx.core.view.p031a;

import android.os.Build;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.NonNull;
import java.util.List;

/* renamed from: androidx.core.view.a.f */
/* loaded from: classes.dex */
public class AccessibilityRecordCompat {

    /* renamed from: a */
    private final AccessibilityRecord f3960a;

    @Deprecated
    public AccessibilityRecordCompat(Object obj) {
        this.f3960a = (AccessibilityRecord) obj;
    }

    @Deprecated
    /* renamed from: a */
    public Object m34950a() {
        return this.f3960a;
    }

    @Deprecated
    /* renamed from: a */
    public static AccessibilityRecordCompat m34942a(AccessibilityRecordCompat fVar) {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain(fVar.f3960a));
    }

    @Deprecated
    /* renamed from: b */
    public static AccessibilityRecordCompat m34939b() {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain());
    }

    @Deprecated
    /* renamed from: a */
    public void m34947a(View view) {
        this.f3960a.setSource(view);
    }

    @Deprecated
    /* renamed from: a */
    public void m34946a(View view, int i) {
        m34943a(this.f3960a, view, i);
    }

    /* renamed from: a */
    public static void m34943a(@NonNull AccessibilityRecord accessibilityRecord, View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityRecord.setSource(view, i);
        }
    }

    @Deprecated
    /* renamed from: c */
    public AccessibilityNodeInfoCompat m34933c() {
        return AccessibilityNodeInfoCompat.m35083a((Object) this.f3960a.getSource());
    }

    @Deprecated
    /* renamed from: d */
    public int m34929d() {
        return this.f3960a.getWindowId();
    }

    @Deprecated
    /* renamed from: e */
    public boolean m34926e() {
        return this.f3960a.isChecked();
    }

    @Deprecated
    /* renamed from: a */
    public void m34940a(boolean z) {
        this.f3960a.setChecked(z);
    }

    @Deprecated
    /* renamed from: f */
    public boolean m34923f() {
        return this.f3960a.isEnabled();
    }

    @Deprecated
    /* renamed from: b */
    public void m34934b(boolean z) {
        this.f3960a.setEnabled(z);
    }

    @Deprecated
    /* renamed from: g */
    public boolean m34921g() {
        return this.f3960a.isPassword();
    }

    @Deprecated
    /* renamed from: c */
    public void m34930c(boolean z) {
        this.f3960a.setPassword(z);
    }

    @Deprecated
    /* renamed from: h */
    public boolean m34919h() {
        return this.f3960a.isFullScreen();
    }

    @Deprecated
    /* renamed from: d */
    public void m34927d(boolean z) {
        this.f3960a.setFullScreen(z);
    }

    @Deprecated
    /* renamed from: i */
    public boolean m34917i() {
        return this.f3960a.isScrollable();
    }

    @Deprecated
    /* renamed from: e */
    public void m34924e(boolean z) {
        this.f3960a.setScrollable(z);
    }

    @Deprecated
    /* renamed from: j */
    public int m34915j() {
        return this.f3960a.getItemCount();
    }

    @Deprecated
    /* renamed from: a */
    public void m34949a(int i) {
        this.f3960a.setItemCount(i);
    }

    @Deprecated
    /* renamed from: k */
    public int m34913k() {
        return this.f3960a.getCurrentItemIndex();
    }

    @Deprecated
    /* renamed from: b */
    public void m34938b(int i) {
        this.f3960a.setCurrentItemIndex(i);
    }

    @Deprecated
    /* renamed from: l */
    public int m34912l() {
        return this.f3960a.getFromIndex();
    }

    @Deprecated
    /* renamed from: c */
    public void m34932c(int i) {
        this.f3960a.setFromIndex(i);
    }

    @Deprecated
    /* renamed from: m */
    public int m34911m() {
        return this.f3960a.getToIndex();
    }

    @Deprecated
    /* renamed from: d */
    public void m34928d(int i) {
        this.f3960a.setToIndex(i);
    }

    @Deprecated
    /* renamed from: n */
    public int m34910n() {
        return this.f3960a.getScrollX();
    }

    @Deprecated
    /* renamed from: e */
    public void m34925e(int i) {
        this.f3960a.setScrollX(i);
    }

    @Deprecated
    /* renamed from: o */
    public int m34909o() {
        return this.f3960a.getScrollY();
    }

    @Deprecated
    /* renamed from: f */
    public void m34922f(int i) {
        this.f3960a.setScrollY(i);
    }

    @Deprecated
    /* renamed from: p */
    public int m34908p() {
        return m34945a(this.f3960a);
    }

    /* renamed from: a */
    public static int m34945a(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollX();
        }
        return 0;
    }

    @Deprecated
    /* renamed from: g */
    public void m34920g(int i) {
        m34944a(this.f3960a, i);
    }

    /* renamed from: a */
    public static void m34944a(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollX(i);
        }
    }

    @Deprecated
    /* renamed from: q */
    public int m34907q() {
        return m34937b(this.f3960a);
    }

    /* renamed from: b */
    public static int m34937b(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollY();
        }
        return 0;
    }

    @Deprecated
    /* renamed from: h */
    public void m34918h(int i) {
        m34936b(this.f3960a, i);
    }

    /* renamed from: b */
    public static void m34936b(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollY(i);
        }
    }

    @Deprecated
    /* renamed from: r */
    public int m34906r() {
        return this.f3960a.getAddedCount();
    }

    @Deprecated
    /* renamed from: i */
    public void m34916i(int i) {
        this.f3960a.setAddedCount(i);
    }

    @Deprecated
    /* renamed from: s */
    public int m34905s() {
        return this.f3960a.getRemovedCount();
    }

    @Deprecated
    /* renamed from: j */
    public void m34914j(int i) {
        this.f3960a.setRemovedCount(i);
    }

    @Deprecated
    /* renamed from: t */
    public CharSequence m34904t() {
        return this.f3960a.getClassName();
    }

    @Deprecated
    /* renamed from: a */
    public void m34941a(CharSequence charSequence) {
        this.f3960a.setClassName(charSequence);
    }

    @Deprecated
    /* renamed from: u */
    public List<CharSequence> m34903u() {
        return this.f3960a.getText();
    }

    @Deprecated
    /* renamed from: v */
    public CharSequence m34902v() {
        return this.f3960a.getBeforeText();
    }

    @Deprecated
    /* renamed from: b */
    public void m34935b(CharSequence charSequence) {
        this.f3960a.setBeforeText(charSequence);
    }

    @Deprecated
    /* renamed from: w */
    public CharSequence m34901w() {
        return this.f3960a.getContentDescription();
    }

    @Deprecated
    /* renamed from: c */
    public void m34931c(CharSequence charSequence) {
        this.f3960a.setContentDescription(charSequence);
    }

    @Deprecated
    /* renamed from: x */
    public Parcelable m34900x() {
        return this.f3960a.getParcelableData();
    }

    @Deprecated
    /* renamed from: a */
    public void m34948a(Parcelable parcelable) {
        this.f3960a.setParcelableData(parcelable);
    }

    @Deprecated
    /* renamed from: y */
    public void m34899y() {
        this.f3960a.recycle();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f3960a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessibilityRecordCompat fVar = (AccessibilityRecordCompat) obj;
        AccessibilityRecord accessibilityRecord = this.f3960a;
        if (accessibilityRecord == null) {
            if (fVar.f3960a != null) {
                return false;
            }
        } else if (!accessibilityRecord.equals(fVar.f3960a)) {
            return false;
        }
        return true;
    }
}
