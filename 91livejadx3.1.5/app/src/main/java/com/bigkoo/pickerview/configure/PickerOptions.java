package com.bigkoo.pickerview.configure;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import com.bigkoo.pickerview.R$layout;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.listener.OnOptionsSelectChangeListener;
import com.bigkoo.pickerview.listener.OnOptionsSelectListener;
import com.contrarywind.view.WheelView;

/* loaded from: classes2.dex */
public class PickerOptions {
    public View.OnClickListener cancelListener;
    public Context context;
    public CustomListener customListener;
    public ViewGroup decorView;
    public boolean isDialog;
    public String label1;
    public String label2;
    public String label3;
    public int layoutRes;
    public int option1;
    public int option2;
    public int option3;
    public OnOptionsSelectChangeListener optionsSelectChangeListener;
    public OnOptionsSelectListener optionsSelectListener;
    public String textContentCancel;
    public String textContentConfirm;
    public String textContentTitle;
    public int x_offset_one;
    public int x_offset_three;
    public int x_offset_two;
    public boolean cyclic1 = false;
    public boolean cyclic2 = false;
    public boolean cyclic3 = false;
    public boolean isRestoreItem = false;
    public int textColorConfirm = -16417281;
    public int textColorCancel = -16417281;
    public int textColorTitle = -16777216;
    public int bgColorWheel = -1;
    public int bgColorTitle = -657931;
    public int textSizeSubmitCancel = 17;
    public int textSizeTitle = 18;
    public int textSizeContent = 18;
    public int textColorOut = -5723992;
    public int textColorCenter = -14013910;
    public int dividerColor = -2763307;
    public int outSideColor = -1;
    public float lineSpacingMultiplier = 1.6f;
    public boolean cancelable = true;
    public boolean isCenterLabel = false;
    public Typeface font = Typeface.MONOSPACE;
    public WheelView.DividerType dividerType = WheelView.DividerType.FILL;

    public PickerOptions(int i) {
        if (i == 1) {
            this.layoutRes = R$layout.pickerview_options;
        } else {
            this.layoutRes = R$layout.pickerview_time;
        }
    }
}
