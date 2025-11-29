package com.slzhibo.library.ui.view.widget.pickView.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.CustomListener;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.ISelectTimeCallback;
import java.text.ParseException;
import java.util.Calendar;

public class TimePickerView extends BasePickerView implements OnClickListener {
    private static final String TAG_CANCEL = "cancel";
    private static final String TAG_SUBMIT = "submit";
    private WheelTime wheelTime;

    public TimePickerView(PickerOptions pickerOptions) {
        super(pickerOptions.context);
        this.mPickerOptions = pickerOptions;
        initView(pickerOptions.context);
    }

    private void initView(Context context) {
        setDialogOutSideCancelable();
        initViews();
        initAnim();
        CustomListener customListener = this.mPickerOptions.customListener;
        if (customListener == null) {
            LayoutInflater.from(context).inflate(R.layout.fq_pickerview_time, this.contentContainer);
            TextView textView = (TextView) findViewById(R.id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rv_topbar);
            Button button = (Button) findViewById(R.id.btnSubmit);
            Button button2 = (Button) findViewById(R.id.btnCancel);
            button.setTag(TAG_SUBMIT);
            button2.setTag(TAG_CANCEL);
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.mPickerOptions.textContentConfirm) ? context.getResources().getString(R.string.fq_btn_sure) : this.mPickerOptions.textContentConfirm);
            button2.setText(TextUtils.isEmpty(this.mPickerOptions.textContentCancel) ? context.getResources().getString(R.string.fq_btn_cancel) : this.mPickerOptions.textContentCancel);
            textView.setText(TextUtils.isEmpty(this.mPickerOptions.textContentTitle) != null ? "" : this.mPickerOptions.textContentTitle);
            button.setTextColor(this.mPickerOptions.textColorConfirm);
            button2.setTextColor(this.mPickerOptions.textColorCancel);
            textView.setTextColor(this.mPickerOptions.textColorTitle);
            relativeLayout.setBackgroundColor(this.mPickerOptions.bgColorTitle);
            button.setTextSize((float) this.mPickerOptions.textSizeSubmitCancel);
            button2.setTextSize((float) this.mPickerOptions.textSizeSubmitCancel);
            textView.setTextSize((float) this.mPickerOptions.textSizeTitle);
        } else {
            customListener.customLayout(LayoutInflater.from(context).inflate(this.mPickerOptions.layoutRes, this.contentContainer));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.timepicker);
        linearLayout.setBackgroundColor(this.mPickerOptions.bgColorWheel);
        initWheelTime(linearLayout);
    }

    private void initWheelTime(LinearLayout linearLayout) {
        PickerOptions pickerOptions = this.mPickerOptions;
        this.wheelTime = new WheelTime(linearLayout, pickerOptions.type, pickerOptions.textGravity, pickerOptions.textSizeContent);
        if (this.mPickerOptions.timeSelectChangeListener != null) {
            r0.wheelTime.setSelectChangeCallback(new ISelectTimeCallback() {
                public void onTimeSelectChanged() {
                    try {
                        TimePickerView.this.mPickerOptions.timeSelectChangeListener.onTimeSelectChanged(WheelTime.dateFormat.parse(TimePickerView.this.wheelTime.getTime()));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        r0.wheelTime.setLunarMode(r0.mPickerOptions.isLunarCalendar);
        PickerOptions pickerOptions2 = r0.mPickerOptions;
        int i = pickerOptions2.startYear;
        if (i != 0) {
            int i2 = pickerOptions2.endYear;
            if (i2 != 0 && i <= i2) {
                setRange();
            }
        }
        pickerOptions2 = r0.mPickerOptions;
        Calendar calendar = pickerOptions2.startDate;
        if (calendar == null || pickerOptions2.endDate == null) {
            pickerOptions2 = r0.mPickerOptions;
            calendar = pickerOptions2.startDate;
            if (calendar == null) {
                Calendar calendar2 = pickerOptions2.endDate;
                if (calendar2 == null) {
                    setRangDate();
                } else if (calendar2.get(1) <= 2100) {
                    setRangDate();
                } else {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
            } else if (calendar.get(1) >= 1900) {
                setRangDate();
            } else {
                throw new IllegalArgumentException("The startDate can not as early as 1900");
            }
        } else if (calendar.getTimeInMillis() <= r0.mPickerOptions.endDate.getTimeInMillis()) {
            setRangDate();
        } else {
            throw new IllegalArgumentException("startDate can't be later than endDate");
        }
        setTime();
        WheelTime wheelTime = r0.wheelTime;
        pickerOptions2 = r0.mPickerOptions;
        wheelTime.setLabels(pickerOptions2.label_year, pickerOptions2.label_month, pickerOptions2.label_day, pickerOptions2.label_hours, pickerOptions2.label_minutes, pickerOptions2.label_seconds);
        WheelTime wheelTime2 = r0.wheelTime;
        pickerOptions2 = r0.mPickerOptions;
        wheelTime2.setTextXOffset(pickerOptions2.x_offset_year, pickerOptions2.x_offset_month, pickerOptions2.x_offset_day, pickerOptions2.x_offset_hours, pickerOptions2.x_offset_minutes, pickerOptions2.x_offset_seconds);
        r0.wheelTime.setItemsVisible(r0.mPickerOptions.itemsVisibleCount);
        r0.wheelTime.setAlphaGradient(r0.mPickerOptions.isAlphaGradient);
        setOutSideCancelable(r0.mPickerOptions.cancelable);
        r0.wheelTime.setCyclic(r0.mPickerOptions.cyclic);
        r0.wheelTime.setDividerColor(r0.mPickerOptions.dividerColor);
        r0.wheelTime.setDividerType(r0.mPickerOptions.dividerType);
        r0.wheelTime.setLineSpacingMultiplier(r0.mPickerOptions.lineSpacingMultiplier);
        r0.wheelTime.setTextColorOut(r0.mPickerOptions.textColorOut);
        r0.wheelTime.setTextColorCenter(r0.mPickerOptions.textColorCenter);
        r0.wheelTime.isCenterLabel(r0.mPickerOptions.isCenterLabel);
    }

    public void setDate(Calendar calendar) {
        this.mPickerOptions.date = calendar;
        setTime();
    }

    private void setRange() {
        this.wheelTime.setStartYear(this.mPickerOptions.startYear);
        this.wheelTime.setEndYear(this.mPickerOptions.endYear);
    }

    private void setRangDate() {
        WheelTime wheelTime = this.wheelTime;
        PickerOptions pickerOptions = this.mPickerOptions;
        wheelTime.setRangDate(pickerOptions.startDate, pickerOptions.endDate);
        initDefaultSelectedDate();
    }

    private void initDefaultSelectedDate() {
        PickerOptions pickerOptions = this.mPickerOptions;
        if (pickerOptions.startDate == null || pickerOptions.endDate == null) {
            pickerOptions = this.mPickerOptions;
            Calendar calendar = pickerOptions.startDate;
            if (calendar != null) {
                pickerOptions.date = calendar;
                return;
            }
            calendar = pickerOptions.endDate;
            if (calendar != null) {
                pickerOptions.date = calendar;
                return;
            }
            return;
        }
        Calendar calendar2 = pickerOptions.date;
        if (calendar2 == null || calendar2.getTimeInMillis() < this.mPickerOptions.startDate.getTimeInMillis() || this.mPickerOptions.date.getTimeInMillis() > this.mPickerOptions.endDate.getTimeInMillis()) {
            pickerOptions = this.mPickerOptions;
            pickerOptions.date = pickerOptions.startDate;
        }
    }

    private void setTime() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar instance = Calendar.getInstance();
        Calendar calendar = this.mPickerOptions.date;
        if (calendar == null) {
            instance.setTimeInMillis(System.currentTimeMillis());
            i = instance.get(1);
            i2 = instance.get(2);
            i3 = instance.get(5);
            i4 = instance.get(11);
            i5 = instance.get(12);
            i6 = instance.get(13);
        } else {
            i = calendar.get(1);
            i2 = this.mPickerOptions.date.get(2);
            i3 = this.mPickerOptions.date.get(5);
            i4 = this.mPickerOptions.date.get(11);
            i5 = this.mPickerOptions.date.get(12);
            i6 = this.mPickerOptions.date.get(13);
        }
        int i7 = i;
        int i8 = i5;
        int i9 = i4;
        int i10 = i3;
        int i11 = i2;
        this.wheelTime.setPicker(i7, i11, i10, i9, i8, i6);
    }

    public void onClick(View view) {
        String str = (String) view.getTag();
        if (str.equals(TAG_SUBMIT)) {
            returnData();
        } else if (str.equals(TAG_CANCEL)) {
            OnClickListener onClickListener = this.mPickerOptions.cancelListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        dismiss();
    }

    public void returnData() {
        if (this.mPickerOptions.timeSelectListener != null) {
            try {
                this.mPickerOptions.timeSelectListener.onTimeSelect(WheelTime.dateFormat.parse(this.wheelTime.getTime()), this.clickView);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    public void setTitleText(String str) {
        TextView textView = (TextView) findViewById(R.id.tvTitle);
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setLunarCalendar(boolean z) {
        BasePickerView basePickerView = this;
        try {
            Calendar instance = Calendar.getInstance();
            instance.setTime(WheelTime.dateFormat.parse(basePickerView.wheelTime.getTime()));
            int i = instance.get(1);
            int i2 = instance.get(2);
            int i3 = instance.get(5);
            int i4 = instance.get(11);
            int i5 = instance.get(12);
            int i6 = instance.get(13);
            basePickerView.wheelTime.setLunarMode(z);
            basePickerView.wheelTime.setLabels(basePickerView.mPickerOptions.label_year, basePickerView.mPickerOptions.label_month, basePickerView.mPickerOptions.label_day, basePickerView.mPickerOptions.label_hours, basePickerView.mPickerOptions.label_minutes, basePickerView.mPickerOptions.label_seconds);
            basePickerView.wheelTime.setPicker(i, i2, i3, i4, i5, i6);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public boolean isLunarCalendar() {
        return this.wheelTime.isLunarMode();
    }

    public boolean isDialog() {
        return this.mPickerOptions.isDialog;
    }
}
