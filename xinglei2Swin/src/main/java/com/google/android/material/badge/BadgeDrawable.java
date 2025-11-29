package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Align;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.annotation.XmlRes;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.ref.WeakReference;

public class BadgeDrawable extends Drawable implements TextDrawableDelegate {
    private static final int BADGE_NUMBER_NONE = -1;
    public static final int BOTTOM_END = 8388693;
    public static final int BOTTOM_START = 8388691;
    static final String DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX = "+";
    private static final int DEFAULT_MAX_BADGE_CHARACTER_COUNT = 4;
    @StyleRes
    private static final int DEFAULT_STYLE = R.style.Widget_MaterialComponents_Badge;
    @AttrRes
    private static final int DEFAULT_THEME_ATTR = R.attr.badgeStyle;
    private static final int MAX_CIRCULAR_BADGE_NUMBER_COUNT = 9;
    public static final int TOP_END = 8388661;
    public static final int TOP_START = 8388659;
    @Nullable
    private WeakReference<View> anchorViewRef;
    @NonNull
    private final Rect badgeBounds = new Rect();
    private float badgeCenterX;
    private float badgeCenterY;
    private final float badgeRadius;
    private final float badgeWidePadding;
    private final float badgeWithTextRadius;
    @NonNull
    private final WeakReference<Context> contextRef;
    private float cornerRadius;
    @Nullable
    private WeakReference<ViewGroup> customBadgeParentRef;
    private float halfBadgeHeight;
    private float halfBadgeWidth;
    private int maxBadgeNumber;
    @NonNull
    private final BadgeDrawable$SavedState savedState;
    @NonNull
    private final MaterialShapeDrawable shapeDrawable = new MaterialShapeDrawable();
    @NonNull
    private final TextDrawableHelper textDrawableHelper;

    public int getOpacity() {
        return -3;
    }

    public boolean isStateful() {
        return false;
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    @NonNull
    public BadgeDrawable$SavedState getSavedState() {
        return this.savedState;
    }

    @NonNull
    static BadgeDrawable createFromSavedState(@NonNull Context context, @NonNull BadgeDrawable$SavedState badgeDrawable$SavedState) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.restoreFromSavedState(badgeDrawable$SavedState);
        return badgeDrawable;
    }

    @NonNull
    public static BadgeDrawable create(@NonNull Context context) {
        return createFromAttributes(context, null, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
    }

    @NonNull
    public static BadgeDrawable createFromResource(@NonNull Context context, @XmlRes int i) {
        i = DrawableUtils.parseDrawableXml(context, i, "badge");
        int styleAttribute = i.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = DEFAULT_STYLE;
        }
        return createFromAttributes(context, i, DEFAULT_THEME_ATTR, styleAttribute);
    }

    @NonNull
    private static BadgeDrawable createFromAttributes(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.loadDefaultStateFromAttributes(context, attributeSet, i, i2);
        return badgeDrawable;
    }

    public void setVisible(boolean z) {
        setVisible(z, false);
    }

    private void restoreFromSavedState(@NonNull BadgeDrawable$SavedState badgeDrawable$SavedState) {
        setMaxCharacterCount(BadgeDrawable$SavedState.access$000(badgeDrawable$SavedState));
        if (BadgeDrawable$SavedState.access$100(badgeDrawable$SavedState) != -1) {
            setNumber(BadgeDrawable$SavedState.access$100(badgeDrawable$SavedState));
        }
        setBackgroundColor(BadgeDrawable$SavedState.access$200(badgeDrawable$SavedState));
        setBadgeTextColor(BadgeDrawable$SavedState.access$300(badgeDrawable$SavedState));
        setBadgeGravity(BadgeDrawable$SavedState.access$400(badgeDrawable$SavedState));
        setHorizontalOffset(BadgeDrawable$SavedState.access$500(badgeDrawable$SavedState));
        setVerticalOffset(BadgeDrawable$SavedState.access$600(badgeDrawable$SavedState));
    }

