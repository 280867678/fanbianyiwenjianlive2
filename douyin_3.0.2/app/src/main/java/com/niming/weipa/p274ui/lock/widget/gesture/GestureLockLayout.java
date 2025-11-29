package com.niming.weipa.p274ui.lock.widget.gesture;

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
import androidx.core.content.ContextCompat;
import com.lili.dwalulu.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout */
/* loaded from: classes2.dex */
public class GestureLockLayout extends RelativeLayout {

    /* renamed from: a */
    public static final int f28060a = 0;

    /* renamed from: b */
    public static final int f28061b = 1;

    /* renamed from: c */
    private static final String f28062c = "GestureLockLayout";

    /* renamed from: A */
    private AbstractC5167a f28063A;

    /* renamed from: B */
    private int f28064B;

    /* renamed from: C */
    private int f28065C;

    /* renamed from: d */
    private boolean f28066d;

    /* renamed from: e */
    private int f28067e;

    /* renamed from: f */
    private int f28068f;

    /* renamed from: g */
    private double f28069g;

    /* renamed from: h */
    private ArrayList<ILockView> f28070h;

    /* renamed from: i */
    private ILockView f28071i;

    /* renamed from: j */
    private int f28072j;

    /* renamed from: k */
    private Paint f28073k;

    /* renamed from: l */
    private Path f28074l;

    /* renamed from: m */
    private float f28075m;

    /* renamed from: n */
    private int f28076n;

    /* renamed from: o */
    private int f28077o;

    /* renamed from: p */
    private int f28078p;

    /* renamed from: q */
    private float f28079q;

    /* renamed from: r */
    private float f28080r;

    /* renamed from: s */
    private float f28081s;

    /* renamed from: t */
    private float f28082t;

    /* renamed from: u */
    private ArrayList<Integer> f28083u;

    /* renamed from: v */
    private ArrayList<Integer> f28084v;

    /* renamed from: w */
    private boolean f28085w;

    /* renamed from: x */
    private int f28086x;

    /* renamed from: y */
    private int f28087y;

    /* renamed from: z */
    private AbstractC5168b f28088z;

    /* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5167a {
        /* renamed from: a */
        void mo7699a(int i, int i2);

        /* renamed from: a */
        void mo7698a(List<Integer> list);

