package com.one.cucumber.p292ui.usernotification;

import android.os.Bundle;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;

/* renamed from: com.one.cucumber.ui.usernotification.UserMessageCommentActivity */
/* loaded from: classes4.dex */
public class UserMessageCommentActivity extends BackBaseActivity {

    /* renamed from: d */
    public static final String f34303d = "channel_type";

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        int i = extras.getInt("firstid");
        int i2 = extras.getInt("movId");
        int i3 = extras.getInt("switchtalk");
        int i4 = extras.getInt("channel_type");
        UserMessageCommentFragment a = UserMessageCommentFragment.m37868a();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("firstid", i);
        bundle2.putInt("movId", i2);
        bundle2.putInt("switchtalk", i3);
        bundle2.putInt("channel_type", i4);
        a.setArguments(bundle2);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.user_message_fragment_contrain, a, null).commit();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.comment_details_title;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_message_comment;
    }
}
