package com.prolificinteractive.materialcalendarview;

@AbstractC11350i
/* loaded from: classes4.dex */
public enum CalendarMode {
    MONTHS(6),
    WEEKS(1);
    
    final int visibleWeeksCount;

    CalendarMode(int i) {
        this.visibleWeeksCount = i;
    }
}
