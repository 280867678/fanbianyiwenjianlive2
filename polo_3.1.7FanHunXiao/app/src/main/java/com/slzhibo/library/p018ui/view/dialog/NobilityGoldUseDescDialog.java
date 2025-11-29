package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.NobilityGoldUseDescDialog */
/* loaded from: classes2.dex */
public class NobilityGoldUseDescDialog extends BaseDialogFragment {
    /* renamed from: a */
    public static NobilityGoldUseDescDialog m15299a(String str) {
        Bundle bundle = new Bundle();
        NobilityGoldUseDescDialog nobilityGoldUseDescDialog = new NobilityGoldUseDescDialog();
        bundle.putString("typeTips", str);
        nobilityGoldUseDescDialog.setArguments(bundle);
        return nobilityGoldUseDescDialog;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_nobility_gold_use_desc;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityGoldUseDescDialog.this.m15300a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        char c;
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_desc);
        String argumentsString = getArgumentsString("typeTips");
        int hashCode = argumentsString.hashCode();
        if (hashCode != -676702534) {
            if (hashCode == -305782110 && argumentsString.equals("typeRecommend")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (argumentsString.equals("typeGold")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_money_use_tips);
            textView.setText(stringArray[0]);
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i < stringArray.length; i++) {
                sb.append(stringArray[i]);
            }
            textView2.setText(sb.toString());
        } else if (c == 1) {
            textView.setText(R$string.fq_text_nobility_recommend_hot_count_title);
            textView2.setText(R$string.fq_text_nobility_recommend_hot_count_tips);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15300a(View view) {
        dismiss();
    }
}
