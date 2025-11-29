package p477jc.imui.messages;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import p477jc.imui.commons.models.IMessage;

/* renamed from: jc.imui.messages.MessageList */
/* loaded from: classes.dex */
public class MessageList extends RecyclerView implements GestureDetector.OnGestureListener {
    private MsgListAdapter mAdapter;
    private Context mContext;
    private final GestureDetector mGestureDetector;
    private int mMaxHeight;
    private MessageListStyle mMsgListStyle;
    private ScrollMoreListener mScrollMoreListener;
    private final Runnable measureAndLayout;

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public MessageList(Context context) {
        this(context, null);
    }

    public MessageList(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MessageList(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.measureAndLayout = new Runnable() { // from class: jc.imui.messages.MessageList.1
            @Override // java.lang.Runnable
            public void run() {
                MessageList messageList = MessageList.this;
                messageList.measure(View.MeasureSpec.makeMeasureSpec(messageList.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(MessageList.this.getHeight(), 1073741824));
                MessageList messageList2 = MessageList.this;
                messageList2.layout(messageList2.getLeft(), MessageList.this.getTop(), MessageList.this.getRight(), MessageList.this.getBottom());
            }
        };
        parseStyle(context, attributeSet);
        this.mGestureDetector = new GestureDetector(context, this);
    }

    private void parseStyle(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        this.mMsgListStyle = MessageListStyle.parse(context, attributeSet);
    }

    public <MESSAGE extends IMessage> void setAdapter(MsgListAdapter<MESSAGE> msgListAdapter) {
        this.mAdapter = msgListAdapter;
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(false);
        setItemAnimator(defaultItemAnimator);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, true);
        linearLayoutManager.setStackFromEnd(true);
        setLayoutManager(linearLayoutManager);
        msgListAdapter.setLayoutManager(linearLayoutManager);
        msgListAdapter.setStyle(this.mContext, this.mMsgListStyle);
        this.mScrollMoreListener = new ScrollMoreListener(linearLayoutManager, msgListAdapter);
        addOnScrollListener(this.mScrollMoreListener);
        super.setAdapter((RecyclerView.Adapter) msgListAdapter);
    }

    public void forbidScrollToRefresh(boolean z) {
        this.mScrollMoreListener.forbidScrollToRefresh(z);
    }

    public void setSendBubbleDrawable(int i) {
        this.mMsgListStyle.setSendBubbleDrawable(i);
    }

    public void setSendBubbleColor(int i) {
        this.mMsgListStyle.setSendBubbleColor(i);
    }

    public void setSendBubblePressedColor(int i) {
        this.mMsgListStyle.setSendBubblePressedColor(i);
    }

    public void setSendBubbleTextSize(float f) {
        this.mMsgListStyle.setSendBubbleTextSize(f);
    }

    public void setSendBubbleTextColor(int i) {
        this.mMsgListStyle.setSendBubbleTextColor(i);
    }

    public void setSendBubblePadding(int i, int i2, int i3, int i4) {
        this.mMsgListStyle.setSendBubblePadding(i, i2, i3, i4);
    }

    public void setReceiveBubbleDrawable(int i) {
        this.mMsgListStyle.setReceiveBubbleDrawable(i);
    }

    public void setReceiveBubbleColor(int i) {
        this.mMsgListStyle.setReceiveBubbleColor(i);
    }

    public void setReceiveBubblePressedColor(int i) {
        this.mMsgListStyle.setReceiveBubblePressedColor(i);
    }

    public void setReceiveBubbleTextSize(float f) {
        this.mMsgListStyle.setReceiveBubbleTextSize(f);
    }

    public void setReceiveBubbleTextColor(int i) {
        this.mMsgListStyle.setReceiveBubbleTextColor(i);
    }

    public void setReceiveBubblePadding(int i, int i2, int i3, int i4) {
        this.mMsgListStyle.setReceiveBubblePadding(i, i2, i3, i4);
    }

    public void setDateTextSize(float f) {
        this.mMsgListStyle.setDateTextSize(f);
    }

    public void setDateTextColor(int i) {
        this.mMsgListStyle.setDateTextColor(i);
    }

    public void setDatePadding(int i, int i2, int i3, int i4) {
        this.mMsgListStyle.setDatePadding(i, i2, i3, i4);
    }

    public void setDateBgCornerRadius(int i) {
        this.mMsgListStyle.setDateBgCornerRadius(i);
    }

    public void setDateBgColor(int i) {
        this.mMsgListStyle.setDateBgColor(i);
    }

    public void setEventTextColor(int i) {
        this.mMsgListStyle.setEventTextColor(i);
    }

    public void setEventTextSize(float f) {
        this.mMsgListStyle.setEventTextSize(f);
    }

    public void setAvatarWidth(int i) {
        this.mMsgListStyle.setAvatarWidth(i);
    }

    public void setAvatarHeight(int i) {
        this.mMsgListStyle.setAvatarHeight(i);
    }

    public void setAvatarRadius(int i) {
        this.mMsgListStyle.setAvatarRadius(i);
    }

    public void setShowSenderDisplayName(boolean z) {
        this.mMsgListStyle.setShowSenderDisplayName(z);
    }

    public void setShowReceiverDisplayName(boolean z) {
        this.mMsgListStyle.setShowReceiverDisplayName(z);
    }

    public void setDisplayNameTextSize(float f) {
        this.mMsgListStyle.setDisplayNameTextSize(f);
    }

    public void setDisplayNameTextColor(int i) {
        this.mMsgListStyle.setDisplayNameTextColor(i);
    }

    public void setDisplayNamePadding(int i, int i2, int i3, int i4) {
        this.mMsgListStyle.setDisplayNamePadding(i, i2, i3, i4);
    }

    public void setDisplayNameEmsNumber(int i) {
        this.mMsgListStyle.setDisplayNameEmsNumber(i);
    }

    public void setSendVoiceDrawable(int i) {
        this.mMsgListStyle.setSendVoiceDrawable(i);
    }

    public void setReceiveVoiceDrawable(int i) {
        this.mMsgListStyle.setReceiveVoiceDrawable(i);
    }

    public void setPlaySendVoiceAnim(int i) {
        this.mMsgListStyle.setPlaySendVoiceAnim(i);
    }

    public void setPlayReceiveVoiceAnim(int i) {
        this.mMsgListStyle.setPlayReceiveVoiceAnim(i);
    }

    public void setBubbleMaxWidth(float f) {
        this.mMsgListStyle.setBubbleMaxWidth(f);
    }

    public void setSendingProgressDrawable(String str, String str2) {
        this.mMsgListStyle.setSendingProgressDrawable(getResources().getDrawable(getResources().getIdentifier(str, "drawable", str2)));
    }

    public void setSendingIndeterminateDrawable(String str, String str2) {
        this.mMsgListStyle.setSendingIndeterminateDrawable(getResources().getDrawable(getResources().getIdentifier(str, "drawable", str2)));
    }

    public void setLineSpacingExtra(int i) {
        this.mMsgListStyle.setLineSpacingExtra(i);
    }

    public void setLineSpacingMultiplier(float f) {
        this.mMsgListStyle.setLineSpacingMultiplier(f);
    }

    public void setEventBgColor(int i) {
        this.mMsgListStyle.setEventBgColor(i);
    }

    public void setEventPadding(int i, int i2, int i3, int i4) {
        this.mMsgListStyle.setEventTextPadding(i, i2, i3, i4);
    }

    public void setEventLineSpacingExtra(int i) {
        this.mMsgListStyle.setEventLineSpacingExtra(i);
    }

    public void setEventBgCornerRadius(int i) {
        this.mMsgListStyle.setEventBgCornerRadius(i);
    }

    public void setVideoDurationTextColor(int i) {
        this.mMsgListStyle.setVideoDurationTextColor(i);
    }

    public void setVideoDurationTextSize(float f) {
        this.mMsgListStyle.setVideoDurationTextSize(f);
    }

    public void setVideoMessageRadius(int i) {
        this.mMsgListStyle.setVideoMessageRadius(i);
    }

    public void setPhotoMessageRadius(int i) {
        this.mMsgListStyle.setPhotoMessageRadius(i);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (Math.abs(f2) <= 4000.0f) {
            return false;
        }
        this.mAdapter.setScrolling(true);
        return false;
    }

    @Override // android.support.p022v7.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.measureAndLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Log.d("ChatView", "onLayout height = " + i4);
        if (this.mMaxHeight == 0) {
            this.mMaxHeight = i4;
        }
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }
}
