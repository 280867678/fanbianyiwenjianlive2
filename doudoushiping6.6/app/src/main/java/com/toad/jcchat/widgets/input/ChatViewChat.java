package com.toad.jcchat.widgets.input;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.widgets.input.ChatInputViewChat;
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
public class ChatViewChat extends RelativeLayout {

    /* renamed from: a */
    private MessageList f48612a;

    /* renamed from: b */
    private ChatInputViewChat f48613b;

    /* renamed from: c */
    private RecordVoiceButton f48614c;

    /* renamed from: d */
    private PullToRefreshLayout f48615d;

    /* renamed from: e */
    private ImageButton f48616e;

    public ChatViewChat(Context context) {
        super(context);
    }

    public ChatViewChat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChatViewChat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public void m25387a() {
        this.f48612a = (MessageList) findViewById(C13465R.C13468id.msg_list);
        this.f48613b = (ChatInputViewChat) findViewById(C13465R.C13468id.chat_input);
        this.f48615d = (PullToRefreshLayout) findViewById(C13465R.C13468id.pull_to_refresh_layout);
        this.f48614c = this.f48613b.getRecordVoiceButton();
        this.f48616e = this.f48613b.getSelectAlbumBtn();
        PtrDefaultHeader ptrDefaultHeader = new PtrDefaultHeader(getContext());
        ptrDefaultHeader.setColorSchemeColors(getResources().getIntArray(C13465R.array.jccore_google_colors));
        ptrDefaultHeader.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ptrDefaultHeader.setPadding(0, DisplayUtil.dp2px(getContext(), 15.0f), 0, DisplayUtil.dp2px(getContext(), 10.0f));
        ptrDefaultHeader.setPtrFrameLayout(this.f48615d);
        this.f48612a.setHasFixedSize(true);
        this.f48615d.setLoadingMinTime(1000);
        this.f48615d.setDurationToCloseHeader(1500);
        this.f48615d.setHeaderView(ptrDefaultHeader);
        this.f48615d.addPtrUIHandler(ptrDefaultHeader);
        this.f48615d.setPinContent(true);
        this.f48612a.setShowReceiverDisplayName(true);
        this.f48612a.setShowSenderDisplayName(true);
    }

    /* renamed from: a */
    public void m25386a(ChatInputViewChat.ChatInputModel chatInputModel) {
        C14014a aVar;
        CustomMenuEventListener customMenuEventListener;
        if (chatInputModel == ChatInputViewChat.ChatInputModel.MODELA) {
            this.f48613b.m25443a(chatInputModel);
            aVar = this.f48613b.getMenuManager();
            aVar.m25374a(Menu.newBuilder().customize(true).setBottom(Menu.TAG_CAMERA, Menu.TAG_GALLERY, Menu.TAG_EMOJI).build());
            customMenuEventListener = new CustomMenuEventListener() { // from class: com.toad.jcchat.widgets.input.ChatViewChat.1
                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public void onMenuFeatureVisibilityChanged(int i, String str, MenuFeature menuFeature) {
                }

                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public boolean onMenuItemClick(String str, MenuItem menuItem) {
                    return true;
                }
            };
        } else {
            this.f48613b.m25443a(chatInputModel);
            aVar = this.f48613b.getMenuManager();
            aVar.m25374a(Menu.newBuilder().customize(true).setBottom(Menu.TAG_CAMERA, Menu.TAG_GALLERY).build());
            customMenuEventListener = new CustomMenuEventListener() { // from class: com.toad.jcchat.widgets.input.ChatViewChat.2
                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public void onMenuFeatureVisibilityChanged(int i, String str, MenuFeature menuFeature) {
                }

                @Override // p477jc.chatinput.listener.CustomMenuEventListener
                public boolean onMenuItemClick(String str, MenuItem menuItem) {
                    return true;
                }
            };
        }
        aVar.m25375a(customMenuEventListener);
    }

    public ChatInputViewChat getChatInputView() {
        return this.f48613b;
    }

    public MessageList getMessageListView() {
        return this.f48612a;
    }

    public PullToRefreshLayout getPtrLayout() {
        return this.f48615d;
    }

    public ImageButton getSelectAlbumBtn() {
        return this.f48616e;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public void setAdapter(MsgListAdapter msgListAdapter) {
        this.f48612a.setAdapter(msgListAdapter);
    }

    public void setCameraCaptureFile(String str, String str2) {
        this.f48613b.setCameraCaptureFile(str, str2);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.f48612a.setLayoutManager(layoutManager);
    }

    public void setMenuClickListener(OnMenuClickListener onMenuClickListener) {
        this.f48613b.setMenuClickListener(onMenuClickListener);
    }

    public void setMsgListHeight(boolean z) {
    }

    public void setOnCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener) {
        this.f48613b.setOnCameraCallbackListener(onCameraCallbackListener);
    }

    public void setOnTouchEditTextListener(OnClickEditTextListener onClickEditTextListener) {
        this.f48613b.setOnClickEditTextListener(onClickEditTextListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f48612a.setOnTouchListener(onTouchListener);
    }

    public void setRecordVoiceFile(String str, String str2) {
        this.f48614c.setVoiceFilePath(str, str2);
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.f48613b.setRecordVoiceListener(recordVoiceListener);
    }
}
