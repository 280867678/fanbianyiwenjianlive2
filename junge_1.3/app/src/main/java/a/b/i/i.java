package a.b.i;

import a.h.b.g;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public final CompoundButton f366a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f367b = null;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f368c = null;

    /* renamed from: d  reason: collision with root package name */
    public boolean f369d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f370e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f371f;

    public i(CompoundButton compoundButton) {
        this.f366a = compoundButton;
    }

    public void a() {
        Drawable t = g.t(this.f366a);
        if (t == null) {
            return;
        }
        if (this.f369d || this.f370e) {
            Drawable mutate = g.f0(t).mutate();
            if (this.f369d) {
                g.Z(mutate, this.f367b);
            }
            if (this.f370e) {
                g.a0(mutate, this.f368c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f366a.getDrawableState());
            }
            this.f366a.setButtonDrawable(mutate);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x001a, B:10:0x002b, B:12:0x0031, B:14:0x0037, B:15:0x0044, B:17:0x004b, B:18:0x0054, B:20:0x005b, B:22:0x006d, B:23:0x0071, B:25:0x0075), top: B:34:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x001a, B:10:0x002b, B:12:0x0031, B:14:0x0037, B:15:0x0044, B:17:0x004b, B:18:0x0054, B:20:0x005b, B:22:0x006d, B:23:0x0071, B:25:0x0075), top: B:34:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.util.AttributeSet r5, int r6) {
        /*
            r4 = this;
            android.widget.CompoundButton r0 = r4.f366a
            android.content.Context r0 = r0.getContext()
            int[] r1 = a.b.b.l
            r2 = 0
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1, r6, r2)
            r6 = 1
            boolean r0 = r5.hasValue(r6)     // Catch: all -> 0x007e
            if (r0 == 0) goto L_0x0028
            int r0 = r5.getResourceId(r6, r2)     // Catch: all -> 0x007e
            if (r0 == 0) goto L_0x0028
            android.widget.CompoundButton r1 = r4.f366a     // Catch: NotFoundException -> 0x0028, all -> 0x007e
            android.content.Context r3 = r1.getContext()     // Catch: NotFoundException -> 0x0028, all -> 0x007e
            android.graphics.drawable.Drawable r0 = a.b.d.a.a.b(r3, r0)     // Catch: NotFoundException -> 0x0028, all -> 0x007e
            r1.setButtonDrawable(r0)     // Catch: NotFoundException -> 0x0028, all -> 0x007e
            goto L_0x0029
        L_0x0028:
            r6 = 0
        L_0x0029:
            if (r6 != 0) goto L_0x0044
            boolean r6 = r5.hasValue(r2)     // Catch: all -> 0x007e
            if (r6 == 0) goto L_0x0044
            int r6 = r5.getResourceId(r2, r2)     // Catch: all -> 0x007e
            if (r6 == 0) goto L_0x0044
            android.widget.CompoundButton r0 = r4.f366a     // Catch: all -> 0x007e
            android.content.Context r1 = r0.getContext()     // Catch: all -> 0x007e
            android.graphics.drawable.Drawable r6 = a.b.d.a.a.b(r1, r6)     // Catch: all -> 0x007e
            r0.setButtonDrawable(r6)     // Catch: all -> 0x007e
        L_0x0044:
            r6 = 2
            boolean r0 = r5.hasValue(r6)     // Catch: all -> 0x007e
            if (r0 == 0) goto L_0x0054
            android.widget.CompoundButton r0 = r4.f366a     // Catch: all -> 0x007e
            android.content.res.ColorStateList r6 = r5.getColorStateList(r6)     // Catch: all -> 0x007e
            a.h.b.g.M(r0, r6)     // Catch: all -> 0x007e
        L_0x0054:
            r6 = 3
            boolean r0 = r5.hasValue(r6)     // Catch: all -> 0x007e
            if (r0 == 0) goto L_0x007a
            android.widget.CompoundButton r0 = r4.f366a     // Catch: all -> 0x007e
            r1 = -1
            int r6 = r5.getInt(r6, r1)     // Catch: all -> 0x007e
            r1 = 0
            android.graphics.PorterDuff$Mode r6 = a.b.i.e0.d(r6, r1)     // Catch: all -> 0x007e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x007e
            r2 = 21
            if (r1 < r2) goto L_0x0071
            r0.setButtonTintMode(r6)     // Catch: all -> 0x007e
            goto L_0x007a
        L_0x0071:
            boolean r1 = r0 instanceof a.h.k.e     // Catch: all -> 0x007e
            if (r1 == 0) goto L_0x007a
            a.h.k.e r0 = (a.h.k.e) r0     // Catch: all -> 0x007e
            r0.setSupportButtonTintMode(r6)     // Catch: all -> 0x007e
        L_0x007a:
            r5.recycle()
            return
        L_0x007e:
            r6 = move-exception
            r5.recycle()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.i.b(android.util.AttributeSet, int):void");
    }
}
