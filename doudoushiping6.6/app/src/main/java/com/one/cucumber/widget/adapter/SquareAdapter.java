package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.text.Html;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.widget.UserBadgeView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class SquareAdapter extends BaseQuickAdapter<CommunityBean, BaseViewHolder> {
    public SquareAdapter(@AbstractC0209ag List<CommunityBean> list) {
        super(list);
        setMultiTypeDelegate(new MultiTypeDelegate<CommunityBean>() { // from class: com.one.cucumber.widget.adapter.SquareAdapter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public int getItemType(CommunityBean communityBean) {
                return communityBean.getItemType();
            }
        });
        getMultiTypeDelegate().registerItemType(110, C8607R.C8611layout.item_square).registerItemType(111, C8607R.C8611layout.layout_mov_more_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CommunityBean communityBean) {
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), communityBean.getIcon());
        int type = communityBean.getType();
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        ArrayList<String> cover = communityBean.getCover();
        boolean z = true;
        if (type != 10) {
            C8930b.m41335b(imageView, (cover == null || cover.size() <= 0) ? "" : communityBean.getCover().get(0), C8930b.m41352a(10));
            baseViewHolder.setVisible(C8607R.C8610id.card_view, true);
        } else {
            baseViewHolder.setVisible(C8607R.C8610id.card_view, false);
        }
        baseViewHolder.setText(C8607R.C8610id.tv_des, communityBean.getTitle());
        baseViewHolder.setText(C8607R.C8610id.tv_name, communityBean.getAliasName());
        int i = C8607R.C8610id.tv_fans;
        baseViewHolder.setText(i, communityBean.getFansNum() + this.mContext.getString(C8607R.string.fans));
        baseViewHolder.setVisible(C8607R.C8610id.iv_play, false);
        baseViewHolder.setVisible(C8607R.C8610id.tv_img, false);
        baseViewHolder.setVisible(C8607R.C8610id.tv_content, false);
        int type2 = communityBean.getType();
        if (type2 != 10) {
            switch (type2) {
                case 1:
                case 5:
                case 7:
                    baseViewHolder.setVisible(C8607R.C8610id.iv_play, true);
                    break;
                case 2:
                case 4:
                    baseViewHolder.setVisible(C8607R.C8610id.tv_img, true);
                    baseViewHolder.setText(C8607R.C8610id.tv_img, "GIF");
                    break;
                case 3:
                case 6:
                    if (cover != null) {
                        int size = cover.size();
                        int i2 = C8607R.C8610id.tv_img;
                        if (size <= 1) {
                            z = false;
                        }
                        baseViewHolder.setVisible(i2, z);
                        int i3 = C8607R.C8610id.tv_img;
                        baseViewHolder.setText(i3, size + "");
                        break;
                    }
                    break;
            }
        } else {
            baseViewHolder.setVisible(C8607R.C8610id.tv_content, true);
            baseViewHolder.setText(C8607R.C8610id.tv_content, Html.fromHtml(communityBean.getContent()));
            baseViewHolder.setVisible(C8607R.C8610id.card_view, false);
        }
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35130b(communityBean);
        baseViewHolder.getItemViewType();
        baseViewHolder.addOnClickListener(C8607R.C8610id.iv_head);
        baseViewHolder.addOnClickListener(C8607R.C8610id.view_badge);
        baseViewHolder.addOnClickListener(C8607R.C8610id.tv_fans);
        baseViewHolder.addOnClickListener(C8607R.C8610id.tv_name);
    }
}
