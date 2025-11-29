package androidx.core.view.p034a;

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
    private final AccessibilityRecord f5343a;

    @Deprecated
    public AccessibilityRecordCompat(Object obj) {
        this.f5343a = (AccessibilityRecord) obj;
    }

    @Deprecated
    /* renamed from: a */
    public Object m38705a() {
        return this.f5343a;
    }

    @Deprecated
    /* renamed from: a */
    public static AccessibilityRecordCompat m38697a(AccessibilityRecordCompat fVar) {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain(fVar.f5343a));
    }

    @Deprecated
    /* renamed from: b */
    public static AccessibilityRecordCompat m38694b() {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain());
    }

    @Deprecated
    /* renamed from: a */
    public void m38702a(View view) {
        this.f5343a.setSource(view);
    }

    @Deprecated
    /* renamed from: a */
    public void m38701a(View view, int i) {
        m38698a(this.f5343a, view, i);
    }

    /* renamed from: a */
    public static void m38698a(@NonNull AccessibilityRecord accessibilityRecord, View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityRecord.setSource(view, i);
        }
    }

    @Deprecated
    /* renamed from: c */
    public AccessibilityNodeInfoCompat m38688c() {
        return AccessibilityNodeInfoCompat.m38841a((Object) this.f5343a.getSource());
    }

    @Deprecated
    /* renamed from: d */
    public int m38684d() {
        return this.f5343a.getWindowId();
    }

    @Deprecated
    /* renamed from: e */
    public boolean m38681e() {
        return this.f5343a.isChecked();
    }

    @Deprecated
    /* renamed from: a */
    public void m38695a(boolean z) {
        this.f5343a.setChecked(z);
    }

    @Deprecated
    /* renamed from: f */
    public boolean m38678f() {
        return this.f5343a.isEnabled();
    }

    @Deprecated
    /* renamed from: b */
    public void m38689b(boolean z) {
        this.f5343a.setEnabled(z);
    }

    @Deprecated
    /* renamed from: g */
    public boolean m38676g() {
        return this.f5343a.isPassword();
    }

    @Deprecated
    /* renamed from: c */
    public void m38685c(boolean z) {
        this.f5343a.setPassword(z);
    }

    @Deprecated
    /* renamed from: h */
    public boolean m38674h() {
        return this.f5343a.isFullScreen();
    }

    @Deprecated
    /* renamed from: d */
    public void m38682d(boolean z) {
        this.f5343a.setFullScreen(z);
    }

    @Deprecated
    /* renamed from: i */
    public boolean m38672i() {
        return this.f5343a.isScrollable();
    }

    @Deprecated
    /* renamed from: e */
    public void m38679e(boolean z) {
        this.f5343a.setScrollable(z);
    }

    @Deprecated
    /* renamed from: j */
    public int m38670j() {
        return this.f5343a.getItemCount();
    }

    @Deprecated
    /* renamed from: a */
    public void m38704a(int i) {
        this.f5343a.setItemCount(i);
    }

    @Deprecated
    /* renamed from: k */
    public int m38668k() {
        return this.f5343a.getCurrentItemIndex();
    }

    @Deprecated
    /* renamed from: b */
    public void m38693b(int i) {
        this.f5343a.setCurrentItemIndex(i);
    }

    @Deprecated
    /* renamed from: l */
    public int m38667l() {
        return this.f5343a.getFromIndex();
    }

    @Deprecated
    /* renamed from: c */
    public void m38687c(int i) {
        this.f5343a.setFromIndex(i);
    }

    @Deprecated
    /* renamed from: m */
    public int m38666m() {
        return this.f5343a.getToIndex();
    }

    @Deprecated
    /* renamed from: d */
    public void m38683d(int i) {
        this.f5343a.setToIndex(i);
    }

    @Deprecated
    /* renamed from: n */
    public int m38665n() {
        return this.f5343a.getScrollX();
    }

    @Deprecated
    /* renamed from: e */
    public void m38680e(int i) {
        this.f5343a.setScrollX(i);
    }

    @Deprecated
    /* renamed from: o */
    public int m38664o() {
        return this.f5343a.getScrollY();
    }

    @Deprecated
    /* renamed from: f */
    public void m38677f(int i) {
        this.f5343a.setScrollY(i);
    }

    @Deprecated
    /* renamed from: p */
    public int m38663p() {
        return m38700a(this.f5343a);
    }

    /* renamed from: a */
    public static int m38700a(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollX();
        }
        return 0;
    }

    @Deprecated
    /* renamed from: g */
    public void m38675g(int i) {
        m38699a(this.f5343a, i);
    }

    /* renamed from: a */
    public static void m38699a(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollX(i);
        }
    }

    @Deprecated
    /* renamed from: q */
    public int m38662q() {
        return m38692b(this.f5343a);
    }

    /* renamed from: b */
    public static int m38692b(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollY();
        }
        return 0;
    }

    @Deprecated
    /* renamed from: h */
    public void m38673h(int i) {
        m38691b(this.f5343a, i);
    }

    /* renamed from: b */
    public static void m38691b(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollY(i);
        }
    }

    @Deprecated
    /* renamed from: r */
    public int m38661r() {
        return this.f5343a.getAddedCount();
    }

    @Deprecated
    /* renamed from: i */
    public void m38671i(int i) {
        this.f5343a.setAddedCount(i);
    }

    @Deprecated
    /* renamed from: s */
    public int m38660s() {
        return this.f5343a.getRemovedCount();
    }

    @Deprecated
    /* renamed from: j */
    public void m38669j(int i) {
        this.f5343a.setRemovedCount(i);
    }

    @Deprecated
    /* renamed from: t */
    public CharSequence m38659t() {
        return this.f5343a.getClassName();
    }

    @Deprecated
    /* renamed from: a */
    public void m38696a(CharSequence charSequence) {
        this.f5343a.setClassName(charSequence);
    }

    @Deprecated
    /* renamed from: u */
    public List<CharSequence> m38658u() {
        return this.f5343a.getText();
    }

    @Deprecated
    /* renamed from: v */
    public CharSequence m38657v() {
        return this.f5343a.getBeforeText();
    }

    @Deprecated
    /* renamed from: b */
    public void m38690b(CharSequence charSequence) {
        this.f5343a.setBeforeText(charSequence);
    }

    @Deprecated
    /* renamed from: w */
    public CharSequence m38656w() {
        return this.f5343a.getContentDescription();
    }

    @Deprecated
    /* renamed from: c */
    public void m38686c(CharSequence charSequence) {
        this.f5343a.setContentDescription(charSequence);
    }

    @Deprecated
    /* renamed from: x */
    public Parcelable m38655x() {
        return this.f5343a.getParcelableData();
    }

    @Deprecated
    /* renamed from: a */
    public void m38703a(Parcelable parcelable) {
        this.f5343a.setParcelableData(parcelable);
    }

    @Deprecated
    /* renamed from: y */
    public void m38654y() {
        this.f5343a.recycle();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f5343a;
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
        if (!(obj instanceof AccessibilityRecordCompat)) {
            return false;
        }
        AccessibilityRecordCompat fVar = (AccessibilityRecordCompat) obj;
        AccessibilityRecord accessibilityRecord = this.f5343a;
        if (accessibilityRecord == null) {
            if (fVar.f5343a != null) {
                return false;
            }
        } else if (!accessibilityRecord.equals(fVar.f5343a)) {
            return false;
        }
        return true;
    }
}
