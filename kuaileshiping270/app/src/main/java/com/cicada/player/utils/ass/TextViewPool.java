package com.cicada.player.utils.ass;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class TextViewPool {
    public Context mContext;
    public List<TextView> idelTextViewList = new ArrayList();
    public List<TextView> busyTextViewList = new ArrayList();

    public TextViewPool(Context context) {
        this.mContext = context;
    }

    public TextView obtain() {
        TextView textView;
        if (this.idelTextViewList.isEmpty()) {
            textView = new AssTextView(this.mContext);
        } else {
            textView = this.idelTextViewList.get(0);
        }
        this.busyTextViewList.add(textView);
        return textView;
    }

    public void recycle(TextView textView) {
        if (textView != null) {
            ViewGroup viewGroup = (ViewGroup) textView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(textView);
            }
            this.busyTextViewList.remove(textView);
            this.idelTextViewList.add(textView);
        }
    }
}
