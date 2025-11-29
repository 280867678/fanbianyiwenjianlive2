package com.niming.weipa.p298ui.lock.widget.gesture;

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
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout */
/* loaded from: classes2.dex */
public class GestureLockLayout extends RelativeLayout {

    /* renamed from: a */
    public static final int f31071a = 0;

    /* renamed from: b */
    public static final int f31072b = 1;

    /* renamed from: c */
    private static final String f31073c = "GestureLockLayout";

    /* renamed from: A */
    private AbstractC5926a f31074A;

    /* renamed from: B */
    private int f31075B;

    /* renamed from: C */
    private int f31076C;

    /* renamed from: d */
    private boolean f31077d;

    /* renamed from: e */
    private int f31078e;

    /* renamed from: f */
    private int f31079f;

    /* renamed from: g */
    private double f31080g;

    /* renamed from: h */
    private ArrayList<ILockView> f31081h;

    /* renamed from: i */
    private ILockView f31082i;

    /* renamed from: j */
    private int f31083j;

    /* renamed from: k */
    private Paint f31084k;

    /* renamed from: l */
    private Path f31085l;

    /* renamed from: m */
    private float f31086m;

    /* renamed from: n */
    private int f31087n;

    /* renamed from: o */
    private int f31088o;

    /* renamed from: p */
    private int f31089p;

    /* renamed from: q */
    private float f31090q;

    /* renamed from: r */
    private float f31091r;

    /* renamed from: s */
    private float f31092s;

    /* renamed from: t */
    private float f31093t;

    /* renamed from: u */
    private ArrayList<Integer> f31094u;

    /* renamed from: v */
    private ArrayList<Integer> f31095v;

    /* renamed from: w */
    private boolean f31096w;

    /* renamed from: x */
    private int f31097x;

    /* renamed from: y */
    private int f31098y;

    /* renamed from: z */
    private AbstractC5927b f31099z;

    /* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5926a {
        /* renamed from: a */
        void mo8709a(int i, int i2);

        /* renamed from: a */
        void mo8708a(List<Integer> list);

