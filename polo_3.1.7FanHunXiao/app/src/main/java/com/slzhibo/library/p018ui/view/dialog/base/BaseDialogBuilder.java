package com.slzhibo.library.p018ui.view.dialog.base;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogBuilder;

/* renamed from: com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder */
/* loaded from: classes2.dex */
public class BaseDialogBuilder {

    /* renamed from: e */
    public static String f7671e = "titleRes";

    /* renamed from: f */
    public static String f7672f = "contentRes";

    /* renamed from: g */
    public static String f7673g = "positiveBtnRes";

    /* renamed from: a */
    public int f7674a;

    /* renamed from: b */
    public int f7675b;

    /* renamed from: c */
    public int f7676c;

    /* renamed from: d */
    public View.OnClickListener f7677d;

    /* renamed from: com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder$BaseDialog */
    /* loaded from: classes2.dex */
    public static class BaseDialog extends BaseDialogFragment {

        /* renamed from: b */
        public View.OnClickListener f7678b;

        /* renamed from: a */
        public /* synthetic */ void m14672a(View view) {
            View.OnClickListener onClickListener = this.f7678b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismiss();
        }

        /* renamed from: b */
        public /* synthetic */ void m14671b(View view) {
            dismiss();
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
        public int getLayoutRes() {
            return R$layout.fq_dialog_base;
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
        public void initView(View view) {
            TextView textView = (TextView) view.findViewById(R$id.tv_sure);
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i = arguments.getInt(BaseDialogBuilder.f7671e, 0);
                int i2 = arguments.getInt(BaseDialogBuilder.f7672f, 0);
                int i3 = arguments.getInt(BaseDialogBuilder.f7673g, 0);
                if (i != 0) {
                    ((TextView) view.findViewById(R$id.tv_title)).setText(i);
                }
                if (i2 != 0) {
                    ((TextView) view.findViewById(R$id.tv_content)).setText(i2);
                }
                if (i3 != 0) {
                    textView.setText(i3);
                }
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c4.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseDialogBuilder.BaseDialog.this.m14672a(view2);
                }
            });
            view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c4.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseDialogBuilder.BaseDialog.this.m14671b(view2);
                }
            });
        }

        public void setPositiveBtnClickListener(View.OnClickListener onClickListener) {
            this.f7678b = onClickListener;
        }
    }

    /* renamed from: a */
    public BaseDialog m14680a() {
        BaseDialog baseDialog = new BaseDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(f7671e, this.f7674a);
        bundle.putInt(f7672f, this.f7675b);
        bundle.putInt(f7673g, this.f7676c);
        baseDialog.setArguments(bundle);
        baseDialog.setPositiveBtnClickListener(this.f7677d);
        return baseDialog;
    }

    /* renamed from: b */
    public BaseDialogBuilder m14676b(int i) {
        this.f7676c = i;
        return this;
    }

    /* renamed from: c */
    public BaseDialogBuilder m14674c(int i) {
        this.f7674a = i;
        return this;
    }

    /* renamed from: a */
    public BaseDialogBuilder m14679a(int i) {
        this.f7675b = i;
        return this;
    }

    /* renamed from: a */
    public BaseDialogBuilder m14678a(View.OnClickListener onClickListener) {
        this.f7677d = onClickListener;
        return this;
    }
}