    private void loadDefaultStateFromAttributes(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        attributeSet = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R.styleable.Badge, i, i2, new int[0]);
        setMaxCharacterCount(attributeSet.getInt(R.styleable.Badge_maxCharacterCount, 4));
        if (attributeSet.hasValue(R.styleable.Badge_number) != 0) {
            setNumber(attributeSet.getInt(R.styleable.Badge_number, 0));
        }
        setBackgroundColor(readColorFromAttributes(context, attributeSet, R.styleable.Badge_backgroundColor));
        if (attributeSet.hasValue(R.styleable.Badge_badgeTextColor) != 0) {
            setBadgeTextColor(readColorFromAttributes(context, attributeSet, R.styleable.Badge_badgeTextColor));
        }
        setBadgeGravity(attributeSet.getInt(R.styleable.Badge_badgeGravity, TOP_END));
        setHorizontalOffset(attributeSet.getDimensionPixelOffset(R.styleable.Badge_horizontalOffset, 0));
        setVerticalOffset(attributeSet.getDimensionPixelOffset(R.styleable.Badge_verticalOffset, 0));
        attributeSet.recycle();
    }

    private static int readColorFromAttributes(Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        return MaterialResources.getColorStateList(context, typedArray, i).getDefaultColor();
    }

    private BadgeDrawable(@NonNull Context context) {
        this.contextRef = new WeakReference(context);
        ThemeEnforcement.checkMaterialTheme(context);
        Resources resources = context.getResources();
        this.badgeRadius = (float) resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.badgeWidePadding = (float) resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.badgeWithTextRadius = (float) resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        this.textDrawableHelper = new TextDrawableHelper(this);
        this.textDrawableHelper.getTextPaint().setTextAlign(Align.CENTER);
        this.savedState = new BadgeDrawable$SavedState(context);
        setTextAppearanceResource(R.style.TextAppearance_MaterialComponents_Badge);
    }

    public void updateBadgeCoordinates(@NonNull View view, @Nullable ViewGroup viewGroup) {
        this.anchorViewRef = new WeakReference(view);
        this.customBadgeParentRef = new WeakReference(viewGroup);
        updateCenterAndBounds();
        invalidateSelf();
    }

    @ColorInt
    public int getBackgroundColor() {
        return this.shapeDrawable.getFillColor().getDefaultColor();
    }

    public void setBackgroundColor(@ColorInt int i) {
        BadgeDrawable$SavedState.access$202(this.savedState, i);
        i = ColorStateList.valueOf(i);
        if (this.shapeDrawable.getFillColor() != i) {
            this.shapeDrawable.setFillColor(i);
            invalidateSelf();
        }
    }

    @ColorInt
    public int getBadgeTextColor() {
        return this.textDrawableHelper.getTextPaint().getColor();
    }

    public void setBadgeTextColor(@ColorInt int i) {
        BadgeDrawable$SavedState.access$302(this.savedState, i);
        if (this.textDrawableHelper.getTextPaint().getColor() != i) {
            this.textDrawableHelper.getTextPaint().setColor(i);
            invalidateSelf();
        }
    }

    public boolean hasNumber() {
        return BadgeDrawable$SavedState.access$100(this.savedState) != -1;
    }

    public int getNumber() {
        if (hasNumber()) {
            return BadgeDrawable$SavedState.access$100(this.savedState);
        }
        return 0;
    }

    public void setNumber(int i) {
        i = Math.max(0, i);
        if (BadgeDrawable$SavedState.access$100(this.savedState) != i) {
            BadgeDrawable$SavedState.access$102(this.savedState, i);
            this.textDrawableHelper.setTextWidthDirty(true);
            updateCenterAndBounds();
            invalidateSelf();
        }
    }

    public void clearNumber() {
        BadgeDrawable$SavedState.access$102(this.savedState, -1);
        invalidateSelf();
    }

    public int getMaxCharacterCount() {
        return BadgeDrawable$SavedState.access$000(this.savedState);
    }

    public void setMaxCharacterCount(int i) {
        if (BadgeDrawable$SavedState.access$000(this.savedState) != i) {
            BadgeDrawable$SavedState.access$002(this.savedState, i);
            updateMaxBadgeNumber();
            this.textDrawableHelper.setTextWidthDirty(true);
            updateCenterAndBounds();
            invalidateSelf();
        }
    }

    public int getBadgeGravity() {
        return BadgeDrawable$SavedState.access$400(this.savedState);
    }

    public void setBadgeGravity(int i) {
        if (BadgeDrawable$SavedState.access$400(this.savedState) != i) {
            BadgeDrawable$SavedState.access$402(this.savedState, i);
            i = this.anchorViewRef;
            if (i != 0 && i.get() != 0) {
                View view = (View) this.anchorViewRef.get();
                WeakReference weakReference = this.customBadgeParentRef;
                updateBadgeCoordinates(view, weakReference != null ? (ViewGroup) weakReference.get() : null);
            }
        }
    }

    public int getAlpha() {
        return BadgeDrawable$SavedState.access$700(this.savedState);
    }

    public void setAlpha(int i) {
        BadgeDrawable$SavedState.access$702(this.savedState, i);
        this.textDrawableHelper.getTextPaint().setAlpha(i);
        invalidateSelf();
    }

    public int getIntrinsicHeight() {
        return this.badgeBounds.height();
    }

    public int getIntrinsicWidth() {
        return this.badgeBounds.width();
    }

    public void draw(@NonNull Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0) {
            if (isVisible()) {
                this.shapeDrawable.draw(canvas);
                if (hasNumber()) {
                    drawText(canvas);
                }
            }
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void onTextSizeChange() {
        invalidateSelf();
    }

    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        BadgeDrawable$SavedState.access$802(this.savedState, charSequence);
    }

    public void setContentDescriptionQuantityStringsResource(@StringRes int i) {
        BadgeDrawable$SavedState.access$902(this.savedState, i);
    }

    @Nullable
    public CharSequence getContentDescription() {
        if (!isVisible()) {
            return null;
        }
        if (!hasNumber()) {
            return BadgeDrawable$SavedState.access$800(this.savedState);
        }
        if (BadgeDrawable$SavedState.access$900(this.savedState) <= 0) {
            return null;
        }
        Context context = (Context) this.contextRef.get();
        if (context == null) {
            return null;
        }
        return context.getResources().getQuantityString(BadgeDrawable$SavedState.access$900(this.savedState), getNumber(), new Object[]{Integer.valueOf(getNumber())});
    }

    public void setHorizontalOffset(int i) {
        BadgeDrawable$SavedState.access$502(this.savedState, i);
        updateCenterAndBounds();
    }

    public int getHorizontalOffset() {
        return BadgeDrawable$SavedState.access$500(this.savedState);
    }

    public void setVerticalOffset(int i) {
        BadgeDrawable$SavedState.access$602(this.savedState, i);
        updateCenterAndBounds();
    }

    public int getVerticalOffset() {
        return BadgeDrawable$SavedState.access$600(this.savedState);
    }

    private void setTextAppearanceResource(@StyleRes int i) {
        Context context = (Context) this.contextRef.get();
        if (context != null) {
            setTextAppearance(new TextAppearance(context, i));
        }
    }

    private void setTextAppearance(@Nullable TextAppearance textAppearance) {
        if (this.textDrawableHelper.getTextAppearance() != textAppearance) {
            Context context = (Context) this.contextRef.get();
            if (context != null) {
                this.textDrawableHelper.setTextAppearance(textAppearance, context);
                updateCenterAndBounds();
            }
        }
    }

    private void updateCenterAndBounds() {
        Context context = (Context) this.contextRef.get();
        WeakReference weakReference = this.anchorViewRef;
        ViewGroup viewGroup = null;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null) {
            return;
        }
        if (view != null) {
            Rect rect = new Rect();
            rect.set(this.badgeBounds);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference weakReference2 = this.customBadgeParentRef;
            if (weakReference2 != null) {
                viewGroup = (ViewGroup) weakReference2.get();
            }
            if (viewGroup != null || BadgeUtils.USE_COMPAT_PARENT) {
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) view.getParent();
                }
                viewGroup.offsetDescendantRectToMyCoords(view, rect2);
            }
            calculateCenterAndBounds(context, rect2, view);
            BadgeUtils.updateBadgeBounds(this.badgeBounds, this.badgeCenterX, this.badgeCenterY, this.halfBadgeWidth, this.halfBadgeHeight);
            this.shapeDrawable.setCornerSize(this.cornerRadius);
            if (!rect.equals(this.badgeBounds)) {
                this.shapeDrawable.setBounds(this.badgeBounds);
            }
        }
    }

    private void calculateCenterAndBounds(@NonNull Context context, @NonNull Rect rect, @NonNull View view) {
        int access$400 = BadgeDrawable$SavedState.access$400(this.savedState);
        if (access$400 == BOTTOM_START || access$400 == BOTTOM_END) {
            this.badgeCenterY = (float) (rect.bottom - BadgeDrawable$SavedState.access$600(this.savedState));
        } else {
            this.badgeCenterY = (float) (rect.top + BadgeDrawable$SavedState.access$600(this.savedState));
        }
        if (getNumber() <= 9) {
            this.cornerRadius = !hasNumber() ? this.badgeRadius : this.badgeWithTextRadius;
            float f = this.cornerRadius;
            this.halfBadgeHeight = f;
            this.halfBadgeWidth = f;
        } else {
            this.cornerRadius = this.badgeWithTextRadius;
            this.halfBadgeHeight = this.cornerRadius;
            this.halfBadgeWidth = (this.textDrawableHelper.getTextWidth(getBadgeText()) / 2.0f) + this.badgeWidePadding;
        }
        context = context.getResources().getDimensionPixelSize(hasNumber() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        access$400 = BadgeDrawable$SavedState.access$400(this.savedState);
        if (access$400 == TOP_START || access$400 == BOTTOM_START) {
            if (ViewCompat.getLayoutDirection(view) == null) {
                rect = ((((float) rect.left) - this.halfBadgeWidth) + ((float) context)) + ((float) BadgeDrawable$SavedState.access$500(this.savedState));
            } else {
                rect = ((((float) rect.right) + this.halfBadgeWidth) - ((float) context)) - ((float) BadgeDrawable$SavedState.access$500(this.savedState));
            }
            this.badgeCenterX = rect;
            return;
        }
        if (ViewCompat.getLayoutDirection(view) == null) {
            rect = ((((float) rect.right) + this.halfBadgeWidth) - ((float) context)) - ((float) BadgeDrawable$SavedState.access$500(this.savedState));
        } else {
            rect = ((((float) rect.left) - this.halfBadgeWidth) + ((float) context)) + ((float) BadgeDrawable$SavedState.access$500(this.savedState));
        }
        this.badgeCenterX = rect;
    }

    private void drawText(Canvas canvas) {
        Rect rect = new Rect();
        String badgeText = getBadgeText();
        this.textDrawableHelper.getTextPaint().getTextBounds(badgeText, 0, badgeText.length(), rect);
        canvas.drawText(badgeText, this.badgeCenterX, this.badgeCenterY + ((float) (rect.height() / 2)), this.textDrawableHelper.getTextPaint());
    }

    @NonNull
    private String getBadgeText() {
        if (getNumber() <= this.maxBadgeNumber) {
            return Integer.toString(getNumber());
        }
        Context context = (Context) this.contextRef.get();
        if (context == null) {
            return "";
        }
        return context.getString(R.string.mtrl_exceed_max_badge_number_suffix, new Object[]{Integer.valueOf(this.maxBadgeNumber), "+"});
    }

    private void updateMaxBadgeNumber() {
        double maxCharacterCount = (double) getMaxCharacterCount();
        Double.isNaN(maxCharacterCount);
        this.maxBadgeNumber = ((int) Math.pow(10.0d, maxCharacterCount - 1.0d)) - 1;
    }
}
