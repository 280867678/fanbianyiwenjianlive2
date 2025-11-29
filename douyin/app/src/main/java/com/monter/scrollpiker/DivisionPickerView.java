package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.monter.scrollpiker.PickerView;
import java.util.List;

/* loaded from: classes2.dex */
public class DivisionPickerView extends PickerViewGroup {
    public static final int E0 = 0;
    public static final int F0 = 1;
    private PickerView A0;
    private PickerView B0;
    private int C0;
    private b D0;
    private final d w0;
    private final d x0;
    private final d y0;
    private PickerView z0;

    /* loaded from: classes2.dex */
    class a implements PickerView.g {
        a() {
        }

        @Override // com.monter.scrollpiker.PickerView.g
        public void a(PickerView pickerView, int i, int i2) {
            if (pickerView == DivisionPickerView.this.z0) {
                DivisionPickerView.this.x0.a(DivisionPickerView.this.w0.a(DivisionPickerView.this.z0.getSelectedItemPosition()).R());
                DivisionPickerView.this.y0.a(DivisionPickerView.this.x0.a(DivisionPickerView.this.A0.getSelectedItemPosition()).R());
            } else if (pickerView == DivisionPickerView.this.A0) {
                DivisionPickerView.this.y0.a(DivisionPickerView.this.x0.a(DivisionPickerView.this.A0.getSelectedItemPosition()).R());
            }
            if (DivisionPickerView.this.D0 != null) {
                DivisionPickerView.this.D0.a(DivisionPickerView.this.getSelectedDivision());
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(c cVar);
    }

    public DivisionPickerView(Context context) {
        this(context, null);
    }

    public PickerView getCityPicker() {
        return this.A0;
    }

    public PickerView getDivisionPicker() {
        return this.B0;
    }

    public PickerView getProvincePicker() {
        return this.z0;
    }

    public c getSelectedDivision() {
        c cVar = this.C0 == 0 ? (c) this.B0.a(c.class) : null;
        if (cVar == null) {
            cVar = (c) this.A0.a(c.class);
        }
        return cVar == null ? (c) this.z0.a(c.class) : cVar;
    }

    public void setDivisions(List<? extends c> list) {
        this.w0.a(list);
        this.z0.setAdapter(this.w0);
        this.x0.a(this.w0.a(this.z0.getSelectedItemPosition()).R());
        this.A0.setAdapter(this.x0);
        this.y0.a(this.x0.a(this.A0.getSelectedItemPosition()).R());
        this.B0.setAdapter(this.y0);
        a aVar = new a();
        this.z0.setOnSelectedItemChangedListener(aVar);
        this.A0.setOnSelectedItemChangedListener(aVar);
        this.B0.setOnSelectedItemChangedListener(aVar);
    }

    public void setOnSelectedDateChangedListener(b bVar) {
        this.D0 = bVar;
    }

    public void setType(int i) {
        this.C0 = i;
        a();
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        if (this.C0 == 1) {
            this.B0.setVisibility(8);
        } else {
            this.B0.setVisibility(0);
        }
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w0 = new d();
        this.x0 = new d();
        this.y0 = new d();
        this.C0 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DivisionPickerView);
        this.C0 = obtainStyledAttributes.getInt(R.styleable.DivisionPickerView_divisionPickerType, 0);
        obtainStyledAttributes.recycle();
        this.z0 = new PickerView(context);
        settlePickerView(this.z0);
        this.A0 = new PickerView(context);
        settlePickerView(this.A0);
        this.B0 = new PickerView(context);
        settlePickerView(this.B0);
        a();
    }
}
