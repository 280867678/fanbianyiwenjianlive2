package p477jc.imui.messages;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.JCUtil;
import java.util.List;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.ViewHolder;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.imui.messages.BaseMessageViewHolder */
/* loaded from: classes.dex */
public abstract class BaseMessageViewHolder<MESSAGE extends IMessage> extends ViewHolder<MESSAGE> {
    protected MsgListAdapter.OnAvatarClickListener<MESSAGE> mAvatarClickListener;
    protected Context mContext;
    protected List<MsgListAdapter.Wrapper> mData;
    protected float mDensity;
    protected ImageLoader mImageLoader;
    protected boolean mIsSelected;
    protected MediaPlayer mMediaPlayer;
    protected MsgListAdapter.OnMsgClickListener<MESSAGE> mMsgClickListener;
    protected MsgListAdapter.OnMsgLongClickListener<MESSAGE> mMsgLongClickListener;
    protected MsgListAdapter.OnMsgStatusViewClickListener<MESSAGE> mMsgStatusViewClickListener;
    protected int mPosition;
    protected boolean mScroll;

    public BaseMessageViewHolder(View view) {
        super(view);
    }

    public void resetViewLayout(final TextView textView, final int i) {
        if (textView != null) {
            textView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: jc.imui.messages.BaseMessageViewHolder.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    textView.getViewTreeObserver().removeOnPreDrawListener(this);
                    int lineCount = textView.getLineCount();
                    Layout layout = textView.getLayout();
                    if (layout == null) {
                        return true;
                    }
                    String charSequence = textView.getText().toString();
                    TextPaint paint = textView.getPaint();
                    float lineWidth = layout.getLineWidth(lineCount - 1);
                    int minWidth = textView.getMinWidth();
                    int maxWidth = textView.getMaxWidth();
                    textView.getWidth();
                    textView.getHeight();
                    if (lineCount == 1) {
                        int i2 = i;
                        if (i2 + lineWidth > minWidth && i2 + lineWidth < maxWidth) {
                            textView.setPadding(0, 0, i2, 0);
                        } else if (lineWidth + i > maxWidth) {
                            textView.setPadding(0, 0, 0, JCUtil.getStringHeight(charSequence, paint));
                        } else {
                            textView.setPadding(0, 0, 0, 0);
                        }
                    } else if (lineWidth + i > maxWidth) {
                        textView.setPadding(0, 0, 0, JCUtil.getStringHeight(charSequence, paint));
                    } else {
                        textView.setPadding(0, 0, 0, 0);
                    }
                    return true;
                }
            });
        }
    }
}
