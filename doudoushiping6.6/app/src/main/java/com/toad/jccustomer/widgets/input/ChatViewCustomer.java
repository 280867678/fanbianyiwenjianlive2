package com.toad.jccustomer.widgets.input;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.widgets.input.ChatInputViewCustomer;
import p477jc.chatinput.listener.CustomMenuEventListener;
import p477jc.chatinput.listener.OnCameraCallbackListener;
import p477jc.chatinput.listener.OnClickEditTextListener;
import p477jc.chatinput.listener.OnMenuClickListener;
import p477jc.chatinput.listener.RecordVoiceListener;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.view.MenuFeature;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.record.RecordVoiceButton;
import p477jc.imui.messages.MessageList;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.messages.ptr.PtrDefaultHeader;
import p477jc.imui.messages.ptr.PullToRefreshLayout;
import p477jc.imui.utils.DisplayUtil;

/* loaded from: classes5.dex */
public class ChatViewCustomer extends RelativeLayout {
    public ChatInputViewCustomer mChatInput;
    public MessageList mMsgList;
    public PullToRefreshLayout mPtrLayout;
    public RecordVoiceButton mRecordVoiceBtn;
    public ImageButton mSelectAlbumIb;

    public ChatViewCustomer(Context context) {
        super(context);
    }

    public ChatViewCustomer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChatViewCustomer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ChatInputViewCustomer getChatInputView() {
        return this.mChatInput;
    }

    public MessageList getMessageListView() {
        return this.mMsgList;
    }

    public PullToRefreshLayout getPtrLayout() {
        return this.mPtrLayout;
    }

    public ImageButton getSelectAlbumBtn() {
        return this.mSelectAlbumIb;
    }

    public void initModel(ChatInputViewCustomer.ChatInputModel chatInputModel) {
        MenuManagerCustomer menuManagerCustomer;
        CustomMenuEventListener customMenuEventListener;
        if (chatInputModel == ChatInputViewCustomer.ChatInputModel.MODELA) {
            this.mChatInput.initModul(chatInputModel);
            menuManagerCustomer = this.mChatInput.getMenuManager();
            menuManagerCustomer.setMenu(Menu.newBuilder().customize(true).setBottom(Menu.TAG_CAMERA, Menu.TAG_GALLERY, Menu.TAG_EMOJI).build());
            customMenuEventListener = new CustomMenuEventListener() { // from class: com.toad.jccustomer.widgets.input.ChatViewCustomer.1
                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public void onMenuFeatureVisibilityChanged(int i, String str, MenuFeature menuFeature) {
                }

                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public boolean onMenuItemClick(String str, MenuItem menuItem) {
                    return true;
                }
            };
        } else {
            this.mChatInput.initModul(chatInputModel);
            menuManagerCustomer = this.mChatInput.getMenuManager();
            menuManagerCustomer.setMenu(Menu.newBuilder().customize(true).setBottom(Menu.TAG_CAMERA, Menu.TAG_GALLERY).build());
            customMenuEventListener = new CustomMenuEventListener() { // from class: com.toad.jccustomer.widgets.input.ChatViewCustomer.2
                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public void onMenuFeatureVisibilityChanged(int i, String str, MenuFeature menuFeature) {
                }

                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public boolean onMenuItemClick(String str, MenuItem menuItem) {
                    return true;
                }
            };
        }
        menuManagerCustomer.setCustomMenuClickListener(customMenuEventListener);
    }

    public void initModule() {
        this.mMsgList = (MessageList) findViewById(C14030R.C14033id.msg_list);
        this.mChatInput = (ChatInputViewCustomer) findViewById(C14030R.C14033id.chat_input);
        this.mPtrLayout = (PullToRefreshLayout) findViewById(C14030R.C14033id.pull_to_refresh_layout);
        this.mRecordVoiceBtn = this.mChatInput.getRecordVoiceButton();
        this.mSelectAlbumIb = this.mChatInput.getSelectAlbumBtn();
        PtrDefaultHeader ptrDefaultHeader = new PtrDefaultHeader(getContext());
        ptrDefaultHeader.setColorSchemeColors(getResources().getIntArray(C14030R.array.jccore_google_colors));
        ptrDefaultHeader.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ptrDefaultHeader.setPadding(0, DisplayUtil.dp2px(getContext(), 15.0f), 0, DisplayUtil.dp2px(getContext(), 10.0f));
        ptrDefaultHeader.setPtrFrameLayout(this.mPtrLayout);
        this.mMsgList.setHasFixedSize(true);
        this.mPtrLayout.setLoadingMinTime(1000);
        this.mPtrLayout.setDurationToCloseHeader(1500);
        this.mPtrLayout.setHeaderView(ptrDefaultHeader);
        this.mPtrLayout.addPtrUIHandler(ptrDefaultHeader);
        this.mPtrLayout.setPinContent(true);
        this.mMsgList.setShowReceiverDisplayName(true);
        this.mMsgList.setShowSenderDisplayName(true);
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public void setAdapter(MsgListAdapter msgListAdapter) {
        this.mMsgList.setAdapter(msgListAdapter);
    }

    public void setCameraCaptureFile(String str, String str2) {
        this.mChatInput.setCameraCaptureFile(str, str2);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.mMsgList.setLayoutManager(layoutManager);
    }

    public void setMenuClickListener(OnMenuClickListener onMenuClickListener) {
        this.mChatInput.setMenuClickListener(onMenuClickListener);
    }

    public void setMsgListHeight(boolean z) {
    }

    public void setOnCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener) {
        this.mChatInput.setOnCameraCallbackListener(onCameraCallbackListener);
    }

    public void setOnTouchEditTextListener(OnClickEditTextListener onClickEditTextListener) {
        this.mChatInput.setOnClickEditTextListener(onClickEditTextListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mMsgList.setOnTouchListener(onTouchListener);
    }

    public void setRecordVoiceFile(String str, String str2) {
        this.mRecordVoiceBtn.setVoiceFilePath(str, str2);
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.mChatInput.setRecordVoiceListener(recordVoiceListener);
    }
}
