package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

class AppCompatCompoundButtonHelper {
    private ColorStateList mButtonTintList = null;
    private Mode mButtonTintMode = null;
    private boolean mHasButtonTint = false;
    private boolean mHasButtonTintMode = false;
    private boolean mSkipNextApply;
    @NonNull
    private final CompoundButton mView;

    AppCompatCompoundButtonHelper(@NonNull CompoundButton compoundButton) {
        this.mView = compoundButton;
    }

    void loadFromAttributes(@androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r10 = this;
        r0 = r10.mView;
        r0 = r0.getContext();
        r1 = androidx.appcompat.R.styleable.CompoundButton;
        r2 = 0;
        r0 = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(r0, r11, r1, r12, r2);
        r3 = r10.mView;
        r4 = r3.getContext();
        r5 = androidx.appcompat.R.styleable.CompoundButton;
        r7 = r0.getWrappedTypeArray();
        r9 = 0;
        r6 = r11;
        r8 = r12;
        androidx.core.view.ViewCompat.saveAttributeDataForStyleable(r3, r4, r5, r6, r7, r8, r9);
        r11 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat;	 Catch:{ all -> 0x0092 }
        r11 = r0.hasValue(r11);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x0040;	 Catch:{ all -> 0x0092 }
    L_0x0027:
        r11 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat;	 Catch:{ all -> 0x0092 }
        r11 = r0.getResourceId(r11, r2);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x0040;
    L_0x002f:
        r12 = r10.mView;	 Catch:{ NotFoundException -> 0x0040 }
        r1 = r10.mView;	 Catch:{ NotFoundException -> 0x0040 }
        r1 = r1.getContext();	 Catch:{ NotFoundException -> 0x0040 }
        r11 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r11);	 Catch:{ NotFoundException -> 0x0040 }
        r12.setButtonDrawable(r11);	 Catch:{ NotFoundException -> 0x0040 }
        r11 = 1;
        goto L_0x0041;
    L_0x0040:
        r11 = 0;
    L_0x0041:
        if (r11 != 0) goto L_0x0062;
    L_0x0043:
        r11 = androidx.appcompat.R.styleable.CompoundButton_android_button;	 Catch:{ all -> 0x0092 }
        r11 = r0.hasValue(r11);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x0062;	 Catch:{ all -> 0x0092 }
    L_0x004b:
        r11 = androidx.appcompat.R.styleable.CompoundButton_android_button;	 Catch:{ all -> 0x0092 }
        r11 = r0.getResourceId(r11, r2);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x0062;	 Catch:{ all -> 0x0092 }
    L_0x0053:
        r12 = r10.mView;	 Catch:{ all -> 0x0092 }
        r1 = r10.mView;	 Catch:{ all -> 0x0092 }
        r1 = r1.getContext();	 Catch:{ all -> 0x0092 }
        r11 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r11);	 Catch:{ all -> 0x0092 }
        r12.setButtonDrawable(r11);	 Catch:{ all -> 0x0092 }
    L_0x0062:
        r11 = androidx.appcompat.R.styleable.CompoundButton_buttonTint;	 Catch:{ all -> 0x0092 }
        r11 = r0.hasValue(r11);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x0075;	 Catch:{ all -> 0x0092 }
    L_0x006a:
        r11 = r10.mView;	 Catch:{ all -> 0x0092 }
        r12 = androidx.appcompat.R.styleable.CompoundButton_buttonTint;	 Catch:{ all -> 0x0092 }
        r12 = r0.getColorStateList(r12);	 Catch:{ all -> 0x0092 }
        androidx.core.widget.CompoundButtonCompat.setButtonTintList(r11, r12);	 Catch:{ all -> 0x0092 }
    L_0x0075:
        r11 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode;	 Catch:{ all -> 0x0092 }
        r11 = r0.hasValue(r11);	 Catch:{ all -> 0x0092 }
        if (r11 == 0) goto L_0x008e;	 Catch:{ all -> 0x0092 }
    L_0x007d:
        r11 = r10.mView;	 Catch:{ all -> 0x0092 }
        r12 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode;	 Catch:{ all -> 0x0092 }
        r1 = -1;	 Catch:{ all -> 0x0092 }
        r12 = r0.getInt(r12, r1);	 Catch:{ all -> 0x0092 }
        r1 = 0;	 Catch:{ all -> 0x0092 }
        r12 = androidx.appcompat.widget.DrawableUtils.parseTintMode(r12, r1);	 Catch:{ all -> 0x0092 }
        androidx.core.widget.CompoundButtonCompat.setButtonTintMode(r11, r12);	 Catch:{ all -> 0x0092 }
    L_0x008e:
        r0.recycle();
        return;
    L_0x0092:
        r11 = move-exception;
        r0.recycle();
        throw r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.loadFromAttributes(android.util.AttributeSet, int):void");
    }

    void setSupportButtonTintList(ColorStateList colorStateList) {
        this.mButtonTintList = colorStateList;
        this.mHasButtonTint = true;
        applyButtonTint();
    }

    ColorStateList getSupportButtonTintList() {
        return this.mButtonTintList;
    }

    void setSupportButtonTintMode(@Nullable Mode mode) {
        this.mButtonTintMode = mode;
        this.mHasButtonTintMode = true;
        applyButtonTint();
    }

    Mode getSupportButtonTintMode() {
        return this.mButtonTintMode;
    }

    void onSetButtonDrawable() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        applyButtonTint();
    }

    void applyButtonTint() {
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.mView);
        if (buttonDrawable == null) {
            return;
        }
        if (this.mHasButtonTint || this.mHasButtonTintMode) {
            buttonDrawable = DrawableCompat.wrap(buttonDrawable).mutate();
            if (this.mHasButtonTint) {
                DrawableCompat.setTintList(buttonDrawable, this.mButtonTintList);
            }
            if (this.mHasButtonTintMode) {
                DrawableCompat.setTintMode(buttonDrawable, this.mButtonTintMode);
            }
            if (buttonDrawable.isStateful()) {
                buttonDrawable.setState(this.mView.getDrawableState());
            }
            this.mView.setButtonDrawable(buttonDrawable);
        }
    }

    int getCompoundPaddingLeft(int i) {
        if (VERSION.SDK_INT >= 17) {
            return i;
        }
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.mView);
        return buttonDrawable != null ? i + buttonDrawable.getIntrinsicWidth() : i;
    }
}
