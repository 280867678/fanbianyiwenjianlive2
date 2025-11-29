package com.one.cucumber.widget;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.OtherUserInfoBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.UploadBean;
import com.one.cucumber.entity.UploadUserBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserMessageBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10636aq;

/* loaded from: classes4.dex */
public class UserBadgeView extends LinearLayout {

    /* renamed from: a */
    private ImageView f37627a;

    /* renamed from: b */
    private TextView f37628b;

    /* renamed from: c */
    private ImageView f37629c;

    /* renamed from: d */
    private ImageView f37630d;

    /* renamed from: e */
    private ImageView f37631e;

    /* renamed from: f */
    private ImageView f37632f;

    /* renamed from: g */
    private ImageView f37633g;

    /* renamed from: h */
    private ImageView f37634h;

    /* renamed from: i */
    private ImageView f37635i;

    /* renamed from: j */
    private TextView f37636j;

    public UserBadgeView(Context context) {
        this(context, null, 0);
    }

    public UserBadgeView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UserBadgeView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(0);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.view_user_badge, (ViewGroup) this, true);
        this.f37627a = (ImageView) findViewById(C8607R.C8610id.user_badge_sex);
        this.f37628b = (TextView) findViewById(C8607R.C8610id.user_badge_author);
        this.f37629c = (ImageView) findViewById(C8607R.C8610id.user_badge_real);
        this.f37630d = (ImageView) findViewById(C8607R.C8610id.user_badge_uploader);
        this.f37631e = (ImageView) findViewById(C8607R.C8610id.user_badge_liver);
        this.f37632f = (ImageView) findViewById(C8607R.C8610id.user_badge_vip);
        this.f37633g = (ImageView) findViewById(C8607R.C8610id.user_badge_red);
        this.f37634h = (ImageView) findViewById(C8607R.C8610id.user_badge_mcn);
        this.f37635i = (ImageView) findViewById(C8607R.C8610id.user_badge_promote);
        this.f37636j = (TextView) findViewById(C8607R.C8610id.user_badge_official);
    }

    /* renamed from: a */
    public UserBadgeView m35148a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(8);
        }
        return this;
    }

    /* renamed from: a */
    public UserBadgeView m35147a(int i) {
        this.f37627a.setVisibility(0);
        if (i == 0) {
            this.f37627a.setImageResource(C8607R.C8609drawable.fq_ic_gender_female);
        } else {
            this.f37627a.setImageResource(C8607R.C8609drawable.fq_ic_gender_male);
        }
        return this;
    }

    /* renamed from: b */
    public UserBadgeView m35131b(int i) {
        this.f37629c.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: c */
    public UserBadgeView m35127c(int i) {
        this.f37630d.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: d */
    public UserBadgeView m35125d(int i) {
        this.f37628b.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: e */
    public UserBadgeView m35124e(int i) {
        this.f37631e.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: f */
    public UserBadgeView m35123f(int i) {
        int a = C10636aq.m36544a(i);
        if (a == 0) {
            this.f37632f.setVisibility(8);
        } else {
            this.f37632f.setVisibility(0);
            this.f37632f.setImageResource(a);
        }
        return this;
    }

    /* renamed from: g */
    public UserBadgeView m35122g(int i) {
        int c = C10636aq.m36542c(i);
        if (c == 0) {
            this.f37635i.setVisibility(8);
        } else {
            this.f37635i.setVisibility(0);
            this.f37635i.setImageResource(c);
        }
        return this;
    }

    /* renamed from: h */
    public UserBadgeView m35121h(int i) {
        this.f37636j.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: i */
    public UserBadgeView m35120i(int i) {
        if (i == 1) {
            this.f37633g.setVisibility(0);
            this.f37633g.setImageResource(C8607R.C8609drawable.tag_identity_information3);
        } else if (i == 2) {
            this.f37633g.setVisibility(0);
            this.f37633g.setImageResource(C8607R.C8609drawable.tag_identity_information2);
        } else {
            this.f37633g.setVisibility(8);
        }
        return this;
    }

    /* renamed from: j */
    public UserBadgeView m35119j(int i) {
        this.f37634h.setVisibility(i == 1 ? 0 : 8);
        return this;
    }

    /* renamed from: a */
    public void m35135a(@AbstractC0208af VideoDetail videoDetail) {
        m35148a();
        if (videoDetail.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35124e(videoDetail.getIsZhubo());
        m35127c(videoDetail.getIsUper());
        m35131b(videoDetail.getIsZhenren());
        m35120i(videoDetail.getIsWanghong());
        m35119j(videoDetail.getIsMcn());
    }

    /* renamed from: a */
    public void m35137a(@AbstractC0208af UserInfoBean userInfoBean) {
        m35148a();
        if (userInfoBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35127c(userInfoBean.getIsUper());
        m35124e(userInfoBean.getIsZhubo());
        m35120i(userInfoBean.getIsWanghong());
        m35119j(userInfoBean.getIsMcn());
        m35123f(userInfoBean.getVipLogo());
        m35122g(userInfoBean.getLevel());
    }

    /* renamed from: a */
    public void m35144a(@AbstractC0208af CommunityBean communityBean) {
        m35148a();
        if (communityBean.getIsOfficial() == 1) {
            m35121h(1);
        } else {
            m35127c(communityBean.getGender());
        }
    }

    /* renamed from: b */
    public void m35130b(@AbstractC0208af CommunityBean communityBean) {
        m35148a();
        if (communityBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35127c(communityBean.getIsUper());
        m35124e(communityBean.getIsZhubo());
        m35120i(communityBean.getIsWanghong());
        m35119j(communityBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35140a(@AbstractC0208af SquareBean squareBean) {
        m35148a();
        if (squareBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35127c(squareBean.getIsUper());
        m35124e(squareBean.getIsZhubo());
        m35120i(squareBean.getIsWanghong());
        m35119j(squareBean.getIsMcn());
    }

    /* renamed from: c */
    public void m35126c(@AbstractC0208af CommunityBean communityBean) {
        m35148a();
        if (communityBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(communityBean.getGender());
        m35131b(communityBean.getIsZhenren());
        m35127c(communityBean.getIsUper());
        m35124e(communityBean.getIsZhubo());
        m35120i(communityBean.getIsWanghong());
        m35119j(communityBean.getIsMcn());
    }

    /* renamed from: b */
    public void m35129b(@AbstractC0208af SquareBean squareBean) {
        m35148a();
        if (squareBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(squareBean.getGender());
        m35131b(squareBean.getIsZhenren());
        m35127c(squareBean.getIsUper());
        m35124e(squareBean.getIsZhubo());
        m35120i(squareBean.getIsWanghong());
        m35119j(squareBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35145a(@AbstractC0208af CommentListBean commentListBean) {
        m35148a();
        if (commentListBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(commentListBean.getSex());
        m35125d(commentListBean.isHasAuthor() ? 1 : 0);
        m35127c(commentListBean.getIsUper());
        m35123f(commentListBean.getVipLogo());
        m35124e(commentListBean.getIsZhubo());
        m35120i(commentListBean.getIsWanghong());
        m35119j(commentListBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35141a(@AbstractC0208af ShinfanCommentBean shinfanCommentBean) {
        m35148a();
        if (shinfanCommentBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(shinfanCommentBean.getGender());
        m35125d(shinfanCommentBean.getIsAuthor());
        m35127c(shinfanCommentBean.getIsUper());
        m35123f(shinfanCommentBean.getVipLogo());
        m35124e(shinfanCommentBean.getIsZhubo());
        m35120i(shinfanCommentBean.getIsWanghong());
        m35119j(shinfanCommentBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35139a(@AbstractC0208af UploadBean uploadBean) {
        m35148a();
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35125d(1);
        m35127c(uploadBean.getIsUper());
        m35123f(l.getVipLogo());
        m35120i(uploadBean.getIsWanghong());
        m35119j(uploadBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35146a(@AbstractC0208af CommentListBean.ReplysBean replysBean, boolean z) {
        m35148a();
        if (replysBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        if (z) {
            m35127c(replysBean.getIsUper());
            m35123f(replysBean.getVipLogo());
            m35124e(replysBean.getIsZhubo());
            m35120i(replysBean.getIsWanghong());
            m35119j(replysBean.getIsMcn());
        }
        m35147a(replysBean.getSex());
        m35125d(replysBean.isHasAuthor() ? 1 : 0);
    }

    /* renamed from: a */
    public void m35136a(@AbstractC0208af UserMessageBean userMessageBean) {
        m35148a();
        if (userMessageBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(userMessageBean.getSex());
        m35127c(userMessageBean.getIsUper());
        m35124e(userMessageBean.getIsZhubo());
        m35120i(userMessageBean.getIsWanghong());
        m35119j(userMessageBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35142a(@AbstractC0208af PayMovieListBean payMovieListBean) {
        m35148a();
        if (payMovieListBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35127c(payMovieListBean.getIsUper());
        m35124e(payMovieListBean.getIsZhubo());
        m35120i(payMovieListBean.getIsWanghong());
        m35119j(payMovieListBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35143a(@AbstractC0208af OtherUserInfoBean otherUserInfoBean) {
        m35148a();
        if (otherUserInfoBean.getIsOfficial() == 1) {
            m35121h(1);
            return;
        }
        m35147a(otherUserInfoBean.getGender());
        m35127c(otherUserInfoBean.getIsUper());
        m35124e(otherUserInfoBean.getIsZhubo());
        m35120i(otherUserInfoBean.getIsWanghong());
        m35119j(otherUserInfoBean.getIsMcn());
    }

    /* renamed from: a */
    public void m35132a(@AbstractC0208af RankBeans.ResultBean resultBean) {
        m35148a();
        if (resultBean.getIsOfficial() == 1) {
            m35121h(1);
        } else if (resultBean.getIsUpser() == 1) {
            m35127c(1);
        } else if (resultBean.getIsZhubo() == 1) {
            m35124e(1);
        } else {
            m35120i(resultBean.getIsWanghong());
            m35119j(resultBean.getIsMcn());
        }
    }

    /* renamed from: a */
    public void m35133a(@AbstractC0208af FansBean fansBean) {
        m35148a();
        if (fansBean.getIsOfficial() == 1) {
            m35121h(1);
        } else if (fansBean.getIsUper() == 1) {
            m35127c(1);
        } else if (fansBean.getIsZhubo() == 1) {
            m35124e(1);
        } else {
            m35120i(fansBean.getIsWanghong());
            m35119j(fansBean.getIsMcn());
        }
    }

    /* renamed from: b */
    public void m35128b(@AbstractC0208af FansBean fansBean) {
        m35148a();
        if (fansBean.getIsOfficial() == 1) {
            m35121h(1);
        } else {
            m35147a(fansBean.getGender());
        }
    }

    /* renamed from: a */
    public void m35138a(@AbstractC0208af UploadUserBean uploadUserBean) {
        m35148a();
        if (uploadUserBean.getIsOfficial() == 1) {
            m35121h(1);
        } else if (uploadUserBean.getIsZhenren() == 1) {
            m35131b(1);
        } else if (uploadUserBean.getIsUper() == 1) {
            m35127c(1);
        } else if (uploadUserBean.getIsZhubo() == 1) {
            m35124e(1);
        } else {
            m35120i(uploadUserBean.getIsWanghong());
            m35119j(uploadUserBean.getIsMcn());
        }
    }

    /* renamed from: a */
    public void m35134a(@AbstractC0208af VideoRemainPlayCntBean videoRemainPlayCntBean) {
        m35148a();
        if (videoRemainPlayCntBean.getIsOfficial() == 1) {
            m35121h(1);
        } else if (videoRemainPlayCntBean.getIsUper() == 1) {
            m35127c(1);
        } else if (videoRemainPlayCntBean.getIsZhubo() == 1) {
            m35124e(1);
        } else {
            m35120i(videoRemainPlayCntBean.getIsWanghong());
            m35119j(videoRemainPlayCntBean.getIsMcn());
        }
    }
}
