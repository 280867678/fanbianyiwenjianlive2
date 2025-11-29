package android.support.p036v7.p041d.p042a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.content.p030a.TypedArrayUtils;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.p041d.p042a.DrawableContainer;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.v7.d.a.e */
/* loaded from: classes.dex */
class StateListDrawable extends DrawableContainer {

    /* renamed from: a */
    private C0588a f3032a;

    /* renamed from: b */
    private boolean f3033b;

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    StateListDrawable() {
        this(null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int b = this.f3032a.m23114b(iArr);
        if (b < 0) {
            b = this.f3032a.m23114b(StateSet.WILD_CARD);
        }
        return m23160a(b) || onStateChange;
    }

    /* renamed from: b */
    public void mo23118b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, C0512a.C0522j.StateListDrawable);
        setVisible(a.getBoolean(C0512a.C0522j.StateListDrawable_android_visible, true), true);
        m23122a(a);
        m23159a(resources);
        a.recycle();
        m23123a(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    /* renamed from: a */
    private void m23122a(TypedArray typedArray) {
        C0588a aVar = this.f3032a;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar.f2997f |= typedArray.getChangingConfigurations();
        }
        aVar.f3002k = typedArray.getBoolean(C0512a.C0522j.StateListDrawable_android_variablePadding, aVar.f3002k);
        aVar.f3005n = typedArray.getBoolean(C0512a.C0522j.StateListDrawable_android_constantSize, aVar.f3005n);
        aVar.f2985C = typedArray.getInt(C0512a.C0522j.StateListDrawable_android_enterFadeDuration, aVar.f2985C);
        aVar.f2986D = typedArray.getInt(C0512a.C0522j.StateListDrawable_android_exitFadeDuration, aVar.f2986D);
        aVar.f3017z = typedArray.getBoolean(C0512a.C0522j.StateListDrawable_android_dither, aVar.f3017z);
    }

    /* renamed from: a */
    private void m23123a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        C0588a aVar = this.f3032a;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next2 == 3) {
                    return;
                }
                if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                    TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, C0512a.C0522j.StateListDrawableItem);
                    Drawable drawable = null;
                    int resourceId = a.getResourceId(C0512a.C0522j.StateListDrawableItem_android_drawable, -1);
                    if (resourceId > 0) {
                        drawable = AppCompatResources.m23187b(context, resourceId);
                    }
                    a.recycle();
                    int[] a2 = m23120a(attributeSet);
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
                    aVar.m23115a(a2, drawable);
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m23120a(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (!(attributeNameResource == 0 || attributeNameResource == 16842960 || attributeNameResource == 16843161)) {
                i++;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f3033b && super.mutate() == this) {
            this.f3032a.mo23116a();
            this.f3033b = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C0588a mo23117c() {
        return new C0588a(this.f3032a, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListDrawable.java */
    /* renamed from: android.support.v7.d.a.e$a */
    /* loaded from: classes.dex */
    public static class C0588a extends DrawableContainer.AbstractC0587b {

        /* renamed from: L */
        int[][] f3034L;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0588a(C0588a aVar, StateListDrawable eVar, Resources resources) {
            super(aVar, eVar, resources);
            if (aVar != null) {
                this.f3034L = aVar.f3034L;
            } else {
                this.f3034L = new int[m23144c()];
            }
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableContainer.AbstractC0587b
        /* renamed from: a */
        void mo23116a() {
            int[][] iArr = this.f3034L;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f3034L;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f3034L = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m23115a(int[] iArr, Drawable drawable) {
            int a = m23150a(drawable);
            this.f3034L[a] = iArr;
            return a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m23114b(int[] iArr) {
            int[][] iArr2 = this.f3034L;
            int d = m23142d();
            for (int i = 0; i < d; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new StateListDrawable(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new StateListDrawable(this, resources);
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableContainer.AbstractC0587b
        /* renamed from: e */
        public void mo23113e(int i, int i2) {
            super.mo23113e(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f3034L, 0, iArr, 0, i);
            this.f3034L = iArr;
        }
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.p041d.p042a.DrawableContainer
    /* renamed from: a */
    public void mo23121a(DrawableContainer.AbstractC0587b bVar) {
        super.mo23121a(bVar);
        if (bVar instanceof C0588a) {
            this.f3032a = (C0588a) bVar;
        }
    }

    StateListDrawable(C0588a aVar, Resources resources) {
        mo23121a(new C0588a(aVar, this, resources));
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateListDrawable(C0588a aVar) {
        if (aVar != null) {
            mo23121a(aVar);
        }
    }
}
