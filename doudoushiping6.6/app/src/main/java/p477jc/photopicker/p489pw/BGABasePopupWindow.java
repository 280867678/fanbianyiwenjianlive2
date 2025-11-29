package p477jc.photopicker.p489pw;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0248v;
import android.view.KeyEvent;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: jc.photopicker.pw.BGABasePopupWindow */
/* loaded from: classes.dex */
public abstract class BGABasePopupWindow extends PopupWindow implements View.OnClickListener {
    protected Activity mActivity;
    protected View mAnchorView;
    protected View mWindowRootView;

    protected abstract void initView();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    protected abstract void processLogic();

    protected abstract void setListener();

    public abstract void show();

    public BGABasePopupWindow(Activity activity, @AbstractC0203aa int i, View view, int i2, int i3) {
        super(View.inflate(activity, i, null), i2, i3, true);
        init(activity, view);
        initView();
        setListener();
        processLogic();
    }

    private void init(Activity activity, View view) {
        getContentView().setOnKeyListener(new View.OnKeyListener() { // from class: jc.photopicker.pw.BGABasePopupWindow.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                BGABasePopupWindow.this.dismiss();
                return true;
            }
        });
        setBackgroundDrawable(new ColorDrawable(0));
        this.mAnchorView = view;
        this.mActivity = activity;
        this.mWindowRootView = activity.getWindow().peekDecorView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <VT extends View> VT findViewById(@AbstractC0248v int i) {
        return (VT) getContentView().findViewById(i);
    }
}
