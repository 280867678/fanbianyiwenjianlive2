package androidx.appcompat.graphics.drawable;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.graphics.drawable.DrawableContainer;
import androidx.appcompat.resources.C0137R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.res.TypedArrayUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"RestrictedAPI"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.graphics.drawable.d */
/* loaded from: classes.dex */
public class StateListDrawable extends DrawableContainer {

    /* renamed from: a */
    private static final String f546a = "StateListDrawable";

    /* renamed from: b */
    private static final boolean f547b = false;

    /* renamed from: c */
    private C0136a f548c;

    /* renamed from: d */
    private boolean f549d;

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    StateListDrawable() {
        this(null, null);
    }

    /* renamed from: a */
    public void mo43354a(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.f548c.m43344a(iArr, drawable);
            onStateChange(getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int b = this.f548c.m43343b(iArr);
        if (b < 0) {
            b = this.f548c.m43343b(StateSet.WILD_CARD);
        }
        return m43392d(b) || onStateChange;
    }

    /* renamed from: b */
    public void mo43352b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0137R.styleable.StateListDrawable);
        setVisible(a.getBoolean(C0137R.styleable.StateListDrawable_android_visible, true), true);
        m43358a(a);
        m43398a(resources);
        a.recycle();
        m43359a(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    /* renamed from: a */
    private void m43358a(TypedArray typedArray) {
        C0136a aVar = this.f548c;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar.f524f |= typedArray.getChangingConfigurations();
        }
        aVar.f529k = typedArray.getBoolean(C0137R.styleable.StateListDrawable_android_variablePadding, aVar.f529k);
        aVar.f532n = typedArray.getBoolean(C0137R.styleable.StateListDrawable_android_constantSize, aVar.f532n);
        aVar.f512C = typedArray.getInt(C0137R.styleable.StateListDrawable_android_enterFadeDuration, aVar.f512C);
        aVar.f513D = typedArray.getInt(C0137R.styleable.StateListDrawable_android_exitFadeDuration, aVar.f513D);
        aVar.f544z = typedArray.getBoolean(C0137R.styleable.StateListDrawable_android_dither, aVar.f544z);
    }

    /* renamed from: a */
    private void m43359a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        C0136a aVar = this.f548c;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next2 == 3) {
                    return;
                }
                if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                    TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0137R.styleable.StateListDrawableItem);
                    Drawable drawable = null;
                    int resourceId = a.getResourceId(C0137R.styleable.StateListDrawableItem_android_drawable, -1);
                    if (resourceId > 0) {
                        drawable = ResourceManagerInternal.m42388a().m42384a(context, resourceId);
                    }
                    a.recycle();
                    int[] a2 = m43357a(attributeSet);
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
                    aVar.m43344a(a2, drawable);
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m43357a(AttributeSet attributeSet) {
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

    /* renamed from: f */
    C0136a m43348f() {
        return this.f548c;
    }

    /* renamed from: g */
    int m43346g() {
        return this.f548c.m43378d();
    }

    /* renamed from: e */
    int[] m43349e(int i) {
        return this.f548c.f550L[i];
    }

    /* renamed from: f */
    Drawable m43347f(int i) {
        return this.f548c.m43383b(i);
    }

    /* renamed from: a */
    int m43355a(int[] iArr) {
        return this.f548c.m43343b(iArr);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f549d && super.mutate() == this) {
            this.f548c.mo43345a();
            this.f549d = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C0136a mo43350d() {
        return new C0136a(this.f548c, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    public void mo43353b() {
        super.mo43353b();
        this.f549d = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListDrawable.java */
    /* renamed from: androidx.appcompat.graphics.drawable.d$a */
    /* loaded from: classes.dex */
    public static class C0136a extends DrawableContainer.AbstractC0135b {

        /* renamed from: L */
        int[][] f550L;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0136a(C0136a aVar, StateListDrawable dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.f550L = aVar.f550L;
            } else {
                this.f550L = new int[m43380c()];
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0135b
        /* renamed from: a */
        void mo43345a() {
            int[][] iArr = this.f550L;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f550L;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f550L = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m43344a(int[] iArr, Drawable drawable) {
            int a = m43386a(drawable);
            this.f550L[a] = iArr;
            return a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m43343b(int[] iArr) {
            int[][] iArr2 = this.f550L;
            int d = m43378d();
            for (int i = 0; i < d; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new StateListDrawable(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new StateListDrawable(this, resources);
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0135b
        /* renamed from: e */
        public void mo43342e(int i, int i2) {
            super.mo43342e(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f550L, 0, iArr, 0, i);
            this.f550L = iArr;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public void mo43356a(@NonNull DrawableContainer.AbstractC0135b bVar) {
        super.mo43356a(bVar);
        if (bVar instanceof C0136a) {
            this.f548c = (C0136a) bVar;
        }
    }

    StateListDrawable(C0136a aVar, Resources resources) {
        mo43356a(new C0136a(aVar, this, resources));
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateListDrawable(@Nullable C0136a aVar) {
        if (aVar != null) {
            mo43356a(aVar);
        }
    }
}
