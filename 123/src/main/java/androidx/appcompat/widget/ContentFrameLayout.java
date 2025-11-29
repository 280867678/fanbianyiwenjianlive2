package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.view.ViewCompat;

@RestrictTo({Scope.LIBRARY})
public class ContentFrameLayout extends FrameLayout {
    private OnAttachListener mAttachListener;
    private final Rect mDecorPadding;
    private TypedValue mFixedHeightMajor;
    private TypedValue mFixedHeightMinor;
    private TypedValue mFixedWidthMajor;
    private TypedValue mFixedWidthMinor;
    private TypedValue mMinWidthMajor;
    private TypedValue mMinWidthMinor;

    public interface OnAttachListener {
        void onAttachedFromWindow();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDecorPadding = new Rect();
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public void dispatchFitSystemWindows(Rect rect) {
        fitSystemWindows(rect);
    }

    public void setAttachListener(OnAttachListener onAttachListener) {
        this.mAttachListener = onAttachListener;
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public void setDecorPadding(int i, int i2, int i3, int i4) {
        this.mDecorPadding.set(i, i2, i3, i4);
        if (ViewCompat.isLaidOut(this) != 0) {
            requestLayout();
        }
    }

    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        Rect rect;
        TypedValue typedValue;
        float dimension;
        int i5;
        int i6;
        Rect rect2;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        Object obj = 1;
        Object obj2 = displayMetrics.widthPixels < displayMetrics.heightPixels ? 1 : null;
        int mode = MeasureSpec.getMode(i);
        int mode2 = MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            TypedValue typedValue2 = obj2 != null ? this.mFixedWidthMinor : this.mFixedWidthMajor;
            if (typedValue2 != null) {
                i3 = typedValue2.type;
                if (i3 != 0) {
                    float dimension2;
                    if (i3 == 5) {
                        dimension2 = typedValue2.getDimension(displayMetrics);
                    } else if (i3 == 6) {
                        i3 = displayMetrics.widthPixels;
                        dimension2 = typedValue2.getFraction((float) i3, (float) i3);
                    } else {
                        i4 = 0;
                        if (i4 > 0) {
                            rect = this.mDecorPadding;
                            i4 = MeasureSpec.makeMeasureSpec(Math.min(i4 - (rect.left + rect.right), MeasureSpec.getSize(i)), 1073741824);
                            i = 1;
                            if (mode2 == Integer.MIN_VALUE) {
                                typedValue = obj2 != null ? this.mFixedHeightMajor : this.mFixedHeightMinor;
                                if (typedValue != null) {
                                    i3 = typedValue.type;
                                    if (i3 != 0) {
                                        if (i3 != 5) {
                                            dimension = typedValue.getDimension(displayMetrics);
                                        } else if (i3 == 6) {
                                            i3 = displayMetrics.heightPixels;
                                            dimension = typedValue.getFraction((float) i3, (float) i3);
                                        } else {
                                            mode2 = 0;
                                            if (mode2 > 0) {
                                                rect = this.mDecorPadding;
                                                i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                                            }
                                        }
                                        mode2 = (int) dimension;
                                        if (mode2 > 0) {
                                            rect = this.mDecorPadding;
                                            i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                                        }
                                    }
                                }
                            }
                            super.onMeasure(i4, i2);
                            mode2 = getMeasuredWidth();
                            i4 = MeasureSpec.makeMeasureSpec(mode2, 1073741824);
                            if (i == 0 && mode == Integer.MIN_VALUE) {
                                i = obj2 != null ? this.mMinWidthMinor : this.mMinWidthMajor;
                                if (i != 0) {
                                    i5 = i.type;
                                    if (i5 != 0) {
                                        if (i5 != 5) {
                                            i = i.getDimension(displayMetrics);
                                        } else if (i5 == 6) {
                                            i6 = displayMetrics.widthPixels;
                                            i = i.getFraction((float) i6, (float) i6);
                                        } else {
                                            i = 0;
                                            if (i > 0) {
                                                rect2 = this.mDecorPadding;
                                                i -= rect2.left + rect2.right;
                                            }
                                            if (mode2 < i) {
                                                i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                                                if (obj != null) {
                                                    super.onMeasure(i4, i2);
                                                }
                                            }
                                        }
                                        i = (int) i;
                                        if (i > 0) {
                                            rect2 = this.mDecorPadding;
                                            i -= rect2.left + rect2.right;
                                        }
                                        if (mode2 < i) {
                                            i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                                            if (obj != null) {
                                                super.onMeasure(i4, i2);
                                            }
                                        }
                                    }
                                }
                            }
                            obj = null;
                            if (obj != null) {
                                super.onMeasure(i4, i2);
                            }
                        }
                    }
                    i4 = (int) dimension2;
                    if (i4 > 0) {
                        rect = this.mDecorPadding;
                        i4 = MeasureSpec.makeMeasureSpec(Math.min(i4 - (rect.left + rect.right), MeasureSpec.getSize(i)), 1073741824);
                        i = 1;
                        if (mode2 == Integer.MIN_VALUE) {
                            if (obj2 != null) {
                            }
                            if (typedValue != null) {
                                i3 = typedValue.type;
                                if (i3 != 0) {
                                    if (i3 != 5) {
                                        dimension = typedValue.getDimension(displayMetrics);
                                    } else if (i3 == 6) {
                                        mode2 = 0;
                                        if (mode2 > 0) {
                                            rect = this.mDecorPadding;
                                            i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                                        }
                                    } else {
                                        i3 = displayMetrics.heightPixels;
                                        dimension = typedValue.getFraction((float) i3, (float) i3);
                                    }
                                    mode2 = (int) dimension;
                                    if (mode2 > 0) {
                                        rect = this.mDecorPadding;
                                        i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                                    }
                                }
                            }
                        }
                        super.onMeasure(i4, i2);
                        mode2 = getMeasuredWidth();
                        i4 = MeasureSpec.makeMeasureSpec(mode2, 1073741824);
                        if (obj2 != null) {
                        }
                        if (i != 0) {
                            i5 = i.type;
                            if (i5 != 0) {
                                if (i5 != 5) {
                                    i = i.getDimension(displayMetrics);
                                } else if (i5 == 6) {
                                    i = 0;
                                    if (i > 0) {
                                        rect2 = this.mDecorPadding;
                                        i -= rect2.left + rect2.right;
                                    }
                                    if (mode2 < i) {
                                        i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                                        if (obj != null) {
                                            super.onMeasure(i4, i2);
                                        }
                                    }
                                } else {
                                    i6 = displayMetrics.widthPixels;
                                    i = i.getFraction((float) i6, (float) i6);
                                }
                                i = (int) i;
                                if (i > 0) {
                                    rect2 = this.mDecorPadding;
                                    i -= rect2.left + rect2.right;
                                }
                                if (mode2 < i) {
                                    i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                                    if (obj != null) {
                                        super.onMeasure(i4, i2);
                                    }
                                }
                            }
                        }
                        obj = null;
                        if (obj != null) {
                            super.onMeasure(i4, i2);
                        }
                    }
                }
            }
        }
        i4 = i;
        i = 0;
        if (mode2 == Integer.MIN_VALUE) {
            if (obj2 != null) {
            }
            if (typedValue != null) {
                i3 = typedValue.type;
                if (i3 != 0) {
                    if (i3 != 5) {
                        dimension = typedValue.getDimension(displayMetrics);
                    } else if (i3 == 6) {
                        i3 = displayMetrics.heightPixels;
                        dimension = typedValue.getFraction((float) i3, (float) i3);
                    } else {
                        mode2 = 0;
                        if (mode2 > 0) {
                            rect = this.mDecorPadding;
                            i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                        }
                    }
                    mode2 = (int) dimension;
                    if (mode2 > 0) {
                        rect = this.mDecorPadding;
                        i2 = MeasureSpec.makeMeasureSpec(Math.min(mode2 - (rect.top + rect.bottom), MeasureSpec.getSize(i2)), 1073741824);
                    }
                }
            }
        }
        super.onMeasure(i4, i2);
        mode2 = getMeasuredWidth();
        i4 = MeasureSpec.makeMeasureSpec(mode2, 1073741824);
        if (obj2 != null) {
        }
        if (i != 0) {
            i5 = i.type;
            if (i5 != 0) {
                if (i5 != 5) {
                    i = i.getDimension(displayMetrics);
                } else if (i5 == 6) {
                    i6 = displayMetrics.widthPixels;
                    i = i.getFraction((float) i6, (float) i6);
                } else {
                    i = 0;
                    if (i > 0) {
                        rect2 = this.mDecorPadding;
                        i -= rect2.left + rect2.right;
                    }
                    if (mode2 < i) {
                        i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                        if (obj != null) {
                            super.onMeasure(i4, i2);
                        }
                    }
                }
                i = (int) i;
                if (i > 0) {
                    rect2 = this.mDecorPadding;
                    i -= rect2.left + rect2.right;
                }
                if (mode2 < i) {
                    i4 = MeasureSpec.makeMeasureSpec(i, 1073741824);
                    if (obj != null) {
                        super.onMeasure(i4, i2);
                    }
                }
            }
        }
        obj = null;
        if (obj != null) {
            super.onMeasure(i4, i2);
        }
    }

