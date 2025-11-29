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

public class PickerOptions {
    public int bgColorTitle = -657931;
    public int bgColorWheel = -1;
    public View.OnClickListener cancelListener;
    public boolean cancelable = true;
    public Context context;
    public CustomListener customListener;
    public boolean cyclic1 = false;
    public boolean cyclic2 = false;
    public boolean cyclic3 = false;
    public ViewGroup decorView;
    public int dividerColor = -2763307;
    public WheelView.DividerType dividerType = WheelView.DividerType.FILL;
    public Typeface font = Typeface.MONOSPACE;
    public boolean isCenterLabel = false;
    public boolean isDialog;
    public boolean isRestoreItem = false;
    public String label1;
    public String label2;
    public String label3;
    public int layoutRes;
    public float lineSpacingMultiplier = 1.6f;
    public int option1;
    public int option2;
    public int option3;
    public OnOptionsSelectChangeListener optionsSelectChangeListener;
    public OnOptionsSelectListener optionsSelectListener;
    public int outSideColor = -1;
    public int textColorCancel = -16417281;
    public int textColorCenter = -14013910;
    public int textColorConfirm = -16417281;
    public int textColorOut = -5723992;
    public int textColorTitle = -16777216;
    public String textContentCancel;
    public String textContentConfirm;
    public String textContentTitle;
    public int textSizeContent = 18;
    public int textSizeSubmitCancel = 17;
    public int textSizeTitle = 18;
    public int x_offset_one;
    public int x_offset_three;
    public int x_offset_two;

    public PickerOptions(int i) {
        if (i == 1) {
            this.layoutRes = R$layout.pickerview_options;
        } else {
            this.layoutRes = R$layout.pickerview_time;
        }
    }
}
