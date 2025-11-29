package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3640as;
import com.blankj.utilcode.util.C3645av;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.ChatEntity;
import com.tomatolive.library.p400ui.adapter.ChatMsgListAdapter;
import com.tomatolive.library.p400ui.view.divider.RVDividerListMsg;
import com.tomatolive.library.p400ui.view.widget.ScrollTextView;
import com.tomatolive.library.p400ui.view.widget.ScrollTextViewForGrade;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.LiveChatMsgView */
/* loaded from: classes5.dex */
public class LiveChatMsgView extends LinearLayout {
    private ImageView ivYearSkinCowFont;
    private String liveTitle;
    private AbstractC17789b liveTitleTimeOutTimer;
    private Context mContext;
    private RecyclerView mRecycleChatMsg;
    private ChatMsgListAdapter msgListAdapter;
    private RelativeLayout rlLiveTitleBg;
    private TextView tvLiveTitle;
    private TextView tvUnreadMsg;
    private ScrollTextViewForGrade tvUserGrade;
    private ScrollTextView tvUserName;

    public LiveChatMsgView(Context context) {
        super(context);
        initView(context);
    }

    public LiveChatMsgView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        setOrientation(1);
        inflate(context, C14375R.C14379layout.fq_layout_chat_msg_view, this);
        this.mContext = context;
        this.rlLiveTitleBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_live_title_bg);
        this.tvLiveTitle = (TextView) findViewById(C14375R.C14378id.tv_live_title);
        this.ivYearSkinCowFont = (ImageView) findViewById(C14375R.C14378id.iv_year_skin_cow_font);
        this.mRecycleChatMsg = (RecyclerView) findViewById(C14375R.C14378id.rv_chat_msg);
        this.tvUnreadMsg = (TextView) findViewById(C14375R.C14378id.tv_unread_msg);
        this.tvUserGrade = (ScrollTextViewForGrade) findViewById(C14375R.C14378id.tv_user_grade);
        this.tvUserName = (ScrollTextView) findViewById(C14375R.C14378id.tv_user_name);
        initMsgAdapter();
        initListener();
        if (AppUtils.isEnableNewYearSkin()) {
            this.tvLiveTitle.setBackgroundResource(C14375R.C14377drawable.fq_shape_live_title_bg_year_skin);
            this.ivYearSkinCowFont.setVisibility(0);
            return;
        }
        this.tvLiveTitle.setBackgroundResource(C14375R.C14377drawable.fq_shape_live_title_bg);
        this.ivYearSkinCowFont.setVisibility(8);
    }

    private void initMsgAdapter() {
        this.msgListAdapter = new ChatMsgListAdapter(C14375R.C14379layout.fq_recycle_item_chat_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.mRecycleChatMsg.setLayoutManager(linearLayoutManager);
        this.mRecycleChatMsg.setHasFixedSize(true);
        this.mRecycleChatMsg.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.mRecycleChatMsg.setAdapter(this.msgListAdapter);
        this.msgListAdapter.bindToRecyclerView(this.mRecycleChatMsg);
    }

    private void initListener() {
        this.mRecycleChatMsg.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tomatolive.library.ui.view.custom.LiveChatMsgView.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (!recyclerView.canScrollVertically(1)) {
                    LiveChatMsgView.this.tvUnreadMsg.setVisibility(4);
                }
            }
        });
        this.tvUnreadMsg.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$tXtngGTSUXJHxzVMKYDLvk_Dgv4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveChatMsgView.this.lambda$initListener$0$LiveChatMsgView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LiveChatMsgView(View view) {
        this.tvUnreadMsg.setVisibility(4);
        this.mRecycleChatMsg.scrollToPosition(this.msgListAdapter.getItemCount() - 1);
    }

    public void setOnChatMsgItemClickListener(ChatMsgListAdapter.OnItemClickListener onItemClickListener) {
        this.msgListAdapter.setOnItemClickListener(onItemClickListener);
    }

    public void addChatMsg(ChatEntity chatEntity) {
        this.msgListAdapter.addMsg(chatEntity);
        if (this.tvUnreadMsg.getVisibility() != 0 && this.mRecycleChatMsg.canScrollVertically(1)) {
            this.tvUnreadMsg.setVisibility(0);
        }
    }

    public void addChatMsgList(List<ChatEntity> list) {
        this.msgListAdapter.addMsgs(list);
        if (this.tvUnreadMsg.getVisibility() != 0 && this.mRecycleChatMsg.canScrollVertically(1)) {
            this.tvUnreadMsg.setVisibility(0);
        }
    }

    public void clearChatMsg() {
        ChatMsgListAdapter chatMsgListAdapter = this.msgListAdapter;
        if (chatMsgListAdapter != null && chatMsgListAdapter.getData() != null) {
            this.msgListAdapter.getData().clear();
            this.msgListAdapter.notifyDataSetChanged();
        }
    }

    public void setUserGradeInfo(String str, String str2) {
        this.tvUserGrade.setText(str);
        this.tvUserName.setText(str2 + ConstantUtils.PLACEHOLDER_STR_ONE + getResources().getString(C14375R.string.fq_live_join_notify_nobility));
    }

    public void setChatMsgBigSize(boolean z) {
        this.msgListAdapter.setTextSize(z);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mRecycleChatMsg.getLayoutParams();
        layoutParams.height = z ? C3640as.m59057b() / 2 : C3645av.m59017a(180.0f);
        this.mRecycleChatMsg.setLayoutParams(layoutParams);
        if (!z) {
            this.mRecycleChatMsg.scrollToPosition(this.msgListAdapter.getItemCount() - 1);
        }
        float f = 18.0f;
        this.tvUserGrade.updateSize(z ? 18.0f : 12.0f);
        ScrollTextView scrollTextView = this.tvUserName;
        if (!z) {
            f = 12.0f;
        }
        scrollTextView.updateSize(f);
    }

    public void updateGuardTypeItemDataByUid(final String str, final int i) {
        AbstractC18590z.m15369a(this.msgListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$Nirr3KN8YP5UCmOPYlazXQ2bKSY
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return LiveChatMsgView.lambda$updateGuardTypeItemDataByUid$1(str, i, (List) obj);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.custom.LiveChatMsgView.2
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$updateGuardTypeItemDataByUid$1(String str, int i, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it2.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setGuardType(i);
            }
        }
        return true;
    }

    public void updateNobilityTypeItemDataByUid(final String str, final int i) {
        AbstractC18590z.m15369a(this.msgListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$udD6U00ERqk8n-V0O77Wn0Yn9jE
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return LiveChatMsgView.lambda$updateNobilityTypeItemDataByUid$2(str, i, (List) obj);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.custom.LiveChatMsgView.3
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$updateNobilityTypeItemDataByUid$2(String str, int i, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it2.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setNobilityType(i);
            }
        }
        return true;
    }

    public void updateRoleItemDataByUid(final String str, final String str2) {
        AbstractC18590z.m15369a(this.msgListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$4ULDxMUYEmMPGPro1FNHl7rwASM
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return LiveChatMsgView.lambda$updateRoleItemDataByUid$3(str, str2, (List) obj);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.custom.LiveChatMsgView.4
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$updateRoleItemDataByUid$3(String str, String str2, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it2.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setRole(str2);
            }
        }
        return true;
    }

    public void updateAttentionAnchor(final boolean z) {
        AbstractC18590z.m15369a(this.msgListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$DuLoP6cW5wTNacNZaH59_Rz-U8Y
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return LiveChatMsgView.this.lambda$updateAttentionAnchor$4$LiveChatMsgView(z, (List) obj);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.custom.LiveChatMsgView.5
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    public /* synthetic */ Boolean lambda$updateAttentionAnchor$4$LiveChatMsgView(boolean z, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it2.next();
            if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId()) && chatEntity.getMsgType() == 18 && z) {
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setTargetId(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(this.mContext.getString(C14375R.string.fq_home_btn_attention_yes));
                chatEntity.setMsgType(18);
            }
        }
        return true;
    }

    public void setLiveTitle(String str) {
        this.liveTitle = str;
        this.tvLiveTitle.setText(this.mContext.getString(C14375R.string.fq_text_live_title, str));
        this.rlLiveTitleBg.setVisibility(0);
        this.liveTitleTimeOutTimer = AbstractC18590z.m15326b(10L, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveChatMsgView$X8BPlguNpW6iT7qxsGBG-ipkQCg
            @Override // io.reactivex.p468c.AbstractC17773g
            public final void accept(Object obj) {
                LiveChatMsgView.this.lambda$setLiveTitle$5$LiveChatMsgView((Long) obj);
            }
        });
    }

    public /* synthetic */ void lambda$setLiveTitle$5$LiveChatMsgView(Long l) throws Exception {
        this.rlLiveTitleBg.setVisibility(4);
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public void onRelease() {
        clearChatMsg();
        AbstractC17789b bVar = this.liveTitleTimeOutTimer;
        if (bVar != null && !bVar.isDisposed()) {
            this.liveTitleTimeOutTimer.dispose();
            this.liveTitleTimeOutTimer = null;
        }
    }
}