    public TypedValue getMinWidthMajor() {
        if (this.mMinWidthMajor == null) {
            this.mMinWidthMajor = new TypedValue();
        }
        return this.mMinWidthMajor;
    }

    public TypedValue getMinWidthMinor() {
        if (this.mMinWidthMinor == null) {
            this.mMinWidthMinor = new TypedValue();
        }
        return this.mMinWidthMinor;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.mFixedWidthMajor == null) {
            this.mFixedWidthMajor = new TypedValue();
        }
        return this.mFixedWidthMajor;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.mFixedWidthMinor == null) {
            this.mFixedWidthMinor = new TypedValue();
        }
        return this.mFixedWidthMinor;
    }

    public TypedValue getFixedHeightMajor() {
        if (this.mFixedHeightMajor == null) {
            this.mFixedHeightMajor = new TypedValue();
        }
        return this.mFixedHeightMajor;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.mFixedHeightMinor == null) {
            this.mFixedHeightMinor = new TypedValue();
        }
        return this.mFixedHeightMinor;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        OnAttachListener onAttachListener = this.mAttachListener;
        if (onAttachListener != null) {
            onAttachListener.onAttachedFromWindow();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OnAttachListener onAttachListener = this.mAttachListener;
        if (onAttachListener != null) {
            onAttachListener.onDetachedFromWindow();
        }
    }
}
