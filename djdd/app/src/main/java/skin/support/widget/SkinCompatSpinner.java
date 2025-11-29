package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.support.v7.widget.AppCompatSpinner;
import android.util.AttributeSet;
import j.a.b;
import j.a.e.a.d;

/* loaded from: classes.dex */
public class SkinCompatSpinner extends AppCompatSpinner implements g {
    private static final String q = SkinCompatSpinner.class.getSimpleName();
    private static final int[] r = {16843505};
    private static final int s = 0;
    private static final int t = 1;
    private static final int u = -1;
    private a o;
    private int p;

    public SkinCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b() {
        this.p = c.a(this.p);
        if (this.p != 0) {
            setPopupBackgroundDrawable(d.d(getContext(), this.p));
        }
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.o;
        if (aVar != null) {
            aVar.a();
        }
        b();
    }

    public void setPopupBackgroundResource(@p int i2) {
        SkinCompatSpinner.super.setPopupBackgroundResource(i2);
        this.p = i2;
        b();
    }

    public SkinCompatSpinner(Context context, int i2) {
        this(context, null, b.C0344b.spinnerStyle, i2);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.spinnerStyle);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, -1);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, attributeSet, i2, i3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
        if (r1 == null) goto L_0x0047;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SkinCompatSpinner(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9, android.content.res.Resources.Theme r10) {
        /*
            r5 = this;
            r5.<init>(r6, r7, r8, r9, r10)
            r10 = 0
            r5.p = r10
            int[] r0 = j.a.b.l.Spinner
            android.content.res.TypedArray r0 = r6.obtainStyledAttributes(r7, r0, r8, r10)
            android.content.Context r1 = r5.getPopupContext()
            if (r1 == 0) goto L_0x005e
            r1 = -1
            r2 = 1
            if (r9 != r1) goto L_0x0047
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 11
            if (r1 < r3) goto L_0x0046
            r1 = 0
            int[] r3 = skin.support.widget.SkinCompatSpinner.r     // Catch: all -> 0x0033, Exception -> 0x0035
            android.content.res.TypedArray r1 = r6.obtainStyledAttributes(r7, r3, r8, r10)     // Catch: all -> 0x0033, Exception -> 0x0035
            boolean r6 = r1.hasValue(r10)     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r6 == 0) goto L_0x002d
            int r9 = r1.getInt(r10, r10)     // Catch: all -> 0x0033, Exception -> 0x0035
        L_0x002d:
            if (r1 == 0) goto L_0x0047
        L_0x002f:
            r1.recycle()
            goto L_0x0047
        L_0x0033:
            r6 = move-exception
            goto L_0x0040
        L_0x0035:
            r6 = move-exception
            java.lang.String r3 = skin.support.widget.SkinCompatSpinner.q     // Catch: all -> 0x0033
            java.lang.String r4 = "Could not read android:spinnerMode"
            android.util.Log.i(r3, r4, r6)     // Catch: all -> 0x0033
            if (r1 == 0) goto L_0x0047
            goto L_0x002f
        L_0x0040:
            if (r1 == 0) goto L_0x0045
            r1.recycle()
        L_0x0045:
            throw r6
        L_0x0046:
            r9 = 1
        L_0x0047:
            if (r9 != r2) goto L_0x005e
            android.content.Context r6 = r5.getPopupContext()
            int[] r9 = j.a.b.l.Spinner
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r9, r8, r10)
            int r9 = j.a.b.l.Spinner_android_popupBackground
            int r9 = r6.getResourceId(r9, r10)
            r5.p = r9
            r6.recycle()
        L_0x005e:
            r0.recycle()
            skin.support.widget.a r6 = new skin.support.widget.a
            r6.<init>(r5)
            r5.o = r6
            skin.support.widget.a r6 = r5.o
            r6.a(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.SkinCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
