package com.tencent.qcloud.tim.uikit.modules.group.apply;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.contact.FriendProfileLayout;

/* loaded from: classes.dex */
public class GroupApplyMemberActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4267R.C4270layout.group_apply_member_activity);
        ((FriendProfileLayout) findViewById(C4267R.C4269id.friend_profile)).initData(getIntent().getSerializableExtra("content"));
    }
}
