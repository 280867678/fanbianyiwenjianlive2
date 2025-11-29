package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.dialog.b */
/* loaded from: classes2.dex */
public class BottomListDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public static Context f22172a;

    /* renamed from: b */
    private static List<C5637a> f22173b;

    /* compiled from: BottomListDialog.java */
    /* renamed from: com.wasai.apk.dialog.b$a */
    /* loaded from: classes2.dex */
    public static class C5637a {

        /* renamed from: a */
        private String f22177a;

        /* renamed from: b */
        private DialogInterface.OnClickListener f22178b;

        /* renamed from: c */
        private int f22179c = Color.parseColor("#4a4a4a");

        /* renamed from: d */
        private int f22180d = 0;

        public C5637a(String str, DialogInterface.OnClickListener onClickListener) {
            this.f22177a = str;
            this.f22178b = onClickListener;
        }

        /* renamed from: a */
        public String m4280a() {
            return this.f22177a;
        }

        /* renamed from: b */
        public DialogInterface.OnClickListener m4278b() {
            return this.f22178b;
        }
    }

    public BottomListDialog(Context context) {
        super(context, R.style.common_dialog);
    }

    public BottomListDialog(Context context, int i) {
        super(context, i);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.listDialogWindowAnim);
        window.setGravity(80);
        window.setAttributes(attributes);
        setContentView(R.layout.common_bottom_list_dialog);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        m4281b();
    }

    /* renamed from: b */
    private void m4281b() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.menu_content);
        List<C5637a> list = f22173b;
        if (list != null && list.size() > 0) {
            for (final int i = 0; i < f22173b.size(); i++) {
                View inflate = View.inflate(f22172a, R.layout.common_bottom_list_dialog_item, null);
                if (i == 0) {
                    inflate.findViewById(R.id.menu_line).setVisibility(8);
                    inflate.setBackgroundResource(R.drawable.dialog_top_radius_bg);
                } else {
                    inflate.setBackgroundColor(f22172a.getResources().getColor(R.color.white));
                }
                TextView textView = (TextView) inflate.findViewById(R.id.menu_button);
                textView.setText(f22173b.get(i).m4280a());
                textView.setTextColor(f22173b.get(i).f22179c);
                textView.setPadding(20, 0, 20, 0);
                textView.setGravity(17);
                if (f22173b.get(i).f22180d != 0) {
                    textView.setTextSize(2, f22173b.get(i).f22180d);
                }
                final DialogInterface.OnClickListener b = f22173b.get(i).m4278b();
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.b.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DialogInterface.OnClickListener onClickListener = b;
                        if (onClickListener != null) {
                            onClickListener.onClick(BottomListDialog.this, i);
                        }
                        BottomListDialog.this.dismiss();
                    }
                });
                linearLayout.addView(inflate);
            }
        }
        findViewById(R.id.menu_base_content).setOnClickListener(this);
        findViewById(R.id.menu_cancel).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.menu_cancel || id == R.id.menu_base_content) {
            dismiss();
        }
    }

    /* compiled from: BottomListDialog.java */
    /* renamed from: com.wasai.apk.dialog.b$b */
    /* loaded from: classes2.dex */
    public static class C5638b {

        /* renamed from: a */
        private int f22181a;

        public C5638b(Context context) {
            BottomListDialog.f22172a = context;
            List unused = BottomListDialog.f22173b = new ArrayList();
        }

        /* renamed from: a */
        public C5638b m4275a(String[] strArr, DialogInterface.OnClickListener onClickListener) {
            for (String str : strArr) {
                BottomListDialog.f22173b.add(new C5637a(str, onClickListener));
            }
            return this;
        }

        /* renamed from: a */
        public BottomListDialog m4276a() {
            if (BottomListDialog.f22172a == null) {
                return null;
            }
            if ((BottomListDialog.f22172a instanceof Activity) && ((Activity) BottomListDialog.f22172a).isFinishing()) {
                return null;
            }
            BottomListDialog bVar = this.f22181a != 0 ? new BottomListDialog(BottomListDialog.f22172a, this.f22181a) : new BottomListDialog(BottomListDialog.f22172a);
            bVar.show();
            return bVar;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        f22173b = null;
        f22172a = null;
    }
}
