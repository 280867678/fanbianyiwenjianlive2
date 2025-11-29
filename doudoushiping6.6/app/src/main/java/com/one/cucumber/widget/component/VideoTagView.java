package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.Guess;
import com.one.cucumber.entity.HistoryBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.UploadBean;
import com.one.cucumber.entity.main.MovBean;

/* loaded from: classes4.dex */
public class VideoTagView extends LinearLayout {

    /* renamed from: a */
    public static final String f37751a = "          ";

    /* renamed from: b */
    public static final String f37752b = "           ";

    /* renamed from: c */
    private TextView f37753c;

    /* renamed from: d */
    private TextView f37754d;

    public VideoTagView(Context context) {
        super(context);
        m34970a();
    }

    public VideoTagView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34970a();
    }

    public VideoTagView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34970a();
    }

    /* renamed from: a */
    private void m34970a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_video_tag_view, (ViewGroup) this, true);
        this.f37753c = (TextView) findViewById(C8607R.C8610id.tv_tag_combine);
        this.f37754d = (TextView) findViewById(C8607R.C8610id.tv_tag_original);
    }

    /* renamed from: a */
    public void m34956a(MovBean movBean) {
        if (movBean != null) {
            m34969a(movBean.getMovPackageId(), movBean.getIsLimit(), movBean.getIsHot(), movBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34968a(ChannelAvStarNewBean.ActorsBean actorsBean) {
        if (actorsBean != null) {
            m34969a(actorsBean.getMovPackageId(), actorsBean.getIsLimit(), actorsBean.getIsHot(), actorsBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34967a(CommunityBean communityBean) {
        if (communityBean != null) {
            m34969a(communityBean.getMovPackageId(), communityBean.getIsLimit(), communityBean.getIsHot(), communityBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34964a(Guess guess) {
        if (guess != null) {
            m34969a(guess.getMovPackageId(), guess.getIsLimit(), guess.getIsHot(), guess.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34965a(GridItem gridItem) {
        if (gridItem != null) {
            m34969a(gridItem.getPay(), gridItem.getIsLimit(), gridItem.getIsHot(), gridItem.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34963a(HistoryBean historyBean) {
        if (historyBean != null) {
            m34969a(historyBean.getMovPackageId(), historyBean.getIsLimit(), historyBean.getIsHot(), historyBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34962a(MyVideoBean myVideoBean) {
        if (myVideoBean != null) {
            m34969a(myVideoBean.getMovPackageId(), myVideoBean.getIsLimit(), myVideoBean.getIsHot(), myVideoBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34957a(UploadBean uploadBean) {
        if (uploadBean != null) {
            m34969a(uploadBean.getMovPackageId(), uploadBean.getIsLimit(), uploadBean.getIsHot(), uploadBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34958a(ShortVideoBean shortVideoBean) {
        if (shortVideoBean != null) {
            m34969a(shortVideoBean.getMovPackageId(), shortVideoBean.getIsLimit(), shortVideoBean.getIsHot(), shortVideoBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34961a(PayMovieListBean payMovieListBean) {
        if (payMovieListBean != null) {
            m34969a(payMovieListBean.getMovPackageId(), payMovieListBean.getIsLimit(), payMovieListBean.getIsHot(), payMovieListBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34960a(PayMovieListBean payMovieListBean, boolean z) {
        if (payMovieListBean != null) {
            m34969a(z ? 0 : payMovieListBean.getMovPackageId(), payMovieListBean.getIsLimit(), payMovieListBean.getIsHot(), payMovieListBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34966a(DayRecommendBean dayRecommendBean) {
        if (dayRecommendBean != null) {
            m34969a(dayRecommendBean.getMovPackageId(), dayRecommendBean.getIsLimit(), dayRecommendBean.getIsHot(), dayRecommendBean.getIsOriginal());
        }
    }

    /* renamed from: a */
    public void m34959a(SearchResult searchResult) {
        if (searchResult != null) {
            m34969a(searchResult.getMovPackageId(), searchResult.getIsLimit(), searchResult.getIsHot(), searchResult.getIsOriginal());
        }
    }

    /* renamed from: a */
    private void m34969a(int i, int i2, int i3, int i4) {
        this.f37753c.setVisibility(8);
        int i5 = 0;
        if (i == 1) {
            this.f37753c.setBackgroundResource(C8607R.C8609drawable.shape_item_pay_flag);
            this.f37753c.setText(C8607R.string.txt_flag_pay);
            this.f37753c.setTextColor(getResources().getColor(C8607R.color.title));
            this.f37753c.setVisibility(0);
        } else if (i2 == 1) {
            this.f37753c.setBackgroundResource(C8607R.C8609drawable.shape_item_hot_flag);
            this.f37753c.setText(C8607R.string.txt_flag_limit_time);
            this.f37753c.setTextColor(getResources().getColor(C8607R.color.white));
            this.f37753c.setVisibility(0);
        } else if (i3 == 1) {
            this.f37753c.setBackgroundResource(C8607R.C8609drawable.shape_item_hot_flag);
            this.f37753c.setText(C8607R.string.txt_flag_hot);
            this.f37753c.setTextColor(getResources().getColor(C8607R.color.white));
            this.f37753c.setVisibility(0);
        }
        TextView textView = this.f37754d;
        if (i4 != 1) {
            i5 = 8;
        }
        textView.setVisibility(i5);
    }
}
