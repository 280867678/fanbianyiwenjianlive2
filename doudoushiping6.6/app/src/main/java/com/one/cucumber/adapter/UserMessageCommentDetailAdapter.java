package com.one.cucumber.adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.comment.CommentInputDialogFragment;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.UserBadgeView;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UserMessageCommentDetailAdapter extends BaseRecyclerViewAdapter<CommentListBean.ReplysBean> implements ResponseObserver {

    /* renamed from: a */
    public static final int f28424a = 225;

    /* renamed from: b */
    public static final int f28425b = 226;

    /* renamed from: c */
    private CommentInputDialogFragment f28426c;

    /* renamed from: d */
    private Context f28427d;

    /* renamed from: g */
    private Fragment f28428g;

    /* renamed from: h */
    private RecyclerView f28429h;

    /* renamed from: i */
    private int f28430i;

    /* renamed from: j */
    private String f28431j;

    /* renamed from: k */
    private String f28432k;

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

    public UserMessageCommentDetailAdapter(Context context, int i, Fragment fragment, RecyclerView recyclerView, int i2) {
        super(context, i);
        this.f28427d = context;
        this.f28428g = fragment;
        this.f28429h = recyclerView;
        this.f28430i = i2;
    }

    /* renamed from: a */
    public void m41690a(String str, String str2) {
        this.f28431j = str;
        this.f28432k = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CommentListBean.ReplysBean replysBean) {
        View view;
        CommentListBean.ReplysBean replysBean2;
        boolean z;
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_user_message_detail_user);
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_name);
        TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_time);
        TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_num);
        TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_content);
        TextView textView5 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_content_two);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_user_message_detail_zan);
        TextView textView6 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_detail_time_two);
        TextView textView7 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_reply_title);
        View view2 = baseViewHolder.getView(C8607R.C8610id.view_bold_line);
        View view3 = baseViewHolder.getView(C8607R.C8610id.view_thin_line);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_user_message_click_detail_zan);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_user_message_video);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_user_message_detail_video);
        TextView textView8 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_user_message_detail_video_title);
        baseViewHolder.addOnClickListener(C8607R.C8610id.line_user_message_video);
        C8930b.m41342a(imageView, replysBean.getIcon());
        UserBadgeView userBadgeView = (UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge);
        if (baseViewHolder.getAdapterPosition() == 0) {
            replysBean2 = replysBean;
            view = view2;
            z = true;
        } else {
            replysBean2 = replysBean;
            view = view2;
            z = false;
        }
        userBadgeView.m35146a(replysBean2, z);
        if (replysBean.getIAmUped() == 1) {
            imageView2.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_selected);
            linearLayout.setClickable(false);
        } else {
            baseViewHolder.addOnClickListener(C8607R.C8610id.line_user_message_click_detail_zan);
            imageView2.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_normal);
        }
        textView2.setText(replysBean.getStrTime());
        textView.setText(replysBean.getNickName());
        textView6.setText(replysBean.getStrTime());
        if (replysBean.getUpCnt() < 1000) {
            textView3.setText(String.valueOf(replysBean.getUpCnt()));
        } else {
            textView3.setText(replysBean.getStrUpCnt());
        }
        textView4.setText(replysBean.getMsg());
        if (baseViewHolder.getLayoutPosition() == 0) {
            linearLayout2.setVisibility(0);
            C8930b.m41333c(imageView3, this.f28431j);
            textView8.setText(this.f28432k);
            m41692a(40, imageView);
            textView.setTextColor(this.f28427d.getResources().getColor(C8607R.color.color_646464));
            view.setVisibility(0);
            view3.setVisibility(8);
            textView6.setVisibility(8);
            textView2.setVisibility(0);
            textView4.setVisibility(0);
            textView5.setVisibility(8);
            textView7.setVisibility(8);
            return;
        }
        linearLayout2.setVisibility(8);
        m41692a(30, imageView);
        view.setVisibility(8);
        view3.setVisibility(0);
        textView.setTextColor(this.f28427d.getResources().getColor(C8607R.color.color_969696));
        textView6.setVisibility(0);
        textView2.setVisibility(8);
        textView4.setVisibility(8);
        textView5.setVisibility(0);
        if (replysBean.getSecondId() == 0) {
            textView7.setVisibility(8);
            textView5.setText(replysBean.getMsg());
            return;
        }
        textView7.setVisibility(0);
        textView5.setText(replysBean.getSecondNickName() + ": " + replysBean.getMsg());
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int i2;
        String str;
        super.mo36967a(baseQuickAdapter, view, i);
        if (this.f28430i == 1) {
            CommentListBean.ReplysBean replysBean = (CommentListBean.ReplysBean) baseQuickAdapter.getItem(i);
            if (!replysBean.getStrTime().equals(this.f28427d.getString(C8607R.string.comment_content_message_state_one)) && C10537c.m36867b(this.f28427d)) {
                if (i == 0) {
                    str = "";
                    i2 = 0;
                } else {
                    str = this.f28427d.getString(C8607R.string.comment_content_message_reply_title) + ConstantUtils.PLACEHOLDER_STR_ONE + replysBean.getNickName();
                    i2 = replysBean.getId();
                }
                this.f28426c = CommentInputDialogFragment.m40125a(replysBean.getMovId(), str, false, i2, i);
                this.f28426c.setTargetFragment(this.f28428g, 225);
                this.f28426c.show(this.f28428g.getFragmentManager(), "comment");
            }
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo38185b(baseQuickAdapter, view, i);
        CommentListBean.ReplysBean replysBean = (CommentListBean.ReplysBean) baseQuickAdapter.getItem(i);
        int id = view.getId();
        if (id == C8607R.C8610id.line_user_message_click_detail_zan) {
            TextView textView = (TextView) baseQuickAdapter.getViewByPosition(this.f28429h, i, C8607R.C8610id.text_item_user_message_detail_num);
            ImageView imageView = (ImageView) baseQuickAdapter.getViewByPosition(this.f28429h, i, C8607R.C8610id.image_item_user_message_detail_zan);
            LinearLayout linearLayout = (LinearLayout) baseQuickAdapter.getViewByPosition(this.f28429h, i, C8607R.C8610id.line_user_message_click_detail_zan);
            if (!replysBean.getStrTime().equals(this.f28427d.getString(C8607R.string.comment_content_message_state_one))) {
                imageView.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_selected);
                imageView.setEnabled(false);
                if (replysBean.getUpCnt() < 100) {
                    int upCnt = replysBean.getUpCnt() + 1;
                    if (upCnt > 999) {
                        textView.setText("0.1万");
                    } else {
                        textView.setText(String.valueOf(upCnt));
                        replysBean.setUpCnt(upCnt);
                    }
                }
                replysBean.setIAmUped(1);
                linearLayout.setClickable(false);
                m41693a(replysBean.getId());
            }
        } else if (id == C8607R.C8610id.line_user_message_video) {
            Bundle bundle = new Bundle();
            bundle.putInt("movid", replysBean.getMovId());
            bundle.putString(WonderfulAreaDetailActivity.f35707c, this.f28431j);
            bundle.putString("movieName", this.f28432k);
            Intent intent = new Intent(this.f28427d, VideoPlayActivity.class);
            intent.putExtras(bundle);
            this.f28427d.startActivity(intent);
        }
    }

    /* renamed from: a */
    private void m41692a(int i, ImageView imageView) {
        float f = i;
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) C10714r.m36114a(f), (int) C10714r.m36114a(f)));
    }

    /* renamed from: a */
    public void m41693a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29140aI);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<Object>>() { // from class: com.one.cucumber.adapter.UserMessageCommentDetailAdapter.1
        }.getType()));
    }
}
