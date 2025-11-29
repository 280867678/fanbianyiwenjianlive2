package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10712p;

/* loaded from: classes4.dex */
public class VideoViewHolder extends AbstractSquareViewHolder {

    /* renamed from: a */
    private TextView f28717a = (TextView) m40604d(C8607R.C8610id.tv_content);

    /* renamed from: c */
    private ImageView f28719c = (ImageView) m40604d(C8607R.C8610id.iv_cover);

    /* renamed from: b */
    private TextView f28718b = (TextView) m40604d(C8607R.C8610id.tv_duration);

    /* renamed from: d */
    private ImageView f28720d = (ImageView) m40604d(C8607R.C8610id.iv_download);

    public VideoViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup, boolean z) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_video);
        float f = m40607a().getDisplayMetrics().widthPixels;
        this.f28719c.setMaxHeight((int) (0.65f * f));
        this.f28719c.setMinimumHeight((int) (f * 0.55f));
        if (z) {
            m41607a(0);
        } else {
            m41600c(0);
        }
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder, com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(SquareBean squareBean, int i) {
        super.mo41580a(squareBean, i);
        this.f28717a.setText(C10708m.m36146b(squareBean.getTitle()));
        C8930b.m41335b(this.f28719c, squareBean.getCover().get(0), (RequestOptions) null);
        this.f28718b.setText(squareBean.getMins());
        if (squareBean.getOriginalMovid() > 0) {
            m41601b(C8607R.string.txt_watch_ori);
        } else {
            m41601b(C8607R.string.txt_provide_num2);
        }
        if (squareBean.isDownloading() || C10712p.m36126a(squareBean.getId())) {
            m41602a(false);
            this.f28720d.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            return;
        }
        m41602a(true);
        this.f28720d.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder, com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public boolean mo41579a(SquareBean squareBean, Object obj, int i) {
        if (TextUtils.equals(SquareAdapter.C8783a.f28570c, obj.toString())) {
            m41602a(false);
            this.f28720d.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
        }
        return super.mo41579a(squareBean, obj, i);
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder
    /* renamed from: c */
    protected void mo41577c(SquareBean squareBean, int i) {
        m41581a(i, squareBean);
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder
    /* renamed from: b */
    protected void mo41578b(SquareBean squareBean, int i) {
        if (squareBean.getOriginalMovid() > 0) {
            VideoPlayActivity.m37182a(m40605b(), squareBean.getOriginalMovid());
        } else {
            SquareDetailActivity.m38009a(m40605b(), squareBean);
        }
    }

    /* renamed from: a */
    private void m41581a(final int i, final SquareBean squareBean) {
        C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(squareBean.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.adapter.square.holder.VideoViewHolder.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    SquareBean squareBean2 = squareBean;
                    squareBean2.setDownCnt(squareBean2.getDownCnt() + 1);
                    squareBean.setDownloading(true);
                    VideoViewHolder.this.m41598a(i, SquareAdapter.C8783a.f28570c);
                    GIfBean gIfBean = baseModel2.dataList.get(0);
                    C9989d.m38529a().m38515b(squareBean.getTitle(), squareBean.getId(), 0, squareBean.getCover().get(0), gIfBean.getSize(), gIfBean.getDownAddr(), "0", 0, squareBean.getMins());
                    return;
                }
                C10650ay.m36465b(C8607R.string.download_url_error, 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                C10650ay.m36465b(C8607R.string.download_url_error, 1);
            }
        });
    }
}
