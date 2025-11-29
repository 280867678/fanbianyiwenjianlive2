package com.google.android.material.slider;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.widget.SeekBar;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.RangeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R;
import java.util.List;

class Slider$AccessibilityHelper extends ExploreByTouchHelper {
    Rect bounds = new Rect();
    final /* synthetic */ Slider this$0;

    Slider$AccessibilityHelper(Slider slider) {
        this.this$0 = slider;
        super(slider);
    }

    protected int getVirtualViewAt(float f, float f2) {
        for (int i = 0; i < this.this$0.getValues().size(); i++) {
            updateBoundsForVirturalViewId(i);
            if (this.bounds.contains((int) f, (int) f2)) {
                return i;
            }
        }
        return -1;
    }

    protected void getVisibleVirtualViews(List<Integer> list) {
        for (int i = 0; i < this.this$0.getValues().size(); i++) {
            list.add(Integer.valueOf(i));
        }
    }

    protected void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        accessibilityNodeInfoCompat.addAction(AccessibilityActionCompat.ACTION_SET_PROGRESS);
        float floatValue = ((Float) this.this$0.getValues().get(i)).floatValue();
        if (this.this$0.isEnabled()) {
            if (floatValue > Slider.access$500(this.this$0)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
            if (floatValue < Slider.access$600(this.this$0)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
        }
        accessibilityNodeInfoCompat.setRangeInfo(RangeInfoCompat.obtain(1, Slider.access$500(this.this$0), Slider.access$600(this.this$0), floatValue));
        accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
        StringBuilder stringBuilder = new StringBuilder();
        if (this.this$0.getContentDescription() != null) {
            stringBuilder.append(this.this$0.getContentDescription());
            stringBuilder.append(",");
        }
        if (Slider.access$700(this.this$0).size() > 1) {
            Context context = this.this$0.getContext();
            int i2 = R.string.mtrl_slider_range_content_description;
            r4 = new Object[2];
            Slider slider = this.this$0;
            r4[0] = Slider.access$800(slider, slider.getMinimumValue());
            Slider slider2 = this.this$0;
            r4[1] = Slider.access$800(slider2, slider2.getMaximumValue());
            stringBuilder.append(context.getString(i2, r4));
        }
        accessibilityNodeInfoCompat.setContentDescription(stringBuilder.toString());
        updateBoundsForVirturalViewId(i);
        accessibilityNodeInfoCompat.setBoundsInParent(this.bounds);
    }

    private void updateBoundsForVirturalViewId(int i) {
        int access$900 = Slider.access$900(this.this$0);
        Slider slider = this.this$0;
        access$900 += (int) (Slider.access$1000(slider, ((Float) slider.getValues().get(i)).floatValue()) * ((float) Slider.access$1100(this.this$0)));
        i = Slider.access$1200(this.this$0);
        this.bounds.set(access$900 - Slider.access$1300(this.this$0), i - Slider.access$1300(this.this$0), access$900 + Slider.access$1300(this.this$0), i + Slider.access$1300(this.this$0));
    }

    protected boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (!this.this$0.isEnabled()) {
            return false;
        }
        if (i2 == 4096 || i2 == 8192) {
            bundle = Slider.access$1600(this.this$0, 20);
            if (i2 == 8192) {
                bundle = -bundle;
            }
            if (ViewCompat.getLayoutDirection(this.this$0) == 1) {
                bundle = -bundle;
            }
            i2 = MathUtils.clamp(((Float) Slider.access$700(this.this$0).get(i)).floatValue() + bundle, Slider.access$500(this.this$0), Slider.access$600(this.this$0));
            if (Slider.access$1400(this.this$0, i, i2) == null) {
                return false;
            }
            Slider.access$1500(this.this$0);
            this.this$0.postInvalidate();
            if (Slider.access$700(this.this$0).indexOf(Float.valueOf(i2)) != i) {
                sendEventForVirtualView(Slider.access$700(this.this$0).indexOf(Float.valueOf(i2)), 8);
            } else {
                invalidateVirtualView(i);
            }
            return true;
        }
        if (i2 == 16908349 && bundle != null) {
            i2 = AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE;
            if (bundle.containsKey(i2)) {
                if (Slider.access$1400(this.this$0, i, bundle.getFloat(i2)) != 0) {
                    Slider.access$1500(this.this$0);
                    this.this$0.postInvalidate();
                    invalidateVirtualView(i);
                    return true;
                }
            }
        }
        return false;
    }
}
