package com.tencent.qcloud.tim.uikit.modules.group.member;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.base.IUIKitCallBack;
import com.tencent.qcloud.tim.uikit.component.TitleBarLayout;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoProvider;
import com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout;
import com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteAdapter;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.List;

/* loaded from: classes.dex */
public class GroupMemberDeleteLayout extends LinearLayout implements IGroupMemberLayout {
    private GroupMemberDeleteAdapter mAdapter;
    private List<GroupMemberInfo> mDelMembers;
    private GroupInfo mGroupInfo;
    private ListView mMembers;
    private TitleBarLayout mTitleBar;

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public void setParentLayout(Object obj) {
    }

    public GroupMemberDeleteLayout(Context context) {
        super(context);
        init();
    }

    public GroupMemberDeleteLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public GroupMemberDeleteLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        inflate(getContext(), C4267R.C4270layout.group_member_del_layout, this);
        this.mTitleBar = (TitleBarLayout) findViewById(C4267R.C4269id.group_member_title_bar);
        this.mTitleBar.setTitle("移除", ITitleBarLayout.POSITION.RIGHT);
        this.mTitleBar.setTitle("移除成员", ITitleBarLayout.POSITION.MIDDLE);
        this.mTitleBar.getRightTitle().setTextColor(-16776961);
        this.mTitleBar.getRightIcon().setVisibility(8);
        this.mTitleBar.setOnRightClickListener(new View$OnClickListenerC45341());
        this.mAdapter = new GroupMemberDeleteAdapter();
        this.mAdapter.setOnSelectChangedListener(new GroupMemberDeleteAdapter.OnSelectChangedListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteLayout.2
            @Override // com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteAdapter.OnSelectChangedListener
            public void onSelectChanged(List<GroupMemberInfo> list) {
                GroupMemberDeleteLayout.this.mDelMembers = list;
                if (GroupMemberDeleteLayout.this.mDelMembers.size() > 0) {
                    TitleBarLayout titleBarLayout = GroupMemberDeleteLayout.this.mTitleBar;
                    titleBarLayout.setTitle("移除（" + GroupMemberDeleteLayout.this.mDelMembers.size() + "）", ITitleBarLayout.POSITION.RIGHT);
                    return;
                }
                GroupMemberDeleteLayout.this.mTitleBar.setTitle("移除", ITitleBarLayout.POSITION.RIGHT);
            }
        });
        this.mMembers = (ListView) findViewById(C4267R.C4269id.group_del_members);
        this.mMembers.setAdapter((ListAdapter) this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteLayout$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC45341 implements View.OnClickListener {
        View$OnClickListenerC45341() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GroupInfoProvider groupInfoProvider = new GroupInfoProvider();
            groupInfoProvider.loadGroupInfo(GroupMemberDeleteLayout.this.mGroupInfo);
            groupInfoProvider.removeGroupMembers(GroupMemberDeleteLayout.this.mDelMembers, new IUIKitCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteLayout.1.1
                @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
                public void onSuccess(Object obj) {
                    ToastUtil.toastLongMessage("删除成员成功");
                    GroupMemberDeleteLayout.this.post(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteLayout.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GroupMemberDeleteLayout.this.mTitleBar.setTitle("移除", ITitleBarLayout.POSITION.RIGHT);
                            GroupMemberDeleteLayout.this.mAdapter.clear();
                            GroupMemberDeleteLayout.this.mAdapter.notifyDataSetChanged();
                        }
                    });
                }

                @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
                public void onError(String str, int i, String str2) {
                    ToastUtil.toastLongMessage("删除成员失败:" + i + ContainerUtils.KEY_VALUE_DELIMITER + str2);
                }
            });
        }
    }

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public TitleBarLayout getTitleBar() {
        return this.mTitleBar;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout
    public void setDataSource(GroupInfo groupInfo) {
        this.mGroupInfo = groupInfo;
        this.mAdapter.setDataSource(groupInfo.getMemberDetails());
    }
}
