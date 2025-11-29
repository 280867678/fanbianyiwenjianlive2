package co.tinode.tinodesdk.basic;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;

/* loaded from: classes2.dex */
public class LoadingDialog extends Dialog {
    ImageView iv_logo;
    ProgressBar progressBar;
    TextView tv_subtitle;

    /* loaded from: classes2.dex */
    public enum LoadingType {
        loading,
        success,
        fail
    }

    public LoadingDialog(@AbstractC0208af Context context) {
        super(context, C1908R.style.jccoure_ui_dialogwait);
        setContentView(C1908R.C1912layout.jccore_ui_layout_loadingdialog);
        this.progressBar = (ProgressBar) findViewById(C1908R.C1911id.progressBar);
        this.tv_subtitle = (TextView) findViewById(C1908R.C1911id.tv_subtitle);
        this.iv_logo = (ImageView) findViewById(C1908R.C1911id.iv_logo);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }

    public LoadingDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    protected LoadingDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void showDialog(LoadingType loadingType, String str) {
        TextView textView = this.tv_subtitle;
        textView.setText("" + str);
        if (loadingType == LoadingType.success) {
            this.iv_logo.setBackgroundResource(C1908R.C1910drawable.jccore_icon_wancheng);
            this.progressBar.setVisibility(8);
            this.iv_logo.setVisibility(0);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tinodesdk.basic.LoadingDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    LoadingDialog.this.hideDialog();
                }
            }, 1000L);
        } else if (loadingType == LoadingType.fail) {
            this.iv_logo.setBackgroundResource(C1908R.C1910drawable.jccore_chat_icon_uploadfail);
            this.progressBar.setVisibility(8);
            this.iv_logo.setVisibility(0);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tinodesdk.basic.LoadingDialog.2
                @Override // java.lang.Runnable
                public void run() {
                    LoadingDialog.this.hideDialog();
                }
            }, 1000L);
        } else {
            this.progressBar.setVisibility(0);
            this.iv_logo.setVisibility(8);
        }
        show();
    }

    public void hideDialog() {
        dismiss();
    }
}
