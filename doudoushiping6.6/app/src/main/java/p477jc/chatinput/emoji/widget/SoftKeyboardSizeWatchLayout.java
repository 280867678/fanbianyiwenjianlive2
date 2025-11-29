package p477jc.chatinput.emoji.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: jc.chatinput.emoji.widget.SoftKeyboardSizeWatchLayout */
/* loaded from: classes.dex */
public class SoftKeyboardSizeWatchLayout extends RelativeLayout {
    private Context mContext;
    private List<OnResizeListener> mListenerList;
    private int mOldh = -1;
    private int mNowh = -1;
    protected int mScreenHeight = 0;
    protected boolean mIsSoftKeyboardPop = false;

    /* renamed from: jc.chatinput.emoji.widget.SoftKeyboardSizeWatchLayout$OnResizeListener */
    /* loaded from: classes.dex */
    public interface OnResizeListener {
        void OnSoftClose();

        void OnSoftPop(int i);
    }

    public SoftKeyboardSizeWatchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: jc.chatinput.emoji.widget.SoftKeyboardSizeWatchLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                ((Activity) SoftKeyboardSizeWatchLayout.this.mContext).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                if (SoftKeyboardSizeWatchLayout.this.mScreenHeight == 0) {
                    SoftKeyboardSizeWatchLayout.this.mScreenHeight = rect.bottom;
                }
                SoftKeyboardSizeWatchLayout softKeyboardSizeWatchLayout = SoftKeyboardSizeWatchLayout.this;
                softKeyboardSizeWatchLayout.mNowh = softKeyboardSizeWatchLayout.mScreenHeight - rect.bottom;
                if (!(SoftKeyboardSizeWatchLayout.this.mOldh == -1 || SoftKeyboardSizeWatchLayout.this.mNowh == SoftKeyboardSizeWatchLayout.this.mOldh)) {
                    if (SoftKeyboardSizeWatchLayout.this.mNowh > 0) {
                        SoftKeyboardSizeWatchLayout softKeyboardSizeWatchLayout2 = SoftKeyboardSizeWatchLayout.this;
                        softKeyboardSizeWatchLayout2.mIsSoftKeyboardPop = true;
                        if (softKeyboardSizeWatchLayout2.mListenerList != null) {
                            for (OnResizeListener onResizeListener : SoftKeyboardSizeWatchLayout.this.mListenerList) {
                                onResizeListener.OnSoftPop(SoftKeyboardSizeWatchLayout.this.mNowh);
                            }
                        }
                    } else {
                        SoftKeyboardSizeWatchLayout softKeyboardSizeWatchLayout3 = SoftKeyboardSizeWatchLayout.this;
                        softKeyboardSizeWatchLayout3.mIsSoftKeyboardPop = false;
                        if (softKeyboardSizeWatchLayout3.mListenerList != null) {
                            for (OnResizeListener onResizeListener2 : SoftKeyboardSizeWatchLayout.this.mListenerList) {
                                onResizeListener2.OnSoftClose();
                            }
                        }
                    }
                }
                SoftKeyboardSizeWatchLayout softKeyboardSizeWatchLayout4 = SoftKeyboardSizeWatchLayout.this;
                softKeyboardSizeWatchLayout4.mOldh = softKeyboardSizeWatchLayout4.mNowh;
            }
        });
    }

    public boolean isSoftKeyboardPop() {
        return this.mIsSoftKeyboardPop;
    }

    public void addOnResizeListener(OnResizeListener onResizeListener) {
        if (this.mListenerList == null) {
            this.mListenerList = new ArrayList();
        }
        this.mListenerList.add(onResizeListener);
    }
}
