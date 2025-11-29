package com.tencent.qcloud.tim.uikit.modules.group.apply;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;

/* loaded from: classes.dex */
public class GroupApplyManagerActivity extends Activity {
    private GroupInfo mGroupInfo;
    private GroupApplyManagerLayout mManagerLayout;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4267R.C4270layout.group_apply_manager_activity);
        if (getIntent().getExtras() == null) {
            finish();
            return;
        }
        this.mManagerLayout = (GroupApplyManagerLayout) findViewById(C4267R.C4269id.group_apply_manager_layout);
        this.mGroupInfo = (GroupInfo) getIntent().getExtras().getSerializable(TUIKitConstants.Group.GROUP_INFO);
        this.mManagerLayout.setDataSource(this.mGroupInfo);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        GroupApplyInfo groupApplyInfo;
        if (i == 1 && i2 == -1 && (groupApplyInfo = (GroupApplyInfo) intent.getSerializableExtra(TUIKitConstants.Group.MEMBER_APPLY)) != null) {
            this.mManagerLayout.updateItemData(groupApplyInfo);
        }
    }
}
