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
import androidx.appcompat.resources.C0133R;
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
    private static final String f548a = "StateListDrawable";

    /* renamed from: b */
    private static final boolean f549b = false;

    /* renamed from: c */
    private C0132a f550c;

    /* renamed from: d */
    private boolean f551d;

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    StateListDrawable() {
        this(null, null);
    }

    /* renamed from: a */
    public void mo38430a(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.f550c.m38420a(iArr, drawable);
            onStateChange(getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int b = this.f550c.m38419b(iArr);
        if (b < 0) {
            b = this.f550c.m38419b(StateSet.WILD_CARD);
        }
        return m38468d(b) || onStateChange;
    }

    /* renamed from: b */
    public void mo38428b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, C0133R.styleable.StateListDrawable);
        setVisible(a.getBoolean(C0133R.styleable.StateListDrawable_android_visible, true), true);
        m38434a(a);
        m38474a(resources);
        a.recycle();
        m38435a(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    /* renamed from: a */
    private void m38434a(TypedArray typedArray) {
        C0132a aVar = this.f550c;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar.f526f |= typedArray.getChangingConfigurations();
        }
        aVar.f531k = typedArray.getBoolean(C0133R.styleable.StateListDrawable_android_variablePadding, aVar.f531k);
        aVar.f534n = typedArray.getBoolean(C0133R.styleable.StateListDrawable_android_constantSize, aVar.f534n);
        aVar.f514C = typedArray.getInt(C0133R.styleable.StateListDrawable_android_enterFadeDuration, aVar.f514C);
        aVar.f515D = typedArray.getInt(C0133R.styleable.StateListDrawable_android_exitFadeDuration, aVar.f515D);
        aVar.f546z = typedArray.getBoolean(C0133R.styleable.StateListDrawable_android_dither, aVar.f546z);
    }

    /* renamed from: a */
    private void m38435a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        C0132a aVar = this.f550c;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next2 == 3) {
                    return;
                }
                if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                    TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, C0133R.styleable.StateListDrawableItem);
                    Drawable drawable = null;
                    int resourceId = a.getResourceId(C0133R.styleable.StateListDrawableItem_android_drawable, -1);
                    if (resourceId > 0) {
                        drawable = ResourceManagerInternal.m37468a().m37464a(context, resourceId);
                    }
                    a.recycle();
                    int[] a2 = m38433a(attributeSet);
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
                    aVar.m38420a(a2, drawable);
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m38433a(AttributeSet attributeSet) {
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
    C0132a m38424f() {
        return this.f550c;
    }

    /* renamed from: g */
    int m38422g() {
        return this.f550c.m38454d();
    }

    /* renamed from: e */
    int[] m38425e(int i) {
        return this.f550c.f552L[i];
    }

    /* renamed from: f */
    Drawable m38423f(int i) {
        return this.f550c.m38459b(i);
    }

    /* renamed from: a */
    int m38431a(int[] iArr) {
        return this.f550c.m38419b(iArr);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f551d && super.mutate() == this) {
            this.f550c.mo38421a();
            this.f551d = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C0132a mo38426d() {
        return new C0132a(this.f550c, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    public void mo38429b() {
        super.mo38429b();
        this.f551d = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListDrawable.java */
    /* renamed from: androidx.appcompat.graphics.drawable.d$a */
    /* loaded from: classes.dex */
    public static class C0132a extends DrawableContainer.AbstractC0131b {

        /* renamed from: L */
        int[][] f552L;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0132a(C0132a aVar, StateListDrawable dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.f552L = aVar.f552L;
            } else {
                this.f552L = new int[m38456c()];
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0131b
        /* renamed from: a */
        void mo38421a() {
            int[][] iArr = this.f552L;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f552L;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f552L = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m38420a(int[] iArr, Drawable drawable) {
            int a = m38462a(drawable);
            this.f552L[a] = iArr;
            return a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m38419b(int[] iArr) {
            int[][] iArr2 = this.f552L;
            int d = m38454d();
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

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0131b
        /* renamed from: e */
        public void mo38418e(int i, int i2) {
            super.mo38418e(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f552L, 0, iArr, 0, i);
            this.f552L = iArr;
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
    public void mo38432a(@NonNull DrawableContainer.AbstractC0131b bVar) {
        super.mo38432a(bVar);
        if (bVar instanceof C0132a) {
            this.f550c = (C0132a) bVar;
        }
    }

    StateListDrawable(C0132a aVar, Resources resources) {
        mo38432a(new C0132a(aVar, this, resources));
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateListDrawable(@Nullable C0132a aVar) {
        if (aVar != null) {
            mo38432a(aVar);
        }
    }
}
