package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.p436j.ToastUtil;

/* loaded from: classes2.dex */
public class ActorVideoPlayActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    public static void start(Context context, int i, String str) {
        if (i == 0) {
            ToastUtil.m3820a("无效ID");
        } else if (TextUtils.isEmpty(str)) {
            ToastUtil.m3820a("无效地址");
        } else {
            Intent intent = new Intent(context, ActorVideoPlayActivity.class);
            intent.putExtra("video_url", str);
            intent.putExtra("actor_id", i);
            context.startActivity(intent);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_actor_video_play_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
    }
}