        /* renamed from: a */
        void mo7697a(boolean z, List<Integer> list);
    }

    /* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5168b {
        /* renamed from: a */
        void mo7696a();

        /* renamed from: a */
        void mo7695a(int i);

        /* renamed from: a */
        void mo7694a(boolean z);
    }

    public GestureLockLayout(Context context) {
        this(context, null);
    }

    public GestureLockLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28066d = false;
        this.f28067e = 0;
        this.f28068f = 0;
        this.f28069g = 0.37333333333333335d;
        this.f28070h = new ArrayList<>(1);
        this.f28071i = null;
        this.f28072j = 3;
        this.f28075m = 2.0f;
        this.f28076n = Color.parseColor("#0e93fb");
        this.f28077o = Color.parseColor("#0e93fb");
        this.f28078p = Color.parseColor("#F7564A");
        this.f28079q = 0.0f;
        this.f28080r = 0.0f;
        this.f28081s = 0.0f;
        this.f28082t = 0.0f;
        this.f28083u = new ArrayList<>(1);
        this.f28084v = new ArrayList<>(1);
        this.f28085w = true;
        this.f28086x = 5;
        this.f28087y = 5;
        this.f28064B = 0;
        this.f28065C = 3;
        m7713a(context);
    }

    /* renamed from: a */
    private void m7713a(Context context) {
        if (this.f28071i == null) {
            setLockView(new QQLockView(context));
        }
        this.f28076n = ContextCompat.m35928c(getContext(), R.color.hp_finger_touch_color);
        this.f28077o = ContextCompat.m35928c(getContext(), R.color.hp_finger_up_matched_color);
        this.f28078p = ContextCompat.m35928c(getContext(), R.color.hp_finger_up_unmatched_color);
        this.f28073k = new Paint();
        this.f28073k.setAntiAlias(true);
        this.f28073k.setStyle(Paint.Style.STROKE);
        this.f28073k.setStrokeWidth(m7712a(context, this.f28075m));
        this.f28073k.setStrokeCap(Paint.Cap.ROUND);
        this.f28073k.setStrokeJoin(Paint.Join.ROUND);
        this.f28074l = new Path();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > size2) {
            size = size2;
        }
        int i3 = this.f28072j;
        double d = this.f28069g;
        this.f28067e = (int) (size / (i3 + ((i3 - 1) * d)));
        this.f28068f = (int) (this.f28067e * d);
        ILockView aVar = this.f28071i;
        if (aVar != null) {
            setLockViewParams(aVar);
        }
    }

    private void setLockViewParams(ILockView aVar) {
        if (this.f28070h.size() <= 0) {
            int i = 0;
            while (true) {
                int i2 = this.f28072j;
                if (i < i2 * i2) {
                    ILockView aVar2 = (ILockView) aVar.mo7678a(getContext());
                    int i3 = i + 1;
                    aVar2.getView().setId(i3);
                    this.f28070h.add(aVar2);
                    int i4 = this.f28067e;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i4, i4);
                    if (i % this.f28072j != 0) {
                        layoutParams.addRule(1, this.f28070h.get(i - 1).getView().getId());
                    }
                    int i5 = this.f28072j;
                    if (i > i5 - 1) {
                        layoutParams.addRule(3, this.f28070h.get(i - i5).getView().getId());
                    }
                    int i6 = this.f28068f;
                    int i7 = (i < 0 || i >= this.f28072j) ? i6 : 0;
                    int i8 = this.f28072j;
                    if (i % i8 == i8 - 1) {
                        i6 = 0;
                    }
                    layoutParams.setMargins(0, i7, i6, 0);
                    this.f28070h.get(i).mo7679a();
                    this.f28070h.get(i).getView().setLayoutParams(layoutParams);
                    addView(this.f28070h.get(i).getView());
                    i = i3;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f28089a = this.f28086x;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f28086x = savedState.f28089a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f28085w) {
            return false;
        }
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (action) {
            case 0:
                m7714a(x, y);
                break;
            case 1:
                m7709b();
                break;
            case 2:
                m7708b(x, y);
                break;
        }
        invalidate();
        return true;
    }

    /* renamed from: a */
    private void m7714a(int i, int i2) {
        m7703e();
        m7708b(i, i2);
    }

    /* renamed from: b */
    private void m7708b(int i, int i2) {
        this.f28073k.setColor(this.f28076n);
        ILockView c = m7705c(i, i2);
        if (c != null) {
            int id = c.getView().getId();
            if (!this.f28083u.contains(Integer.valueOf(id))) {
                this.f28083u.add(Integer.valueOf(id));
                c.mo7677b();
                AbstractC5168b bVar = this.f28088z;
                if (bVar != null) {
                    bVar.mo7695a(id);
                }
                this.f28079q = (c.getView().getLeft() / 2) + (c.getView().getRight() / 2);
                this.f28080r = (c.getView().getTop() / 2) + (c.getView().getBottom() / 2);
                if (this.f28083u.size() == 1) {
                    this.f28074l.moveTo(this.f28079q, this.f28080r);
                } else {
                    this.f28074l.lineTo(this.f28079q, this.f28080r);
                }
            }
        }
        this.f28081s = i;
        this.f28082t = i2;
    }

    /* renamed from: b */
    private void m7709b() {
        if (this.f28064B == 0) {
            m7706c();
        } else {
            m7704d();
        }
        this.f28081s = this.f28079q;
        this.f28082t = this.f28080r;
    }

    /* renamed from: c */
    private void m7706c() {
        if (this.f28084v.size() <= 0) {
            if (this.f28083u.size() < this.f28065C) {
                AbstractC5167a aVar = this.f28063A;
                if (aVar != null) {
                    aVar.mo7699a(this.f28083u.size(), this.f28065C);
                }
                m7710a(false);
                return;
            }
            Iterator<Integer> it = this.f28083u.iterator();
            while (it.hasNext()) {
                this.f28084v.add(Integer.valueOf(it.next().intValue() - 1));
            }
            AbstractC5167a aVar2 = this.f28063A;
            if (aVar2 != null) {
                aVar2.mo7698a(this.f28084v);
            }
            m7710a(true);
        } else if (m7702f()) {
            m7710a(true);
            AbstractC5167a aVar3 = this.f28063A;
            if (aVar3 != null) {
                aVar3.mo7697a(true, (List<Integer>) this.f28084v);
            }
        } else {
            m7710a(false);
            if (this.f28063A != null) {
                ArrayList arrayList = new ArrayList(1);
                Iterator<Integer> it2 = this.f28083u.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(it2.next().intValue() - 1));
                }
                this.f28063A.mo7697a(false, (List<Integer>) arrayList);
            }
        }
    }

    /* renamed from: d */
    private void m7704d() {
        this.f28086x--;
        boolean f = m7702f();
        AbstractC5168b bVar = this.f28088z;
        if (bVar != null) {
            bVar.mo7694a(f);
            if (this.f28066d && this.f28086x <= 0) {
                this.f28088z.mo7696a();
            }
        }
        if (!f) {
            m7710a(false);
        } else {
            m7710a(true);
        }
    }

    /* renamed from: a */
    private boolean m7711a(View view, int i, int i2) {
        int i3 = (int) (this.f28067e * 0.1d);
        return i >= view.getLeft() + i3 && i <= view.getRight() - i3 && i2 >= view.getTop() + i3 && i2 <= view.getBottom() - i3;
    }

    /* renamed from: c */
    private ILockView m7705c(int i, int i2) {
        Iterator<ILockView> it = this.f28070h.iterator();
        while (it.hasNext()) {
            ILockView next = it.next();
            if (m7711a(next.getView(), i, i2)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: e */
    private void m7703e() {
        ArrayList<Integer> arrayList = this.f28083u;
        if (arrayList != null && this.f28074l != null && this.f28070h != null) {
            arrayList.clear();
            this.f28074l.reset();
            Iterator<ILockView> it = this.f28070h.iterator();
            while (it.hasNext()) {
                it.next().mo7679a();
            }
        }
    }

    /* renamed from: a */
    public void m7715a() {
        m7703e();
        invalidate();
    }

    /* renamed from: f */
    private boolean m7702f() {
        if (this.f28084v.size() != this.f28083u.size()) {
            return false;
        }
        for (int i = 0; i < this.f28084v.size(); i++) {
            if (this.f28084v.get(i).intValue() != this.f28083u.get(i).intValue() - 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private void m7710a(boolean z) {
        if (z) {
            this.f28073k.setColor(this.f28077o);
        } else {
            this.f28073k.setColor(this.f28078p);
        }
        Iterator<ILockView> it = this.f28070h.iterator();
        while (it.hasNext()) {
            ILockView next = it.next();
            if (this.f28083u.contains(Integer.valueOf(next.getView().getId()))) {
                if (!z) {
                    next.mo7675d();
                } else {
                    next.mo7676c();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.f28074l, this.f28073k);
        if (this.f28083u.size() > 0) {
            canvas.drawLine(this.f28079q, this.f28080r, this.f28081s, this.f28082t, this.f28073k);
        }
    }

    public void setLockView(ILockView aVar) {
        if (aVar != null) {
            removeAllViewsInLayout();
            this.f28070h.clear();
            this.f28071i = aVar;
            if (this.f28067e > 0) {
                setLockViewParams(this.f28071i);
                m7703e();
            }
        }
    }

    public void setAnswer(int... iArr) {
        this.f28084v.clear();
        for (int i : iArr) {
            this.f28084v.add(Integer.valueOf(i));
        }
    }

    public void setAnswer(String str) {
        if (str.startsWith("[") && str.endsWith("]")) {
            String[] split = str.substring(1, str.length() - 1).split(",");
            this.f28084v.clear();
            for (String str2 : split) {
                this.f28084v.add(Integer.valueOf(Integer.parseInt(str2.trim())));
            }
        }
    }

    public void setTouchable(boolean z) {
        this.f28085w = z;
        m7703e();
        invalidate();
    }

    public void setOnLockVerifyListener(AbstractC5168b bVar) {
        this.f28088z = bVar;
    }

    public void setOnLockResetListener(AbstractC5167a aVar) {
        this.f28063A = aVar;
    }

    public void setPathWidth(float f) {
        this.f28073k.setStrokeWidth(m7712a(getContext(), f));
    }

    public void setDotCount(int i) {
        this.f28072j = i;
    }

    public void setTouchedPathColor(int i) {
        this.f28076n = i;
    }

    public void setMatchedPathColor(int i) {
        this.f28077o = i;
    }

    public void setUnmatchedPathColor(int i) {
        this.f28078p = i;
    }

    public void setTryTimes(int i) {
        this.f28086x = i;
        this.f28087y = i;
    }

    public int getTryTimes() {
        return this.f28086x;
    }

    public void setMinCount(int i) {
        this.f28065C = i;
    }

    public void setMode(int i) {
        this.f28064B = i;
        m7703e();
        int i2 = this.f28064B;
        if (i2 == 1) {
            this.f28086x = this.f28087y;
        } else if (i2 == 0) {
            this.f28084v.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout$SavedState */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f28089a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f28089a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.f28089a));
        }
    }

    /* renamed from: a */
    private int m7712a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m7707b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
