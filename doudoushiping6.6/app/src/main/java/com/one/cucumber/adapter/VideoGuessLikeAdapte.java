package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.Guess;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VideoGuessLikeAdapte<Object> extends BaseRecyclerViewAdapter<Guess> {

    /* renamed from: a */
    private Context f28483a;

    /* renamed from: b */
    private int f28484b;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    public VideoGuessLikeAdapte(Context context, int i) {
        super(context, i);
        this.f28483a = context;
    }

    /* renamed from: a */
    public void m41663a(int i) {
        this.f28484b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Guess guess) {
        super.convert(baseViewHolder, guess);
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_name);
        TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_play_times);
        TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_time);
        final TagFlowLayout tagFlowLayout = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.guess_pic);
        TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_av_code);
        baseViewHolder.addOnClickListener(C8607R.C8610id.guess_pic);
        baseViewHolder.addOnClickListener(C8607R.C8610id.mov_name);
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34964a(guess);
        }
        textView3.setText(C10724x.m35985e(guess.getMins()));
        textView.setText(guess.getMovName());
        textView2.setText(guess.getStrPlayCnt());
        C8930b.m41333c(imageView, guess.getCover());
        if (guess.getMovSnOri() != null && !"".equals(guess.getMovSnOri())) {
            textView4.setText(guess.getMovSnOri());
        }
        final ArrayList<Guess.RelTagNameBean> relTagName = guess.getRelTagName();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < relTagName.size(); i++) {
            if (arrayList.size() < 3) {
                arrayList.add(relTagName.get(i).getName());
            }
        }
        tagFlowLayout.setAdapter(new AbstractC17453b<String>(arrayList) { // from class: com.one.cucumber.adapter.VideoGuessLikeAdapte.1

            /* renamed from: a */
            final LayoutInflater f28485a;

            {
                this.f28485a = LayoutInflater.from(VideoGuessLikeAdapte.this.f28483a);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public View mo18231a(FlowLayout flowLayout, int i2, String str) {
                TextView textView5 = (TextView) this.f28485a.inflate(C8607R.C8611layout.item_guess_label_textview, (ViewGroup) tagFlowLayout, false);
                textView5.setText(str);
                return textView5;
            }

            @Override // com.zhy.view.flowlayout.AbstractC17453b
            /* renamed from: a */
            public void mo18233a(int i2, View view) {
                super.mo18233a(i2, view);
                if (VideoGuessLikeAdapte.this.f28484b != 1 && relTagName.get(i2) != null) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29841g, ((Guess.RelTagNameBean) relTagName.get(i2)).getId() + C10724x.m35987d(((Guess.RelTagNameBean) relTagName.get(i2)).getName()));
                    SearchActivity.m38172a(VideoGuessLikeAdapte.this.f28483a, ((Guess.RelTagNameBean) relTagName.get(i2)).getName());
                }
            }
        });
    }
}
