package a.f.b;

import a.f.a.h.d;
import a.f.a.h.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: b  reason: collision with root package name */
    public int[] f706b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    public int f707c;

    /* renamed from: d  reason: collision with root package name */
    public Context f708d;

    /* renamed from: e  reason: collision with root package name */
    public h f709e;

    /* renamed from: f  reason: collision with root package name */
    public String f710f;

    public b(Context context) {
        super(context);
        this.f708d = context;
        b(null);
    }

    private void setIds(String str) {
        if (str != null) {
            int i = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    a(str.substring(i));
                    return;
                } else {
                    a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public final void a(String str) {
        int i;
        Object b2;
        if (str != null && this.f708d != null) {
            String trim = str.trim();
            try {
                i = g.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = this.f708d.getResources().getIdentifier(trim, "id", this.f708d.getPackageName());
            }
            if (i == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (b2 = ((ConstraintLayout) getParent()).b(0, trim)) != null && (b2 instanceof Integer)) {
                i = ((Integer) b2).intValue();
            }
            if (i != 0) {
                setTag(i, null);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    public void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f725a);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 9) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f710f = string;
                    setIds(string);
                }
            }
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f710f);
        }
        h hVar = this.f709e;
        if (hVar != null) {
            hVar.j0 = 0;
            for (int i = 0; i < this.f707c; i++) {
                View view = constraintLayout.f1681b.get(this.f706b[i]);
                if (view != null) {
                    h hVar2 = this.f709e;
                    d d2 = constraintLayout.d(view);
                    int i2 = hVar2.j0 + 1;
                    d[] dVarArr = hVar2.i0;
                    if (i2 > dVarArr.length) {
                        hVar2.i0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    }
                    d[] dVarArr2 = hVar2.i0;
                    int i3 = hVar2.j0;
                    dVarArr2[i3] = d2;
                    hVar2.j0 = i3 + 1;
                }
            }
        }
    }

    public void f() {
        if (this.f709e != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.a) {
                ((ConstraintLayout.a) layoutParams).k0 = this.f709e;
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f706b, this.f707c);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setReferencedIds(int[] iArr) {
        this.f707c = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f707c + 1;
        int[] iArr = this.f706b;
        if (i2 > iArr.length) {
            this.f706b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f706b;
        int i3 = this.f707c;
        iArr2[i3] = i;
        this.f707c = i3 + 1;
    }
}
