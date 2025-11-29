package com.comod.baselib.view.indexbar.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.p004v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.comod.baselib.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.p130f.p131a.p136e.p143e.p144a.BaseIndexPinyinBean;
import p067e.p130f.p131a.p136e.p143e.p145b.IIndexBarDataHelper;
import p067e.p130f.p131a.p136e.p143e.p145b.IndexBarDataHelperImpl;

/* loaded from: classes.dex */
public class IndexBar extends View {

    /* renamed from: p */
    public static String[] f1755p = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};

    /* renamed from: b */
    public boolean f1756b;

    /* renamed from: c */
    public List<String> f1757c;

    /* renamed from: d */
    public int f1758d;

    /* renamed from: e */
    public int f1759e;

    /* renamed from: f */
    public int f1760f;

    /* renamed from: g */
    public Paint f1761g;

    /* renamed from: h */
    public int f1762h;

    /* renamed from: i */
    public int f1763i;

    /* renamed from: j */
    public IIndexBarDataHelper f1764j;

    /* renamed from: k */
    public TextView f1765k;

    /* renamed from: l */
    public List<? extends BaseIndexPinyinBean> f1766l;

    /* renamed from: m */
    public LinearLayoutManager f1767m;

    /* renamed from: n */
    public int f1768n;

    /* renamed from: o */
    public AbstractC0915b f1769o;

    /* renamed from: com.comod.baselib.view.indexbar.widget.IndexBar$a */
    /* loaded from: classes.dex */
    public class C0914a implements AbstractC0915b {
        public C0914a() {
        }

        @Override // com.comod.baselib.view.indexbar.widget.IndexBar.AbstractC0915b
        public void onIndexPressed(int i, String str) {
            int a;
            if (IndexBar.this.f1765k != null) {
                IndexBar.this.f1765k.setVisibility(0);
                IndexBar.this.f1765k.setText(str);
            }
            if (IndexBar.this.f1767m != null && (a = IndexBar.this.m20008a(str)) != -1) {
                IndexBar.this.f1767m.scrollToPositionWithOffset(a, 0);
            }
        }

        @Override // com.comod.baselib.view.indexbar.widget.IndexBar.AbstractC0915b
        public void onMotionEventEnd() {
            if (IndexBar.this.f1765k != null) {
                IndexBar.this.f1765k.setVisibility(8);
            }
        }
    }

    /* renamed from: com.comod.baselib.view.indexbar.widget.IndexBar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0915b {
        void onIndexPressed(int i, String str);

        void onMotionEventEnd();
    }

    public IndexBar(Context context) {
        this(context, null);
    }

    public IIndexBarDataHelper getDataHelper() {
        return this.f1764j;
    }

    public int getHeaderViewCount() {
        return this.f1768n;
    }

    public AbstractC0915b getmOnIndexPressedListener() {
        return this.f1769o;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int paddingTop = getPaddingTop();
        for (int i = 0; i < this.f1757c.size(); i++) {
            String str = this.f1757c.get(i);
            Paint.FontMetrics fontMetrics = this.f1761g.getFontMetrics();
            canvas.drawText(str, (this.f1758d / 2) - (this.f1761g.measureText(str) / 2.0f), (this.f1760f * i) + paddingTop + ((int) (((this.f1760f - fontMetrics.bottom) - fontMetrics.top) / 2.0f)), this.f1761g);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Rect rect = new Rect();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f1757c.size(); i5++) {
            String str = this.f1757c.get(i5);
            this.f1761g.getTextBounds(str, 0, str.length(), rect);
            i4 = Math.max(rect.width(), i4);
            i3 = Math.max(rect.height(), i3);
        }
        int size3 = this.f1757c.size() * i3;
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(i4, size);
        } else if (mode != 1073741824) {
            size = i4;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size3, size2);
        } else if (mode2 != 1073741824) {
            size2 = size3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f1758d = i;
        this.f1759e = i2;
        List<String> list = this.f1757c;
        if (list != null && !list.isEmpty()) {
            m20012a();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(this.f1762h);
        } else if (action != 2) {
            setBackgroundResource(17170445);
            AbstractC0915b bVar = this.f1769o;
            if (bVar != null) {
                bVar.onMotionEventEnd();
            }
            return true;
        }
        int y = (int) ((motionEvent.getY() - getPaddingTop()) / this.f1760f);
        if (y < 0) {
            y = 0;
        } else if (y >= this.f1757c.size()) {
            y = this.f1757c.size() - 1;
        }
        if (this.f1769o != null && y > -1 && y < this.f1757c.size()) {
            this.f1769o.onIndexPressed(y, this.f1757c.get(y));
        }
        return true;
    }

    public void setmOnIndexPressedListener(AbstractC0915b bVar) {
        this.f1769o = bVar;
    }

    public IndexBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m20007b() {
        if (this.f1756b) {
            this.f1757c = new ArrayList();
        } else {
            this.f1757c = Arrays.asList(f1755p);
        }
    }

    public IndexBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1768n = 0;
        m20011a(context, attributeSet, i);
    }

    /* renamed from: a */
    public final void m20011a(Context context, AttributeSet attributeSet, int i) {
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        this.f1762h = -16777216;
        this.f1763i = -16777216;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.IndexBar, i, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == R$styleable.IndexBar_indexBarTextSize) {
                applyDimension = obtainStyledAttributes.getDimensionPixelSize(index, applyDimension);
            } else if (index == R$styleable.IndexBar_indexBarPressBackground) {
                this.f1762h = obtainStyledAttributes.getColor(index, this.f1762h);
            } else if (index == R$styleable.IndexBar_indexBarTextColor) {
                this.f1763i = obtainStyledAttributes.getColor(index, this.f1763i);
            }
        }
        obtainStyledAttributes.recycle();
        m20007b();
        this.f1761g = new Paint();
        this.f1761g.setAntiAlias(true);
        this.f1761g.setTextSize(applyDimension);
        this.f1761g.setColor(this.f1763i);
        setmOnIndexPressedListener(new C0914a());
        this.f1764j = new IndexBarDataHelperImpl();
    }

    /* renamed from: a */
    public final void m20012a() {
        this.f1760f = ((this.f1759e - getPaddingTop()) - getPaddingBottom()) / this.f1757c.size();
    }

    /* renamed from: a */
    public final int m20008a(String str) {
        List<? extends BaseIndexPinyinBean> list = this.f1766l;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return -1;
        }
        for (int i = 0; i < this.f1766l.size(); i++) {
            if (str.equals(((BaseIndexPinyinBean) this.f1766l.get(i)).getBaseIndexTag())) {
                return i + getHeaderViewCount();
            }
        }
        return -1;
    }
}
