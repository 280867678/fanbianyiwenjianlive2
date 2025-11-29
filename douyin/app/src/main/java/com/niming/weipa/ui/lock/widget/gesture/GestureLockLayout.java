package com.niming.weipa.ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class GestureLockLayout extends RelativeLayout {
    private static final String O0 = "GestureLockLayout";
    public static final int P0 = 0;
    public static final int Q0 = 1;
    private int A0;
    private float B0;
    private float C0;
    private float D0;
    private float E0;
    private ArrayList<Integer> F0;
    private ArrayList<Integer> G0;
    private boolean H0;
    private int I0;
    private int J0;
    private c K0;
    private b L0;
    private int M0;
    private int N0;
    private boolean o0;
    private int p0;
    private int q0;
    private double r0;
    private ArrayList<com.niming.weipa.ui.lock.widget.gesture.a> s0;
    private com.niming.weipa.ui.lock.widget.gesture.a t0;
    private int u0;
    private Paint v0;
    private Path w0;
    private float x0;
    private int y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;

        /* loaded from: classes2.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.o0));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.o0 = parcel.readInt();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, int i2);

        void a(List<Integer> list);

        void a(boolean z, List<Integer> list);
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a();

        void a(int i);

        void a(boolean z);
    }

    public GestureLockLayout(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        if (this.t0 == null) {
            setLockView(new QQLockView(context));
        }
        this.y0 = androidx.core.content.c.a(getContext(), (int) R.color.hp_finger_touch_color);
        this.z0 = androidx.core.content.c.a(getContext(), (int) R.color.hp_finger_up_matched_color);
        this.A0 = androidx.core.content.c.a(getContext(), (int) R.color.hp_finger_up_unmatched_color);
        this.v0 = new Paint();
        this.v0.setAntiAlias(true);
        this.v0.setStyle(Paint.Style.STROKE);
        this.v0.setStrokeWidth(a(context, this.x0));
        this.v0.setStrokeCap(Paint.Cap.ROUND);
        this.v0.setStrokeJoin(Paint.Join.ROUND);
        this.w0 = new Path();
    }

    private void b(int i, int i2) {
        f();
        c(i, i2);
    }

    private void c(int i, int i2) {
        this.v0.setColor(this.y0);
        com.niming.weipa.ui.lock.widget.gesture.a a2 = a(i, i2);
        if (a2 != null) {
            int id = a2.getView().getId();
            if (!this.F0.contains(Integer.valueOf(id))) {
                this.F0.add(Integer.valueOf(id));
                a2.d();
                c cVar = this.K0;
                if (cVar != null) {
                    cVar.a(id);
                }
                this.B0 = (a2.getView().getLeft() / 2) + (a2.getView().getRight() / 2);
                this.C0 = (a2.getView().getTop() / 2) + (a2.getView().getBottom() / 2);
                if (this.F0.size() == 1) {
                    this.w0.moveTo(this.B0, this.C0);
                } else {
                    this.w0.lineTo(this.B0, this.C0);
                }
            }
        }
        this.D0 = i;
        this.E0 = i2;
    }

    private void d() {
        if (this.M0 == 0) {
            c();
        } else {
            e();
        }
        this.D0 = this.B0;
        this.E0 = this.C0;
    }

    private void e() {
        this.I0--;
        boolean b2 = b();
        c cVar = this.K0;
        if (cVar != null) {
            cVar.a(b2);
            if (this.o0 && this.I0 <= 0) {
                this.K0.a();
            }
        }
        if (!b2) {
            a(false);
        } else {
            a(true);
        }
    }

    private void f() {
        ArrayList<Integer> arrayList = this.F0;
        if (arrayList != null && this.w0 != null && this.s0 != null) {
            arrayList.clear();
            this.w0.reset();
            Iterator<com.niming.weipa.ui.lock.widget.gesture.a> it = this.s0.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    private void setLockViewParams(com.niming.weipa.ui.lock.widget.gesture.a aVar) {
        if (this.s0.size() <= 0) {
            int i = 0;
            while (true) {
                int i2 = this.u0;
                if (i < i2 * i2) {
                    com.niming.weipa.ui.lock.widget.gesture.a aVar2 = (com.niming.weipa.ui.lock.widget.gesture.a) aVar.a(getContext());
                    int i3 = i + 1;
                    aVar2.getView().setId(i3);
                    this.s0.add(aVar2);
                    int i4 = this.p0;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i4, i4);
                    if (i % this.u0 != 0) {
                        layoutParams.addRule(1, this.s0.get(i - 1).getView().getId());
                    }
                    int i5 = this.u0;
                    if (i > i5 - 1) {
                        layoutParams.addRule(3, this.s0.get(i - i5).getView().getId());
                    }
                    int i6 = this.q0;
                    int i7 = (i < 0 || i >= this.u0) ? i6 : 0;
                    int i8 = this.u0;
                    if (i % i8 == i8 - 1) {
                        i6 = 0;
                    }
                    layoutParams.setMargins(0, i7, i6, 0);
                    this.s0.get(i).b();
                    this.s0.get(i).getView().setLayoutParams(layoutParams);
                    addView(this.s0.get(i).getView());
                    i = i3;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.w0, this.v0);
        if (this.F0.size() > 0) {
            canvas.drawLine(this.B0, this.C0, this.D0, this.E0, this.v0);
        }
    }

    public int getTryTimes() {
        return this.I0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > size2) {
            size = size2;
        }
        int i3 = this.u0;
        double d2 = this.r0;
        this.p0 = (int) (size / (i3 + ((i3 - 1) * d2)));
        this.q0 = (int) (this.p0 * d2);
        com.niming.weipa.ui.lock.widget.gesture.a aVar = this.t0;
        if (aVar != null) {
            setLockViewParams(aVar);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.I0 = savedState.o0;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = this.I0;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.H0) {
            return false;
        }
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0) {
            b(x, y);
        } else if (action == 1) {
            d();
        } else if (action == 2) {
            c(x, y);
        }
        invalidate();
        return true;
    }

    public void setAnswer(int... iArr) {
        this.G0.clear();
        for (int i : iArr) {
            this.G0.add(Integer.valueOf(i));
        }
    }

    public void setDotCount(int i) {
        this.u0 = i;
    }

    public void setLockView(com.niming.weipa.ui.lock.widget.gesture.a aVar) {
        if (aVar != null) {
            removeAllViewsInLayout();
            this.s0.clear();
            this.t0 = aVar;
            if (this.p0 > 0) {
                setLockViewParams(this.t0);
                f();
            }
        }
    }

    public void setMatchedPathColor(int i) {
        this.z0 = i;
    }

    public void setMinCount(int i) {
        this.N0 = i;
    }

    public void setMode(int i) {
        this.M0 = i;
        f();
        int i2 = this.M0;
        if (i2 == 1) {
            this.I0 = this.J0;
        } else if (i2 == 0) {
            this.G0.clear();
        }
    }

    public void setOnLockResetListener(b bVar) {
        this.L0 = bVar;
    }

    public void setOnLockVerifyListener(c cVar) {
        this.K0 = cVar;
    }

    public void setPathWidth(float f) {
        this.v0.setStrokeWidth(a(getContext(), f));
    }

    public void setTouchable(boolean z) {
        this.H0 = z;
        f();
        invalidate();
    }

    public void setTouchedPathColor(int i) {
        this.y0 = i;
    }

    public void setTryTimes(int i) {
        this.I0 = i;
        this.J0 = i;
    }

    public void setUnmatchedPathColor(int i) {
        this.A0 = i;
    }

    public GestureLockLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = false;
        this.p0 = 0;
        this.q0 = 0;
        this.r0 = 0.37333333333333335d;
        this.s0 = new ArrayList<>(1);
        this.t0 = null;
        this.u0 = 3;
        this.x0 = 2.0f;
        this.y0 = Color.parseColor("#0e93fb");
        this.z0 = Color.parseColor("#0e93fb");
        this.A0 = Color.parseColor("#F7564A");
        this.B0 = 0.0f;
        this.C0 = 0.0f;
        this.D0 = 0.0f;
        this.E0 = 0.0f;
        this.F0 = new ArrayList<>(1);
        this.G0 = new ArrayList<>(1);
        this.H0 = true;
        this.I0 = 5;
        this.J0 = 5;
        this.M0 = 0;
        this.N0 = 3;
        a(context);
    }

    private boolean b() {
        if (this.G0.size() != this.F0.size()) {
            return false;
        }
        for (int i = 0; i < this.G0.size(); i++) {
            if (this.G0.get(i).intValue() != this.F0.get(i).intValue() - 1) {
                return false;
            }
        }
        return true;
    }

    public void setAnswer(String str) {
        if (str.startsWith("[") && str.endsWith("]")) {
            String[] split = str.substring(1, str.length() - 1).split(",");
            this.G0.clear();
            for (String str2 : split) {
                this.G0.add(Integer.valueOf(Integer.parseInt(str2.trim())));
            }
        }
    }

    private int b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private boolean a(View view, int i, int i2) {
        int i3 = (int) (this.p0 * 0.1d);
        return i >= view.getLeft() + i3 && i <= view.getRight() - i3 && i2 >= view.getTop() + i3 && i2 <= view.getBottom() - i3;
    }

    private void c() {
        if (this.G0.size() <= 0) {
            if (this.F0.size() < this.N0) {
                b bVar = this.L0;
                if (bVar != null) {
                    bVar.a(this.F0.size(), this.N0);
                }
                a(false);
                return;
            }
            Iterator<Integer> it = this.F0.iterator();
            while (it.hasNext()) {
                this.G0.add(Integer.valueOf(it.next().intValue() - 1));
            }
            b bVar2 = this.L0;
            if (bVar2 != null) {
                bVar2.a(this.G0);
            }
            a(true);
        } else if (b()) {
            a(true);
            b bVar3 = this.L0;
            if (bVar3 != null) {
                bVar3.a(true, (List<Integer>) this.G0);
            }
        } else {
            a(false);
            if (this.L0 != null) {
                ArrayList arrayList = new ArrayList(1);
                Iterator<Integer> it2 = this.F0.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(it2.next().intValue() - 1));
                }
                this.L0.a(false, (List<Integer>) arrayList);
            }
        }
    }

    private com.niming.weipa.ui.lock.widget.gesture.a a(int i, int i2) {
        Iterator<com.niming.weipa.ui.lock.widget.gesture.a> it = this.s0.iterator();
        while (it.hasNext()) {
            com.niming.weipa.ui.lock.widget.gesture.a next = it.next();
            if (a(next.getView(), i, i2)) {
                return next;
            }
        }
        return null;
    }

    public void a() {
        f();
        invalidate();
    }

    private void a(boolean z) {
        if (z) {
            this.v0.setColor(this.z0);
        } else {
            this.v0.setColor(this.A0);
        }
        Iterator<com.niming.weipa.ui.lock.widget.gesture.a> it = this.s0.iterator();
        while (it.hasNext()) {
            com.niming.weipa.ui.lock.widget.gesture.a next = it.next();
            if (this.F0.contains(Integer.valueOf(next.getView().getId()))) {
                if (!z) {
                    next.c();
                } else {
                    next.a();
                }
            }
        }
    }

    private int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
