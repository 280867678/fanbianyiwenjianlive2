package com.tencent.qcloud.tim.uikit.modules.contact;

import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.imsdk.TIMFriendshipManager;
import com.tencent.imsdk.TIMGroupManager;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.ext.group.TIMGroupBaseInfo;
import com.tencent.imsdk.friendship.TIMFriend;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.component.CustomLinearLayoutManager;
import com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.widget.C4303IndexBar;
import com.tencent.qcloud.tim.uikit.component.indexlib.suspension.SuspensionDecoration;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberInfo;
import com.tencent.qcloud.tim.uikit.utils.BackgroundTasks;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import com.tencent.qcloud.tim.uikit.utils.ThreadHelper;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ContactListView extends LinearLayout {
    private static final String INDEX_STRING_TOP = "↑";
    private static final String TAG = "ContactListView";
    private ContactAdapter mAdapter;
    private ProgressBar mContactLoadingBar;
    private List<ContactItemBean> mData = new ArrayList();
    private SuspensionDecoration mDecoration;
    private GroupInfo mGroupInfo;
    private C4303IndexBar mIndexBar;
    private CustomLinearLayoutManager mManager;
    private RecyclerView mRv;
    private TextView mTvSideBarHint;

    /* loaded from: classes.dex */
    public static class DataSource {
        public static final int BLACK_LIST = 2;
        public static final int CONTACT_LIST = 4;
        public static final int FRIEND_LIST = 1;
        public static final int GROUP_LIST = 3;
        public static final int UNKNOWN = -1;
    }

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void onItemClick(int i, ContactItemBean contactItemBean);
    }

    /* loaded from: classes.dex */
    public interface OnSelectChangedListener {
        void onSelectChanged(ContactItemBean contactItemBean, boolean z);
    }

    public ContactListView(Context context) {
        super(context);
        init();
    }

    public ContactListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ContactListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        inflate(getContext(), C4267R.C4270layout.contact_list, this);
        this.mRv = (RecyclerView) findViewById(C4267R.C4269id.contact_member_list);
        this.mManager = new CustomLinearLayoutManager(getContext());
        this.mRv.setLayoutManager(this.mManager);
        this.mAdapter = new ContactAdapter(this.mData);
        this.mRv.setAdapter(this.mAdapter);
        RecyclerView recyclerView = this.mRv;
        SuspensionDecoration suspensionDecoration = new SuspensionDecoration(getContext(), this.mData);
        this.mDecoration = suspensionDecoration;
        recyclerView.addItemDecoration(suspensionDecoration);
        this.mTvSideBarHint = (TextView) findViewById(C4267R.C4269id.contact_tvSideBarHint);
        this.mIndexBar = (C4303IndexBar) findViewById(C4267R.C4269id.contact_indexBar);
        this.mIndexBar.setPressedShowTextView(this.mTvSideBarHint).setNeedRealIndex(false).setLayoutManager(this.mManager);
        this.mContactLoadingBar = (ProgressBar) findViewById(C4267R.C4269id.contact_loading_bar);
    }

    public ContactAdapter getAdapter() {
        return this.mAdapter;
    }

    public void setDataSource(List<ContactItemBean> list) {
        this.mContactLoadingBar.setVisibility(8);
        this.mData = list;
        this.mAdapter.setDataSource(this.mData);
        this.mIndexBar.setSourceDatas(this.mData).invalidate();
        this.mDecoration.setDatas(this.mData);
    }

    public void setSingleSelectMode(boolean z) {
        this.mAdapter.setSingleSelectMode(z);
    }

    public void setOnSelectChangeListener(OnSelectChangedListener onSelectChangedListener) {
        this.mAdapter.setOnSelectChangedListener(onSelectChangedListener);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mAdapter.setOnItemClickListener(onItemClickListener);
    }

    public void loadDataSource(int i) {
        this.mContactLoadingBar.setVisibility(0);
        this.mData.clear();
        switch (i) {
            case 1:
                loadFriendListDataAsync();
                break;
            case 2:
                loadBlackListData();
                break;
            case 3:
                loadGroupListData();
                break;
            case 4:
                this.mData.add((ContactItemBean) new ContactItemBean(getResources().getString(C4267R.string.new_friend)).setTop(true).setBaseIndexTag("↑"));
                this.mData.add((ContactItemBean) new ContactItemBean(getResources().getString(C4267R.string.group)).setTop(true).setBaseIndexTag("↑"));
                this.mData.add((ContactItemBean) new ContactItemBean(getResources().getString(C4267R.string.blacklist)).setTop(true).setBaseIndexTag("↑"));
                loadFriendListDataAsync();
                break;
        }
        this.mAdapter.notifyDataSetChanged();
    }

    public void setGroupInfo(GroupInfo groupInfo) {
        this.mGroupInfo = groupInfo;
    }

    private void updateStatus(List<ContactItemBean> list) {
        boolean z;
        GroupInfo groupInfo = this.mGroupInfo;
        if (groupInfo != null) {
            List<GroupMemberInfo> memberDetails = groupInfo.getMemberDetails();
            if (memberDetails.size() > 0) {
                z = false;
                for (GroupMemberInfo groupMemberInfo : memberDetails) {
                    for (ContactItemBean contactItemBean : list) {
                        if (groupMemberInfo.getAccount().equals(contactItemBean.getId())) {
                            contactItemBean.setSelected(true);
                            contactItemBean.setEnable(false);
                            z = true;
                        }
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                BackgroundTasks.getInstance().runOnUiThread(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ContactListView.this.mAdapter.notifyDataSetChanged();
                    }
                });
            }
        }
    }

    private void loadFriendListDataAsync() {
        TUIKitLog.m5412i(TAG, "loadFriendListDataAsync");
        ThreadHelper.INST.execute(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.2
            @Override // java.lang.Runnable
            public void run() {
                TUIKitLog.m5412i(ContactListView.TAG, "queryFriendList");
                List<TIMFriend> queryFriendList = TIMFriendshipManager.getInstance().queryFriendList();
                if (queryFriendList == null) {
                    queryFriendList = new ArrayList<>();
                }
                String str = ContactListView.TAG;
                TUIKitLog.m5412i(str, "queryFriendList: " + queryFriendList.size());
                ContactListView.this.fillFriendListData(queryFriendList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillFriendListData(final List<TIMFriend> list) {
        BackgroundTasks.getInstance().runOnUiThread(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.3
            @Override // java.lang.Runnable
            public void run() {
                if (list.size() == 0) {
                    TIMFriendshipManager.getInstance().getFriendList(new TIMValueCallBack<List<TIMFriend>>() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.3.1
                        @Override // com.tencent.imsdk.TIMValueCallBack
                        public void onError(int i, String str) {
                            String str2 = ContactListView.TAG;
                            TUIKitLog.m5413e(str2, "getFriendList err code = " + i);
                            ContactListView.this.mContactLoadingBar.setVisibility(8);
                        }

                        public void onSuccess(List<TIMFriend> list2) {
                            if (list2 == null) {
                                list2 = new ArrayList<>();
                            }
                            String str = ContactListView.TAG;
                            TUIKitLog.m5412i(str, "getFriendList success result = " + list2.size());
                            ContactListView.this.assembleFriendListData(list2);
                        }
                    });
                } else {
                    ContactListView.this.assembleFriendListData(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void assembleFriendListData(List<TIMFriend> list) {
        for (TIMFriend tIMFriend : list) {
            ContactItemBean contactItemBean = new ContactItemBean();
            contactItemBean.covertTIMFriend(tIMFriend);
            this.mData.add(contactItemBean);
        }
        updateStatus(this.mData);
        setDataSource(this.mData);
    }

    private void loadBlackListData() {
        TUIKitLog.m5412i(TAG, "loadBlackListData");
        TIMFriendshipManager.getInstance().getBlackList(new TIMValueCallBack<List<TIMFriend>>() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.4
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str) {
                String str2 = ContactListView.TAG;
                TUIKitLog.m5413e(str2, "getBlackList err code = " + i + ", desc = " + str);
                ToastUtil.toastShortMessage("Error code = " + i + ", desc = " + str);
                ContactListView.this.mContactLoadingBar.setVisibility(8);
            }

            public void onSuccess(List<TIMFriend> list) {
                String str = ContactListView.TAG;
                TUIKitLog.m5412i(str, "getBlackList success: " + list.size());
                if (list.size() == 0) {
                    TUIKitLog.m5412i(ContactListView.TAG, "getBlackList success but no data");
                }
                ContactListView.this.mData.clear();
                for (TIMFriend tIMFriend : list) {
                    ContactItemBean contactItemBean = new ContactItemBean();
                    contactItemBean.covertTIMFriend(tIMFriend).setBlackList(true);
                    ContactListView.this.mData.add(contactItemBean);
                }
                ContactListView contactListView = ContactListView.this;
                contactListView.setDataSource(contactListView.mData);
            }
        });
    }

    private void loadGroupListData() {
        TUIKitLog.m5412i(TAG, "loadGroupListData");
        TIMGroupManager.getInstance().getGroupList(new TIMValueCallBack<List<TIMGroupBaseInfo>>() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactListView.5
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str) {
                String str2 = ContactListView.TAG;
                TUIKitLog.m5413e(str2, "getGroupList err code = " + i + ", desc = " + str);
                ToastUtil.toastShortMessage("Error code = " + i + ", desc = " + str);
                ContactListView.this.mContactLoadingBar.setVisibility(8);
            }

            public void onSuccess(List<TIMGroupBaseInfo> list) {
                String str = ContactListView.TAG;
                TUIKitLog.m5412i(str, "getGroupList success: " + list.size());
                if (list.size() == 0) {
                    TUIKitLog.m5412i(ContactListView.TAG, "getGroupList success but no data");
                }
                ContactListView.this.mData.clear();
                for (TIMGroupBaseInfo tIMGroupBaseInfo : list) {
                    ContactListView.this.mData.add(new ContactItemBean().covertTIMGroupBaseInfo(tIMGroupBaseInfo));
                }
                ContactListView contactListView = ContactListView.this;
                contactListView.setDataSource(contactListView.mData);
            }
        });
    }

    public List<ContactItemBean> getGroupData() {
        return this.mData;
    }
}
