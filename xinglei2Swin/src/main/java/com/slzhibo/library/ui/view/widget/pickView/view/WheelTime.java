package com.slzhibo.library.ui.view.widget.pickView.view;

import android.view.View;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pickView.adapter.ArrayWheelAdapter;
import com.slzhibo.library.ui.view.widget.pickView.adapter.NumericWheelAdapter;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.ISelectTimeCallback;
import com.slzhibo.library.ui.view.widget.pickView.listener.OnItemSelectedListener;
import com.slzhibo.library.ui.view.widget.pickView.utils.ChinaDate;
import com.slzhibo.library.ui.view.widget.pickView.utils.LunarCalendar;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView.DividerType;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;

public class WheelTime {
    private static final int DEFAULT_END_DAY = 31;
    private static final int DEFAULT_END_MONTH = 12;
    private static final int DEFAULT_END_YEAR = 2100;
    private static final int DEFAULT_START_DAY = 1;
    private static final int DEFAULT_START_MONTH = 1;
    private static final int DEFAULT_START_YEAR = 1900;
    public static DateFormat dateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
    private int currentYear;
    private int endDay = 31;
    private int endMonth = 12;
    private int endYear = DEFAULT_END_YEAR;
    private int gravity;
    private boolean isLunarCalendar = false;
    private ISelectTimeCallback mSelectChangeCallback;
    private int startDay = 1;
    private int startMonth = 1;
    private int startYear = 1900;
    private int textSize;
    private boolean[] type;
    private View view;
    private WheelView wv_day;
    private WheelView wv_hours;
    private WheelView wv_minutes;
    private WheelView wv_month;
    private WheelView wv_seconds;
    private WheelView wv_year;

    public WheelTime(View view, boolean[] zArr, int i, int i2) {
        this.view = view;
        this.type = zArr;
        this.gravity = i;
        this.textSize = i2;
    }

    public void setLunarMode(boolean z) {
        this.isLunarCalendar = z;
    }

    public boolean isLunarMode() {
        return this.isLunarCalendar;
    }

    public void setPicker(int i, int i2, int i3) {
        setPicker(i, i2, i3, 0, 0, 0);
    }

