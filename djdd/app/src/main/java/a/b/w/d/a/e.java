package a.b.w.d.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import a.b.w.a.a;
import a.b.w.d.a.b;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.m.h;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: StateListDrawable.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
class e extends b {
    private static final String s = "StateListDrawable";
    private static final boolean t = false;
    private a q;
    private boolean r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListDrawable.java */
    /* loaded from: classes.dex */
    public static class a extends b.c {
        int[][] J;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(a aVar, e eVar, Resources resources) {
            super(aVar, eVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[d()];
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int a(int[] iArr, Drawable drawable) {
            int a2 = a(drawable);
            this.J[a2] = iArr;
            return a2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable() {
            return new e(this, null);
        }

        @Override // a.b.w.d.a.b.c
        void q() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.J = iArr2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable(Resources resources) {
            return new e(this, resources);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int a(int[] iArr) {
            int[][] iArr2 = this.J;
            int e2 = e();
            for (int i2 = 0; i2 < e2; i2++) {
                if (StateSet.stateSetMatches(iArr2[i2], iArr)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // a.b.w.d.a.b.c
        public void a(int i2, int i3) {
            super.a(i2, i3);
            int[][] iArr = new int[i3];
            System.arraycopy(this.J, 0, iArr, 0, i2);
            this.J = iArr;
        }
    }

    e() {
        this(null, null);
    }

    public void a(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.q.a(iArr, drawable);
            onStateChange(getState());
        }
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    @l0(21)
    public void applyTheme(@g0 Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    int d() {
        return this.q.e();
    }

    a e() {
        return this.q;
    }

    int[] f(int i2) {
        return this.q.J[i2];
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    @g0
    public Drawable mutate() {
        if (!this.r && super.mutate() == this) {
            this.q.q();
            this.r = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int a2 = this.q.a(iArr);
        if (a2 < 0) {
            a2 = this.q.a(StateSet.WILD_CARD);
        }
        return a(a2) || onStateChange;
    }

    e(a aVar, Resources resources) {
        a(new a(aVar, this, resources));
        onStateChange(getState());
    }

    private void b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.q;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next2 == 3) {
                    return;
                }
                if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                    TypedArray a2 = h.a(resources, theme, attributeSet, a.l.StateListDrawableItem);
                    Drawable drawable = null;
                    int resourceId = a2.getResourceId(a.l.StateListDrawableItem_android_drawable, -1);
                    if (resourceId > 0) {
                        drawable = a.b.w.c.a.a.c(context, resourceId);
                    }
                    a2.recycle();
                    int[] a3 = a(attributeSet);
                    if (drawable == null) {
                        do {
                            next = xmlPullParser.next();
                        } while (next == 4);
                        if (next != 2) {
                            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        } else if (Build.VERSION.SDK_INT >= 21) {
                            drawable = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                        } else {
                            drawable = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
                        }
                    }
                    aVar.a(a3, drawable);
                }
            } else {
                return;
            }
        }
    }

    Drawable e(int i2) {
        return this.q.a(i2);
    }

    public void a(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a2 = h.a(resources, theme, attributeSet, a.l.StateListDrawable);
        setVisible(a2.getBoolean(a.l.StateListDrawable_android_visible, true), true);
        a(a2);
        a(resources);
        a2.recycle();
        b(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@h0 a aVar) {
        if (aVar != null) {
            a(aVar);
        }
    }

    private void a(TypedArray typedArray) {
        a aVar = this.q;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar.f700d |= typedArray.getChangingConfigurations();
        }
        aVar.f705i = typedArray.getBoolean(a.l.StateListDrawable_android_variablePadding, aVar.f705i);
        aVar.l = typedArray.getBoolean(a.l.StateListDrawable_android_constantSize, aVar.l);
        aVar.A = typedArray.getInt(a.l.StateListDrawable_android_enterFadeDuration, aVar.A);
        aVar.B = typedArray.getInt(a.l.StateListDrawable_android_exitFadeDuration, aVar.B);
        aVar.x = typedArray.getBoolean(a.l.StateListDrawable_android_dither, aVar.x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] a(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i2 = 0;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i3);
            if (!(attributeNameResource == 0 || attributeNameResource == 16842960 || attributeNameResource == 16843161)) {
                i2++;
                if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i2] = attributeNameResource;
            }
        }
        return StateSet.trimStateSet(iArr, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // a.b.w.d.a.b
    public a b() {
        return new a(this.q, this, null);
    }

    int a(int[] iArr) {
        return this.q.a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // a.b.w.d.a.b
    public void a() {
        super.a();
        this.r = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a.b.w.d.a.b
    public void a(@g0 b.c cVar) {
        super.a(cVar);
        if (cVar instanceof a) {
            this.q = (a) cVar;
        }
    }
}
