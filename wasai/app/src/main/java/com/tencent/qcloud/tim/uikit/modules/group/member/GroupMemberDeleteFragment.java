package com.tencent.qcloud.tim.uikit.modules.group.member;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.BaseFragment;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;

/* loaded from: classes.dex */
public class GroupMemberDeleteFragment extends BaseFragment {
    private View mBaseView;
    private GroupMemberDeleteLayout mMemberDelLayout;

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mBaseView = layoutInflater.inflate(C4267R.C4270layout.group_fragment_del_members, viewGroup, false);
        this.mMemberDelLayout = (GroupMemberDeleteLayout) this.mBaseView.findViewById(C4267R.C4269id.group_member_del_layout);
        init();
        return this.mBaseView;
    }

    private void init() {
        this.mMemberDelLayout.setDataSource((GroupInfo) getArguments().getSerializable(TUIKitConstants.Group.GROUP_INFO));
        this.mMemberDelLayout.getTitleBar().setOnLeftClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupMemberDeleteFragment.this.backward();
            }
        });
    }
}
