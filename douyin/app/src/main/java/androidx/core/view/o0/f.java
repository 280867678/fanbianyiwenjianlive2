package androidx.core.view.o0;

import android.os.Build;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AccessibilityRecordCompat.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityRecord f1175a;

    @Deprecated
    public f(Object obj) {
        this.f1175a = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static f a(f fVar) {
        return new f(AccessibilityRecord.obtain(fVar.f1175a));
    }

    @Deprecated
    public static f y() {
        return new f(AccessibilityRecord.obtain());
    }

    @Deprecated
    public void b(boolean z) {
        this.f1175a.setEnabled(z);
    }

    @Deprecated
    public void c(boolean z) {
        this.f1175a.setFullScreen(z);
    }

    @Deprecated
    public void d(boolean z) {
        this.f1175a.setPassword(z);
    }

    @Deprecated
    public void e(boolean z) {
        this.f1175a.setScrollable(z);
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        AccessibilityRecord accessibilityRecord = this.f1175a;
        if (accessibilityRecord == null) {
            if (fVar.f1175a != null) {
                return false;
            }
        } else if (!accessibilityRecord.equals(fVar.f1175a)) {
            return false;
        }
        return true;
    }

    @Deprecated
    public int f() {
        return this.f1175a.getFromIndex();
    }

    @Deprecated
    public Object g() {
        return this.f1175a;
    }

    @Deprecated
    public int h() {
        return this.f1175a.getItemCount();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f1175a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public void i(int i) {
        this.f1175a.setScrollY(i);
    }

    @Deprecated
    public void j(int i) {
        this.f1175a.setToIndex(i);
    }

    @Deprecated
    public Parcelable k() {
        return this.f1175a.getParcelableData();
    }

    @Deprecated
    public int l() {
        return this.f1175a.getRemovedCount();
    }

    @Deprecated
    public int m() {
        return this.f1175a.getScrollX();
    }

    @Deprecated
    public int n() {
        return this.f1175a.getScrollY();
    }

    @Deprecated
    public d o() {
        return d.c(this.f1175a.getSource());
    }

    @Deprecated
    public List<CharSequence> p() {
        return this.f1175a.getText();
    }

    @Deprecated
    public int q() {
        return this.f1175a.getToIndex();
    }

    @Deprecated
    public int r() {
        return this.f1175a.getWindowId();
    }

    @Deprecated
    public boolean s() {
        return this.f1175a.isChecked();
    }

    @Deprecated
    public boolean t() {
        return this.f1175a.isEnabled();
    }

    @Deprecated
    public boolean u() {
        return this.f1175a.isFullScreen();
    }

    @Deprecated
    public boolean v() {
        return this.f1175a.isPassword();
    }

    @Deprecated
    public boolean w() {
        return this.f1175a.isScrollable();
    }

    @Deprecated
    public void x() {
        this.f1175a.recycle();
    }

    @Deprecated
    public void a(View view) {
        this.f1175a.setSource(view);
    }

    @Deprecated
    public void b(int i) {
        this.f1175a.setCurrentItemIndex(i);
    }

    @Deprecated
    public void c(int i) {
        this.f1175a.setFromIndex(i);
    }

    @Deprecated
    public void d(int i) {
        this.f1175a.setItemCount(i);
    }

    @Deprecated
    public int e() {
        return this.f1175a.getCurrentItemIndex();
    }

    @Deprecated
    public void f(int i) {
        b(this.f1175a, i);
    }

    @Deprecated
    public void g(int i) {
        this.f1175a.setRemovedCount(i);
    }

    @Deprecated
    public void h(int i) {
        this.f1175a.setScrollX(i);
    }

    @Deprecated
    public int i() {
        return a(this.f1175a);
    }

    @Deprecated
    public int j() {
        return b(this.f1175a);
    }

    public static int b(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollY();
        }
        return 0;
    }

    @Deprecated
    public void a(View view, int i) {
        a(this.f1175a, view, i);
    }

    @Deprecated
    public CharSequence c() {
        return this.f1175a.getClassName();
    }

    @Deprecated
    public CharSequence d() {
        return this.f1175a.getContentDescription();
    }

    @Deprecated
    public void e(int i) {
        a(this.f1175a, i);
    }

    public static void a(@NonNull AccessibilityRecord accessibilityRecord, View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityRecord.setSource(view, i);
        }
    }

    @Deprecated
    public void c(CharSequence charSequence) {
        this.f1175a.setContentDescription(charSequence);
    }

    public static void b(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollY(i);
        }
    }

    @Deprecated
    public void a(boolean z) {
        this.f1175a.setChecked(z);
    }

    public static int a(AccessibilityRecord accessibilityRecord) {
        if (Build.VERSION.SDK_INT >= 15) {
            return accessibilityRecord.getMaxScrollX();
        }
        return 0;
    }

    @Deprecated
    public void b(CharSequence charSequence) {
        this.f1175a.setClassName(charSequence);
    }

    @Deprecated
    public CharSequence b() {
        return this.f1175a.getBeforeText();
    }

    public static void a(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollX(i);
        }
    }

    @Deprecated
    public int a() {
        return this.f1175a.getAddedCount();
    }

    @Deprecated
    public void a(int i) {
        this.f1175a.setAddedCount(i);
    }

    @Deprecated
    public void a(CharSequence charSequence) {
        this.f1175a.setBeforeText(charSequence);
    }

    @Deprecated
    public void a(Parcelable parcelable) {
        this.f1175a.setParcelableData(parcelable);
    }
}
