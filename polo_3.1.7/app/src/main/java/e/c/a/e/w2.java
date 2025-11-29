package e.c.a.e;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.blmvl.blvl.activity.VideoCreatorActivity;
import com.blmvl.blvl.bean.VideoRankBean;
import com.blmvl.blvl.bean.VideoRankItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import com.slzhibo.library.utils.ConstantUtils;
import e.c.a.k.s;
import e.f.a.b.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoTopRankVHDelegate.java */
/* loaded from: classes.dex */
public class w2 extends d<VideoRankBean> {

    /* renamed from: g  reason: collision with root package name */
    public ViewFlipper f8282g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_top_rank;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8282g = (ViewFlipper) view.findViewById(R.id.flipper);
    }

    public void a(VideoRankBean videoRankBean, int i2) {
        super.a((w2) videoRankBean, i2);
        if (videoRankBean != null) {
            try {
                if (!videoRankBean.getItemBeans().isEmpty()) {
                    for (int i3 = 0; i3 < videoRankBean.getItemBeans().size(); i3++) {
                        View inflate = LayoutInflater.from(b()).inflate(R.layout.layout_viewflipper_rank, (ViewGroup) null);
                        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
                        RoundedImageView roundedImageView = (RoundedImageView) inflate.findViewById(R.id.img_avatar_1);
                        RoundedImageView roundedImageView2 = (RoundedImageView) inflate.findViewById(R.id.img_avatar_2);
                        RoundedImageView roundedImageView3 = (RoundedImageView) inflate.findViewById(R.id.img_avatar_3);
                        if (videoRankBean.getItemBeans().get(i3) != null) {
                            final VideoRankItemBean videoRankItemBean = videoRankBean.getItemBeans().get(i3);
                            List<String> item = videoRankItemBean.getItem();
                            if (item.size() > 0) {
                                s.b(b(), item.get(0), roundedImageView);
                            }
                            if (item.size() > 1) {
                                s.b(b(), item.get(1), roundedImageView2);
                            }
                            if (item.size() > 2) {
                                s.b(b(), item.get(2), roundedImageView3);
                            }
                            if (!TextUtils.isEmpty(videoRankItemBean.getName())) {
                                textView.setText(videoRankItemBean.getName());
                            }
                            inflate.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.m
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    w2.this.a(videoRankItemBean, view);
                                }
                            });
                            this.f8282g.addView(inflate);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void a(VideoRankItemBean videoRankItemBean, View view) {
        if (!TextUtils.isEmpty(videoRankItemBean.getType())) {
            String type = videoRankItemBean.getType();
            char c2 = 65535;
            int hashCode = type.hashCode();
            int i2 = 0;
            if (hashCode != -1184259671) {
                if (hashCode != 3346) {
                    if (hashCode == 3739 && type.equals("up")) {
                        c2 = 1;
                    }
                } else if (type.equals("hz")) {
                    c2 = 0;
                }
            } else if (type.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                c2 = 2;
            }
            if (c2 != 0) {
                if (c2 == 1) {
                    i2 = 1;
                } else if (c2 == 2) {
                    i2 = 2;
                }
            }
            VideoCreatorActivity.a(b(), i2);
        }
    }
}