        /* renamed from: a */
        void mo8707a(boolean z, List<Integer> list);
    }

    /* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5927b {
        /* renamed from: a */
        void mo8706a();

        /* renamed from: a */
        void mo8705a(int i);

        /* renamed from: a */
        void mo8704a(boolean z);
    }

    public GestureLockLayout(Context context) {
        this(context, null);
    }

    public GestureLockLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31077d = false;
        this.f31078e = 0;
        this.f31079f = 0;
        this.f31080g = 0.37333333333333335d;
        this.f31081h = new ArrayList<>(1);
        this.f31082i = null;
        this.f31083j = 3;
        this.f31086m = 2.0f;
        this.f31087n = Color.parseColor("#0e93fb");
        this.f31088o = Color.parseColor("#0e93fb");
        this.f31089p = Color.parseColor("#F7564A");
        this.f31090q = 0.0f;
        this.f31091r = 0.0f;
        this.f31092s = 0.0f;
        this.f31093t = 0.0f;
        this.f31094u = new ArrayList<>(1);
        this.f31095v = new ArrayList<>(1);
        this.f31096w = true;
        this.f31097x = 5;
        this.f31098y = 5;
        this.f31075B = 0;
        this.f31076C = 3;
        m8723a(context);
    }

    /* renamed from: a */
    private void m8723a(Context context) {
        if (this.f31082i == null) {
            setLockView(new QQLockView(context));
        }
        this.f31087n = ContextCompat.m39724c(getContext(), R.color.hp_finger_touch_color);
        this.f31088o = ContextCompat.m39724c(getContext(), R.color.hp_finger_up_matched_color);
        this.f31089p = ContextCompat.m39724c(getContext(), R.color.hp_finger_up_unmatched_color);
        this.f31084k = new Paint();
        this.f31084k.setAntiAlias(true);
        this.f31084k.setStyle(Paint.Style.STROKE);
        this.f31084k.setStrokeWidth(m8722a(context, this.f31086m));
        this.f31084k.setStrokeCap(Paint.Cap.ROUND);
        this.f31084k.setStrokeJoin(Paint.Join.ROUND);
        this.f31085l = new Path();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > size2) {
            size = size2;
        }
        int i3 = this.f31083j;
        double d = this.f31080g;
        this.f31078e = (int) (size / (i3 + ((i3 - 1) * d)));
        this.f31079f = (int) (this.f31078e * d);
        ILockView aVar = this.f31082i;
        if (aVar != null) {
            setLockViewParams(aVar);
        }
    }

    private void setLockViewParams(ILockView aVar) {
        if (this.f31081h.size() <= 0) {
            int i = 0;
            while (true) {
                int i2 = this.f31083j;
                if (i < i2 * i2) {
                    ILockView aVar2 = (ILockView) aVar.mo8688a(getContext());
                    int i3 = i + 1;
                    aVar2.getView().setId(i3);
                    this.f31081h.add(aVar2);
                    int i4 = this.f31078e;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i4, i4);
                    if (i % this.f31083j != 0) {
                        layoutParams.addRule(1, this.f31081h.get(i - 1).getView().getId());
                    }
                    int i5 = this.f31083j;
                    if (i > i5 - 1) {
                        layoutParams.addRule(3, this.f31081h.get(i - i5).getView().getId());
                    }
                    int i6 = this.f31079f;
                    int i7 = (i < 0 || i >= this.f31083j) ? i6 : 0;
                    int i8 = this.f31083j;
                    if (i % i8 == i8 - 1) {
                        i6 = 0;
                    }
                    layoutParams.setMargins(0, i7, i6, 0);
                    this.f31081h.get(i).mo8689a();
                    this.f31081h.get(i).getView().setLayoutParams(layoutParams);
                    addView(this.f31081h.get(i).getView());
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
        savedState.f31100a = this.f31097x;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f31097x = savedState.f31100a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f31096w) {
            return false;
        }
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (action) {
            case 0:
                m8724a(x, y);
                break;
            case 1:
                m8719b();
                break;
            case 2:
                m8718b(x, y);
                break;
        }
        invalidate();
        return true;
    }

    /* renamed from: a */
    private void m8724a(int i, int i2) {
        m8713e();
        m8718b(i, i2);
    }

    /* renamed from: b */
    private void m8718b(int i, int i2) {
        this.f31084k.setColor(this.f31087n);
        ILockView c = m8715c(i, i2);
        if (c != null) {
            int id = c.getView().getId();
            if (!this.f31094u.contains(Integer.valueOf(id))) {
                this.f31094u.add(Integer.valueOf(id));
                c.mo8687b();
                AbstractC5927b bVar = this.f31099z;
                if (bVar != null) {
                    bVar.mo8705a(id);
                }
                this.f31090q = (c.getView().getLeft() / 2) + (c.getView().getRight() / 2);
                this.f31091r = (c.getView().getTop() / 2) + (c.getView().getBottom() / 2);
                if (this.f31094u.size() == 1) {
                    this.f31085l.moveTo(this.f31090q, this.f31091r);
                } else {
                    this.f31085l.lineTo(this.f31090q, this.f31091r);
                }
            }
        }
        this.f31092s = i;
        this.f31093t = i2;
    }

    /* renamed from: b */
    private void m8719b() {
        if (this.f31075B == 0) {
            m8716c();
        } else {
            m8714d();
        }
        this.f31092s = this.f31090q;
        this.f31093t = this.f31091r;
    }

    /* renamed from: c */
    private void m8716c() {
        if (this.f31095v.size() <= 0) {
            if (this.f31094u.size() < this.f31076C) {
                AbstractC5926a aVar = this.f31074A;
                if (aVar != null) {
                    aVar.mo8709a(this.f31094u.size(), this.f31076C);
                }
                m8720a(false);
                return;
            }
            Iterator<Integer> it = this.f31094u.iterator();
            while (it.hasNext()) {
                this.f31095v.add(Integer.valueOf(it.next().intValue() - 1));
            }
            AbstractC5926a aVar2 = this.f31074A;
            if (aVar2 != null) {
                aVar2.mo8708a(this.f31095v);
            }
            m8720a(true);
        } else if (m8712f()) {
            m8720a(true);
            AbstractC5926a aVar3 = this.f31074A;
            if (aVar3 != null) {
                aVar3.mo8707a(true, (List<Integer>) this.f31095v);
            }
        } else {
            m8720a(false);
            if (this.f31074A != null) {
                ArrayList arrayList = new ArrayList(1);
                Iterator<Integer> it2 = this.f31094u.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(it2.next().intValue() - 1));
                }
                this.f31074A.mo8707a(false, (List<Integer>) arrayList);
            }
        }
    }

    /* renamed from: d */
    private void m8714d() {
        this.f31097x--;
        boolean f = m8712f();
        AbstractC5927b bVar = this.f31099z;
        if (bVar != null) {
            bVar.mo8704a(f);
            if (this.f31077d && this.f31097x <= 0) {
                this.f31099z.mo8706a();
            }
        }
        if (!f) {
            m8720a(false);
        } else {
            m8720a(true);
        }
    }

    /* renamed from: a */
    private boolean m8721a(View view, int i, int i2) {
        int i3 = (int) (this.f31078e * 0.1d);
        return i >= view.getLeft() + i3 && i <= view.getRight() - i3 && i2 >= view.getTop() + i3 && i2 <= view.getBottom() - i3;
    }

    /* renamed from: c */
    private ILockView m8715c(int i, int i2) {
        Iterator<ILockView> it = this.f31081h.iterator();
        while (it.hasNext()) {
            ILockView next = it.next();
            if (m8721a(next.getView(), i, i2)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: e */
    private void m8713e() {
        ArrayList<Integer> arrayList = this.f31094u;
        if (arrayList != null && this.f31085l != null && this.f31081h != null) {
            arrayList.clear();
            this.f31085l.reset();
            Iterator<ILockView> it = this.f31081h.iterator();
            while (it.hasNext()) {
                it.next().mo8689a();
            }
        }
    }

    /* renamed from: a */
    public void m8725a() {
        m8713e();
        invalidate();
    }

    /* renamed from: f */
    private boolean m8712f() {
        if (this.f31095v.size() != this.f31094u.size()) {
            return false;
        }
        for (int i = 0; i < this.f31095v.size(); i++) {
            if (this.f31095v.get(i).intValue() != this.f31094u.get(i).intValue() - 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private void m8720a(boolean z) {
        if (z) {
            this.f31084k.setColor(this.f31088o);
        } else {
            this.f31084k.setColor(this.f31089p);
        }
        Iterator<ILockView> it = this.f31081h.iterator();
        while (it.hasNext()) {
            ILockView next = it.next();
            if (this.f31094u.contains(Integer.valueOf(next.getView().getId()))) {
                if (!z) {
                    next.mo8685d();
                } else {
                    next.mo8686c();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.f31085l, this.f31084k);
        if (this.f31094u.size() > 0) {
            canvas.drawLine(this.f31090q, this.f31091r, this.f31092s, this.f31093t, this.f31084k);
        }
    }

    public void setLockView(ILockView aVar) {
        if (aVar != null) {
            removeAllViewsInLayout();
            this.f31081h.clear();
            this.f31082i = aVar;
            if (this.f31078e > 0) {
                setLockViewParams(this.f31082i);
                m8713e();
            }
        }
    }

    public void setAnswer(int... iArr) {
        this.f31095v.clear();
        for (int i : iArr) {
            this.f31095v.add(Integer.valueOf(i));
        }
    }

    public void setAnswer(String str) {
        if (str.startsWith("[") && str.endsWith("]")) {
            String[] split = str.substring(1, str.length() - 1).split(",");
            this.f31095v.clear();
            for (String str2 : split) {
                this.f31095v.add(Integer.valueOf(Integer.parseInt(str2.trim())));
            }
        }
    }

    public void setTouchable(boolean z) {
        this.f31096w = z;
        m8713e();
        invalidate();
    }

    public void setOnLockVerifyListener(AbstractC5927b bVar) {
        this.f31099z = bVar;
    }

    public void setOnLockResetListener(AbstractC5926a aVar) {
        this.f31074A = aVar;
    }

    public void setPathWidth(float f) {
        this.f31084k.setStrokeWidth(m8722a(getContext(), f));
    }

    public void setDotCount(int i) {
        this.f31083j = i;
    }

    public void setTouchedPathColor(int i) {
        this.f31087n = i;
    }

    public void setMatchedPathColor(int i) {
        this.f31088o = i;
    }

    public void setUnmatchedPathColor(int i) {
        this.f31089p = i;
    }

    public void setTryTimes(int i) {
        this.f31097x = i;
        this.f31098y = i;
    }

    public int getTryTimes() {
        return this.f31097x;
    }

    public void setMinCount(int i) {
        this.f31076C = i;
    }

    public void setMode(int i) {
        this.f31075B = i;
        m8713e();
        int i2 = this.f31075B;
        if (i2 == 1) {
            this.f31097x = this.f31098y;
        } else if (i2 == 0) {
            this.f31095v.clear();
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
        int f31100a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f31100a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.f31100a));
        }
    }

    /* renamed from: a */
    private int m8722a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m8717b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
