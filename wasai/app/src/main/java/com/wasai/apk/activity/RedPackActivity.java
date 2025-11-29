package com.wasai.apk.activity;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ReceiveRedBean;
import com.wasai.apk.p429d.ImageLoadHelper;

/* loaded from: classes2.dex */
public class RedPackActivity extends BaseActivity {
    @BindView
    TextView mDesTv;
    @BindView
    TextView mGoldNumberTv;
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mNickOneTv;

    @Override // com.wasai.apk.base.BaseActivity
    protected int getStatusBarColorResId() {
        return R.color.yellow_f55738;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_red_pack_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initData();
    }

    private void initData() {
        ReceiveRedBean receiveRedBean = (ReceiveRedBean) getIntent().getSerializableExtra("red_bean");
        if (receiveRedBean != null) {
            String str = receiveRedBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4390c(this, str, this.mHeadIv);
            } else {
                this.mHeadIv.setImageResource(R.mipmap.ic_launcher);
            }
            this.mNickOneTv.setText(receiveRedBean.t_nickName);
            this.mDesTv.setText(receiveRedBean.t_redpacket_content);
            this.mGoldNumberTv.setText(String.valueOf(receiveRedBean.t_redpacket_gold));
        }
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.back_iv) {
            finish();
        }
    }
}
