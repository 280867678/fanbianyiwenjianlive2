package co.tinode.tindroid.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.Window;
import co.tinode.tindroid.C1528R;
import java.util.Map;

/* loaded from: classes2.dex */
public class BottomDialog extends Dialog {
    public Context context;
    public Map<String, Object> data;
    public OnBottonItemClickListener item1ClickListener;
    public int requestCode;

    /* loaded from: classes2.dex */
    public enum ITEM {
        ITEM1,
        ITEM2
    }

    /* loaded from: classes2.dex */
    public interface OnBottonItemClickListener {
        void itemclick(ITEM item, int i, Map<String, Object> map);
    }

    public BottomDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public BottomDialog(@AbstractC0208af Context context, int i, OnBottonItemClickListener onBottonItemClickListener, Map<String, Object> map) {
        super(context, C1528R.style.ui_dialogBotton);
        this.context = context;
        this.requestCode = i;
        this.item1ClickListener = onBottonItemClickListener;
        this.data = map;
    }

    public BottomDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1528R.C1532layout.ui_dialog_custom_layout);
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(C1528R.style.ui_main_menu_animStyle);
        window.setLayout(-1, -2);
        findViewById(C1528R.C1531id.tv_take_photo).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.BottomDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
                BottomDialog bottomDialog = BottomDialog.this;
                OnBottonItemClickListener onBottonItemClickListener = bottomDialog.item1ClickListener;
                if (onBottonItemClickListener != null) {
                    onBottonItemClickListener.itemclick(ITEM.ITEM1, bottomDialog.requestCode, BottomDialog.this.data);
                }
            }
        });
        findViewById(C1528R.C1531id.tv_take_pic).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.BottomDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
                BottomDialog bottomDialog = BottomDialog.this;
                OnBottonItemClickListener onBottonItemClickListener = bottomDialog.item1ClickListener;
                if (onBottonItemClickListener != null) {
                    onBottonItemClickListener.itemclick(ITEM.ITEM2, bottomDialog.requestCode, BottomDialog.this.data);
                }
            }
        });
        findViewById(C1528R.C1531id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.BottomDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
            }
        });
    }

    public void showDialog() {
        show();
    }
}
