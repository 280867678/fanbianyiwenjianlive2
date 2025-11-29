package p477jc.imui.messages;

import android.graphics.drawable.AnimationDrawable;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p477jc.imui.commons.models.IMessage;

/* renamed from: jc.imui.messages.ViewHolderController */
/* loaded from: classes.dex */
public class ViewHolderController {
    private static ViewHolderController mInstance = new ViewHolderController();
    private boolean mIsSender;
    private ReplayVoiceListener mListener;
    private IMessage mMsg;
    private int mReceiveDrawable;
    private int mSendDrawable;
    private HashMap<Integer, ImageView> mData = new LinkedHashMap();
    private int mLastPlayPosition = -1;

    /* renamed from: jc.imui.messages.ViewHolderController$ReplayVoiceListener */
    /* loaded from: classes.dex */
    interface ReplayVoiceListener {
        void replayVoice();
    }

    private ViewHolderController() {
    }

    public static ViewHolderController getInstance() {
        return mInstance;
    }

    public void addView(int i, ImageView imageView) {
        this.mData.put(Integer.valueOf(i), imageView);
    }

    public void setLastPlayPosition(int i, boolean z) {
        this.mLastPlayPosition = i;
        this.mIsSender = z;
    }

    public int getLastPlayPosition() {
        return this.mLastPlayPosition;
    }

    public void notifyAnimStop() {
        ImageView imageView = this.mData.get(Integer.valueOf(this.mLastPlayPosition));
        if (imageView != null) {
            try {
                ((AnimationDrawable) imageView.getDrawable()).stop();
                if (this.mIsSender) {
                    imageView.setImageResource(this.mSendDrawable);
                } else {
                    imageView.setImageResource(this.mReceiveDrawable);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void remove(int i) {
        HashMap<Integer, ImageView> hashMap = this.mData;
        if (hashMap != null && hashMap.size() > 0) {
            this.mData.remove(Integer.valueOf(i));
        }
    }

    public void setMessage(IMessage iMessage) {
        this.mMsg = iMessage;
    }

    public IMessage getMessage() {
        return this.mMsg;
    }

    public void setReplayVoiceListener(ReplayVoiceListener replayVoiceListener) {
        this.mListener = replayVoiceListener;
    }

    public void replayVoice() {
        this.mListener.replayVoice();
    }

    public void release() {
        this.mData.clear();
        this.mData = null;
    }

    public void setDrawable(int i, int i2) {
        this.mSendDrawable = i;
        this.mReceiveDrawable = i2;
    }
}
