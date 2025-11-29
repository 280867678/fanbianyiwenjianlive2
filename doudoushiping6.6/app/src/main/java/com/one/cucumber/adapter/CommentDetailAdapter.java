package com.one.cucumber.adapter;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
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
import com.one.cucumber.entity.event.ChangeZanStateEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogDouyinFragment;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogFragment;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.UserBadgeView;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CommentDetailAdapter extends BaseRecyclerViewAdapter<CommentListBean.ReplysBean> implements ResponseObserver {

    /* renamed from: c */
    public static final int f27850c = 225;

    /* renamed from: d */
    public static final int f27851d = 226;

    /* renamed from: n */
    private static long f27852n = 0;

    /* renamed from: o */
    private static final long f27853o = 1000;

    /* renamed from: a */
    public VideoCommentInputDialogFragment f27854a;

    /* renamed from: b */
    public VideoCommentInputDialogDouyinFragment f27855b;

    /* renamed from: g */
    private boolean f27856g;

    /* renamed from: h */
    private Context f27857h;

    /* renamed from: i */
    private Fragment f27858i;

    /* renamed from: j */
    private RecyclerView f27859j;

    /* renamed from: k */
    private int f27860k;

    /* renamed from: l */
    private int f27861l;

    /* renamed from: m */
    private Dialog f27862m;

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

    public CommentDetailAdapter(Context context, int i, Fragment fragment, RecyclerView recyclerView, int i2, int i3, Dialog dialog) {
        this(false, context, i, fragment, recyclerView, i2, i3, dialog);
    }

    public CommentDetailAdapter(boolean z, Context context, int i, Fragment fragment, RecyclerView recyclerView, int i2, int i3, Dialog dialog) {
        super(context, i);
        this.f27856g = z;
        this.f27857h = context;
        this.f27858i = fragment;
        this.f27859j = recyclerView;
        this.f27860k = i2;
        this.f27861l = i3;
        this.f27862m = dialog;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CommentListBean.ReplysBean replysBean) {
        CommentListBean.ReplysBean replysBean2;
        boolean z;
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_comment_detail_user);
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_name);
        TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_time);
        TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_num);
        TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_content);
        TextView textView5 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_content_two);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_comment_detail_zan);
        TextView textView6 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_detail_time_two);
        TextView textView7 = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_comment_reply_title);
        View view = baseViewHolder.getView(C8607R.C8610id.view_bold_line);
        View view2 = baseViewHolder.getView(C8607R.C8610id.view_thin_line);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C8607R.C8610id.line_comment_click_detail_zan);
        UserBadgeView userBadgeView = (UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge);
        if (baseViewHolder.getAdapterPosition() == 0) {
            replysBean2 = replysBean;
            z = true;
        } else {
            replysBean2 = replysBean;
            z = false;
        }
        userBadgeView.m35146a(replysBean2, z);
        C8930b.m41342a(imageView, replysBean.getIcon());
        if (replysBean.getIAmUped() == 1) {
            imageView2.setBackgroundResource(C8607R.C8609drawable.video_comment_like_icon_selected);
            linearLayout.setClickable(false);
        } else {
            baseViewHolder.addOnClickListener(C8607R.C8610id.line_comment_click_detail_zan);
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
            m41995a(40, imageView);
            textView.setTextColor(this.f27857h.getResources().getColor(C8607R.color.color_646464));
            view.setVisibility(0);
            view2.setVisibility(8);
            textView6.setVisibility(8);
            textView2.setVisibility(0);
            textView4.setVisibility(0);
            textView5.setVisibility(8);
            textView7.setVisibility(8);
            return;
        }
        m41995a(30, imageView);
        view.setVisibility(8);
        view2.setVisibility(0);
        textView.setTextColor(this.f27857h.getResources().getColor(C8607R.color.color_969696));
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

    /* renamed from: a */
    private boolean m41997a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f27852n <= 1000) {
            return false;
        }
        f27852n = currentTimeMillis;
        return true;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int i2;
        String str;
        super.mo36967a(baseQuickAdapter, view, i);
        if (this.f27860k == 1 && m41997a()) {
            CommentListBean.ReplysBean replysBean = (CommentListBean.ReplysBean) baseQuickAdapter.getItem(i);
            if (!replysBean.getStrTime().equals(this.f27857h.getString(C8607R.string.comment_content_message_state_one)) && C10537c.m36867b(this.f27857h)) {
                if (!this.f27856g) {
                    new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.adapter.CommentDetailAdapter.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CommentDetailAdapter.this.f27862m.hide();
                        }
                    }, 700L);
                }
                if (i == 0) {
                    str = "";
                    i2 = 0;
                } else {
                    str = this.f27857h.getString(C8607R.string.comment_content_message_reply_title) + ConstantUtils.PLACEHOLDER_STR_ONE + replysBean.getNickName();
                    i2 = replysBean.getId();
                }
                if (this.f27856g) {
                    VideoCommentInputDialogDouyinFragment videoCommentInputDialogDouyinFragment = this.f27855b;
                    if (videoCommentInputDialogDouyinFragment == null) {
                        this.f27855b = VideoCommentInputDialogDouyinFragment.m40046a(replysBean.getMovId(), str, false, i2, i);
                        this.f27855b.setTargetFragment(this.f27858i, 225);
                        this.f27855b.show(this.f27858i.getFragmentManager(), "comment");
                        return;
                    }
                    videoCommentInputDialogDouyinFragment.show(this.f27858i.getFragmentManager(), "comment");
                    return;
                }
                VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f27854a;
                if (videoCommentInputDialogFragment == null) {
                    this.f27854a = VideoCommentInputDialogFragment.m40025a(replysBean.getMovId(), str, false, i2, i);
                    this.f27854a.m40026a(1);
                    this.f27854a.setTargetFragment(this.f27858i, 225);
                    this.f27854a.show(this.f27858i.getFragmentManager(), "comment");
                    return;
                }
                videoCommentInputDialogFragment.m40026a(1);
                this.f27854a.show(this.f27858i.getFragmentManager(), "comment");
            }
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo38185b(baseQuickAdapter, view, i);
        if (view.getId() == C8607R.C8610id.line_comment_click_detail_zan && C10537c.m36867b(this.mContext)) {
            TextView textView = (TextView) baseQuickAdapter.getViewByPosition(this.f27859j, i, C8607R.C8610id.text_item_comment_detail_num);
            ImageView imageView = (ImageView) baseQuickAdapter.getViewByPosition(this.f27859j, i, C8607R.C8610id.image_item_comment_detail_zan);
            LinearLayout linearLayout = (LinearLayout) baseQuickAdapter.getViewByPosition(this.f27859j, i, C8607R.C8610id.line_comment_click_detail_zan);
            CommentListBean.ReplysBean replysBean = (CommentListBean.ReplysBean) baseQuickAdapter.getItem(i);
            if (!replysBean.getStrTime().equals(this.f27857h.getString(C8607R.string.comment_content_message_state_one))) {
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
                if (i == 0) {
                    EventBus.getDefault().post(new ChangeZanStateEvent(this.f27861l));
                }
                linearLayout.setClickable(false);
                m41996a(replysBean.getId());
            }
        }
    }

    /* renamed from: a */
    private void m41995a(int i, ImageView imageView) {
        float f = i;
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) C10714r.m36114a(f), (int) C10714r.m36114a(f)));
    }

    /* renamed from: a */
    public void m41996a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29140aI);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<Object>>() { // from class: com.one.cucumber.adapter.CommentDetailAdapter.2
        }.getType()));
    }
}
