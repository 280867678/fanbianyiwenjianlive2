package com.one.tomato.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.totfq.liverr.R;

public class DeleMsgDialog extends Dialog {
    private TextView message;
    private onSetMessgeListener messgeListener;

    /* renamed from: no */
    private TextView f1736no;
    private TextView title;
    private TextView yes;
    private onYesOnclickListener yesOnclickListener;

    public interface onSetMessgeListener {
        void onsetContent(TextView textView);

        void onsetTitle(TextView textView);
    }

    public interface onYesOnclickListener {
        void onYesClick();
    }

    public void setYesOnclickListener(onYesOnclickListener onyesonclicklistener) {
        this.yesOnclickListener = onyesonclicklistener;
    }

    public void setMessgeListener(onSetMessgeListener onsetmessgelistener) {
        this.messgeListener = onsetmessgelistener;
    }

    public DeleMsgDialog(Context context) {
        super(context, R.style.MyDialog);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_dele);
        setCanceledOnTouchOutside(false);
        initView();
        initEvent();
    }

    private void initEvent() {
        this.yes.setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.dialog.DeleMsgDialog.View$OnClickListenerC23641 */

            public void onClick(View view) {
                if (DeleMsgDialog.this.yesOnclickListener != null) {
                    DeleMsgDialog.this.yesOnclickListener.onYesClick();
                }
            }
        });
        this.f1736no.setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.dialog.DeleMsgDialog.View$OnClickListenerC23652 */

            public void onClick(View view) {
                DeleMsgDialog.this.dismiss();
            }
        });
    }

    private void initView() {
        this.yes = (TextView) findViewById(R.id.yes);
        this.f1736no = (TextView) findViewById(R.id.no);
        this.title = (TextView) findViewById(R.id.title);
        this.message = (TextView) findViewById(R.id.message);
        onSetMessgeListener onsetmessgelistener = this.messgeListener;
        if (onsetmessgelistener != null) {
            onsetmessgelistener.onsetTitle(this.title);
            this.messgeListener.onsetContent(this.message);
        }
    }
}
