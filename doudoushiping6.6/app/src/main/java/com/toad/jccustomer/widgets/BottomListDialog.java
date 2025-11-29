package com.toad.jccustomer.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemTypesBean;
import java.util.ArrayList;
import java.util.List;
import p477jc.contrarywind.view.WheelView;
import p477jc.pickerview.adapter.ArrayWheelAdapter;

/* loaded from: classes5.dex */
public class BottomListDialog extends Dialog {
    public Context context;
    public List<ProblemTypesBean> list;
    public OnConfirmInterface onConfirmInterface;
    public TextView tv_cancel;
    public TextView tv_confirm;
    public WheelView wheelView;

    /* loaded from: classes5.dex */
    public interface OnConfirmInterface {
        void onConfirm(ProblemTypesBean problemTypesBean);
    }

    public BottomListDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public BottomListDialog(@AbstractC0208af Context context, OnConfirmInterface onConfirmInterface) {
        super(context, C14030R.style.jccustomer_dialogBotton);
        this.context = context;
        this.onConfirmInterface = onConfirmInterface;
    }

    public BottomListDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    public void inti() {
        if (!(this.list == null || this.wheelView == null)) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.list.size(); i++) {
                arrayList.add(this.list.get(i).getName());
            }
            this.wheelView.setAdapter(new ArrayWheelAdapter(arrayList));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_dialog_custom_layout_list);
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(C14030R.style.jccustomer_main_menu_animStyle);
        window.setLayout(-1, -2);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_cancel);
        this.tv_cancel = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.BottomListDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomListDialog.this.dismiss();
            }
        });
        TextView textView2 = (TextView) findViewById(C14030R.C14033id.tv_confirm);
        this.tv_confirm = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.BottomListDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomListDialog bottomListDialog = BottomListDialog.this;
                if (bottomListDialog.onConfirmInterface != null) {
                    int currentItem = bottomListDialog.wheelView.getCurrentItem();
                    if (currentItem >= 0 && currentItem < BottomListDialog.this.list.size()) {
                        BottomListDialog bottomListDialog2 = BottomListDialog.this;
                        bottomListDialog2.onConfirmInterface.onConfirm(bottomListDialog2.list.get(currentItem));
                    } else {
                        return;
                    }
                }
                BottomListDialog.this.dismiss();
            }
        });
        WheelView wheelView = (WheelView) findViewById(C14030R.C14033id.wheel3d);
        this.wheelView = wheelView;
        wheelView.setCyclic(false);
        this.wheelView.setLineSpacingMultiplier(3.0f);
        this.wheelView.setItemsVisibleCount(5);
        this.wheelView.setDividerColor(Color.parseColor("#FFB927"));
        this.wheelView.setTextColorCenter(Color.parseColor("#333333"));
        this.wheelView.setTextColorOut(Color.parseColor("#999999"));
        inti();
    }

    public void setDataList(List<ProblemTypesBean> list) {
        this.list = list;
        inti();
    }

    public void showDialog() {
        show();
    }
}
