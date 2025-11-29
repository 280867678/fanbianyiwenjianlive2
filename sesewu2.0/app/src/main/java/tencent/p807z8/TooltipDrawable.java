package tencent.p807z8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.Objects;
import tencent.p342k8.TextDrawableHelper;
import tencent.p559r8.EdgeTreatment;
import tencent.p559r8.MarkerEdgeTreatment;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.OffsetEdgeTreatment;
import tencent.p559r8.ShapeAppearanceModel;

/* renamed from: tencent.z8.a */
/* loaded from: classes.dex */
public class TooltipDrawable extends MaterialShapeDrawable implements TextDrawableHelper.AbstractC2868b {

    /* renamed from: B */
    public final TextDrawableHelper f27398B;

    /* renamed from: O */
    public int f27401O;

    /* renamed from: P */
    public int f27402P;

    /* renamed from: Q */
    public int f27403Q;

    /* renamed from: R */
    public int f27404R;

    /* renamed from: S */
    public int f27405S;

    /* renamed from: T */
    public int f27406T;

    /* renamed from: y */
    public CharSequence f27411y;

    /* renamed from: z */
    public final Context f27412z;

    /* renamed from: A */
    public final Paint.FontMetrics f27397A = new Paint.FontMetrics();

    /* renamed from: C */
    public final View.OnLayoutChangeListener f27399C = new View$OnLayoutChangeListenerC7198a();

    /* renamed from: D */
    public final Rect f27400D = new Rect();

    /* renamed from: U */
    public float f27407U = 1.0f;

    /* renamed from: V */
    public float f27408V = 1.0f;

    /* renamed from: W */
    public float f27409W = 0.5f;

    /* renamed from: X */
    public float f27410X = 1.0f;

    /* compiled from: TooltipDrawable.java */
    /* renamed from: tencent.z8.a$a */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC7198a implements View.OnLayoutChangeListener {
        public View$OnLayoutChangeListenerC7198a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            TooltipDrawable aVar = TooltipDrawable.this;
            Objects.requireNonNull(aVar);
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            aVar.f27406T = iArr[0];
            view.getWindowVisibleDisplayFrame(aVar.f27400D);
        }
    }

    public TooltipDrawable(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TextDrawableHelper iVar = new TextDrawableHelper(this);
        this.f27398B = iVar;
        this.f27412z = context;
        iVar.f12714a.density = context.getResources().getDisplayMetrics().density;
        iVar.f12714a.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: C */
    public final float m114C() {
        int i;
        if (((this.f27400D.right - getBounds().right) - this.f27406T) - this.f27404R < 0) {
            i = ((this.f27400D.right - getBounds().right) - this.f27406T) - this.f27404R;
        } else if (((this.f27400D.left - getBounds().left) - this.f27406T) + this.f27404R <= 0) {
            return 0.0f;
        } else {
            i = ((this.f27400D.left - getBounds().left) - this.f27406T) + this.f27404R;
        }
        return i;
    }

    /* renamed from: D */
    public final EdgeTreatment m113D() {
        float width = ((float) (getBounds().width() - (Math.sqrt(2.0d) * this.f27405S))) / 2.0f;
        return new OffsetEdgeTreatment(new MarkerEdgeTreatment(this.f27405S), Math.min(Math.max(-m114C(), -width), width));
    }

    @Override // tencent.p342k8.TextDrawableHelper.AbstractC2868b
    /* renamed from: a */
    public void mo112a() {
        invalidateSelf();
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float C = m114C();
        double sqrt = Math.sqrt(2.0d);
        canvas.scale(this.f27407U, this.f27408V, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.f27409W) + getBounds().top);
        canvas.translate(C, (float) (-((sqrt * this.f27405S) - this.f27405S)));
        super.draw(canvas);
        if (this.f27411y != null) {
            Rect bounds = getBounds();
            this.f27398B.f12714a.getFontMetrics(this.f27397A);
            Paint.FontMetrics fontMetrics = this.f27397A;
            int centerY = (int) (bounds.centerY() - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            TextDrawableHelper iVar = this.f27398B;
            if (iVar.f12719f != null) {
                iVar.f12714a.drawableState = getState();
                TextDrawableHelper iVar2 = this.f27398B;
                iVar2.f12719f.m5437e(this.f27412z, iVar2.f12714a, iVar2.f12715b);
                this.f27398B.f12714a.setAlpha((int) (this.f27410X * 255.0f));
            }
            CharSequence charSequence = this.f27411y;
            canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), centerY, this.f27398B.f12714a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f27398B.f12714a.getTextSize(), this.f27403Q);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        float f = this.f27401O * 2;
        CharSequence charSequence = this.f27411y;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.f27398B.m7407a(charSequence.toString())), this.f27402P);
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ShapeAppearanceModel lVar = this.f19615a.f19637a;
        Objects.requireNonNull(lVar);
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(lVar);
        bVar.f19685k = m113D();
        this.f19615a.f19637a = bVar.m3844a();
        invalidateSelf();
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable, tencent.p342k8.TextDrawableHelper.AbstractC2868b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
