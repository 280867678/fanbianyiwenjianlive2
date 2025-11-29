package cn.tillusory.tiui.custom;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.model.RxBusAction;
import com.hwangjr.rxbus.RxBus;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class TiResetDialogFragment extends DialogFragment {
    public static final String BEAUTY_MODE = "BEAUTY_MODE";
    private Context context;
    private View root;
    private int tiMode = 10;

    @Override // android.support.p025v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.context = (Context) new WeakReference(getActivity()).get();
        this.root = LayoutInflater.from(this.context).inflate(C1559R.C1562layout.dialog_reset, (ViewGroup) null);
        Dialog dialog = new Dialog(this.context, C1559R.C1563style.TiDialog);
        dialog.setContentView(this.root);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 17;
            window.setAttributes(attributes);
        }
        return dialog;
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.tiMode = arguments.getInt(BEAUTY_MODE);
        }
        this.root.findViewById(C1559R.C1561id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.custom.TiResetDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TiResetDialogFragment.this.tiMode == 40) {
                    TiSharePreferences.getInstance().resetMakeup();
                } else {
                    TiSharePreferences.getInstance().resetBeauty();
                }
                RxBus.get().post(RxBusAction.ACTION_ENABLED_BTN_RESET, false);
                TiResetDialogFragment.this.dismiss();
            }
        });
        this.root.findViewById(C1559R.C1561id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.custom.TiResetDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiResetDialogFragment.this.dismiss();
            }
        });
    }
}
