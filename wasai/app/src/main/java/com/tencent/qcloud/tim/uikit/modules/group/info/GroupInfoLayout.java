package com.tencent.qcloud.tim.uikit.modules.group.info;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMGroupManager;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.base.IUIKitCallBack;
import com.tencent.qcloud.tim.uikit.component.LineControllerView;
import com.tencent.qcloud.tim.uikit.component.SelectionActivity;
import com.tencent.qcloud.tim.uikit.component.TitleBarLayout;
import com.tencent.qcloud.tim.uikit.component.dialog.TUIKitDialog;
import com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout;
import com.tencent.qcloud.tim.uikit.modules.group.member.IGroupMemberRouter;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public class GroupInfoLayout extends LinearLayout implements View.OnClickListener, IGroupMemberLayout {
    private static final String TAG = "GroupInfoLayout";
    private Button mDissolveBtn;
    private LineControllerView mGroupIDView;
    private LineControllerView mGroupIcon;
    private GroupInfo mGroupInfo;
    private LineControllerView mGroupNameView;
    private LineControllerView mGroupNotice;
    private LineControllerView mGroupTypeView;
    private LineControllerView mJoinTypeView;
    private ArrayList<String> mJoinTypes = new ArrayList<>();
    private GroupInfoAdapter mMemberAdapter;
    private IGroupMemberRouter mMemberPreviewListener;
    private LineControllerView mMemberView;
    private LineControllerView mNickView;
    private GroupInfoPresenter mPresenter;
    private TitleBarLayout mTitleBar;
    private LineControllerView mTopSwitchView;

    @Override // com.tencent.qcloud.tim.uikit.modules.group.interfaces.IGroupMemberLayout
    public void setDataSource(GroupInfo groupInfo) {
    }

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public void setParentLayout(Object obj) {
    }

    public GroupInfoLayout(Context context) {
        super(context);
        init();
    }

    public GroupInfoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public GroupInfoLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        inflate(getContext(), C4267R.C4270layout.group_info_layout, this);
        this.mTitleBar = (TitleBarLayout) findViewById(C4267R.C4269id.group_info_title_bar);
        this.mTitleBar.getRightGroup().setVisibility(8);
        this.mTitleBar.setTitle(getResources().getString(C4267R.string.group_detail), ITitleBarLayout.POSITION.MIDDLE);
        this.mTitleBar.setOnLeftClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((Activity) GroupInfoLayout.this.getContext()).finish();
            }
        });
        this.mMemberView = (LineControllerView) findViewById(C4267R.C4269id.group_member_bar);
        this.mMemberView.setOnClickListener(this);
        this.mMemberView.setCanNav(true);
        this.mMemberAdapter = new GroupInfoAdapter();
        ((GridView) findViewById(C4267R.C4269id.group_members)).setAdapter((ListAdapter) this.mMemberAdapter);
        this.mGroupTypeView = (LineControllerView) findViewById(C4267R.C4269id.group_type_bar);
        this.mGroupIDView = (LineControllerView) findViewById(C4267R.C4269id.group_account);
        this.mGroupNameView = (LineControllerView) findViewById(C4267R.C4269id.group_name);
        this.mGroupNameView.setOnClickListener(this);
        this.mGroupNameView.setCanNav(true);
        this.mGroupIcon = (LineControllerView) findViewById(C4267R.C4269id.group_icon);
        this.mGroupIcon.setOnClickListener(this);
        this.mGroupIcon.setCanNav(false);
        this.mGroupNotice = (LineControllerView) findViewById(C4267R.C4269id.group_notice);
        this.mGroupNotice.setOnClickListener(this);
        this.mGroupNotice.setCanNav(true);
        this.mJoinTypeView = (LineControllerView) findViewById(C4267R.C4269id.join_type_bar);
        this.mJoinTypeView.setOnClickListener(this);
        this.mJoinTypeView.setCanNav(true);
        this.mJoinTypes.addAll(Arrays.asList(getResources().getStringArray(C4267R.array.group_join_type)));
        this.mNickView = (LineControllerView) findViewById(C4267R.C4269id.self_nickname_bar);
        this.mNickView.setOnClickListener(this);
        this.mNickView.setCanNav(true);
        this.mTopSwitchView = (LineControllerView) findViewById(C4267R.C4269id.chat_to_top_switch);
        this.mTopSwitchView.setCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                GroupInfoLayout.this.mPresenter.setTopConversation(z);
            }
        });
        this.mDissolveBtn = (Button) findViewById(C4267R.C4269id.group_dissolve_button);
        this.mDissolveBtn.setOnClickListener(this);
        this.mPresenter = new GroupInfoPresenter(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mGroupInfo == null) {
            TUIKitLog.m5413e(TAG, "mGroupInfo is NULL");
        } else if (view.getId() == C4267R.C4269id.group_member_bar) {
            IGroupMemberRouter iGroupMemberRouter = this.mMemberPreviewListener;
            if (iGroupMemberRouter != null) {
                iGroupMemberRouter.forwardListMember(this.mGroupInfo);
            }
        } else if (view.getId() == C4267R.C4269id.group_name) {
            Bundle bundle = new Bundle();
            bundle.putString("title", getResources().getString(C4267R.string.modify_group_name));
            bundle.putString(TUIKitConstants.Selection.INIT_CONTENT, this.mGroupNameView.getContent());
            bundle.putInt(TUIKitConstants.Selection.LIMIT, 20);
            SelectionActivity.startTextSelection((Activity) getContext(), bundle, new SelectionActivity.OnResultReturnListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.3
                @Override // com.tencent.qcloud.tim.uikit.component.SelectionActivity.OnResultReturnListener
                public void onReturn(Object obj) {
                    GroupInfoLayout.this.mPresenter.modifyGroupName(obj.toString());
                    GroupInfoLayout.this.mGroupNameView.setContent(obj.toString());
                }
            });
        } else if (view.getId() == C4267R.C4269id.group_icon) {
            String format = String.format("https://picsum.photos/id/%d/200/200", Integer.valueOf(new Random().nextInt(AidConstants.EVENT_REQUEST_STARTED)));
            TIMGroupManager.ModifyGroupInfoParam modifyGroupInfoParam = new TIMGroupManager.ModifyGroupInfoParam(this.mGroupInfo.getId());
            modifyGroupInfoParam.setFaceUrl(format);
            TIMGroupManager.getInstance().modifyGroupInfo(modifyGroupInfoParam, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.4
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str) {
                    String str2 = GroupInfoLayout.TAG;
                    TUIKitLog.m5413e(str2, "modify group icon failed, code:" + i + "|desc:" + str);
                    ToastUtil.toastLongMessage("修改群头像失败, code = " + i + ", info = " + str);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    ToastUtil.toastLongMessage("修改群头像成功");
                }
            });
        } else if (view.getId() == C4267R.C4269id.group_notice) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", getResources().getString(C4267R.string.modify_group_notice));
            bundle2.putString(TUIKitConstants.Selection.INIT_CONTENT, this.mGroupNotice.getContent());
            bundle2.putInt(TUIKitConstants.Selection.LIMIT, 200);
            SelectionActivity.startTextSelection((Activity) getContext(), bundle2, new SelectionActivity.OnResultReturnListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.5
                @Override // com.tencent.qcloud.tim.uikit.component.SelectionActivity.OnResultReturnListener
                public void onReturn(Object obj) {
                    GroupInfoLayout.this.mPresenter.modifyGroupNotice(obj.toString());
                    GroupInfoLayout.this.mGroupNotice.setContent(obj.toString());
                }
            });
        } else if (view.getId() == C4267R.C4269id.self_nickname_bar) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("title", getResources().getString(C4267R.string.modify_nick_name_in_goup));
            bundle3.putString(TUIKitConstants.Selection.INIT_CONTENT, this.mNickView.getContent());
            bundle3.putInt(TUIKitConstants.Selection.LIMIT, 20);
            SelectionActivity.startTextSelection((Activity) getContext(), bundle3, new SelectionActivity.OnResultReturnListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.6
                @Override // com.tencent.qcloud.tim.uikit.component.SelectionActivity.OnResultReturnListener
                public void onReturn(Object obj) {
                    GroupInfoLayout.this.mPresenter.modifyMyGroupNickname(obj.toString());
                    GroupInfoLayout.this.mNickView.setContent(obj.toString());
                }
            });
        } else if (view.getId() == C4267R.C4269id.join_type_bar) {
            if (this.mGroupTypeView.getContent().equals("聊天室")) {
                ToastUtil.toastLongMessage("加入聊天室为自动审批，暂不支持修改");
                return;
            }
            Bundle bundle4 = new Bundle();
            bundle4.putString("title", getResources().getString(C4267R.string.group_join_type));
            bundle4.putStringArrayList(TUIKitConstants.Selection.LIST, this.mJoinTypes);
            bundle4.putInt(TUIKitConstants.Selection.DEFAULT_SELECT_ITEM_INDEX, this.mGroupInfo.getJoinType());
            SelectionActivity.startListSelection((Activity) getContext(), bundle4, new SelectionActivity.OnResultReturnListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.7
                @Override // com.tencent.qcloud.tim.uikit.component.SelectionActivity.OnResultReturnListener
                public void onReturn(Object obj) {
                    Integer num = (Integer) obj;
                    GroupInfoLayout.this.mPresenter.modifyGroupInfo(num.intValue(), 3);
                    GroupInfoLayout.this.mJoinTypeView.setContent((String) GroupInfoLayout.this.mJoinTypes.get(num.intValue()));
                }
            });
        } else if (view.getId() != C4267R.C4269id.group_dissolve_button) {
        } else {
            if (!this.mGroupInfo.isOwner() || this.mGroupInfo.getGroupType().equals(TUIKitConstants.GroupType.TYPE_PRIVATE)) {
                new TUIKitDialog(getContext()).builder().setCancelable(true).setCancelOutside(true).setTitle("您确认退出该群？").setDialogWidth(0.75f).setPositiveButton("确定", new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.11
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GroupInfoLayout.this.mPresenter.quitGroup();
                    }
                }).setNegativeButton("取消", new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.10
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                    }
                }).show();
            } else {
                new TUIKitDialog(getContext()).builder().setCancelable(true).setCancelOutside(true).setTitle("您确认解散该群?").setDialogWidth(0.75f).setPositiveButton("确定", new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GroupInfoLayout.this.mPresenter.deleteGroup();
                    }
                }).setNegativeButton("取消", new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                    }
                }).show();
            }
        }
    }

    public void setGroupId(String str) {
        this.mPresenter.loadGroupInfo(str, new IUIKitCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfoLayout.12
            @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
            public void onError(String str2, int i, String str3) {
            }

            @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
            public void onSuccess(Object obj) {
                GroupInfoLayout.this.setGroupInfo((GroupInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupInfo(GroupInfo groupInfo) {
        if (groupInfo != null) {
            this.mGroupInfo = groupInfo;
            this.mGroupNameView.setContent(groupInfo.getGroupName());
            this.mGroupIDView.setContent(groupInfo.getId());
            this.mGroupNotice.setContent(groupInfo.getNotice());
            LineControllerView lineControllerView = this.mMemberView;
            lineControllerView.setContent(groupInfo.getMemberCount() + "人");
            this.mMemberAdapter.setDataSource(groupInfo);
            this.mGroupTypeView.setContent(convertGroupText(groupInfo.getGroupType()));
            this.mJoinTypeView.setContent(this.mJoinTypes.get(groupInfo.getJoinType()));
            this.mNickView.setContent(this.mPresenter.getNickName());
            this.mTopSwitchView.setChecked(this.mGroupInfo.isTopChat());
            this.mDissolveBtn.setText(C4267R.string.dissolve);
            if (this.mGroupInfo.isOwner()) {
                this.mGroupNotice.setVisibility(0);
                this.mJoinTypeView.setVisibility(0);
                if (this.mGroupInfo.getGroupType().equals(TUIKitConstants.GroupType.TYPE_PRIVATE)) {
                    this.mDissolveBtn.setText(C4267R.string.exit_group);
                    return;
                }
                return;
            }
            this.mGroupNotice.setVisibility(8);
            this.mJoinTypeView.setVisibility(8);
            this.mDissolveBtn.setText(C4267R.string.exit_group);
        }
    }

    private String convertGroupText(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return TextUtils.equals(str, TUIKitConstants.GroupType.TYPE_PRIVATE) ? "讨论组" : TextUtils.equals(str, TUIKitConstants.GroupType.TYPE_PUBLIC) ? "公开群" : TextUtils.equals(str, TUIKitConstants.GroupType.TYPE_CHAT_ROOM) ? "聊天室" : "";
    }

    public void onGroupInfoModified(Object obj, int i) {
        if (i != 17) {
            switch (i) {
                case 1:
                    ToastUtil.toastLongMessage(getResources().getString(C4267R.string.modify_group_name_success));
                    this.mGroupNameView.setContent(obj.toString());
                    return;
                case 2:
                    this.mGroupNotice.setContent(obj.toString());
                    ToastUtil.toastLongMessage(getResources().getString(C4267R.string.modify_group_notice_success));
                    return;
                case 3:
                    this.mJoinTypeView.setContent(this.mJoinTypes.get(((Integer) obj).intValue()));
                    return;
                default:
                    return;
            }
        } else {
            ToastUtil.toastLongMessage(getResources().getString(C4267R.string.modify_nickname_success));
            this.mNickView.setContent(obj.toString());
        }
    }

    public void setRouter(IGroupMemberRouter iGroupMemberRouter) {
        this.mMemberPreviewListener = iGroupMemberRouter;
        this.mMemberAdapter.setManagerCallBack(iGroupMemberRouter);
    }

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public TitleBarLayout getTitleBar() {
        return this.mTitleBar;
    }
}
