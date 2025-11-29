package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.one.cucumber.C8607R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class TableView extends View {

    /* renamed from: a */
    private String[] f37616a;

    /* renamed from: b */
    private List<String[]> f37617b;

    /* renamed from: d */
    private int f37619d;

    /* renamed from: e */
    private int f37620e;

    /* renamed from: f */
    private int f37621f;

    /* renamed from: g */
    private int f37622g;

    /* renamed from: h */
    private int f37623h;

    /* renamed from: i */
    private int f37624i;

    /* renamed from: k */
    private AbstractC10984a f37626k;

    /* renamed from: c */
    private int f37618c = 120;

    /* renamed from: j */
    private int f37625j = 2;

    /* renamed from: com.one.cucumber.widget.TableView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10984a {
        void onItemSelect();
    }

    public TableView(Context context) {
        super(context);
    }

    public TableView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TableView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.f37621f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        String[] strArr = this.f37616a;
        if (!(strArr == null || strArr.length == 0)) {
            canvas.translate(2.0f, 2.0f);
            int length = this.f37616a.length;
            this.f37620e = getMeasuredWidth() - (this.f37625j * 2);
            int i2 = this.f37620e / length;
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f37625j);
            paint.setTextSize(36.0f);
            paint.setStyle(Paint.Style.FILL);
            paint.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            this.f37624i = (int) ((this.f37618c / 2) + (((fontMetrics.bottom - fontMetrics.top) / 2.0f) - fontMetrics.bottom));
            paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.dd_label));
            canvas.drawRect(new Rect(0, 0, this.f37620e, this.f37618c), paint);
            paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.dd_desc));
            for (int i3 = 0; i3 < length; i3++) {
                canvas.drawText(this.f37616a[i3], (i3 * i2) + (i2 / 2), this.f37624i, paint);
            }
            paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.dd_title));
            List<String[]> list = this.f37617b;
            boolean z = list != null && (list.size() == 0 || this.f37617b.size() > 5);
            int i4 = 0;
            while (true) {
                if (i4 >= this.f37619d + (z ? 2 : 1)) {
                    break;
                }
                float f = this.f37618c * i4;
                canvas.drawLine(0.0f, f, this.f37620e, f, paint);
                i4++;
            }
            int i5 = 0;
            while (i5 < length + 1) {
                float f2 = i5 * i2;
                if (!z || i5 == 0 || i5 == length) {
                    i = i5;
                    canvas.drawLine(f2, 0.0f, f2, this.f37621f - (this.f37625j * 2), paint);
                } else {
                    i = i5;
                    canvas.drawLine(f2, 0.0f, f2, (this.f37621f - (this.f37625j * 2)) - this.f37618c, paint);
                }
                i5 = i + 1;
            }
            paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.dd_desc));
            List<String[]> list2 = this.f37617b;
            if (list2 == null || list2.size() == 0) {
                canvas.drawText("暂无数据", this.f37620e / 2, this.f37618c + this.f37624i, paint);
            } else if (this.f37617b.size() > 5) {
                paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.blue));
                canvas.drawText("点击查看更多", this.f37620e / 2, (this.f37621f - this.f37618c) + this.f37624i, paint);
                Rect rect = new Rect();
                paint.getTextBounds("点击查看更多", 0, 6, rect);
                this.f37622g = rect.width();
                this.f37623h = rect.height();
            }
            paint.setColor(ContextCompat.getColor(getContext(), C8607R.color.dd_title));
            for (int i6 = 0; i6 < this.f37619d - 1; i6++) {
                for (int i7 = 0; i7 < this.f37617b.get(i6).length; i7++) {
                    canvas.drawText(this.f37617b.get(i6)[i7], (i7 * i2) + (i2 / 2), ((i6 + 1) * this.f37618c) + this.f37624i, paint);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        List<String[]> list;
        if (motionEvent.getAction() != 0) {
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY() + this.f37618c;
        int i = this.f37620e;
        int i2 = this.f37622g;
        if (x < ((i / 2) - (i2 / 2)) - 50 || x > (i / 2) + (i2 / 2) + 50) {
            return true;
        }
        int i3 = this.f37621f;
        int i4 = this.f37624i;
        int i5 = this.f37623h;
        if (y < ((i3 + i4) - (i5 / 2)) - 50 || y > i3 + i4 + (i5 / 2) + 50 || this.f37626k == null || (list = this.f37617b) == null || list.size() <= 0) {
            return true;
        }
        this.f37626k.onItemSelect();
        return true;
    }

    public void setTitle(String... strArr) {
        this.f37616a = strArr;
    }

    public void setData(List<String[]> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f37617b = list;
        int size = this.f37617b.size();
        String[] strArr = this.f37616a;
        int i = 1;
        this.f37619d = size + ((strArr == null || strArr.length == 0) ? 0 : 1);
        int i2 = this.f37618c;
        int i3 = this.f37619d;
        if (this.f37617b.size() != 0 && this.f37617b.size() <= 5) {
            i = 0;
        }
        this.f37621f = (i2 * (i3 + i)) + (this.f37625j * 2);
        requestLayout();
        invalidate();
    }

    public void setOnItemSelectListener(AbstractC10984a aVar) {
        this.f37626k = aVar;
    }
}
