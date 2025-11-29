package p478me.bakumon.library.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import p444g.p445a.p446a.C7261a;
import p444g.p445a.p446a.C7262b;
import p444g.p445a.p446a.p447c.AbstractC7263a;

/* renamed from: me.bakumon.library.view.BulletinView */
/* loaded from: classes2.dex */
public class BulletinView extends ViewFlipper implements View.OnClickListener {

    /* renamed from: a */
    private static final int f27801a = C7261a.f26370a;

    /* renamed from: b */
    private static final int f27802b = C7261a.f26371b;

    /* renamed from: c */
    private int f27803c;

    /* renamed from: d */
    private int f27804d;

    /* renamed from: e */
    private int f27805e;

    /* renamed from: f */
    private AbstractC7745a f27806f;

    /* renamed from: me.bakumon.library.view.BulletinView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7745a {
        /* renamed from: a */
        void mo20827a(int i);
    }

    public BulletinView(Context context) {
        super(context);
        this.f27803c = 3000;
        this.f27804d = f27801a;
        this.f27805e = f27802b;
        m32650a();
    }

    public BulletinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27803c = 3000;
        int i = f27801a;
        this.f27804d = i;
        int i2 = f27802b;
        this.f27805e = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7262b.f26372a);
        this.f27803c = obtainStyledAttributes.getInt(C7262b.f26374c, 3000);
        this.f27804d = obtainStyledAttributes.getResourceId(C7262b.f26373b, i);
        this.f27805e = obtainStyledAttributes.getResourceId(C7262b.f26375d, i2);
        obtainStyledAttributes.recycle();
        m32650a();
    }

    /* renamed from: a */
    private void m32650a() {
        setFlipInterval(this.f27803c);
        setInAnimation(AnimationUtils.loadAnimation(getContext(), this.f27804d));
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), this.f27805e));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        AbstractC7745a abstractC7745a = this.f27806f;
        if (abstractC7745a != null) {
            abstractC7745a.mo20827a(intValue);
        }
    }

    public void setAdapter(AbstractC7263a abstractC7263a) {
        if (abstractC7263a == null) {
            return;
        }
        for (int i = 0; i < abstractC7263a.mo25060a(); i++) {
            View mo19342c = abstractC7263a.mo19342c(i);
            mo19342c.setTag(Integer.valueOf(i));
            addView(mo19342c);
            mo19342c.setOnClickListener(this);
        }
        startFlipping();
    }

    public void setOnBulletinItemClickListener(AbstractC7745a abstractC7745a) {
        this.f27806f = abstractC7745a;
    }
}
