package com.slzhibo.library.ui.view.widget.drawabletext;

import android.content.Context;
import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatTextView;
import com.slzhibo.library.R;
import java.util.HashMap;

public class DrawableTextView extends AppCompatTextView {
    private static final String TAG = "GradientTextView";
    boolean inflated;
    private SparseArray<LinearGradient> mDrawableStateShader;
    private RectF mRect = new RectF();
    private HashMap<String, ViewState> mShaderHashMap = new HashMap();
    private Runnable refreshRunnable = new Runnable() {
        public void run() {
            if (DrawableTextView.this.textColorDrawable == null) {
                return;
            }
            if ((DrawableTextView.this.textColorDrawable instanceof GradientDrawable) || (DrawableTextView.this.textColorDrawable instanceof StateListDrawable)) {
                DrawableTextView.this.resetColorState();
            }
        }
    };
    private Drawable textColorDrawable;

    private final class ViewState {
        int initWidth;
        Shader shader;

        public Shader getShader(int i) {
            if (i != this.initWidth) {
                return 0;
            }
            return this.shader;
        }

        public ViewState(Shader shader, int i) {
            this.shader = shader;
            this.initWidth = i;
        }
    }

    public DrawableTextView(Context context) {
        super(context);
        setLayoutParams(new LayoutParams(-2, -2));
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.DrawableTextView);
            this.textColorDrawable = context.getDrawable(R.styleable.DrawableTextView_textDrawable);
            context.recycle();
        }
    }

    public void setText(CharSequence charSequence, BufferType bufferType) {
        super.setText(charSequence, bufferType);
        post(this.refreshRunnable);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != 0 && this.inflated == 0 && this.textColorDrawable != 0) {
            resetColorState();
            this.inflated = true;
        }
    }

    public void setTextDrawable(Drawable drawable) {
        this.textColorDrawable = drawable;
        this.mShaderHashMap.clear();
        setTextDrawableInner(drawable);
    }

    private void setTextDrawableInner(Drawable drawable) {
        this.textColorDrawable = drawable;
        drawable = this.textColorDrawable;
        if (drawable instanceof StateListDrawable) {
            drawable.setState(getDrawableState());
            drawable = this.textColorDrawable.getCurrent();
            Shader cachedShader = getCachedShader();
            if (cachedShader != null) {
                setTextColor(-16777216);
                getPaint().setShader(cachedShader);
            } else if (drawable instanceof ColorDrawable) {
                getPaint().setShader(null);
                setTextColor(((ColorDrawable) drawable).getColor());
            } else if (drawable instanceof GradientDrawable) {
                setTextColor(-16777216);
                setGradientColor((GradientDrawable) drawable);
            } else if (drawable instanceof BitmapDrawable) {
                setTextColor(-16777216);
                TextPaint paint = getPaint();
                Shader bitmapDrawable = setBitmapDrawable((BitmapDrawable) drawable);
                paint.setShader(bitmapDrawable);
                this.mShaderHashMap.put(drawable.getClass().getName(), new ViewState(bitmapDrawable, getMeasuredWidth()));
            }
        } else if (drawable instanceof GradientDrawable) {
            setTextColor(-16777216);
            drawable = getCachedShader();
            if (drawable != null) {
                getPaint().setShader(drawable);
                return;
            }
            setGradientColor((GradientDrawable) this.textColorDrawable);
        } else if (drawable instanceof BitmapDrawable) {
            this.mShaderHashMap.put(this.textColorDrawable.getClass().getName(), new ViewState(setBitmapDrawable((BitmapDrawable) drawable), getMeasuredWidth()));
        }
    }

    private Shader getCachedShader() {
        ViewState viewState = (ViewState) this.mShaderHashMap.get(this.textColorDrawable.getClass().getName());
        return (this.textColorDrawable == null || viewState == null) ? null : viewState.getShader(getMeasuredWidth());
    }

    private void resetColorState() {
        setTextDrawableInner(this.textColorDrawable);
    }

    private Shader setBitmapDrawable(BitmapDrawable bitmapDrawable) {
        setTextColor(-16777216);
        TextPaint paint = getPaint();
        bitmapDrawable = bitmapDrawable.getBitmap();
        TileMode tileMode = TileMode.CLAMP;
        Shader bitmapShader = new BitmapShader(bitmapDrawable, tileMode, tileMode);
        paint.setShader(bitmapShader);
        return bitmapShader;
    }

    private void setGradientColor(GradientDrawable gradientDrawable) {
        int[] colors = DrawableCompatHelper.getColors(gradientDrawable);
        boolean z = false;
        if (getMeasuredWidth() == 0) {
            int makeMeasureSpec = MeasureSpec.makeMeasureSpec(0, 0);
            measure(makeMeasureSpec, makeMeasureSpec);
        }
        if (getMeasuredWidth() != 0 && colors != null && colors.length > 0) {
            int[] iArr;
            if (colors.length == 1) {
                iArr = new int[]{colors[0], colors[0]};
            } else {
                iArr = colors;
            }
            TextPaint paint = getPaint();
            float measuredWidth = (float) getMeasuredWidth();
            if (iArr.length == 3) {
                z = true;
            }
            Shader linearGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, DrawableCompatHelper.getPositions(gradientDrawable, z), TileMode.CLAMP);
            paint.setShader(linearGradient);
            this.mShaderHashMap.put(gradientDrawable.getClass().getName(), new ViewState(linearGradient, getMeasuredWidth()));
        }
    }

    public void setPressed(boolean z) {
        boolean isPressed = isPressed();
        super.setPressed(z);
        if (isPressed != z) {
            resetColorState();
        }
    }

    public void setSelected(boolean z) {
        boolean isSelected = isSelected();
        super.setSelected(z);
        if (isSelected != z) {
            resetColorState();
        }
    }
}
