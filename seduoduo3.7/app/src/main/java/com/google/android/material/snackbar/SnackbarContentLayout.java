package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {

    /* renamed from: a */
    public TextView f23612a;

    /* renamed from: b */
    public Button f23613b;

    /* renamed from: c */
    public int f23614c;

    /* renamed from: d */
    public int f23615d;

    public SnackbarContentLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m19852a(float f) {
        if (f != 1.0f) {
            this.f23613b.setTextColor(MaterialColors.m21059a(MaterialColors.m21056a(this, C3162R.attr.colorSurface), this.f23613b.getCurrentTextColor(), f));
        }
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* renamed from: b */
    public void mo19848b(int i, int i2) {
        this.f23612a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f23612a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f23613b.getVisibility() == 0) {
            this.f23613b.setAlpha(1.0f);
            this.f23613b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    public Button getActionView() {
        return this.f23613b;
    }

    public TextView getMessageView() {
        return this.f23612a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f23612a = (TextView) findViewById(C3162R.C3166id.snackbar_text);
        this.f23613b = (Button) findViewById(C3162R.C3166id.snackbar_action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (m19850a(1, r0, r0 - r1) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (m19850a(0, r0, r0) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        r4 = false;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.f23614c
            if (r0 <= 0) goto L18
            int r0 = r7.getMeasuredWidth()
            int r1 = r7.f23614c
            if (r0 <= r1) goto L18
            r8 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            super.onMeasure(r8, r9)
        L18:
            android.content.res.Resources r0 = r7.getResources()
            int r1 = com.google.android.material.C3162R.dimen.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            int r2 = com.google.android.material.C3162R.dimen.design_snackbar_padding_vertical
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f23612a
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L3c
            r2 = 1
            goto L3d
        L3c:
            r2 = 0
        L3d:
            if (r2 == 0) goto L56
            int r5 = r7.f23615d
            if (r5 <= 0) goto L56
            android.widget.Button r5 = r7.f23613b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f23615d
            if (r5 <= r6) goto L56
            int r1 = r0 - r1
            boolean r0 = r7.m19850a(r4, r0, r1)
            if (r0 == 0) goto L61
            goto L62
        L56:
            if (r2 == 0) goto L59
            goto L5a
        L59:
            r0 = r1
        L5a:
            boolean r0 = r7.m19850a(r3, r0, r0)
            if (r0 == 0) goto L61
            goto L62
        L61:
            r4 = 0
        L62:
            if (r4 == 0) goto L67
            super.onMeasure(r8, r9)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    public void setMaxInlineActionWidth(int i) {
        this.f23615d = i;
    }

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.SnackbarLayout);
        this.f23614c = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.SnackbarLayout_android_maxWidth, -1);
        this.f23615d = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final boolean m19850a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f23612a.getPaddingTop() == i2 && this.f23612a.getPaddingBottom() == i3) {
            return z;
        }
        m19849a(this.f23612a, i2, i3);
        return true;
    }

    /* renamed from: a */
    public static void m19849a(@NonNull View view, int i, int i2) {
        if (ViewCompat.m39664M(view)) {
            ViewCompat.m39623b(view, ViewCompat.m39585x(view), i, ViewCompat.m39586w(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* renamed from: a */
    public void mo19851a(int i, int i2) {
        this.f23612a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f23612a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f23613b.getVisibility() == 0) {
            this.f23613b.setAlpha(0.0f);
            this.f23613b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
