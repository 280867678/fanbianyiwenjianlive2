package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MLTabDetailEntity;
import com.slzhibo.library.p115ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* renamed from: com.slzhibo.library.ui.adapter.MLEvaluateAdapter */
/* loaded from: classes10.dex */
public class MLEvaluateAdapter extends BaseQuickAdapter<MLTabDetailEntity, BaseViewHolder> {
    public MLEvaluateAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLTabDetailEntity mLTabDetailEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_desc, StringUtils.formatStrLen(mLTabDetailEntity.description, 15)).setText(C6128R.C6133id.tv_score, mLTabDetailEntity.score);
        ((TagContainerLayout) baseViewHolder.getView(C6128R.C6133id.tag_impression)).setTags(getTagData(mLTabDetailEntity.getTagList()));
        ((ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar)).setImageResource(getRandomAvatarRes());
    }

    private List<String> getTagData(List<String> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.size() > 3 ? list.subList(0, 3) : list;
    }

    @DrawableRes
    private int getRandomAvatarRes() {
        int[] iArr = {C6128R.C6132drawable.fq_ic_ml_evaluate_avatar_1, C6128R.C6132drawable.fq_ic_ml_evaluate_avatar_2, C6128R.C6132drawable.fq_ic_ml_evaluate_avatar_3, C6128R.C6132drawable.fq_ic_ml_evaluate_avatar_4};
        return iArr[new Random().nextInt(iArr.length)];
    }
}
