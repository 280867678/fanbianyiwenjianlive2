package com.gen.mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.player.BasePlayerDialogView;
import com.gen.mh.webapp_extensions.views.player.PlayerDialogCallback;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;

public class CustomVideoSettingView extends BasePlayerDialogView {
    ImageView imgCollect;
    boolean isLike;
    boolean isLocal;
    LinearLayout llCollect;
    TextView[] sizeViews;
    TextView textCollect;

    public interface VideoSettingCallback extends PlayerDialogCallback {
        void onChangeSize(int i);

        void onCollect(boolean z);
    }

    public CustomVideoSettingView(Context context, boolean z, boolean z2) {
        super(context);
        this.isLike = z;
        this.isLocal = z2;
        setCollectVisible();
        updateCollectState(z);
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.mh.webapp_extensions.views.player.BasePlayerDialogView
    public int getViewForRes() {
        return R.layout.custom_player_view_video_setting;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: android.widget.ImageView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View$OnClickListener, com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView$1] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.gen.mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.llCollect = (LinearLayout) this.contentView.findViewById(R.id.ll_collect);
        this.imgCollect = (ImageView) this.contentView.findViewById(R.id.img_collect);
        this.imgCollect.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.AnonymousClass1 */

            public void onMultiClick(View view) {
                ((VideoSettingCallback) CustomVideoSettingView.this.playerDialogCallback).onCollect(!CustomVideoSettingView.this.isLike);
            }
        });
        this.textCollect = (TextView) this.contentView.findViewById(R.id.text_collect);
        this.sizeViews = new TextView[3];
        int i = 0;
        this.sizeViews[0] = (TextView) this.contentView.findViewById(R.id.text_type1);
        this.sizeViews[0].setOnClickListener(this);
        this.sizeViews[1] = (TextView) this.contentView.findViewById(R.id.text_type2);
        this.sizeViews[1].setOnClickListener(this);
        this.sizeViews[2] = (TextView) this.contentView.findViewById(R.id.text_type3);
        this.sizeViews[2].setOnClickListener(this);
        if (GSYVideoType.getShowType() == -4) {
            i = 1;
        } else if (GSYVideoType.getShowType() == 4) {
            i = 2;
        }
        checkSelect(this.sizeViews, i);
    }

    public void collectChange(boolean z) {
        this.isLike = z;
        updateCollectState(z);
    }

    public void updateCollectState(boolean z) {
        this.imgCollect.setImageResource(z ? R.mipmap.ic_playpage_collect_white_click : R.mipmap.ic_playpage_collect_white);
        this.textCollect.setText(z ? "已收藏" : "收藏");
        this.textCollect.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.yellow : R.color.white));
    }

    public void setCollectVisible() {
        this.llCollect.setVisibility(this.isLocal ? 8 : 0);
    }

    public void checkSelect(TextView[] textViewArr, int i) {
        int i2 = 0;
        int max = Math.max(0, i);
        while (i2 < textViewArr.length) {
            textViewArr[i2].setTextColor(this.mContext.getResources().getColor(max == i2 ? R.color.yellow : R.color.white));
            i2++;
        }
        if (this.playerDialogCallback != null) {
            ((VideoSettingCallback) this.playerDialogCallback).onChangeSize(max);
        }
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.text_type1) {
            checkSelect(this.sizeViews, 0);
        } else if (id == R.id.text_type2) {
            checkSelect(this.sizeViews, 1);
        } else if (id == R.id.text_type3) {
            checkSelect(this.sizeViews, 2);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initData() {
        super.initData();
    }
}
