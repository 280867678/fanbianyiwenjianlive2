package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {

    /* renamed from: a */
    private TextView f24607a;

    /* renamed from: b */
    private Button f24608b;

    /* renamed from: c */
    private int f24609c;

    /* renamed from: d */
    private int f24610d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.SnackbarLayout);
        this.f24609c = obtainStyledAttributes.getDimensionPixelSize(C4209R.styleable.SnackbarLayout_android_maxWidth, -1);
        this.f24610d = obtainStyledAttributes.getDimensionPixelSize(C4209R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f24607a = (TextView) findViewById(C4209R.C4211id.snackbar_text);
        this.f24608b = (Button) findViewById(C4209R.C4211id.snackbar_action);
    }

    public TextView getMessageView() {
        return this.f24607a;
    }

    public Button getActionView() {
        return this.f24608b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (m17141a(1, r0, r0 - r1) != false) goto L_0x0062;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (m17141a(0, r0, r0) != false) goto L_0x0062;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        r4 = false;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.f24609c
            if (r0 <= 0) goto L_0x0018
            int r0 = r7.getMeasuredWidth()
            int r1 = r7.f24609c
            if (r0 <= r1) goto L_0x0018
            r8 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            super.onMeasure(r8, r9)
        L_0x0018:
            android.content.res.Resources r0 = r7.getResources()
            int r1 = com.google.android.material.C4209R.dimen.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            int r2 = com.google.android.material.C4209R.dimen.design_snackbar_padding_vertical
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f24607a
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L_0x003c
            r2 = 1
            goto L_0x003d
        L_0x003c:
            r2 = 0
        L_0x003d:
            if (r2 == 0) goto L_0x0056
            int r5 = r7.f24610d
            if (r5 <= 0) goto L_0x0056
            android.widget.Button r5 = r7.f24608b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f24610d
            if (r5 <= r6) goto L_0x0056
            int r1 = r0 - r1
            boolean r0 = r7.m17141a(r4, r0, r1)
            if (r0 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0056:
            if (r2 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r0 = r1
        L_0x005a:
            boolean r0 = r7.m17141a(r3, r0, r0)
            if (r0 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            if (r4 == 0) goto L_0x0067
            super.onMeasure(r8, r9)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    /* renamed from: a */
    private boolean m17141a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f24607a.getPaddingTop() == i2 && this.f24607a.getPaddingBottom() == i3) {
            return z;
        }
        m17140a(this.f24607a, i2, i3);
        return true;
    }

    /* renamed from: a */
    private static void m17140a(View view, int i, int i2) {
        if (ViewCompat.m39092Z(view)) {
            ViewCompat.m39010b(view, ViewCompat.m38941w(view), i, ViewCompat.m38940x(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* renamed from: a */
    public void mo17139a(int i, int i2) {
        this.f24607a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f24607a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f24608b.getVisibility() == 0) {
            this.f24608b.setAlpha(0.0f);
            this.f24608b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* renamed from: b */
    public void mo17138b(int i, int i2) {
        this.f24607a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f24607a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f24608b.getVisibility() == 0) {
            this.f24608b.setAlpha(1.0f);
            this.f24608b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
