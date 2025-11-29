package com.one.cucumber.adapter;

import android.content.Context;
import android.os.Message;
import android.support.p019v4.app.FragmentManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.comment.WonderfulShinfanCommentDetailFragment;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.UserBadgeView;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public class WonderfulShinfanCommentAdapter extends BaseRecyclerViewAdapter<ShinfanCommentBean> implements ResponseObserver {

    /* renamed from: a */
    public static final int f28502a = 226;

    /* renamed from: i */
    private static UserInfoBean f28503i = null;

    /* renamed from: k */
    private static long f28504k = 0;

    /* renamed from: l */
    private static final long f28505l = 1000;

    /* renamed from: b */
    AbstractC10556h f28506b;

    /* renamed from: c */
    private WonderfulShinfanCommentDetailFragment f28507c;

    /* renamed from: d */
    private FragmentManager f28508d;

    /* renamed from: g */
    private int f28509g;

    /* renamed from: h */
    private RecyclerView f28510h;

    /* renamed from: j */
    private int f28511j;

    /* renamed from: m */
    private int f28512m;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        return false;
    }

    public WonderfulShinfanCommentAdapter(Context context, int i, FragmentManager fragmentManager, int i2, RecyclerView recyclerView, UserInfoBean userInfoBean, int i3, AbstractC10556h hVar) {
        super(context, i);
        this.f28508d = fragmentManager;
        this.f28509g = i2;
        this.f28510h = recyclerView;
        f28503i = userInfoBean;
        this.f28512m = i3;
        this.f28506b = hVar;
    }

    /* renamed from: a */
    public void m41650a(int i) {
        this.f28511j = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final ShinfanCommentBean shinfanCommentBean) {
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_name);
        TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_time);
        TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_content);
        TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_itemn_comment_num);
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.getView(C8607R.C8610id.image_item_comment_user);
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.img_shinfan_state);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_comment_click_index_shinfan);
        UserBadgeView userBadgeView = (UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge);
        if (shinfanCommentBean.getUserIsUp() == 1) {
            imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_real_icon_select);
            linearLayout.setClickable(false);
        } else {
            baseViewHolder.addOnClickListener(C8607R.C8610id.line_comment_click_index_shinfan);
            imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_real_icon_normal);
        }
        userBadgeView.m35141a(shinfanCommentBean);
        C8930b.m41342a(circleImageView, shinfanCommentBean.getIcon());
        textView.setText(shinfanCommentBean.getAliasName());
        textView2.setText(shinfanCommentBean.getGmtCreate());
        if (shinfanCommentBean.getIsExist() == 1) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.WonderfulShinfanCommentAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayActivity.m37182a(WonderfulShinfanCommentAdapter.this.mContext, shinfanCommentBean.getMovId());
                }
            });
            if (!TextUtils.isEmpty(shinfanCommentBean.getSnori())) {
                String str = "#" + shinfanCommentBean.getSnori() + "#(点击进入详情)";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + shinfanCommentBean.getMsg());
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(C8607R.color.image_color_blue)), 0, str.length(), 33);
                textView3.setText(spannableStringBuilder);
            }
        } else {
            textView4.setText(String.valueOf(shinfanCommentBean.getUpCnt()));
            textView3.setText("#" + shinfanCommentBean.getSnori() + "#" + shinfanCommentBean.getMsg());
        }
        if (shinfanCommentBean.getState() == 1) {
            textView4.setText("真番+" + shinfanCommentBean.getUpCnt());
            return;
        }
        textView4.setText(String.valueOf(shinfanCommentBean.getUpCnt()));
    }

    /* renamed from: a */
    private void m41646a(CommentListBean commentListBean, int i) {
        this.f28507c = WonderfulShinfanCommentDetailFragment.m40001a(this.f28509g, commentListBean, this.f28511j, i);
        this.f28507c.show(this.f28508d, "detailcomment");
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AbstractC10556h hVar;
        super.mo36967a(baseQuickAdapter, view, i);
        if (this.f28512m == 1 && C10537c.m36867b(this.mContext) && (hVar = this.f28506b) != null) {
            hVar.refreshAction(true);
        }
    }

    /* renamed from: b */
    private boolean m41645b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f28504k <= 1000) {
            return false;
        }
        f28504k = currentTimeMillis;
        return true;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo38185b(baseQuickAdapter, view, i);
        if (view.getId() == C8607R.C8610id.line_comment_click_index_shinfan && C10537c.m36867b(this.mContext)) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29831d);
            TextView textView = (TextView) baseQuickAdapter.getViewByPosition(this.f28510h, i, C8607R.C8610id.text_itemn_comment_num);
            ImageView imageView = (ImageView) baseQuickAdapter.getViewByPosition(this.f28510h, i, C8607R.C8610id.img_shinfan_state);
            ShinfanCommentBean shinfanCommentBean = (ShinfanCommentBean) baseQuickAdapter.getItem(i);
            ((LinearLayout) baseQuickAdapter.getViewByPosition(this.f28510h, i, C8607R.C8610id.line_comment_click_index_shinfan)).setClickable(false);
            if (!shinfanCommentBean.getGmtCreate().equals(this.mContext.getString(C8607R.string.comment_content_message_state_one))) {
                imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_real_icon_select);
                imageView.setEnabled(false);
                int upCnt = shinfanCommentBean.getUpCnt() + 1;
                if (shinfanCommentBean.getState() == 1) {
                    textView.setText("真番+" + upCnt);
                } else {
                    textView.setText(upCnt + "");
                }
                shinfanCommentBean.setUserIsUp(1);
                m41649a(shinfanCommentBean.getId(), imageView);
            }
        }
    }

    /* renamed from: a */
    private void m41649a(int i, final ImageView imageView) {
        C8940b.m41306a(C8915i.f29251cN, Integer.class).m41250a("snId", Integer.valueOf(i)).m41253a(new RequestCallback<Integer>() { // from class: com.one.cucumber.adapter.WonderfulShinfanCommentAdapter.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Integer> baseModel2, boolean z) {
                C10650ay.m36468a(WonderfulShinfanCommentAdapter.this.mContext, "真番点赞成功", 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                C10650ay.m36468a(WonderfulShinfanCommentAdapter.this.mContext, "真番点赞失败", 1);
                imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_real_icon_normal);
                imageView.setEnabled(true);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public WonderfulShinfanCommentDetailFragment m41651a() {
        WonderfulShinfanCommentDetailFragment wonderfulShinfanCommentDetailFragment = this.f28507c;
        if (wonderfulShinfanCommentDetailFragment != null) {
            return wonderfulShinfanCommentDetailFragment;
        }
        return null;
    }
}
