package com.tencent.qcloud.tim.uikit.modules.group.member;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.component.TitleBarLayout;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout;
import com.tencent.qcloud.tim.uikit.utils.PopWindowUtil;

/* loaded from: classes.dex */
public class GroupMemberManagerLayout extends LinearLayout implements IGroupMemberLayout {
    private GroupMemberManagerAdapter mAdapter;
    private AlertDialog mDialog;
    private GroupInfo mGroupInfo;
    private IGroupMemberRouter mGroupMemberManager;
    private TitleBarLayout mTitleBar;

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public void setParentLayout(Object obj) {
    }

    public GroupMemberManagerLayout(Context context) {
        super(context);
        init();
    }

    public GroupMemberManagerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public GroupMemberManagerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        inflate(getContext(), C4267R.C4270layout.group_member_layout, this);
        this.mTitleBar = (TitleBarLayout) findViewById(C4267R.C4269id.group_member_title_bar);
        this.mTitleBar.setTitle("管理", ITitleBarLayout.POSITION.RIGHT);
        this.mTitleBar.getRightIcon().setVisibility(8);
        this.mTitleBar.setOnRightClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupMemberManagerLayout.this.buildPopMenu();
            }
        });
        this.mAdapter = new GroupMemberManagerAdapter();
        this.mAdapter.setMemberChangedCallback(new IGroupMemberChangedCallback() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.2
            @Override // com.tencent.qcloud.tim.uikit.modules.group.member.IGroupMemberChangedCallback
            public void onMemberRemoved(GroupMemberInfo groupMemberInfo) {
                TitleBarLayout titleBarLayout = GroupMemberManagerLayout.this.mTitleBar;
                titleBarLayout.setTitle("群成员(" + GroupMemberManagerLayout.this.mGroupInfo.getMemberDetails().size() + ")", ITitleBarLayout.POSITION.MIDDLE);
            }
        });
        ((GridView) findViewById(C4267R.C4269id.group_all_members)).setAdapter((ListAdapter) this.mAdapter);
    }

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public TitleBarLayout getTitleBar() {
        return this.mTitleBar;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout
    public void setDataSource(GroupInfo groupInfo) {
        this.mGroupInfo = groupInfo;
        this.mAdapter.setDataSource(groupInfo);
        if (groupInfo != null) {
            TitleBarLayout titleBarLayout = this.mTitleBar;
            titleBarLayout.setTitle("群成员(" + groupInfo.getMemberDetails().size() + ")", ITitleBarLayout.POSITION.MIDDLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildPopMenu() {
        if (this.mGroupInfo != null) {
            AlertDialog alertDialog = this.mDialog;
            if (alertDialog == null) {
                this.mDialog = PopWindowUtil.buildFullScreenDialog((Activity) getContext());
                View inflate = inflate(getContext(), C4267R.C4270layout.group_member_pop_menu, null);
                inflate.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        GroupMemberManagerLayout.this.mDialog.dismiss();
                    }
                });
                ((Button) inflate.findViewById(C4267R.C4269id.add_group_member)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GroupMemberManagerLayout.this.mGroupMemberManager != null) {
                            GroupMemberManagerLayout.this.mGroupMemberManager.forwardAddMember(GroupMemberManagerLayout.this.mGroupInfo);
                        }
                        GroupMemberManagerLayout.this.mDialog.dismiss();
                    }
                });
                Button button = (Button) inflate.findViewById(C4267R.C4269id.remove_group_member);
                if (!this.mGroupInfo.isOwner()) {
                    button.setVisibility(8);
                }
                button.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GroupMemberManagerLayout.this.mGroupMemberManager != null) {
                            GroupMemberManagerLayout.this.mGroupMemberManager.forwardDeleteMember(GroupMemberManagerLayout.this.mGroupInfo);
                        }
                        GroupMemberManagerLayout.this.mDialog.dismiss();
                    }
                });
                ((Button) inflate.findViewById(C4267R.C4269id.cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberManagerLayout.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        GroupMemberManagerLayout.this.mDialog.dismiss();
                    }
                });
                this.mDialog.setContentView(inflate);
                return;
            }
            alertDialog.show();
        }
    }

    public void setRouter(IGroupMemberRouter iGroupMemberRouter) {
        this.mGroupMemberManager = iGroupMemberRouter;
    }
}
