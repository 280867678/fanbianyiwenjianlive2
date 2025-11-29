package com.wasai.apk.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.SystemMsgActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.UnReadBean;
import com.wasai.apk.bean.UnReadMessageBean;
import com.wasai.apk.dialog.ClearMsgDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.LabelViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class MessageFragment2 extends BaseFragment {
    private ViewPager mContentVp;
    private int mSystemMessageCount;
    private TextView system_msg_unread;
    private TabPagerLayout tabPagerLayout;
    private UnReadBean<UnReadMessageBean> unReadBean;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_message2;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mContentVp = (ViewPager) view.findViewById(R.id.content_vp);
        this.tabPagerLayout = (TabPagerLayout) view.findViewById(R.id.message_labels_ll);
        this.system_msg_unread = (TextView) view.findViewById(R.id.red_count_tv);
        view.findViewById(R.id.system_msg_iv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.MessageFragment2.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MessageFragment2.this.startActivity(new Intent(MessageFragment2.this.getContext(), SystemMsgActivity.class));
            }
        });
        view.findViewById(R.id.tv_clear).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.MessageFragment2.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                new ClearMsgDialog(MessageFragment2.this.getActivity()).show();
            }
        });
        new TabFragmentAdapter(getChildFragmentManager(), this.mContentVp).m3431a(FragmentParamBuilder.m3451a().m3447a(getString(R.string.tab_msg)).m3448a(MsgFragment.class).m3449a(new LabelViewHolder(this.tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a(getString(R.string.tab_call)).m3448a(CallListFragment.class).m3449a(new LabelViewHolder(this.tabPagerLayout)).m3445c());
        this.tabPagerLayout.m3461a(this.mContentVp);
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        getSystemUnReadCount();
    }

    private void getSystemUnReadCount() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21880bw).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UnReadBean<UnReadMessageBean>>>() { // from class: com.wasai.apk.fragment.MessageFragment2.3
            /* renamed from: a */
            public void onResponse(BaseResponse<UnReadBean<UnReadMessageBean>> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    MessageFragment2.this.unReadBean = baseResponse.m_object;
                    if (MessageFragment2.this.unReadBean != null) {
                        MessageFragment2 messageFragment2 = MessageFragment2.this;
                        messageFragment2.mSystemMessageCount = messageFragment2.unReadBean.totalCount;
                        if (MessageFragment2.this.getActivity() != null) {
                            MessageFragment2.this.getActivity().runOnUiThread(new Runnable() { // from class: com.wasai.apk.fragment.MessageFragment2.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    MessageFragment2.this.setRedCount(MessageFragment2.this.mSystemMessageCount);
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    public final void setRedCount(int i) {
        String str;
        this.system_msg_unread.setVisibility(8);
        if (i > 0) {
            this.system_msg_unread.setBackgroundResource(i <= 99 ? R.drawable.shape_unread_count_text_back : R.drawable.shape_unread_count_nine_nine_text_back);
            TextView textView = this.system_msg_unread;
            if (i <= 99) {
                str = i + "";
            } else {
                str = "99+";
            }
            textView.setText(str);
            this.system_msg_unread.setVisibility(0);
        }
    }
}
