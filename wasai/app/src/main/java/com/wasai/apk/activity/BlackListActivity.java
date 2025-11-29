package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BasePageActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BlackBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.BlackRequester;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p436j.BeanParamUtil;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.ViewHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class BlackListActivity extends BasePageActivity<BlackBean> {
    final int smallOverWidth = DevicesUtil.m3873a(AppManager.m4489h(), 50.0f);

    @Override // com.wasai.apk.base.BasePageActivity
    public PageRequester<BlackBean> createRequester() {
        return new PageRequester<BlackBean>() { // from class: com.wasai.apk.activity.BlackListActivity.1
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<BlackBean> list, boolean z) {
                if (!BlackListActivity.this.isFinishing()) {
                    BlackListActivity.this.handleList(list, z);
                }
            }
        };
    }

    /* renamed from: com.wasai.apk.activity.BlackListActivity$2 */
    /* loaded from: classes2.dex */
    class C49492 extends AbsRecycleAdapter {
        C49492(AbsRecycleAdapter.C6129a... aVarArr) {
            super(aVarArr);
        }

        @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
        /* renamed from: a */
        public void mo3501a(ViewHolder hVar, Object obj) {
            BlackBean blackBean = (BlackBean) obj;
            ((TextView) hVar.m3470a(R.id.nick_tv)).setText(blackBean.t_nickName);
            ImageView imageView = (ImageView) hVar.m3470a(R.id.head_iv);
            if (!TextUtils.isEmpty(blackBean.t_handImg)) {
                ImageLoadHelper.m4391b(BlackListActivity.this.mContext, blackBean.t_handImg, imageView, BlackListActivity.this.smallOverWidth, BlackListActivity.this.smallOverWidth);
            } else {
                imageView.setImageResource(R.drawable.default_head_img);
            }
            ((TextView) hVar.m3470a(R.id.time_tv)).setText(TimeUtil.m3826a(blackBean.t_create_time));
            ((TextView) hVar.m3470a(R.id.age_tv)).setText(BeanParamUtil.m3923a(blackBean.t_age));
        }

        @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
        /* renamed from: a */
        public void mo3503a(final ViewHolder hVar) {
            hVar.m3470a(R.id.post_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BlackListActivity.2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    final BlackBean blackBean = (BlackBean) BlackListActivity.this.getAbsAdapter().m3507a().get(hVar.m3471a());
                    new BlackRequester() { // from class: com.wasai.apk.activity.BlackListActivity.2.1.1
                        @Override // com.wasai.apk.p432g.BlackRequester
                        /* renamed from: a */
                        public void mo4039a(BaseResponse baseResponse, boolean z) {
                            BlackListActivity.this.getAbsAdapter().m3507a().remove(blackBean);
                            BlackListActivity.this.adapter.notifyDataSetChanged();
                        }
                    }.m4040a(blackBean.t_id, false);
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BasePageActivity
    public RecyclerView.AbstractC0647a createAdapter() {
        return new C49492(new AbsRecycleAdapter.C6129a(R.layout.item_black, BlackBean.class));
    }

    @Override // com.wasai.apk.base.BasePageActivity, com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        super.onContentAdded();
        setTitle(R.string.black_list);
        refresh();
        getAbsAdapter().m3504a(new OnItemClickListener() { // from class: com.wasai.apk.activity.BlackListActivity.3
            @Override // com.wasai.apk.view.recycle.OnItemClickListener
            /* renamed from: a */
            public void mo3475a(View view, Object obj, int i) {
                ActorUserInfoActivity.start(BlackListActivity.this.mContext, ((BlackBean) BlackListActivity.this.getAbsAdapter().m3507a().get(i)).t_id);
            }
        });
    }

    @Override // com.wasai.apk.base.BasePageActivity
    public String getApi() {
        return ChatApi.f21936cz;
    }
}