    public void setPicker(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.isLunarCalendar) {
            i = LunarCalendar.solarToLunar(i, i2 + 1, i3);
            setLunar(i[0], i[1] - 1, i[2], i[3] == 1, i4, i5, i6);
            return;
        }
        setSolar(i, i2, i3, i4, i5, i6);
    }

    private void setLunar(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        this.wv_year = (WheelView) this.view.findViewById(R.id.year);
        this.wv_year.setAdapter(new ArrayWheelAdapter(ChinaDate.getYears(this.startYear, this.endYear)));
        String str = "";
        this.wv_year.setLabel(str);
        this.wv_year.setCurrentItem(i - this.startYear);
        this.wv_year.setGravity(this.gravity);
        this.wv_month = (WheelView) this.view.findViewById(R.id.month);
        this.wv_month.setAdapter(new ArrayWheelAdapter(ChinaDate.getMonths(i)));
        this.wv_month.setLabel(str);
        i6 = ChinaDate.leapMonth(i);
        if (i6 == 0 || (i2 <= i6 - 1 && !z)) {
            this.wv_month.setCurrentItem(i2);
        } else {
            this.wv_month.setCurrentItem(i2 + 1);
        }
        this.wv_month.setGravity(this.gravity);
        this.wv_day = (WheelView) this.view.findViewById(R.id.day);
        if (ChinaDate.leapMonth(i)) {
            this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(i))));
        } else {
            this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(i, i2))));
        }
        this.wv_day.setLabel(str);
        this.wv_day.setCurrentItem(i3 - 1);
        this.wv_day.setGravity(this.gravity);
        this.wv_hours = (WheelView) this.view.findViewById(R.id.hour);
        this.wv_hours.setAdapter(new NumericWheelAdapter(0, 23));
        this.wv_hours.setCurrentItem(i4);
        this.wv_hours.setGravity(this.gravity);
        this.wv_minutes = (WheelView) this.view.findViewById(R.id.min);
        this.wv_minutes.setAdapter(new NumericWheelAdapter(0, 59));
        this.wv_minutes.setCurrentItem(i5);
        this.wv_minutes.setGravity(this.gravity);
        this.wv_seconds = (WheelView) this.view.findViewById(R.id.second);
        this.wv_seconds.setAdapter(new NumericWheelAdapter(0, 59));
        this.wv_seconds.setCurrentItem(i5);
        this.wv_seconds.setGravity(this.gravity);
        this.wv_year.setOnItemSelectedListener(new OnItemSelectedListener() {
            public void onItemSelected(int i) {
                i += WheelTime.this.startYear;
                WheelTime.this.wv_month.setAdapter(new ArrayWheelAdapter(ChinaDate.getMonths(i)));
                if (ChinaDate.leapMonth(i) == 0 || WheelTime.this.wv_month.getCurrentItem() <= ChinaDate.leapMonth(i) - 1) {
                    WheelTime.this.wv_month.setCurrentItem(WheelTime.this.wv_month.getCurrentItem());
                } else {
                    WheelTime.this.wv_month.setCurrentItem(WheelTime.this.wv_month.getCurrentItem() + 1);
                }
                int currentItem = WheelTime.this.wv_day.getCurrentItem();
                if (ChinaDate.leapMonth(i) == 0 || WheelTime.this.wv_month.getCurrentItem() <= ChinaDate.leapMonth(i) - 1) {
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(i, WheelTime.this.wv_month.getCurrentItem() + 1))));
                    i = ChinaDate.monthDays(i, WheelTime.this.wv_month.getCurrentItem() + 1);
                } else if (WheelTime.this.wv_month.getCurrentItem() == ChinaDate.leapMonth(i) + 1) {
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(i))));
                    i = ChinaDate.leapDays(i);
                } else {
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(i, WheelTime.this.wv_month.getCurrentItem()))));
                    i = ChinaDate.monthDays(i, WheelTime.this.wv_month.getCurrentItem());
                }
                i--;
                if (currentItem > i) {
                    WheelTime.this.wv_day.setCurrentItem(i);
                }
                if (WheelTime.this.mSelectChangeCallback != 0) {
                    WheelTime.this.mSelectChangeCallback.onTimeSelectChanged();
                }
            }
        });
        this.wv_month.setOnItemSelectedListener(new OnItemSelectedListener() {
            public void onItemSelected(int i) {
                int currentItem = WheelTime.this.wv_year.getCurrentItem() + WheelTime.this.startYear;
                int currentItem2 = WheelTime.this.wv_day.getCurrentItem();
                if (ChinaDate.leapMonth(currentItem) == 0 || i <= ChinaDate.leapMonth(currentItem) - 1) {
                    i++;
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(currentItem, i))));
                    i = ChinaDate.monthDays(currentItem, i);
                } else if (WheelTime.this.wv_month.getCurrentItem() == ChinaDate.leapMonth(currentItem) + 1) {
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(currentItem))));
                    i = ChinaDate.leapDays(currentItem);
                } else {
                    WheelTime.this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(currentItem, i))));
                    i = ChinaDate.monthDays(currentItem, i);
                }
                i--;
                if (currentItem2 > i) {
                    WheelTime.this.wv_day.setCurrentItem(i);
                }
                if (WheelTime.this.mSelectChangeCallback != 0) {
                    WheelTime.this.mSelectChangeCallback.onTimeSelectChanged();
                }
            }
        });
        setChangedListener(this.wv_day);
        setChangedListener(this.wv_hours);
        setChangedListener(this.wv_minutes);
        setChangedListener(this.wv_seconds);
        i = this.type;
        if (i.length == 6) {
            i3 = 8;
            this.wv_year.setVisibility(i[0] != 0 ? 0 : 8);
            this.wv_month.setVisibility(this.type[1] != 0 ? 0 : 8);
            this.wv_day.setVisibility(this.type[2] != 0 ? 0 : 8);
            this.wv_hours.setVisibility(this.type[3] != 0 ? 0 : 8);
            this.wv_minutes.setVisibility(this.type[4] != 0 ? 0 : 8);
            i = this.wv_seconds;
            if (this.type[5] != 0) {
                i3 = 0;
            }
            i.setVisibility(i3);
            setContentTextSize();
            return;
        }
        throw new RuntimeException("type[] length is not 6");
    }

    private void setSolar(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i;
        int i8 = i2;
        String[] strArr = new String[]{"4", "6", SessionUser.AUTH_COMMENT, SessionUser.AUTH_AVATAR};
        final List asList = Arrays.asList(new String[]{"1", "3", "5", "7", "8", "10", SessionUser.AUTH_FICTION});
        final List asList2 = Arrays.asList(strArr);
        this.currentYear = i7;
        this.wv_year = (WheelView) this.view.findViewById(R.id.year);
        this.wv_year.setAdapter(new NumericWheelAdapter(this.startYear, this.endYear));
        this.wv_year.setCurrentItem(i7 - this.startYear);
        this.wv_year.setGravity(this.gravity);
        this.wv_month = (WheelView) this.view.findViewById(R.id.month);
        int i9 = this.startYear;
        int i10 = this.endYear;
        if (i9 == i10) {
            r0.wv_month.setAdapter(new NumericWheelAdapter(r0.startMonth, r0.endMonth));
            r0.wv_month.setCurrentItem((i8 + 1) - r0.startMonth);
        } else if (i7 == i9) {
            r0.wv_month.setAdapter(new NumericWheelAdapter(r0.startMonth, 12));
            r0.wv_month.setCurrentItem((i8 + 1) - r0.startMonth);
        } else if (i7 == i10) {
            r0.wv_month.setAdapter(new NumericWheelAdapter(1, r0.endMonth));
            r0.wv_month.setCurrentItem(i8);
        } else {
            r0.wv_month.setAdapter(new NumericWheelAdapter(1, 12));
            r0.wv_month.setCurrentItem(i8);
        }
        r0.wv_month.setGravity(r0.gravity);
        r0.wv_day = (WheelView) r0.view.findViewById(R.id.day);
        Object obj = ((i7 % 4 != 0 || i7 % 100 == 0) && i7 % 400 != 0) ? null : 1;
        int i11 = 29;
        if (r0.startYear == r0.endYear && r0.startMonth == r0.endMonth) {
            i7 = i8 + 1;
            if (asList.contains(String.valueOf(i7))) {
                if (r0.endDay > 31) {
                    r0.endDay = 31;
                }
                r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, r0.endDay));
            } else if (asList2.contains(String.valueOf(i7))) {
                if (r0.endDay > 30) {
                    r0.endDay = 30;
                }
                r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, r0.endDay));
            } else if (obj != null) {
                if (r0.endDay > 29) {
                    r0.endDay = 29;
                }
                r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, r0.endDay));
            } else {
                if (r0.endDay > 28) {
                    r0.endDay = 28;
                }
                r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, r0.endDay));
            }
            r0.wv_day.setCurrentItem(i3 - r0.startDay);
        } else {
            int i12;
            WheelView wheelView;
            if (i7 == r0.startYear) {
                i12 = i8 + 1;
                if (i12 == r0.startMonth) {
                    if (asList.contains(String.valueOf(i12))) {
                        r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, 31));
                    } else if (asList2.contains(String.valueOf(i12))) {
                        r0.wv_day.setAdapter(new NumericWheelAdapter(r0.startDay, 30));
                    } else {
                        wheelView = r0.wv_day;
                        i12 = r0.startDay;
                        if (obj == null) {
                            i11 = 28;
                        }
                        wheelView.setAdapter(new NumericWheelAdapter(i12, i11));
                    }
                    r0.wv_day.setCurrentItem(i3 - r0.startDay);
                }
            }
            if (i7 == r0.endYear) {
                i7 = i8 + 1;
                if (i7 == r0.endMonth) {
                    if (asList.contains(String.valueOf(i7))) {
                        if (r0.endDay > 31) {
                            r0.endDay = 31;
                        }
                        r0.wv_day.setAdapter(new NumericWheelAdapter(1, r0.endDay));
                    } else if (asList2.contains(String.valueOf(i7))) {
                        if (r0.endDay > 30) {
                            r0.endDay = 30;
                        }
                        r0.wv_day.setAdapter(new NumericWheelAdapter(1, r0.endDay));
                    } else if (obj != null) {
                        if (r0.endDay > 29) {
                            r0.endDay = 29;
                        }
                        r0.wv_day.setAdapter(new NumericWheelAdapter(1, r0.endDay));
                    } else {
                        if (r0.endDay > 28) {
                            r0.endDay = 28;
                        }
                        r0.wv_day.setAdapter(new NumericWheelAdapter(1, r0.endDay));
                    }
                    r0.wv_day.setCurrentItem(i3 - 1);
                }
            }
            i7 = i8 + 1;
            if (asList.contains(String.valueOf(i7))) {
                r0.wv_day.setAdapter(new NumericWheelAdapter(1, 31));
            } else if (asList2.contains(String.valueOf(i7))) {
                r0.wv_day.setAdapter(new NumericWheelAdapter(1, 30));
            } else {
                wheelView = r0.wv_day;
                i12 = r0.startDay;
                if (obj == null) {
                    i11 = 28;
                }
                wheelView.setAdapter(new NumericWheelAdapter(i12, i11));
            }
            r0.wv_day.setCurrentItem(i3 - 1);
        }
        r0.wv_day.setGravity(r0.gravity);
        r0.wv_hours = (WheelView) r0.view.findViewById(R.id.hour);
        r0.wv_hours.setAdapter(new NumericWheelAdapter(0, 23));
        r0.wv_hours.setCurrentItem(i4);
        r0.wv_hours.setGravity(r0.gravity);
        r0.wv_minutes = (WheelView) r0.view.findViewById(R.id.min);
        r0.wv_minutes.setAdapter(new NumericWheelAdapter(0, 59));
        r0.wv_minutes.setCurrentItem(i5);
        r0.wv_minutes.setGravity(r0.gravity);
        r0.wv_seconds = (WheelView) r0.view.findViewById(R.id.second);
        r0.wv_seconds.setAdapter(new NumericWheelAdapter(0, 59));
        r0.wv_seconds.setCurrentItem(i6);
        r0.wv_seconds.setGravity(r0.gravity);
        r0.wv_year.setOnItemSelectedListener(new OnItemSelectedListener() {
            public void onItemSelected(int i) {
                int access$000 = i + WheelTime.this.startYear;
                WheelTime.this.currentYear = access$000;
                i = WheelTime.this.wv_month.getCurrentItem();
                int access$700;
                WheelTime wheelTime;
                if (WheelTime.this.startYear == WheelTime.this.endYear) {
                    WheelTime.this.wv_month.setAdapter(new NumericWheelAdapter(WheelTime.this.startMonth, WheelTime.this.endMonth));
                    if (i > WheelTime.this.wv_month.getAdapter().getItemsCount() - 1) {
                        i = WheelTime.this.wv_month.getAdapter().getItemsCount() - 1;
                        WheelTime.this.wv_month.setCurrentItem(i);
                    }
                    access$700 = i + WheelTime.this.startMonth;
                    if (WheelTime.this.startMonth == WheelTime.this.endMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(access$000, access$700, wheelTime.startDay, WheelTime.this.endDay, asList, asList2);
                    } else if (access$700 == WheelTime.this.startMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(access$000, access$700, wheelTime.startDay, 31, asList, asList2);
                    } else if (access$700 == WheelTime.this.endMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(access$000, access$700, 1, wheelTime.endDay, asList, asList2);
                    } else {
                        WheelTime.this.setReDay(access$000, access$700, 1, 31, asList, asList2);
                    }
                } else if (access$000 == WheelTime.this.startYear) {
                    WheelTime.this.wv_month.setAdapter(new NumericWheelAdapter(WheelTime.this.startMonth, 12));
                    if (i > WheelTime.this.wv_month.getAdapter().getItemsCount() - 1) {
                        i = WheelTime.this.wv_month.getAdapter().getItemsCount() - 1;
                        WheelTime.this.wv_month.setCurrentItem(i);
                    }
                    access$700 = i + WheelTime.this.startMonth;
                    if (access$700 == WheelTime.this.startMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(access$000, access$700, wheelTime.startDay, 31, asList, asList2);
                    } else {
                        WheelTime.this.setReDay(access$000, access$700, 1, 31, asList, asList2);
                    }
                } else if (access$000 == WheelTime.this.endYear) {
                    WheelTime.this.wv_month.setAdapter(new NumericWheelAdapter(1, WheelTime.this.endMonth));
                    if (i > WheelTime.this.wv_month.getAdapter().getItemsCount() - 1) {
                        i = WheelTime.this.wv_month.getAdapter().getItemsCount() - 1;
                        WheelTime.this.wv_month.setCurrentItem(i);
                    }
                    access$700 = 1 + i;
                    if (access$700 == WheelTime.this.endMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(access$000, access$700, 1, wheelTime.endDay, asList, asList2);
                    } else {
                        WheelTime.this.setReDay(access$000, access$700, 1, 31, asList, asList2);
                    }
                } else {
                    WheelTime.this.wv_month.setAdapter(new NumericWheelAdapter(1, 12));
                    wheelTime = WheelTime.this;
                    wheelTime.setReDay(access$000, 1 + wheelTime.wv_month.getCurrentItem(), 1, 31, asList, asList2);
                }
                if (WheelTime.this.mSelectChangeCallback != 0) {
                    WheelTime.this.mSelectChangeCallback.onTimeSelectChanged();
                }
            }
        });
        r0.wv_month.setOnItemSelectedListener(new OnItemSelectedListener() {
            public void onItemSelected(int i) {
                int i2 = i + 1;
                int access$700;
                WheelTime wheelTime;
                if (WheelTime.this.startYear == WheelTime.this.endYear) {
                    access$700 = (i2 + WheelTime.this.startMonth) - 1;
                    if (WheelTime.this.startMonth == WheelTime.this.endMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, WheelTime.this.startDay, WheelTime.this.endDay, asList, asList2);
                    } else if (WheelTime.this.startMonth == access$700) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, WheelTime.this.startDay, 31, asList, asList2);
                    } else if (WheelTime.this.endMonth == access$700) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, 1, WheelTime.this.endDay, asList, asList2);
                    } else {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, 1, 31, asList, asList2);
                    }
                } else if (WheelTime.this.currentYear == WheelTime.this.startYear) {
                    access$700 = (i2 + WheelTime.this.startMonth) - 1;
                    if (access$700 == WheelTime.this.startMonth) {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, WheelTime.this.startDay, 31, asList, asList2);
                    } else {
                        wheelTime = WheelTime.this;
                        wheelTime.setReDay(wheelTime.currentYear, access$700, 1, 31, asList, asList2);
                    }
                } else if (WheelTime.this.currentYear != WheelTime.this.endYear) {
                    WheelTime wheelTime2 = WheelTime.this;
                    wheelTime2.setReDay(wheelTime2.currentYear, i2, 1, 31, asList, asList2);
                } else if (i2 == WheelTime.this.endMonth) {
                    wheelTime = WheelTime.this;
                    wheelTime.setReDay(wheelTime.currentYear, WheelTime.this.wv_month.getCurrentItem() + 1, 1, WheelTime.this.endDay, asList, asList2);
                } else {
                    WheelTime wheelTime3 = WheelTime.this;
                    wheelTime3.setReDay(wheelTime3.currentYear, WheelTime.this.wv_month.getCurrentItem() + 1, 1, 31, asList, asList2);
                }
                if (WheelTime.this.mSelectChangeCallback != null) {
                    WheelTime.this.mSelectChangeCallback.onTimeSelectChanged();
                }
            }
        });
        setChangedListener(r0.wv_day);
        setChangedListener(r0.wv_hours);
        setChangedListener(r0.wv_minutes);
        setChangedListener(r0.wv_seconds);
        boolean[] zArr = r0.type;
        if (zArr.length == 6) {
            int i13 = 8;
            r0.wv_year.setVisibility(zArr[0] ? 0 : 8);
            r0.wv_month.setVisibility(r0.type[1] ? 0 : 8);
            r0.wv_day.setVisibility(r0.type[2] ? 0 : 8);
            r0.wv_hours.setVisibility(r0.type[3] ? 0 : 8);
            r0.wv_minutes.setVisibility(r0.type[4] ? 0 : 8);
            View view = r0.wv_seconds;
            if (r0.type[5]) {
                i13 = 0;
            }
            view.setVisibility(i13);
            setContentTextSize();
            return;
        }
        throw new IllegalArgumentException("type[] length is not 6");
    }

    private void setChangedListener(WheelView wheelView) {
        if (this.mSelectChangeCallback != null) {
            wheelView.setOnItemSelectedListener(new OnItemSelectedListener() {
                public void onItemSelected(int i) {
                    WheelTime.this.mSelectChangeCallback.onTimeSelectChanged();
                }
            });
        }
    }

    private void setReDay(int i, int i2, int i3, int i4, List<String> list, List<String> list2) {
        int currentItem = this.wv_day.getCurrentItem();
        if (list.contains(String.valueOf(i2)) != null) {
            i = 31;
            if (i4 <= 31) {
                i = i4;
            }
            this.wv_day.setAdapter(new NumericWheelAdapter(i3, i));
        } else if (list2.contains(String.valueOf(i2)) != 0) {
            i = 30;
            if (i4 <= 30) {
                i = i4;
            }
            this.wv_day.setAdapter(new NumericWheelAdapter(i3, i));
        } else if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            i = 28;
            if (i4 <= 28) {
                i = i4;
            }
            this.wv_day.setAdapter(new NumericWheelAdapter(i3, i));
        } else {
            i = 29;
            if (i4 <= 29) {
                i = i4;
            }
            this.wv_day.setAdapter(new NumericWheelAdapter(i3, i));
        }
        if (currentItem > this.wv_day.getAdapter().getItemsCount() - 1) {
            this.wv_day.setCurrentItem(this.wv_day.getAdapter().getItemsCount() - 1);
        }
    }

    private void setContentTextSize() {
        this.wv_day.setTextSize((float) this.textSize);
        this.wv_month.setTextSize((float) this.textSize);
        this.wv_year.setTextSize((float) this.textSize);
        this.wv_hours.setTextSize((float) this.textSize);
        this.wv_minutes.setTextSize((float) this.textSize);
        this.wv_seconds.setTextSize((float) this.textSize);
    }

    public void setLabels(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!this.isLunarCalendar) {
            if (str != null) {
                this.wv_year.setLabel(str);
            } else {
                this.wv_year.setLabel(this.view.getContext().getString(R.string.fq_pickerview_year));
            }
            if (str2 != null) {
                this.wv_month.setLabel(str2);
            } else {
                this.wv_month.setLabel(this.view.getContext().getString(R.string.fq_pickerview_month));
            }
            if (str3 != null) {
                this.wv_day.setLabel(str3);
            } else {
                this.wv_day.setLabel(this.view.getContext().getString(R.string.fq_pickerview_day));
            }
            if (str4 != null) {
                this.wv_hours.setLabel(str4);
            } else {
                this.wv_hours.setLabel(this.view.getContext().getString(R.string.fq_pickerview_hours));
            }
            if (str5 != null) {
                this.wv_minutes.setLabel(str5);
            } else {
                this.wv_minutes.setLabel(this.view.getContext().getString(R.string.fq_pickerview_minutes));
            }
            if (str6 != null) {
                this.wv_seconds.setLabel(str6);
            } else {
                this.wv_seconds.setLabel(this.view.getContext().getString(R.string.fq_pickerview_seconds));
            }
        }
    }

    public void setTextXOffset(int i, int i2, int i3, int i4, int i5, int i6) {
        this.wv_year.setTextXOffset(i);
        this.wv_month.setTextXOffset(i2);
        this.wv_day.setTextXOffset(i3);
        this.wv_hours.setTextXOffset(i4);
        this.wv_minutes.setTextXOffset(i5);
        this.wv_seconds.setTextXOffset(i6);
    }

    public void setCyclic(boolean z) {
        this.wv_year.setCyclic(z);
        this.wv_month.setCyclic(z);
        this.wv_day.setCyclic(z);
        this.wv_hours.setCyclic(z);
        this.wv_minutes.setCyclic(z);
        this.wv_seconds.setCyclic(z);
    }

    public String getTime() {
        if (this.isLunarCalendar) {
            return getLunarTime();
        }
        StringBuilder stringBuilder = new StringBuilder();
        int i = this.currentYear;
        int i2 = this.startYear;
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str2 = ":";
        String str3 = HelpFormatter.DEFAULT_OPT_PREFIX;
        if (i == i2) {
            i = this.wv_month.getCurrentItem();
            i2 = this.startMonth;
            if (i + i2 == i2) {
                stringBuilder.append(this.wv_year.getCurrentItem() + this.startYear);
                stringBuilder.append(str3);
                stringBuilder.append(this.wv_month.getCurrentItem() + this.startMonth);
                stringBuilder.append(str3);
                stringBuilder.append(this.wv_day.getCurrentItem() + this.startDay);
                stringBuilder.append(str);
                stringBuilder.append(this.wv_hours.getCurrentItem());
                stringBuilder.append(str2);
                stringBuilder.append(this.wv_minutes.getCurrentItem());
                stringBuilder.append(str2);
                stringBuilder.append(this.wv_seconds.getCurrentItem());
            } else {
                stringBuilder.append(this.wv_year.getCurrentItem() + this.startYear);
                stringBuilder.append(str3);
                stringBuilder.append(this.wv_month.getCurrentItem() + this.startMonth);
                stringBuilder.append(str3);
                stringBuilder.append(this.wv_day.getCurrentItem() + 1);
                stringBuilder.append(str);
                stringBuilder.append(this.wv_hours.getCurrentItem());
                stringBuilder.append(str2);
                stringBuilder.append(this.wv_minutes.getCurrentItem());
                stringBuilder.append(str2);
                stringBuilder.append(this.wv_seconds.getCurrentItem());
            }
        } else {
            stringBuilder.append(this.wv_year.getCurrentItem() + this.startYear);
            stringBuilder.append(str3);
            stringBuilder.append(this.wv_month.getCurrentItem() + 1);
            stringBuilder.append(str3);
            stringBuilder.append(this.wv_day.getCurrentItem() + 1);
            stringBuilder.append(str);
            stringBuilder.append(this.wv_hours.getCurrentItem());
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_minutes.getCurrentItem());
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_seconds.getCurrentItem());
        }
        return stringBuilder.toString();
    }

    private String getLunarTime() {
        int currentItem;
        boolean z;
        int[] lunarToSolar;
        String str;
        String str2;
        StringBuilder stringBuilder = new StringBuilder();
        int currentItem2 = this.wv_year.getCurrentItem() + this.startYear;
        if (ChinaDate.leapMonth(currentItem2) == 0) {
            currentItem = this.wv_month.getCurrentItem();
        } else if ((this.wv_month.getCurrentItem() + 1) - ChinaDate.leapMonth(currentItem2) <= 0) {
            currentItem = this.wv_month.getCurrentItem();
        } else if ((this.wv_month.getCurrentItem() + 1) - ChinaDate.leapMonth(currentItem2) == 1) {
            currentItem = this.wv_month.getCurrentItem();
            z = true;
            lunarToSolar = LunarCalendar.lunarToSolar(currentItem2, currentItem, this.wv_day.getCurrentItem() + 1, z);
            stringBuilder.append(lunarToSolar[0]);
            str = HelpFormatter.DEFAULT_OPT_PREFIX;
            stringBuilder.append(str);
            stringBuilder.append(lunarToSolar[1]);
            stringBuilder.append(str);
            stringBuilder.append(lunarToSolar[2]);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(this.wv_hours.getCurrentItem());
            str2 = ":";
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_minutes.getCurrentItem());
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_seconds.getCurrentItem());
            return stringBuilder.toString();
        } else {
            currentItem = this.wv_month.getCurrentItem();
            z = false;
            lunarToSolar = LunarCalendar.lunarToSolar(currentItem2, currentItem, this.wv_day.getCurrentItem() + 1, z);
            stringBuilder.append(lunarToSolar[0]);
            str = HelpFormatter.DEFAULT_OPT_PREFIX;
            stringBuilder.append(str);
            stringBuilder.append(lunarToSolar[1]);
            stringBuilder.append(str);
            stringBuilder.append(lunarToSolar[2]);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(this.wv_hours.getCurrentItem());
            str2 = ":";
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_minutes.getCurrentItem());
            stringBuilder.append(str2);
            stringBuilder.append(this.wv_seconds.getCurrentItem());
            return stringBuilder.toString();
        }
        currentItem++;
        z = false;
        lunarToSolar = LunarCalendar.lunarToSolar(currentItem2, currentItem, this.wv_day.getCurrentItem() + 1, z);
        stringBuilder.append(lunarToSolar[0]);
        str = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuilder.append(str);
        stringBuilder.append(lunarToSolar[1]);
        stringBuilder.append(str);
        stringBuilder.append(lunarToSolar[2]);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(this.wv_hours.getCurrentItem());
        str2 = ":";
        stringBuilder.append(str2);
        stringBuilder.append(this.wv_minutes.getCurrentItem());
        stringBuilder.append(str2);
        stringBuilder.append(this.wv_seconds.getCurrentItem());
        return stringBuilder.toString();
    }

    public View getView() {
        return this.view;
    }

    public int getStartYear() {
        return this.startYear;
    }

    public void setStartYear(int i) {
        this.startYear = i;
    }

    public int getEndYear() {
        return this.endYear;
    }

    public void setEndYear(int i) {
        this.endYear = i;
    }

    public void setRangDate(Calendar calendar, Calendar calendar2) {
        int i;
        int i2;
        if (calendar == null && calendar2 != null) {
            calendar = calendar2.get(1);
            i = calendar2.get(2) + 1;
            calendar2 = calendar2.get(5);
            i2 = this.startYear;
            if (calendar > i2) {
                this.endYear = calendar;
                this.endMonth = i;
                this.endDay = calendar2;
            } else if (calendar == i2) {
                i2 = this.startMonth;
                if (i > i2) {
                    this.endYear = calendar;
                    this.endMonth = i;
                    this.endDay = calendar2;
                } else if (i == i2 && calendar2 > this.startDay) {
                    this.endYear = calendar;
                    this.endMonth = i;
                    this.endDay = calendar2;
                }
            }
        } else if (calendar != null && calendar2 == null) {
            calendar2 = calendar.get(1);
            i = calendar.get(2) + 1;
            calendar = calendar.get(5);
            i2 = this.endYear;
            if (calendar2 < i2) {
                this.startMonth = i;
                this.startDay = calendar;
                this.startYear = calendar2;
            } else if (calendar2 == i2) {
                i2 = this.endMonth;
                if (i < i2) {
                    this.startMonth = i;
                    this.startDay = calendar;
                    this.startYear = calendar2;
                } else if (i == i2 && calendar < this.endDay) {
                    this.startMonth = i;
                    this.startDay = calendar;
                    this.startYear = calendar2;
                }
            }
        } else if (calendar != null && calendar2 != null) {
            this.startYear = calendar.get(1);
            this.endYear = calendar2.get(1);
            this.startMonth = calendar.get(2) + 1;
            this.endMonth = calendar2.get(2) + 1;
            this.startDay = calendar.get(5);
            this.endDay = calendar2.get(5);
        }
    }

    public void setLineSpacingMultiplier(float f) {
        this.wv_day.setLineSpacingMultiplier(f);
        this.wv_month.setLineSpacingMultiplier(f);
        this.wv_year.setLineSpacingMultiplier(f);
        this.wv_hours.setLineSpacingMultiplier(f);
        this.wv_minutes.setLineSpacingMultiplier(f);
        this.wv_seconds.setLineSpacingMultiplier(f);
    }

    public void setDividerColor(int i) {
        this.wv_day.setDividerColor(i);
        this.wv_month.setDividerColor(i);
        this.wv_year.setDividerColor(i);
        this.wv_hours.setDividerColor(i);
        this.wv_minutes.setDividerColor(i);
        this.wv_seconds.setDividerColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.wv_day.setDividerType(dividerType);
        this.wv_month.setDividerType(dividerType);
        this.wv_year.setDividerType(dividerType);
        this.wv_hours.setDividerType(dividerType);
        this.wv_minutes.setDividerType(dividerType);
        this.wv_seconds.setDividerType(dividerType);
    }

    public void setTextColorCenter(int i) {
        this.wv_day.setTextColorCenter(i);
        this.wv_month.setTextColorCenter(i);
        this.wv_year.setTextColorCenter(i);
        this.wv_hours.setTextColorCenter(i);
        this.wv_minutes.setTextColorCenter(i);
        this.wv_seconds.setTextColorCenter(i);
    }

    public void setTextColorOut(int i) {
        this.wv_day.setTextColorOut(i);
        this.wv_month.setTextColorOut(i);
        this.wv_year.setTextColorOut(i);
        this.wv_hours.setTextColorOut(i);
        this.wv_minutes.setTextColorOut(i);
        this.wv_seconds.setTextColorOut(i);
    }

    public void isCenterLabel(boolean z) {
        this.wv_day.isCenterLabel(z);
        this.wv_month.isCenterLabel(z);
        this.wv_year.isCenterLabel(z);
        this.wv_hours.isCenterLabel(z);
        this.wv_minutes.isCenterLabel(z);
        this.wv_seconds.isCenterLabel(z);
    }

    public void setSelectChangeCallback(ISelectTimeCallback iSelectTimeCallback) {
        this.mSelectChangeCallback = iSelectTimeCallback;
    }

    public void setItemsVisible(int i) {
        this.wv_day.setItemsVisibleCount(i);
        this.wv_month.setItemsVisibleCount(i);
        this.wv_year.setItemsVisibleCount(i);
        this.wv_hours.setItemsVisibleCount(i);
        this.wv_minutes.setItemsVisibleCount(i);
        this.wv_seconds.setItemsVisibleCount(i);
    }

    public void setAlphaGradient(boolean z) {
        this.wv_day.setAlphaGradient(z);
        this.wv_month.setAlphaGradient(z);
        this.wv_year.setAlphaGradient(z);
        this.wv_hours.setAlphaGradient(z);
        this.wv_minutes.setAlphaGradient(z);
        this.wv_seconds.setAlphaGradient(z);
    }
}
