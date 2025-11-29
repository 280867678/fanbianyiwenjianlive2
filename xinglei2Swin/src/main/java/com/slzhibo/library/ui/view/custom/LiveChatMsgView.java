package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.widget.ScrollTextView;
import com.slzhibo.library.ui.view.widget.ScrollTextViewForGrade;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class LiveChatMsgView extends LinearLayout {
    private String liveTitle;
    private Disposable liveTitleTimeOutTimer;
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

    public LiveChatMsgView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        setOrientation(1);
        LinearLayout.inflate(context, R.layout.fq_layout_chat_msg_view, this);
        this.mContext = context;
        this.rlLiveTitleBg = (RelativeLayout) findViewById(R.id.rl_live_title_bg);
        this.tvLiveTitle = (TextView) findViewById(R.id.tv_live_title);
        this.mRecycleChatMsg = (RecyclerView) findViewById(R.id.rv_chat_msg);
        this.tvUnreadMsg = (TextView) findViewById(R.id.tv_unread_msg);
        this.tvUserGrade = (ScrollTextViewForGrade) findViewById(R.id.tv_user_grade);
        this.tvUserName = (ScrollTextView) findViewById(R.id.tv_user_name);
        initMsgAdapter();
        initListener();
    }

    private void initMsgAdapter() {
        this.msgListAdapter = new ChatMsgListAdapter(R.layout.fq_recycle_item_chat_list);
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.mRecycleChatMsg.setLayoutManager(linearLayoutManager);
        this.mRecycleChatMsg.setHasFixedSize(true);
        this.mRecycleChatMsg.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.mRecycleChatMsg.setAdapter(this.msgListAdapter);
        this.msgListAdapter.bindToRecyclerView(this.mRecycleChatMsg);
    }

    private void initListener() {
        this.mRecycleChatMsg.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (recyclerView.canScrollVertically(1) == null) {
                    LiveChatMsgView.this.tvUnreadMsg.setVisibility(4);
                }
            }
        });
        this.tvUnreadMsg.setOnClickListener(new -$$Lambda$LiveChatMsgView$4PE0FwySNu3Gh8qqbDRJus6A9uE(this));
    }

    public /* synthetic */ void lambda$initListener$0$LiveChatMsgView(View view) {
        this.tvUnreadMsg.setVisibility(4);
        this.mRecycleChatMsg.scrollToPosition(this.msgListAdapter.getItemCount() - 1);
    }

    public void setOnChatMsgItemClickListener(OnItemClickListener onItemClickListener) {
        this.msgListAdapter.setOnItemClickListener(onItemClickListener);
    }

    public void addChatMsg(ChatEntity chatEntity) {
        this.msgListAdapter.addMsg(chatEntity);
        if (this.tvUnreadMsg.getVisibility() != null && this.mRecycleChatMsg.canScrollVertically(1) != null) {
            this.tvUnreadMsg.setVisibility(0);
        }
    }

    public void addChatMsgList(List<ChatEntity> list) {
        this.msgListAdapter.addMsgs(list);
        if (this.tvUnreadMsg.getVisibility() != null && this.mRecycleChatMsg.canScrollVertically(1) != null) {
            this.tvUnreadMsg.setVisibility(0);
        }
    }

    public void clearChatMsg() {
        BaseQuickAdapter baseQuickAdapter = this.msgListAdapter;
        if (baseQuickAdapter != null && baseQuickAdapter.getData() != null) {
            this.msgListAdapter.getData().clear();
            this.msgListAdapter.notifyDataSetChanged();
        }
    }

    public void setUserGradeInfo(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(getResources().getString(R.string.fq_live_join_notify_nobility));
        str2 = stringBuilder.toString();
        this.tvUserGrade.setText(str);
        this.tvUserName.setText(str2);
    }

    public void setChatMsgBigSize(boolean z) {
        this.msgListAdapter.setTextSize(z);
        LayoutParams layoutParams = (LayoutParams) this.mRecycleChatMsg.getLayoutParams();
        layoutParams.height = z ? ScreenUtils.getScreenHeight() / 2 : SizeUtils.dp2px(180.0f);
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

    public void updateGuardTypeItemDataByUid(String str, int i) {
        Observable.just(this.msgListAdapter.getData()).map(new -$$Lambda$LiveChatMsgView$PMOydd5bLoihY8iPgWOeqNq3M_Q(str, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateGuardTypeItemDataByUid$1(String str, int i, List list) throws Exception {
        for (ChatEntity chatEntity : list) {
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setGuardType(i);
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateNobilityTypeItemDataByUid(String str, int i) {
        Observable.just(this.msgListAdapter.getData()).map(new -$$Lambda$LiveChatMsgView$KlFw_SVyvAEXxB2ikcjAyqQZlQ8(str, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateNobilityTypeItemDataByUid$2(String str, int i, List list) throws Exception {
        for (ChatEntity chatEntity : list) {
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setNobilityType(i);
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateRoleItemDataByUid(String str, String str2) {
        Observable.just(this.msgListAdapter.getData()).map(new -$$Lambda$LiveChatMsgView$-Wwmt-Q-qyBJ5TW7fBhh6-24WWk(str, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateRoleItemDataByUid$3(String str, String str2, List list) throws Exception {
        for (ChatEntity chatEntity : list) {
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setRole(str2);
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateAttentionAnchor(boolean z) {
        Observable.just(this.msgListAdapter.getData()).map(new -$$Lambda$LiveChatMsgView$9mQQ8bXlOstjDbGNw8jElhMo25w(this, z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                LiveChatMsgView.this.msgListAdapter.notifyDataSetChanged();
            }
        });
    }

    public /* synthetic */ Boolean lambda$updateAttentionAnchor$4$LiveChatMsgView(boolean z, List list) throws Exception {
        for (ChatEntity chatEntity : list) {
            if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId()) && chatEntity.getMsgType() == 18 && z) {
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setTargetId(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(this.mContext.getString(R.string.fq_home_btn_attention_yes));
                chatEntity.setMsgType(18);
            }
        }
        return Boolean.valueOf(true);
    }

    public void setLiveTitle(String str) {
        this.liveTitle = str;
        this.tvLiveTitle.setText(this.mContext.getString(R.string.fq_text_live_title, new Object[]{str}));
        this.rlLiveTitleBg.setVisibility(0);
        this.liveTitleTimeOutTimer = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$LiveChatMsgView$G62o1QmLgg-lJrwN-qh-l6oMYaI());
    }

    public /* synthetic */ void lambda$setLiveTitle$5$LiveChatMsgView(Long l) throws Exception {
        this.rlLiveTitleBg.setVisibility(4);
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public void onRelease() {
        clearChatMsg();
        Disposable disposable = this.liveTitleTimeOutTimer;
        if (disposable != null && !disposable.isDisposed()) {
            this.liveTitleTimeOutTimer.dispose();
            this.liveTitleTimeOutTimer = null;
        }
    }
}
