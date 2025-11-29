package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMFriendshipManager;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMUserProfile;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.conversation.ConversationManager;
import com.wasai.apk.R;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.bean.MessageBean;
import com.wasai.apk.bean.UnReadBean;
import com.wasai.apk.bean.UnReadMessageBean;
import com.wasai.apk.p426a.MessageRecyclerAdapter2;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p435im.ImNotifyManager;
import com.wasai.apk.view.recycle.SwipeItemLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MsgFragment extends BaseFragment implements TIMMessageListener, Runnable {
    private MessageRecyclerAdapter2 mAdapter;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_msg;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        final SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        smartRefreshLayout.m6557b(true);
        smartRefreshLayout.mo6527i(false);
        smartRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.MsgFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                MsgFragment.this.getAllConversations();
                smartRefreshLayout.mo6530d(700);
                IMHelper.m4416b();
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        recyclerView.addOnItemTouchListener(new SwipeItemLayout.C6125b(getActivity()));
        recyclerView.setLayoutManager(linearLayoutManager);
        this.mAdapter = new MessageRecyclerAdapter2(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.setClearListener(new MainActivity.AbstractC5039a() { // from class: com.wasai.apk.fragment.MsgFragment.2
                @Override // com.wasai.apk.activity.MainActivity.AbstractC5039a
                /* renamed from: a */
                public void mo4128a() {
                    MsgFragment.this.getAllConversations();
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        getAllConversations();
        TIMManager.getInstance().addMessageListener(this);
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        TIMManager.getInstance().removeMessageListener(this);
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.setUnReadBeanListener(new OnCommonListener<UnReadBean<UnReadMessageBean>>() { // from class: com.wasai.apk.fragment.MsgFragment.3
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(UnReadBean<UnReadMessageBean> unReadBean) {
                    if (MsgFragment.this.mAdapter != null) {
                        MsgFragment.this.mAdapter.m5002a(unReadBean);
                    }
                }
            });
        }
        getAllConversations();
    }

    public void getAllConversations() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        SparseArray sparseArray = new SparseArray();
        List<TIMConversation> conversationList = ConversationManager.getInstance().getConversationList();
        if (conversationList == null || conversationList.size() <= 0) {
            this.mAdapter.m5001a(arrayList);
            return;
        }
        for (TIMConversation tIMConversation : conversationList) {
            if (!TextUtils.isEmpty(tIMConversation.getPeer()) && TextUtils.isDigitsOnly(tIMConversation.getPeer()) && tIMConversation.getType() == TIMConversationType.C2C) {
                MessageBean messageBean = new MessageBean();
                messageBean.unReadCount = tIMConversation.getUnreadMessageNum();
                TIMMessage lastMsg = tIMConversation.getLastMsg();
                if (lastMsg != null) {
                    messageBean.lastMessage = ImNotifyManager.m3944a(lastMsg);
                    messageBean.t_create_time = lastMsg.timestamp();
                }
                String peer = tIMConversation.getPeer();
                int parseInt = Integer.parseInt(peer);
                if (sparseArray.get(parseInt, "") != null) {
                    messageBean.t_id = peer;
                    arrayList2.add(peer);
                    arrayList.add(messageBean);
                    sparseArray.put(parseInt, null);
                }
            }
        }
        if (arrayList2.size() == size) {
            this.mAdapter.m5001a(arrayList);
        } else {
            getOtherUserInfo(arrayList2, arrayList);
        }
    }

    private void getOtherUserInfo(List<String> list, final List<MessageBean> list2) {
        TIMFriendshipManager.getInstance().getUsersProfile(list, true, new TIMValueCallBack<List<TIMUserProfile>>() { // from class: com.wasai.apk.fragment.MsgFragment.4
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str) {
                if (MsgFragment.this.isAdded()) {
                    MsgFragment.this.mAdapter.m5001a(list2);
                }
            }

            /* renamed from: a */
            public void onSuccess(List<TIMUserProfile> list3) {
                if (MsgFragment.this.isAdded() && list3 != null && list3.size() > 0) {
                    for (TIMUserProfile tIMUserProfile : list3) {
                        for (int i = 0; i < list2.size(); i++) {
                            MessageBean messageBean = (MessageBean) list2.get(i);
                            if (tIMUserProfile.getIdentifier().equals(messageBean.t_id)) {
                                messageBean.nickName = tIMUserProfile.getNickName();
                                messageBean.headImg = tIMUserProfile.getFaceUrl();
                            }
                        }
                    }
                    MsgFragment.this.mAdapter.m5001a(list2);
                }
            }
        });
    }

    private void delayGetConversation() {
        if (getActivity() != null) {
            this.mContext.getWindow().getDecorView().removeCallbacks(this);
            this.mContext.getWindow().getDecorView().postDelayed(this, 500L);
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        getAllConversations();
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        getAllConversations();
    }
}
