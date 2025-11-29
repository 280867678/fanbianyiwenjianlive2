package androidx.appcompat.graphics.drawable;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.DrawableContainer;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class StateListDrawable extends DrawableContainer {

    /* renamed from: m */
    public StateListState f492m;

    /* renamed from: n */
    public boolean f493n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class StateListState extends DrawableContainer.DrawableContainerState {

        /* renamed from: J */
        public int[][] f494J;

        public StateListState(StateListState stateListState, StateListDrawable stateListDrawable, Resources resources) {
            super(stateListState, stateListDrawable, resources);
            if (stateListState != null) {
                this.f494J = stateListState.f494J;
            } else {
                this.f494J = new int[m42425d()];
            }
        }

        /* renamed from: a */
        public int m42404a(int[] iArr, Drawable drawable) {
            int a = m42434a(drawable);
            this.f494J[a] = iArr;
            return a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new StateListDrawable(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.DrawableContainerState
        /* renamed from: o */
        public void mo42403o() {
            int[][] iArr = this.f494J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f494J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f494J = iArr2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new StateListDrawable(this, resources);
        }

        /* renamed from: a */
        public int m42405a(int[] iArr) {
            int[][] iArr2 = this.f494J;
            int e = m42424e();
            for (int i = 0; i < e; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainer.DrawableContainerState
        /* renamed from: a */
        public void mo42406a(int i, int i2) {
            super.mo42406a(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f494J, 0, iArr, 0, i);
            this.f494J = iArr;
        }
    }

    public StateListDrawable() {
        this(null, null);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f493n) {
            super.mutate();
            if (this == this) {
                this.f492m.mo42403o();
                this.f493n = true;
            }
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int a = this.f492m.m42405a(iArr);
        if (a < 0) {
            a = this.f492m.m42405a(StateSet.WILD_CARD);
        }
        return m42450a(a) || onStateChange;
    }

    public StateListDrawable(StateListState stateListState, Resources resources) {
        mo42407a(new StateListState(stateListState, this, resources));
        onStateChange(getState());
    }

    /* renamed from: a */
    public int[] m42408a(AttributeSet attributeSet) {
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

    public StateListDrawable(@Nullable StateListState stateListState) {
        if (stateListState != null) {
            mo42407a(stateListState);
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public StateListState mo42409a() {
        return new StateListState(this.f492m, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public void mo42407a(@NonNull DrawableContainer.DrawableContainerState drawableContainerState) {
        super.mo42407a(drawableContainerState);
        if (drawableContainerState instanceof StateListState) {
            this.f492m = (StateListState) drawableContainerState;
        }
    }
}
