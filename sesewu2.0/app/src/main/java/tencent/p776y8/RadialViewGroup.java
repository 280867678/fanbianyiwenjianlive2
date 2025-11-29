package tencent.p776y8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p020a0.ConstraintSet;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.RelativeCornerSize;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p651u7.C5582a;

/* renamed from: tencent.y8.c */
/* loaded from: classes.dex */
public class RadialViewGroup extends ConstraintLayout {

    /* renamed from: r */
    public final Runnable f26422r;

    /* renamed from: s */
    public int f26423s;

    /* renamed from: t */
    public MaterialShapeDrawable f26424t;

    /* compiled from: RadialViewGroup.java */
    /* renamed from: tencent.y8.c$a */
    /* loaded from: classes.dex */
    public class RunnableC6976a implements Runnable {
        public RunnableC6976a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RadialViewGroup.this.m556s();
        }
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f26422r);
            handler.post(this.f26422r);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m556s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f26422r);
            handler.post(this.f26422r);
        }
    }

    /* renamed from: s */
    public void m556s() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if ("skip".equals(getChildAt(i2).getTag())) {
                i++;
            }
        }
        ConstraintSet cVar = new ConstraintSet();
        cVar.m9945d(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i4 = this.f26423s;
                ConstraintSet.C0815b bVar = cVar.m9942g(id).f5162d;
                bVar.f5225x = R.id.circle_center;
                bVar.f5226y = i4;
                bVar.f5227z = f;
                f = (360.0f / (childCount - i)) + f;
            }
        }
        cVar.m9946c(this, true);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f26424t.m3862q(ColorStateList.valueOf(i));
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        MaterialShapeDrawable hVar = new MaterialShapeDrawable();
        this.f26424t = hVar;
        RelativeCornerSize jVar = new RelativeCornerSize(0.5f);
        ShapeAppearanceModel lVar = hVar.f19615a.f19637a;
        Objects.requireNonNull(lVar);
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(lVar);
        bVar.f19679e = jVar;
        bVar.f19680f = jVar;
        bVar.f19681g = jVar;
        bVar.f19682h = jVar;
        hVar.f19615a.f19637a = bVar.m3844a();
        hVar.invalidateSelf();
        this.f26424t.m3862q(ColorStateList.valueOf(-1));
        MaterialShapeDrawable hVar2 = this.f26424t;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(hVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21223M, i, 0);
        this.f26423s = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f26422r = new RunnableC6976a();
        obtainStyledAttributes.recycle();
    }
}
