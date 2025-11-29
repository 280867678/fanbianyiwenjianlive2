package com.wasai.apk.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.YearPickerRecyclerAdapter;
import java.util.ArrayList;
import java.util.Calendar;

/* renamed from: com.wasai.apk.dialog.p */
/* loaded from: classes2.dex */
public class YearMonthChooserDialog extends Dialog {

    /* renamed from: a */
    private String f22308a;

    /* renamed from: b */
    private String f22309b;

    /* renamed from: c */
    private int f22310c;

    /* renamed from: d */
    private int f22311d;

    /* renamed from: a */
    public void mo4192a() {
    }

    public YearMonthChooserDialog(Context context) {
        super(context, R.style.DialogStyle_Dark_Background);
        Calendar instance = Calendar.getInstance();
        this.f22311d = instance.get(1);
        this.f22310c = this.f22311d - 1;
        this.f22308a = this.f22311d + "";
        this.f22309b = (instance.get(2) + 1) + "";
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_year_month_picker_layout);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setGravity(17);
        setCanceledOnTouchOutside(false);
        m4187d();
    }

    /* renamed from: d */
    private void m4187d() {
        final ArrayList arrayList = new ArrayList();
        for (int i = this.f22310c; i <= this.f22311d; i++) {
            arrayList.add(i + getContext().getString(R.string.year));
        }
        final ArrayList arrayList2 = new ArrayList();
        arrayList2.add("1月");
        arrayList2.add("2月");
        arrayList2.add("3月");
        arrayList2.add("4月");
        arrayList2.add("5月");
        arrayList2.add("6月");
        arrayList2.add("7月");
        arrayList2.add("8月");
        arrayList2.add("9月");
        arrayList2.add("10月");
        arrayList2.add("11月");
        arrayList2.add("12月");
        YearPickerRecyclerAdapter bgVar = new YearPickerRecyclerAdapter(getContext());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.left_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(getContext(), recyclerView, 1, false, 3, 0.3f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(bgVar);
        bgVar.m4899a(arrayList);
        YearPickerRecyclerAdapter bgVar2 = new YearPickerRecyclerAdapter(getContext());
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.right_rv);
        PickerLayoutManager pickerLayoutManager2 = new PickerLayoutManager(getContext(), recyclerView2, 1, false, 3, 0.3f, true);
        recyclerView2.setLayoutManager(pickerLayoutManager2);
        recyclerView2.setAdapter(bgVar2);
        bgVar2.m4899a(arrayList2);
        ((ImageView) findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.p.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YearMonthChooserDialog.this.dismiss();
            }
        });
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.dialog.p.2
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view, int i2) {
                String[] split = ((String) arrayList.get(i2)).split(YearMonthChooserDialog.this.getContext().getResources().getString(R.string.year));
                if (split.length > 0) {
                    YearMonthChooserDialog.this.f22308a = split[0];
                }
            }
        });
        pickerLayoutManager2.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.dialog.p.3
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view, int i2) {
                String[] split = ((String) arrayList2.get(i2)).split(YearMonthChooserDialog.this.getContext().getResources().getString(R.string.month));
                if (split.length > 0) {
                    YearMonthChooserDialog.this.f22309b = split[0];
                }
            }
        });
        recyclerView.scrollToPosition(recyclerView.getAdapter().getItemCount() - 1);
        recyclerView2.scrollToPosition(Integer.parseInt(this.f22309b) - 1);
        ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.p.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YearMonthChooserDialog.this.dismiss();
                YearMonthChooserDialog.this.mo4192a();
            }
        });
    }

    /* renamed from: b */
    public final String m4190b() {
        return this.f22309b;
    }

    /* renamed from: c */
    public final String m4188c() {
        return this.f22308a;
    }
}
