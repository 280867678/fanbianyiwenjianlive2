package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.monter.scrollpiker.PickerView;
import java.util.List;

/* loaded from: classes2.dex */
public class DivisionPickerView extends PickerViewGroup {

    /* renamed from: a */
    public static final int f28512a = 0;

    /* renamed from: b */
    public static final int f28513b = 1;

    /* renamed from: c */
    private final DivisionAdapter f28514c;

    /* renamed from: d */
    private final DivisionAdapter f28515d;

    /* renamed from: e */
    private final DivisionAdapter f28516e;

    /* renamed from: f */
    private PickerView f28517f;

    /* renamed from: g */
    private PickerView f28518g;

    /* renamed from: h */
    private PickerView f28519h;

    /* renamed from: i */
    private int f28520i;

    /* renamed from: j */
    private AbstractC5077a f28521j;

    /* renamed from: com.monter.scrollpiker.DivisionPickerView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5077a {
        /* renamed from: a */
        void m12400a(Division cVar);
    }

    public DivisionPickerView(Context context) {
        this(context, null);
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28514c = new DivisionAdapter();
        this.f28515d = new DivisionAdapter();
        this.f28516e = new DivisionAdapter();
        this.f28520i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5087R.styleable.DivisionPickerView);
        this.f28520i = obtainStyledAttributes.getInt(C5087R.styleable.DivisionPickerView_divisionPickerType, 0);
        obtainStyledAttributes.recycle();
        this.f28517f = new PickerView(context);
        settlePickerView(this.f28517f);
        this.f28518g = new PickerView(context);
        settlePickerView(this.f28518g);
        this.f28519h = new PickerView(context);
        settlePickerView(this.f28519h);
        m12407a();
    }

    public void setType(int i) {
        this.f28520i = i;
        m12407a();
    }

    /* renamed from: a */
    private void m12407a() {
        if (this.f28520i == 1) {
            this.f28519h.setVisibility(8);
        } else {
            this.f28519h.setVisibility(0);
        }
    }

    public void setOnSelectedDateChangedListener(AbstractC5077a aVar) {
        this.f28521j = aVar;
    }

    public void setDivisions(List<? extends Division> list) {
        this.f28514c.m12352a(list);
        this.f28517f.setAdapter(this.f28514c);
        this.f28515d.m12352a(this.f28514c.mo12351b(this.f28517f.getSelectedItemPosition()).m12357c());
        this.f28518g.setAdapter(this.f28515d);
        this.f28516e.m12352a(this.f28515d.mo12351b(this.f28518g.getSelectedItemPosition()).m12357c());
        this.f28519h.setAdapter(this.f28516e);
        PickerView.AbstractC5085c cVar = new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DivisionPickerView.1
            @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
            /* renamed from: a */
            public void mo12363a(PickerView pickerView, int i, int i2) {
                if (pickerView == DivisionPickerView.this.f28517f) {
                    DivisionPickerView.this.f28515d.m12352a(DivisionPickerView.this.f28514c.mo12351b(DivisionPickerView.this.f28517f.getSelectedItemPosition()).m12357c());
                    DivisionPickerView.this.f28516e.m12352a(DivisionPickerView.this.f28515d.mo12351b(DivisionPickerView.this.f28518g.getSelectedItemPosition()).m12357c());
                } else if (pickerView == DivisionPickerView.this.f28518g) {
                    DivisionPickerView.this.f28516e.m12352a(DivisionPickerView.this.f28515d.mo12351b(DivisionPickerView.this.f28518g.getSelectedItemPosition()).m12357c());
                }
                if (DivisionPickerView.this.f28521j != null) {
                    DivisionPickerView.this.f28521j.m12400a(DivisionPickerView.this.getSelectedDivision());
                }
            }
        };
        this.f28517f.setOnSelectedItemChangedListener(cVar);
        this.f28518g.setOnSelectedItemChangedListener(cVar);
        this.f28519h.setOnSelectedItemChangedListener(cVar);
    }

    public PickerView getProvincePicker() {
        return this.f28517f;
    }

    public PickerView getCityPicker() {
        return this.f28518g;
    }

    public PickerView getDivisionPicker() {
        return this.f28519h;
    }

    public Division getSelectedDivision() {
        Division cVar = this.f28520i == 0 ? (Division) this.f28519h.m12390a(Division.class) : null;
        if (cVar == null) {
            cVar = (Division) this.f28518g.m12390a(Division.class);
        }
        return cVar == null ? (Division) this.f28517f.m12390a(Division.class) : cVar;
    }
}
