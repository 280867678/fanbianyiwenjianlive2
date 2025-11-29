package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.arialyy.aria.core.listener.ISchedulers;
import p006b.p021e.p024b.p025k.C0982e;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    private int f1994a = -1;

    /* renamed from: b */
    private View f1995b = null;

    /* renamed from: c */
    private int f1996c = 4;

    public Placeholder(Context context) {
        super(context);
        m25938a(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25938a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25938a(attributeSet);
    }

    /* renamed from: a */
    private void m25938a(AttributeSet attributeSet) {
        super.setVisibility(this.f1996c);
        this.f1994a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2247N2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2256O2) {
                    this.f1994a = obtainStyledAttributes.getResourceId(index, this.f1994a);
                } else if (index == C0416f.f2265P2) {
                    this.f1996c = obtainStyledAttributes.getInt(index, this.f1996c);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public void m25937b(ConstraintLayout constraintLayout) {
        if (this.f1995b == null) {
            return;
        }
        ConstraintLayout.C0398b c0398b = (ConstraintLayout.C0398b) getLayoutParams();
        ConstraintLayout.C0398b c0398b2 = (ConstraintLayout.C0398b) this.f1995b.getLayoutParams();
        c0398b2.f1957n0.m23333X0(0);
        C0982e.EnumC0984b m23378B = c0398b.f1957n0.m23378B();
        C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.FIXED;
        if (m23378B != enumC0984b) {
            c0398b.f1957n0.m23331Y0(c0398b2.f1957n0.m23340U());
        }
        if (c0398b.f1957n0.m23346R() != enumC0984b) {
            c0398b.f1957n0.m23286z0(c0398b2.f1957n0.m23289y());
        }
        c0398b2.f1957n0.m23333X0(8);
    }

    /* renamed from: c */
    public void m25936c(ConstraintLayout constraintLayout) {
        if (this.f1994a == -1 && !isInEditMode()) {
            setVisibility(this.f1996c);
        }
        View findViewById = constraintLayout.findViewById(this.f1994a);
        this.f1995b = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.C0398b) findViewById.getLayoutParams()).f1933b0 = true;
            this.f1995b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f1995b;
    }

    public int getEmptyVisibility() {
        return this.f1996c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, ISchedulers.IS_M3U8_PEER, ISchedulers.IS_M3U8_PEER, ISchedulers.IS_M3U8_PEER);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f1994a == i) {
            return;
        }
        View view = this.f1995b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C0398b) this.f1995b.getLayoutParams()).f1933b0 = false;
            this.f1995b = null;
        }
        this.f1994a = i;
        if (i == -1 || (findViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f1996c = i;
    }
}
