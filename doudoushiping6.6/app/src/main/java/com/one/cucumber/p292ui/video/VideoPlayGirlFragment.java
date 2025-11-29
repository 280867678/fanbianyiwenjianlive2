package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.GirlBean;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.video.VideoPlayGirlFragment */
/* loaded from: classes4.dex */
public class VideoPlayGirlFragment extends BaseFragment {

    /* renamed from: b */
    public static final String f35699b = "BEAN";

    /* renamed from: a */
    LinearLayout f35700a;

    /* renamed from: c */
    ArrayList<GirlBean> f35701c;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f35701c = (ArrayList) getArguments().getSerializable("BEAN");
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        for (int i = 0; i < this.f35701c.size(); i++) {
            final GirlBean girlBean = this.f35701c.get(i);
            ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C8607R.C8611layout.girl_data_view, (ViewGroup) null);
            C8930b.m41341a((CircleImageView) viewGroup2.findViewById(C8607R.C8610id.girl_img), girlBean.getActorDTO().getPhotoUrl(), C8607R.C8609drawable.customize_head_small_bg);
            ((TextView) viewGroup2.findViewById(C8607R.C8610id.mov_count)).setText(girlBean.getActorDTO().getVideosCount() + " 部影片");
            ((TextView) viewGroup2.findViewById(C8607R.C8610id.girl_name)).setText(girlBean.getActorDTO().getNameCn());
            ((TextView) viewGroup2.findViewById(C8607R.C8610id.girl_common)).setText(girlBean.getActorDTO().getBriefIntroduction());
            ((RelativeLayout) viewGroup2.findViewById(C8607R.C8610id.girl_info_area)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayGirlFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserSpaceActivity.m38662a(VideoPlayGirlFragment.this.mContext, girlBean.getActorDTO().getMyInviteCode());
                }
            });
            ArrayList<GirlBean.MovieListBean> movieList = girlBean.getMovieList();
            RecyclerView recyclerView = (RecyclerView) viewGroup2.findViewById(C8607R.C8610id.girl_data_recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
            recyclerView.setNestedScrollingEnabled(false);
            C10520a aVar = new C10520a(this.mContext, C8607R.C8611layout.item_video_girl_move);
            if (!(movieList == null || movieList.size() == 0)) {
                while (movieList.size() > 30) {
                    movieList.remove(30);
                }
                aVar.replaceData(movieList);
                recyclerView.setAdapter(aVar);
            }
            this.f35700a.addView(viewGroup2);
        }
        return onCreateView;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragmen_girl_data;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35700a = (LinearLayout) findViewById(C8607R.C8610id.girl_data);
    }

    /* renamed from: com.one.cucumber.ui.video.VideoPlayGirlFragment$a */
    /* loaded from: classes4.dex */
    class C10520a<Object> extends BaseRecyclerViewAdapter<Object> {
        @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
        /* renamed from: b */
        public void mo35595b(int i) {
        }

        public C10520a(Context context, int i) {
            super(context, i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder, Object obj) {
            super.convert(baseViewHolder, obj);
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.mov_img);
            TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_name);
            TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_time);
            GirlBean.MovieListBean movieListBean = (GirlBean.MovieListBean) obj;
            boolean z = false;
            baseViewHolder.setVisible(C8607R.C8610id.img_vip_mark, movieListBean.getVipFlag() == 1);
            int i = C8607R.C8610id.tv_pay;
            if (movieListBean.getMovPackageId() == 1) {
                z = true;
            }
            baseViewHolder.setVisible(i, z);
            textView2.setText(movieListBean.getMins());
            textView.setText(movieListBean.getMovName());
            C8930b.m41333c(imageView, movieListBean.getThumbnail());
        }

        @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
        /* renamed from: a */
        public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            super.mo36967a(baseQuickAdapter, view, i);
            ArrayList arrayList = (ArrayList) baseQuickAdapter.getData();
            if (arrayList.get(i) != null) {
                GirlBean.MovieListBean movieListBean = (GirlBean.MovieListBean) arrayList.get(i);
                int id = movieListBean.getId();
                Intent intent = new Intent(VideoPlayGirlFragment.this.getActivity(), VideoPlayActivity.class);
                intent.setFlags(131072);
                Bundle bundle = new Bundle();
                bundle.putInt("movid", id);
                bundle.putString("movieName", movieListBean.getMovName());
                bundle.putParcelable("movUrl", movieListBean.getAddress());
                intent.setClass(VideoPlayGirlFragment.this.getActivity(), VideoPlayActivity.class);
                intent.putExtras(bundle);
                VideoPlayGirlFragment.this.startActivity(intent);
                EventBus.getDefault().post(new GirlMovChangeEvent(id, ((GirlBean.MovieListBean) arrayList.get(i)).getAddress(), movieListBean.getMovName()));
            }
        }
    }
}
