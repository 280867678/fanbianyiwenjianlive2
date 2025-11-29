package co.tinode.tindroid.widgets.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.basic.JCUtil;

/* loaded from: classes2.dex */
public class MyOrderMenu extends RelativeLayout implements View.OnClickListener {
    public Context context;
    public RelativeLayout myorderTextView;
    public View.OnClickListener onMyClickListener;
    public TextView tv_myorder_text;
    public TextView unreadTextView;

    public MyOrderMenu(Context context) {
        super(context);
        this.context = context;
        View inflate = LayoutInflater.from(context).inflate(C1528R.C1532layout.ui_menu_myorder, this);
        inflate.setOnClickListener(this);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(C1528R.C1531id.ui_layout_myorder);
        this.myorderTextView = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.unreadTextView = (TextView) inflate.findViewById(C1528R.C1531id.ui_unread);
        TextView textView = (TextView) inflate.findViewById(C1528R.C1531id.tv_myorder_text);
        this.tv_myorder_text = textView;
        textView.setTextColor(JCUITemplateUtil.getInstance().getHomeTitleBarMyorderTextColor());
        setPadding(0, 0, (int) JCUtil.dp2px(context, 8.0f), 0);
        update(0);
    }

    public View.OnClickListener getOnMyClickListener() {
        return this.onMyClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.onMyClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setOnMyClickListener(View.OnClickListener onClickListener) {
        this.onMyClickListener = onClickListener;
    }

    public void update() {
        int i;
        TextView textView;
        int jCUnreadOrder = JCUIInterface.getInstance().getJCUnreadOrder();
        if (jCUnreadOrder > 0) {
            TextView textView2 = this.unreadTextView;
            textView2.setText("" + jCUnreadOrder);
            textView = this.unreadTextView;
            i = 0;
        } else {
            textView = this.unreadTextView;
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void update(int i) {
        TextView textView;
        int i2;
        if (i > 0) {
            TextView textView2 = this.unreadTextView;
            textView2.setText("" + i);
            textView = this.unreadTextView;
            i2 = 0;
        } else {
            textView = this.unreadTextView;
            i2 = 8;
        }
        textView.setVisibility(i2);
    }
}
