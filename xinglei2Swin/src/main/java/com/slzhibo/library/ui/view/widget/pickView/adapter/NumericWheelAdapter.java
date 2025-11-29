package com.slzhibo.library.ui.view.widget.pickView.adapter;

public class NumericWheelAdapter implements WheelAdapter {
    private int maxValue;
    private int minValue;

    public NumericWheelAdapter(int i, int i2) {
        this.minValue = i;
        this.maxValue = i2;
    }

    public Object getItem(int i) {
        if (i < 0 || i >= getItemsCount()) {
            return Integer.valueOf(0);
        }
        return Integer.valueOf(this.minValue + i);
    }

    public int getItemsCount() {
        return (this.maxValue - this.minValue) + 1;
    }

    public int indexOf(java.lang.Object r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r2 = (java.lang.Integer) r2;	 Catch:{ Exception -> 0x000a }
        r2 = r2.intValue();	 Catch:{ Exception -> 0x000a }
        r0 = r1.minValue;	 Catch:{ Exception -> 0x000a }
        r2 = r2 - r0;
        return r2;
    L_0x000a:
        r2 = -1;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pickView.adapter.NumericWheelAdapter.indexOf(java.lang.Object):int");
    }
}
