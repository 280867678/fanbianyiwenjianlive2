package com.one.cucumber.adapter;

import android.content.Context;
import android.os.Message;
import android.support.p019v4.app.FragmentManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.comment.VideoCommentDetailDialogFragment;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.widget.UserBadgeView;
import com.tomatolive.library.utils.ConstantUtils;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoCommentAdapter extends BaseRecyclerViewAdapter<CommentListBean> implements ResponseObserver {

    /* renamed from: a */
    public static final int f28450a = 226;

    /* renamed from: h */
    private static UserInfoBean f28451h = null;

    /* renamed from: j */
    private static long f28452j = 0;

    /* renamed from: k */
    private static final long f28453k = 1000;

    /* renamed from: b */
    private VideoCommentDetailDialogFragment f28454b;

    /* renamed from: c */
    private FragmentManager f28455c;

    /* renamed from: d */
    private int f28456d;

    /* renamed from: g */
    private RecyclerView f28457g;

    /* renamed from: i */
    private int f28458i;

    /* renamed from: l */
    private boolean f28459l;

    /* renamed from: m */
    private int f28460m;

    /* renamed from: n */
    private AbstractC10556h f28461n;

    /* renamed from: o */
    private AbstractC10556h f28462o;

    /* renamed from: p */
    private AbstractC10556h f28463p;

    /* renamed from: q */
    private VideoDetail f28464q;

    /* renamed from: r */
    private CommentChannel f28465r;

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

    public VideoCommentAdapter(Context context, CommentChannel commentChannel, int i, FragmentManager fragmentManager, int i2, RecyclerView recyclerView, UserInfoBean userInfoBean, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3) {
        super(context, i);
        this.f28455c = fragmentManager;
        this.f28456d = i2;
        this.f28457g = recyclerView;
        f28451h = userInfoBean;
        this.f28461n = hVar3;
        this.f28462o = hVar2;
        this.f28463p = hVar;
        this.f28465r = commentChannel;
    }

    /* renamed from: a */
    public void m41674a(VideoDetail videoDetail) {
        this.f28464q = videoDetail;
        VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = this.f28454b;
        if (videoCommentDetailDialogFragment != null) {
            videoCommentDetailDialogFragment.m40062b(this.f28464q);
        }
    }

    /* renamed from: a */
    public void m41678a(int i) {
        this.f28458i = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CommentListBean commentListBean) {
        VideoCommentAdapter videoCommentAdapter;
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_name);
        TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_time);
        TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_content);
        TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_itemn_comment_num);
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.getView(C8607R.C8610id.image_item_comment_user);
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_comment_zan);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.layout_comment_textview);
        TextView textView5 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_replay_one);
        TextView textView6 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_replay_two);
        TextView textView7 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_checklooknum);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.linelayout_text_image);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_comment_click_index_zan);
        LinearLayout linearLayout4 = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_coment_two);
        TextView textView8 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_check_one);
        TextView textView9 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_check_two);
        TextView textView10 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_nickname_one);
        TextView textView11 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_nickname_two);
        View view = baseViewHolder.getView(C8607R.C8610id.view_re_comment);
        textView8.setVisibility(8);
        textView9.setVisibility(8);
        textView10.setVisibility(8);
        textView11.setVisibility(8);
        linearLayout.setVisibility(8);
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35145a(commentListBean);
        if (commentListBean.getIAmUped() == 1) {
            imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_selected);
            linearLayout3.setClickable(false);
        } else {
            baseViewHolder.addOnClickListener(C8607R.C8610id.line_comment_click_index_zan);
            imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_normal);
        }
        C8930b.m41342a(circleImageView, commentListBean.getIcon());
        textView.setText(commentListBean.getNickName());
        textView2.setText(commentListBean.getStrTime());
        if (commentListBean.getUpCnt() < 1000) {
            textView4.setText(String.valueOf(commentListBean.getUpCnt()));
        } else {
            textView4.setText(commentListBean.getStrUpCnt());
        }
        textView3.setText(commentListBean.getMsg());
        List<CommentListBean.ReplysBean> replys = commentListBean.getReplys();
        int subCnt = commentListBean.getSubCnt();
        if (replys != null) {
            if (replys.size() > 0) {
                view.setVisibility(0);
                linearLayout.setVisibility(0);
                if (replys.size() < 2) {
                    linearLayout4.setVisibility(8);
                    linearLayout2.setVisibility(8);
                    CommentListBean.ReplysBean replysBean = replys.get(0);
                    textView5.setText(replysBean.getNickName() + ": " + replysBean.getMsg());
                } else {
                    if (subCnt < 3) {
                        linearLayout2.setVisibility(8);
                        videoCommentAdapter = this;
                    } else {
                        linearLayout2.setVisibility(0);
                        videoCommentAdapter = this;
                        String string = videoCommentAdapter.mContext.getString(C8607R.string.comment_checklook_title);
                        textView7.setText(C10709n.m36136a(C10709n.f36361c, subCnt + "", string));
                    }
                    textView5.setVisibility(0);
                    linearLayout4.setVisibility(0);
                    videoCommentAdapter.m41676a(replys.get(0), textView5, textView8, textView10);
                    videoCommentAdapter.m41676a(replys.get(1), textView6, textView9, textView11);
                }
            } else {
                view.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    private void m41675a(CommentListBean commentListBean, int i) {
        this.f28454b = VideoCommentDetailDialogFragment.m40079a(this.f28456d, commentListBean, this.f28458i, i, this.f28464q, this.f28463p, this.f28462o, this.f28461n);
        this.f28454b.m40076a(this.f28465r);
        this.f28454b.show(this.f28455c, "detailcomment");
    }

    /* renamed from: a */
    private void m41676a(CommentListBean.ReplysBean replysBean, TextView textView, TextView textView2, TextView textView3) {
        if (replysBean.getSecondId() == 0) {
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            textView.setText(replysBean.getNickName() + ": " + replysBean.getMsg());
            return;
        }
        textView2.setVisibility(0);
        textView3.setVisibility(0);
        textView3.setText(replysBean.getNickName() + ConstantUtils.PLACEHOLDER_STR_ONE);
        textView.setText(ConstantUtils.PLACEHOLDER_STR_ONE + replysBean.getSecondNickName() + ": " + replysBean.getMsg());
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo36967a(baseQuickAdapter, view, i);
        CommentListBean commentListBean = (CommentListBean) baseQuickAdapter.getItem(i);
        if (!commentListBean.getStrTime().equals(this.mContext.getString(C8607R.string.comment_content_message_state_one)) && m41673b()) {
            m41675a(commentListBean, i);
        }
    }

    /* renamed from: b */
    private boolean m41673b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f28452j <= 1000) {
            return false;
        }
        f28452j = currentTimeMillis;
        return true;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo38185b(baseQuickAdapter, view, i);
        if (view.getId() == C8607R.C8610id.line_comment_click_index_zan && C10537c.m36867b(this.mContext)) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29831d);
            TextView textView = (TextView) baseQuickAdapter.getViewByPosition(this.f28457g, i, C8607R.C8610id.text_itemn_comment_num);
            ImageView imageView = (ImageView) baseQuickAdapter.getViewByPosition(this.f28457g, i, C8607R.C8610id.image_item_comment_zan);
            CommentListBean commentListBean = (CommentListBean) baseQuickAdapter.getItem(i);
            ((LinearLayout) baseQuickAdapter.getViewByPosition(this.f28457g, i, C8607R.C8610id.line_comment_click_index_zan)).setClickable(false);
            if (!commentListBean.getStrTime().equals(this.mContext.getString(C8607R.string.comment_content_message_state_one))) {
                imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_selected);
                imageView.setEnabled(false);
                if (commentListBean.getUpCnt() < 1000) {
                    int upCnt = commentListBean.getUpCnt() + 1;
                    if (upCnt > 999) {
                        textView.setText("0.1万");
                    } else {
                        textView.setText(String.valueOf(upCnt));
                        commentListBean.setUpCnt(upCnt);
                    }
                }
                commentListBean.setIAmUped(1);
                m41672c(commentListBean.getId());
            }
        }
    }

    /* renamed from: c */
    private void m41672c(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29140aI);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<Object>>() { // from class: com.one.cucumber.adapter.VideoCommentAdapter.1
        }.getType()));
    }

    /* renamed from: a */
    public VideoCommentDetailDialogFragment m41679a() {
        VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = this.f28454b;
        if (videoCommentDetailDialogFragment != null) {
            return videoCommentDetailDialogFragment;
        }
        return null;
    }
}
