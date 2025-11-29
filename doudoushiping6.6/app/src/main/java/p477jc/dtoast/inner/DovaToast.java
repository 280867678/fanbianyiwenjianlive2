package p477jc.dtoast.inner;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import com.tencent.rtmp.TXLiveConstants;
import p477jc.dtoast.DToast;
import p477jc.dtoast.DUtil;

/* renamed from: jc.dtoast.inner.DovaToast */
/* loaded from: classes3.dex */
public class DovaToast implements Cloneable, IToast {
    static long Count4BadTokenException;
    private View contentView;
    boolean isShowing;
    Context mContext;
    private int priority;
    private long timestamp;
    private int xOffset;
    private int yOffset;
    private int animation = 16973828;
    private int gravity = 81;
    private int width = -2;
    private int height = -2;
    private int duration = 2000;

    public DovaToast(@AbstractC0208af Context context) {
        this.mContext = context;
    }

    @Override // p477jc.dtoast.inner.IToast
    public void show() {
        assertContentViewNotNull();
        DovaTN.instance().add(this);
    }

    @Override // p477jc.dtoast.inner.IToast
    public void showLong() {
        setDuration(DToast.DURATION_LONG).show();
    }

    @Override // p477jc.dtoast.inner.IToast
    public void cancel() {
        DovaTN.instance().cancelAll();
    }

    public static void cancelAll() {
        DovaTN.instance().cancelAll();
    }

    public static void cancelActivityToast(Activity activity) {
        DovaTN.instance().cancelActivityToast(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WindowManager.LayoutParams getWMParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 8;
        layoutParams.format = -3;
        if (Build.VERSION.SDK_INT < 26 || !Settings.canDrawOverlays(this.mContext)) {
            layoutParams.type = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.height = this.height;
        layoutParams.width = this.width;
        layoutParams.windowAnimations = this.animation;
        layoutParams.gravity = this.gravity;
        layoutParams.x = this.xOffset;
        layoutParams.y = this.yOffset;
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WindowManager getWMManager() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        return (WindowManager) context.getApplicationContext().getSystemService("window");
    }

    public Context getContext() {
        return this.mContext;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setView(View view) {
        if (view == null) {
            DUtil.log("contentView cannot be null!");
            return this;
        }
        this.contentView = view;
        return this;
    }

    @Override // p477jc.dtoast.inner.IToast
    public View getView() {
        return assertContentViewNotNull();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getViewInternal() {
        return this.contentView;
    }

    private View assertContentViewNotNull() {
        if (this.contentView == null) {
            this.contentView = View.inflate(this.mContext, C1908R.C1912layout.jccore_layout_toast, null);
        }
        return this.contentView;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setDuration(int i) {
        this.duration = i;
        return this;
    }

    public int getDuration() {
        return this.duration;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setAnimation(int i) {
        this.animation = i;
        return this;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setGravity(int i, int i2, int i3) {
        this.gravity = i;
        this.xOffset = i2;
        this.yOffset = i3;
        return this;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setGravity(int i) {
        return setGravity(i, 0, 0);
    }

    public int getGravity() {
        return this.gravity;
    }

    public int getXOffset() {
        return this.xOffset;
    }

    public int getYOffset() {
        return this.yOffset;
    }

    public int getPriority() {
        return this.priority;
    }

    @Override // p477jc.dtoast.inner.IToast
    public DovaToast setPriority(int i) {
        this.priority = i;
        return this;
    }

    @Override // p477jc.dtoast.inner.IToast
    public IToast setText(int i, String str) {
        TextView textView = (TextView) assertContentViewNotNull().findViewById(i);
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DovaToast setTimestamp(long j) {
        this.timestamp = j;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isShowing() {
        View view;
        return this.isShowing && (view = this.contentView) != null && view.isShown();
    }

    public static boolean isBadChoice() {
        return Count4BadTokenException >= 5;
    }

    public DovaToast clone() {
        DovaToast dovaToast;
        CloneNotSupportedException e;
        try {
            dovaToast = (DovaToast) super.clone();
            try {
                dovaToast.mContext = this.mContext;
                dovaToast.contentView = this.contentView;
                dovaToast.duration = this.duration;
                dovaToast.animation = this.animation;
                dovaToast.gravity = this.gravity;
                dovaToast.height = this.height;
                dovaToast.width = this.width;
                dovaToast.xOffset = this.xOffset;
                dovaToast.yOffset = this.yOffset;
                dovaToast.priority = this.priority;
            } catch (CloneNotSupportedException e2) {
                e = e2;
                e.printStackTrace();
                return dovaToast;
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
            dovaToast = null;
        }
        return dovaToast;
    }
}
